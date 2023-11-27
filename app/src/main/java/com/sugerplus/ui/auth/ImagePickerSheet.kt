package com.sugerplus.ui.auth

import android.view.LayoutInflater
import android.view.ViewGroup
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.ImagePickerSheetBinding

class ImagePickerSheet:BaseFragment <ImagePickerSheetBinding>(){
    override fun getViewBinding(container: ViewGroup?): ImagePickerSheetBinding {
        return ImagePickerSheetBinding.inflate(LayoutInflater.from(requireContext()),container,false)
    }

    override fun initViews() {

    }

    override fun initControl() {

    }

    override fun observer() {

    }
}