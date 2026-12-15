package com.inventariofacil.nativeapp
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
 private lateinit var web: WebView
 private val scanLauncher=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){ result ->
  if(result.resultCode==Activity.RESULT_OK){ val code=result.data?.getStringExtra("barcode")?:return@registerForActivityForResult
   val format=result.data?.getStringExtra("format")?: "UNKNOWN"
   web.evaluateJavascript("window.onNativeBarcode && window.onNativeBarcode("+org.json.JSONObject.quote(code)+","+org.json.JSONObject.quote(format)+");",null)
  }
 }
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);web=WebView(this);setContentView(web)
  web.settings.javaScriptEnabled=true;web.settings.domStorageEnabled=true;web.webViewClient=WebViewClient();web.webChromeClient=WebChromeClient()
  web.addJavascriptInterface(Bridge(),"AndroidInventory");web.loadUrl("https://douglassfaria63-ctrl.github.io/inventario-facil/")
 }
 inner class Bridge { @JavascriptInterface fun scanBarcode(){runOnUiThread{scanLauncher.launch(Intent(this@MainActivity,ScannerActivity::class.java))}} }
 override fun onBackPressed(){if(::web.isInitialized&&web.canGoBack())web.goBack() else super.onBackPressed()}
}
