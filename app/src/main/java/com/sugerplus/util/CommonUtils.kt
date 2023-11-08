package com.sugerplus.util

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

object CommonUtils {
    fun removeFragment(fragmentManager: FragmentManager, tag: String) {
        val fragment: Fragment? = fragmentManager.findFragmentByTag(tag)
        if (fragment != null) {
            fragmentManager.beginTransaction().remove(fragment)
                .commit()
        }
    }
}