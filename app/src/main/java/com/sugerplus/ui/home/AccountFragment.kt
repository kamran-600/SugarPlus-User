package com.sugerplus.ui.home

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.PorterDuff
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.widget.ToggleButton
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentAccountBinding
import com.sugerplus.response.UserDetails
import com.sugerplus.ui.address.AddressListActivity
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.ui.auth.UserProfileActivity
import com.sugerplus.ui.changePasswordScreen.ChangePasswordActivity
import com.sugerplus.ui.order.MyOrderActivity
import com.sugerplus.ui.other.ChangeLanguageActivity
import com.sugerplus.ui.other.ContactUsActivity
import com.sugerplus.ui.other.ContactUsFormActivity
import com.sugerplus.ui.other.FaqsActivity
import com.sugerplus.ui.other.LegalActivity
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.ui.other.SupportChatActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class AccountFragment : BaseFragment<FragmentAccountBinding>() {
    var TAG = AccountFragment::class.java.simpleName
    lateinit var m2ViewModel:M2ViewModel
    override fun getViewBinding(container: ViewGroup?): FragmentAccountBinding {
        return FragmentAccountBinding.inflate(layoutInflater, container, false)
    }
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }



    override fun initViews() {

        m2ViewModel=ViewModelProvider(this)[M2ViewModel::class.java]

        if (sharedPreference.language=="ar") {
            binding.orderBack.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgChange.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgManage.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgTerms.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgPrivacy.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgLegal.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgAbout.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgHelp.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgFaq.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgSupportChat.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgContactUs.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgContactFrom.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))
            binding.imgChangeLanguage.setImageDrawable(resources.getDrawable(R.drawable.forward_arrow))

        }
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
                    binding.tvName.text = "${userDetails.first_name} ${userDetails.last_name}"
                }
            }
        } else {
            binding.layOne.isVisible = false
            binding.tvShareApp11.isVisible = false
            binding.V11a.isVisible = false
            binding.switch1.isVisible = false
            binding.logout.isVisible = false
            binding.btnDeleteMyAccount.isVisible = false
            binding.constraintLayout1.visibility = View.VISIBLE
            binding.userLayout.visibility = View.GONE
        }
    }

    override fun initControl() {
        binding.apply {
            tvSignupLogin.setOnClickListener {
                startActivity(Intent(requireContext(), LoginActivity::class.java))
                requireActivity().finish()
            }
            logout.setOnClickListener {
                sharedPreference.accessToken=""
                sharedPreference.isLogin=false
                startActivity(Intent(requireContext(), HomeActivity::class.java))
                requireActivity().finishAffinity()
            }
            tvEdit.setOnClickListener {
                startActivity(Intent(requireContext(), UserProfileActivity::class.java))
            }
            tvRateApp.setOnClickListener {
                startActivity(Intent(requireContext(), MyOrderActivity::class.java))
            }

            tvAddress122.setOnClickListener {
                startActivity(
                    Intent(
                        requireContext(),
                        AddressListActivity::class.java
                    ).putExtra(Enums.redirected_from.toString(), Enums.data.toString())
                )
            }

            tvChangePassword.setOnClickListener {
                startActivity(
                    Intent(
                        requireContext(),
                        ChangePasswordActivity::class.java
                    ).putExtra(Enums.redirected_from.toString(), Enums.data.toString())
                )
            }
            tvTermConditions.setOnClickListener {
                startActivity(Intent(requireContext(), LegalActivity::class.java)
                    .putExtra("TermsCondition","TermsCondition"))
            }

            tvPrivacyPolicy.setOnClickListener {
                startActivity(Intent(requireContext(), LegalActivity::class.java)
                    .putExtra("PrivacyPolicy","PrivacyPolicy"))

            }
            tvAbout.setOnClickListener {
                startActivity(Intent(requireContext(), LegalActivity::class.java)
                    .putExtra("AboutUs","AboutUs"))
            }
            tvLegal.setOnClickListener {
                startActivity(Intent(requireContext(), LegalActivity::class.java)
                    .putExtra("Legal","Legal"))
            }

            tvHelp.setOnClickListener {
                startActivity(Intent(requireContext(), LegalActivity::class.java)
                    .putExtra("Help","Help"))
            }
            tvFAQs.setOnClickListener {
                startActivity(Intent(requireContext(), FaqsActivity::class.java))
            }
            tvSupportChat.setOnClickListener {
               if (sharedPreference.isLogin) {
                   startActivity(Intent(requireContext(), SupportChatActivity::class.java))
               }else{
                   messageDialog.show(requireActivity().supportFragmentManager, TAG)
               }
            }
            tvContactUs.setOnClickListener {
                startActivity(Intent(requireContext(), ContactUsActivity::class.java))
            }
            tvContactUsForm.setOnClickListener {
                startActivity(Intent(requireContext(), ContactUsFormActivity::class.java))
            }
            tvChangeLanguage.setOnClickListener {
                startActivity(Intent(requireContext(), ChangeLanguageActivity::class.java))
            }
            tvShareApp1.setOnClickListener { shareApp() }

            btnDeleteMyAccount.setOnClickListener {
                showDialog(requireContext())
            }

        }
    }
    override fun observer() {

        m2ViewModel.error.observe(requireActivity()) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        m2ViewModel.progress.observe(requireActivity()) {
            if (it) binding.progressBar11.visibility =
                View.VISIBLE else binding.progressBar11.visibility = View.INVISIBLE
        }

        m2ViewModel.deleteAccResponse.observe(viewLifecycleOwner){
            sharedPreference.accessToken=""
            sharedPreference.isLogin=false
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finishAffinity()
        }

    }
    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
        if (sharedPreference.profile_image.isNotEmpty()) {
            Glide.with(requireContext()).load(sharedPreference.profile_image)
                .placeholder(R.drawable.user).into(binding.imgProfile)
        }
    }
    private fun shareApp(){
        val intent = Intent(Intent.ACTION_SEND)
        intent.setType("text/plain")
        intent.putExtra(Intent.EXTRA_SUBJECT, "My application name")
        intent.putExtra(Intent.EXTRA_TEXT, "This is my text")
        startActivity(Intent.createChooser(intent, "choose one"))
    }

    fun showDialog(context: Context){
        val dialog= AlertDialog.Builder(context).create()
        val v= LayoutInflater.from(context).inflate(R.layout.delete_account_dialouge,null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(false)

            val btnYes=v.findViewById<TextView>(R.id.button2)
            val btnNo=v.findViewById<TextView>(R.id.button3)

            btnYes.setOnClickListener {
                // call api here
                m2ViewModel.deleteAccount(SharedPreferenceUtil.getInstance(requireContext()).accessToken.toString())
                dismiss()

            }

            btnNo.setOnClickListener {
                dismiss()
            }

        }.show()
    }

}



