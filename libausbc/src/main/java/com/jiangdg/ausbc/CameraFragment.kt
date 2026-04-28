//package com.jiangdg.ausbc
//
///**
// * @Author: hy
// * @date: 2026/4/23
// * @description:
// */
//
//import android.Manifest
//import android.content.pm.PackageManager
//import android.os.Bundle
//import android.util.Log
//import android.view.View
//import android.widget.Button
//import android.widget.TextView
//import androidx.camera.core.CameraSelector
//import androidx.camera.core.ImageCapture
//import androidx.camera.core.Preview
//import androidx.camera.lifecycle.ProcessCameraProvider
//import androidx.camera.view.PreviewView
//import androidx.core.app.ActivityCompat
//import androidx.core.content.ContextCompat
//import androidx.fragment.app.Fragment
//import hk.bluepin.bluepintestingtool.R
//
//class CameraFragment : Fragment(R.layout.fragment_camera) {
//    private var imageCapture: ImageCapture? = null
//    private lateinit var previewView: PreviewView
//    private lateinit var txtCameraSelector: TextView
//    private var cameraSelector: CameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA
//    private var cameraProvider: ProcessCameraProvider? = null
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//
//        previewView = view.findViewById(R.id.previewView)
//        txtCameraSelector = view.findViewById(R.id.txtCameraSelector)
//
//        // Start camera
//        if (allPermissionsGranted()) {
//            startCamera()
//        } else {
//            ActivityCompat.requestPermissions(requireActivity(), arrayOf(Manifest.permission.CAMERA), 101)
//        }
//
//        // Switch camera button
//        view.findViewById<Button>(R.id.btnSwitchCamera).setOnClickListener {
//            cameraSelector = if (cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
//                CameraSelector.DEFAULT_FRONT_CAMERA
//            } else {
//                CameraSelector.DEFAULT_BACK_CAMERA
//            }
//            startCamera() // restart with new selector
//        }
//    }
//
//    override fun onPause() {
//        super.onPause()
//        cameraProvider?.unbindAll()
//    }
//
//    private fun startCamera() {
//        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext())
//
//        cameraProviderFuture.addListener({
//            cameraProvider = cameraProviderFuture.get()
//
//            val preview = Preview.Builder().build().also {
//                it.surfaceProvider = previewView.surfaceProvider
//            }
//
//            imageCapture = ImageCapture.Builder().build()
//
//            try {
//                cameraProvider?.unbindAll()
//                cameraProvider?.bindToLifecycle(
//                    this, cameraSelector, preview, imageCapture
//                )
//                updateCameraSelectorText()
//            } catch (exc: Exception) {
//                Log.e("CameraFragment", "Use case binding failed", exc)
//            }
//
//        }, ContextCompat.getMainExecutor(requireContext()))
//    }
//
//    private fun updateCameraSelectorText() {
//        txtCameraSelector.text = if (cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
//            "後置鏡頭"
//        } else {
//            "前置鏡頭"
//        }
//    }
//
//    private fun allPermissionsGranted() = ContextCompat.checkSelfPermission(
//        requireContext(), Manifest.permission.CAMERA
//    ) == PackageManager.PERMISSION_GRANTED
//}