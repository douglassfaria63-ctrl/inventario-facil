package com.inventariofacil.nativeapp
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.ValueCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast
class MainActivity : AppCompatActivity() {
 private lateinit var web: WebView
 private var pendingFileChooserCallback: ValueCallback<Array<Uri>?>? = null
 private var pendingDownloadName: String? = null
 private var pendingDownloadBytes: ByteArray? = null
 private val fileChooserLauncher=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){ result ->
  val callback=pendingFileChooserCallback
  pendingFileChooserCallback=null
  callback?.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result.resultCode,result.data))
 }
 private val scanLauncher=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){ result ->
  if(result.resultCode==Activity.RESULT_OK){ val code=result.data?.getStringExtra("barcode")
   if(code!=null){
    val format=result.data?.getStringExtra("format")?: "UNKNOWN"
    web.evaluateJavascript("window.onNativeBarcode && window.onNativeBarcode("+org.json.JSONObject.quote(code)+","+org.json.JSONObject.quote(format)+");",null)
   }
  }
 }
 private val saveFileLauncher=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){ result ->
  val uri=result.data?.data
  val bytes=pendingDownloadBytes
  val name=pendingDownloadName
  pendingDownloadBytes=null
  pendingDownloadName=null
  if(result.resultCode==Activity.RESULT_OK && uri!=null && bytes!=null){
   Thread {
    try {
     contentResolver.openOutputStream(uri)?.use { it.write(bytes) } ?: error("Não foi possível abrir o arquivo")
     runOnUiThread {
      Toast.makeText(this,"Arquivo salvo: ${name ?: "exportação"}",Toast.LENGTH_LONG).show()
      web.evaluateJavascript("window.onNativeDownloadSaved && window.onNativeDownloadSaved(true);",null)
     }
    } catch(e:Exception) {
     runOnUiThread {
      Toast.makeText(this,"Falha ao salvar o arquivo: ${e.localizedMessage}",Toast.LENGTH_LONG).show()
      web.evaluateJavascript("window.onNativeDownloadSaved && window.onNativeDownloadSaved(false);",null)
     }
    }
   }.start()
  }
 }
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);web=WebView(this);setContentView(web)
  web.settings.javaScriptEnabled=true;web.settings.domStorageEnabled=true;web.webViewClient=WebViewClient();web.webChromeClient=object:WebChromeClient(){
   override fun onShowFileChooser(view:WebView?,filePathCallback:ValueCallback<Array<Uri>?>,fileChooserParams:FileChooserParams?):Boolean{
    pendingFileChooserCallback?.onReceiveValue(null)
    pendingFileChooserCallback=filePathCallback
    return try{
     val intent=fileChooserParams?.createIntent()?:Intent(Intent.ACTION_GET_CONTENT).apply{addCategory(Intent.CATEGORY_OPENABLE);type="*/*"}
     fileChooserLauncher.launch(intent)
     true
    }catch(e:Exception){pendingFileChooserCallback=null;filePathCallback.onReceiveValue(null);false}
   }
  }
  web.addJavascriptInterface(Bridge(),"AndroidInventory");web.loadUrl("https://douglassfaria63-ctrl.github.io/inventario-facil/")
 }
 inner class Bridge {
  @JavascriptInterface fun scanBarcode(){runOnUiThread{scanLauncher.launch(Intent(this@MainActivity,ScannerActivity::class.java))}}
  @JavascriptInterface fun saveDownload(name:String,mimeType:String,base64Data:String){
   try {
    val bytes=Base64.decode(base64Data,Base64.DEFAULT)
    val safeName=name.substringAfterLast('/').substringAfterLast('\\').ifBlank { "inventario-exportacao" }
    runOnUiThread {
     pendingDownloadName=safeName
     pendingDownloadBytes=bytes
     val intent=Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
      addCategory(Intent.CATEGORY_OPENABLE)
      type=mimeType.substringBefore(';').ifBlank { "application/octet-stream" }
      putExtra(Intent.EXTRA_TITLE,safeName)
     }
     saveFileLauncher.launch(intent)
    }
   } catch(e:Exception) {
    runOnUiThread { Toast.makeText(this@MainActivity,"Não foi possível preparar a exportação: ${e.localizedMessage}",Toast.LENGTH_LONG).show() }
   }
  }
 }
 override fun onBackPressed(){if(::web.isInitialized&&web.canGoBack())web.goBack() else super.onBackPressed()}
}

