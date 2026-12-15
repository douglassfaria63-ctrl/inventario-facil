package com.inventariofacil.nativeapp
import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Size
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.common.InputImage
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean
class ScannerActivity:AppCompatActivity(){
 private lateinit var preview:PreviewView;private lateinit var status:TextView
 private val executor=Executors.newSingleThreadExecutor();private val delivered=AtomicBoolean(false)
 private val permission=registerForActivityResult(ActivityResultContracts.RequestPermission()){granted->if(granted)startCamera() else {setResult(RESULT_CANCELED);finish()}}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_scanner);preview=findViewById(R.id.preview);status=findViewById(R.id.status)
  findViewById<Button>(R.id.cancel).setOnClickListener{setResult(RESULT_CANCELED);finish()}
  if(ContextCompat.checkSelfPermission(this,Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED)startCamera() else permission.launch(Manifest.permission.CAMERA)
 }
 private fun startCamera(){val future=ProcessCameraProvider.getInstance(this);future.addListener({
  val provider=future.get();val previewUseCase=Preview.Builder().build().also{it.setSurfaceProvider(preview.surfaceProvider)}
  val opts=BarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_EAN_13,Barcode.FORMAT_EAN_8,Barcode.FORMAT_UPC_A,Barcode.FORMAT_UPC_E,Barcode.FORMAT_CODE_128,Barcode.FORMAT_ITF,Barcode.FORMAT_DATA_MATRIX,Barcode.FORMAT_QR_CODE).build()
  val scanner=BarcodeScanning.getClient(opts);val analysis=ImageAnalysis.Builder().setTargetResolution(Size(1280,720)).setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST).build()
  analysis.setAnalyzer(executor){proxy->val media=proxy.image;if(media==null||delivered.get()){proxy.close();return@setAnalyzer}
   scanner.process(InputImage.fromMediaImage(media,proxy.imageInfo.rotationDegrees)).addOnSuccessListener{codes->val hit=codes.firstOrNull{!it.rawValue.isNullOrBlank()}
    if(hit!=null&&delivered.compareAndSet(false,true)){val data=android.content.Intent().putExtra("barcode",hit.rawValue).putExtra("format",formatName(hit.format));runOnUiThread{setResult(RESULT_OK,data);finish()}}
   }.addOnFailureListener{runOnUiThread{status.text="Não reconhecido; mantenha as barras nítidas e centralizadas."}}.addOnCompleteListener{proxy.close()}
  }
  try{provider.unbindAll();provider.bindToLifecycle(this,CameraSelector.DEFAULT_BACK_CAMERA,previewUseCase,analysis)}catch(e:Exception){runOnUiThread{status.text="Falha ao iniciar câmera: "+e.localizedMessage}}
 },ContextCompat.getMainExecutor(this))}
 private fun formatName(f:Int)=when(f){Barcode.FORMAT_EAN_13->"EAN_13";Barcode.FORMAT_EAN_8->"EAN_8";Barcode.FORMAT_UPC_A->"UPC_A";Barcode.FORMAT_UPC_E->"UPC_E";Barcode.FORMAT_CODE_128->"CODE_128";Barcode.FORMAT_ITF->"ITF";Barcode.FORMAT_DATA_MATRIX->"DATA_MATRIX";Barcode.FORMAT_QR_CODE->"QR_CODE";else->"UNKNOWN"}
 override fun onDestroy(){executor.shutdown();super.onDestroy()}
}
