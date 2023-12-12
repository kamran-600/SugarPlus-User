package com.sugerplus.ui.other

import android.os.Bundle
import android.view.ViewGroup
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.ImagePickerSheetBinding

class ImagePickerSheet : BaseBottomSheetFragment<ImagePickerSheetBinding>() {
    lateinit var listener111: CameraGalleryListener

    fun setListener(listennn: CameraGalleryListener) {
        listener111 = listennn
    }

    override fun getViewBinding(container: ViewGroup?): ImagePickerSheetBinding {
        return ImagePickerSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvCancel.setOnClickListener {
            dismiss()
        }

        binding.tvCamera.setOnClickListener {
            listener111.onCameraClick()
            dismiss()
        }

        binding.tvGallery.setOnClickListener {
            listener111.onGalleryClick()
            dismiss()
        }

    }

    override fun observer() {

    }

    companion object {
        fun newInstance() = ImagePickerSheet().apply {
            Bundle().apply {
                putString("","")
            }
        }
    }

    interface CameraGalleryListener {
        fun onCameraClick()
        fun onGalleryClick()
    }
}