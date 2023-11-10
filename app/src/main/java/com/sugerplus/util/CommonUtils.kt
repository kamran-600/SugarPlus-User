package com.sugerplus.util

import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.sugerplus.databinding.CommonActionButtonBinding

object CommonUtils {
    fun removeFragment(fragmentManager: FragmentManager, tag: String) {
        val fragment: Fragment? = fragmentManager.findFragmentByTag(tag)
        if (fragment != null) {
            fragmentManager.beginTransaction().remove(fragment)
                .commit()
        }
    }

    fun commonActionButton(binding:CommonActionButtonBinding, status:Boolean){
        if (status){
            binding.progressCircular11.visibility = View.VISIBLE
            binding.btnAction.visibility= View.INVISIBLE
        }else {
            binding.progressCircular11.visibility = View.INVISIBLE
            binding.btnAction.visibility= View.VISIBLE
        }

    }
}