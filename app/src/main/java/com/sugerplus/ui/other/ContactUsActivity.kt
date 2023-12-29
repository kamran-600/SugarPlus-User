package com.sugerplus.ui.other

import android.content.Intent
import android.net.Uri
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsBinding
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.GPSTracker
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M7ViewModel


class ContactUsActivity : BaseActivity<ActivityContactUsBinding>(), OnMapReadyCallback,
    View.OnClickListener {
    private lateinit var viewModel: M7ViewModel
    private var supportMapFragment: SupportMapFragment? = null
    private var latitute: Double? = 0.0
    private var longitute: Double? = 0.0
    private var instragram: String? = ""
    private var facebook: String? = ""
    private var twitter: String? = ""
    override fun getViewBinding(): ActivityContactUsBinding {
        return ActivityContactUsBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
        loadMap()
    }
    override fun initControl() {
        setStatusBarTransparentNew()
        binding.ivTwitter.setOnClickListener(this)
     //   binding.ivfacebook.setOnClickListener(this)
        binding.ivinstragram.setOnClickListener(this)
     //   binding.linkedIn.setOnClickListener(this)
        binding.tvBack.setOnClickListener { onBackPressed() }
        viewModel.contactUsApi(access_token = SharedPreferenceUtil.getInstance(this).accessToken, status = "4")
    }
    override fun onMapReady(googleMap: GoogleMap) {
        val mLatLng = LatLng((latitute ?: 0.0), (longitute ?: 0.0))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(mLatLng, 15F))
    }

    override fun observer() {
        viewModel.responseContactUs.observe(this) {
            if (it.response != null) {
                binding.textView59.text = it.response.contact_us?.email
                binding.textView60.text = it.response.contact_us?.contact_number
                latitute = it.response.contact_us?.latitude
                longitute = it.response.contact_us?.longitude
                binding.textView66.text = it.response.contact_us?.address
                instragram = it.response.contact_us?.social_media_links?.insta
                facebook = it.response.contact_us?.social_media_links?.facebook
                twitter = it.response.contact_us?.social_media_links?.twitter
            }
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressbar.visibility = View.VISIBLE
            } else {
                binding.progressbar.visibility = View.GONE
            }
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
    }
    private fun loadMap() {
        supportMapFragment =
            supportFragmentManager.findFragmentById(com.sugerplus.R.id.mapView) as SupportMapFragment
        supportMapFragment!!.getMapAsync(this)
    }
    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.ivTwitter -> {
                twitter()
            }
           /* R.id.ivfacebook -> {
                faceBook()
            }*/
            R.id.ivinstragram -> {
                instraGram()
            }
            /*R.id.linkedIn -> {
                linkedIn()
            }*/
        }
    }
    private fun twitter() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(twitter))
        startActivity(intent)
    }
    private fun faceBook() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(facebook))
        startActivity(intent)
    }
    private fun instraGram() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(instragram))
        startActivity(intent)
    }
    private fun linkedIn() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://linkedin.com/"))
        startActivity(intent)
    }
}