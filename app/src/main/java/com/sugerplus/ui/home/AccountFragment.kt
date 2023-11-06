package com.sugerplus.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.databinding.FragmentAccountBinding
import com.sugerplus.ui.login.LoginActivity

class AccountFragment:Fragment(),View.OnClickListener {
    lateinit var binding:FragmentAccountBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding=FragmentAccountBinding.inflate(layoutInflater,container,false)
        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initview()
        incontrol()
        observer()
    }

    private fun initview() {

    }

    private fun incontrol() {
        binding.tvSignupLogin.setOnClickListener(this)

    }

    private fun observer() {

    }

    override fun onClick(v: View?) {
        when(v?.id)
        {
            R.id.tvSignupLogin->
            {
                startActivity(Intent(requireContext(),LoginActivity::class.java))
            }
        }

    }


}