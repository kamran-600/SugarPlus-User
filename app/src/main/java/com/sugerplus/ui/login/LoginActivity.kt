package com.sugerplus.ui.login

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.sugerplus.R
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.util.statusBarTransparentWithWhite

class LoginActivity : AppCompatActivity(),View.OnClickListener {
    lateinit var binding:ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        statusBarTransparentWithWhite()
        initview()
        incontrol()
        observer()
    }

    private fun initview() {

    }

    private fun incontrol() {

    }

    private fun observer() {

    }

    override fun onClick(v: View?) {

    }
}