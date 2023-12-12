package com.sugerplus.ui.home

import android.content.Intent
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import com.bumptech.glide.Glide
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentAccountBinding
import com.sugerplus.response.UserDetails
import com.sugerplus.ui.address.AddressListActivity
import com.sugerplus.ui.auth.ChangePasswordActivity
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.ui.auth.UserProfileActivity
import com.sugerplus.ui.order.MyOrderActivity
import com.sugerplus.util.Enums

class AccountFragment : BaseFragment<FragmentAccountBinding>() {
    var TAG = AccountFragment::class.java.simpleName

    override fun getViewBinding(container: ViewGroup?): FragmentAccountBinding {
        return FragmentAccountBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        if (sharedPreference.isLogin) {
            binding.constraintLayout1.visibility = View.GONE
            binding.userLayout.visibility = View.VISIBLE
            var userJson = sharedPreference.userDetails
            if (sharedPreference.profile_image.isNotEmpty()) {
                Glide.with(requireContext()).load(sharedPreference.profile_image)
                    .placeholder(R.drawable.user).into(binding.imgProfile)

            }
            userJson?.let {
                if (it.isNotEmpty()) {
                    val userDetails: UserDetails = Gson().fromJson(it, UserDetails::class.java)
                    binding.tvEmail.text = userDetails.email
                    binding.tvName.text = "Hey \n${userDetails.first_name} ${userDetails.last_name}"
                }
            }
        } else {
            binding.layOne.isVisible = false
            binding.tvShareApp11.isVisible = false
            binding.switch1.isVisible = false
            binding.logout.isVisible = false
            binding.constraintLayout1.visibility = View.VISIBLE
            binding.userLayout.visibility = View.GONE
        }
    }

    override fun initControl() {
        binding.tvSignupLogin.setOnClickListener {
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finish()
        }
        binding.logout.setOnClickListener {
            sharedPreference.clearPreferences()
            startActivity(Intent(requireContext(), HomeActivity::class.java))
            requireActivity().finishAffinity()
        }
        binding.tvEdit.setOnClickListener {
            startActivity(Intent(requireContext(), UserProfileActivity::class.java))
        }
        binding.tvRateApp.setOnClickListener {
            startActivity(Intent(requireContext(), MyOrderActivity::class.java))
        }

        binding.tvAddress122.setOnClickListener {
            startActivity(
                Intent(requireContext(), AddressListActivity::class.java)
                    .putExtra(Enums.redirected_from.toString(), Enums.data.toString())
            )
        }

        binding.tvChangePassword.setOnClickListener {
            startActivity(
                Intent(requireContext(), ChangePasswordActivity::class.java)
                    .putExtra(Enums.redirected_from.toString(), Enums.data.toString())
            )
        }
    }

    override fun observer() {
    }

    override fun onResume() {
        super.onResume()
        if (sharedPreference.profile_image.isNotEmpty()) {
            Glide.with(requireContext()).load(sharedPreference.profile_image)
                .placeholder(R.drawable.user).into(binding.imgProfile)

        }
    }


}