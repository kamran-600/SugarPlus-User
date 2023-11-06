package com.sugerplus.ui.home

import android.content.Intent
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentAccountBinding
import com.sugerplus.ui.auth.LoginActivity

class AccountFragment : BaseFragment<FragmentAccountBinding>() {

    override fun getViewBinding(): FragmentAccountBinding {
        return FragmentAccountBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
        binding.tvSignupLogin.setOnClickListener {
            startActivity(Intent(requireContext(), LoginActivity::class.java))

        }
    }

    override fun observer() {
    }


}