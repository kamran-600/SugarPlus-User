package com.sugerplus.ui.address

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAdressBinding

class AddressActivity : BaseActivity<ActivityAdressBinding>() {

    override fun getViewBinding(): ActivityAdressBinding {
        return  ActivityAdressBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {

    }
}