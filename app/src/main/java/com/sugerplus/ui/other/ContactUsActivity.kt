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
    private var emailSend: String? = ""
    private var phoneSend: String? = ""
    override fun getViewBinding(): ActivityContactUsBinding {
        return ActivityContactUsBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
      //  loadMap()
    }
    override fun initControl() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
        }
        setStatusBarTransparentNew()
        binding.ivTwitter.setOnClickListener(this)
        binding.textView59.setOnClickListener(this)
       // binding.textView60.setOnClickListener(this)
        binding.ivinstragram.setOnClickListener(this)
        binding.tvBack.setOnClickListener { onBackPressed() }
        viewModel.contactUsApi(
            access_token = SharedPreferenceUtil.getInstance(this).accessToken,
            SharedPreferenceUtil.getInstance(this).language,
            status = "4"
        )}
    override fun onMapReady(googleMap: GoogleMap) {
        val mLatLng = LatLng((latitute ?: 0.0), (longitute ?: 0.0))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(mLatLng, 15F))
    }

    override fun observer() {
        viewModel.responseContactUs.observe(this) {
            if (it.response != null) {
                if (sharedPreference.language=="ar"){
                    if (it.response.contact_us?.address_ar!="") {
                       // binding.textView66.text = it.response.contact_us?.address_ar
                    }else{
                       // binding.textView66.text = it.response.contact_us?.address
                    }
                }else{
                   // binding.textView66.text = it.response.contact_us?.address
                }
                binding.textView59.text = it.response.contact_us?.email
                emailSend = it.response.contact_us?.email
                phoneSend = it.response.contact_us?.contact_number
              //  binding.textView60.text = it.response.contact_us?.contact_number
                latitute = it.response.contact_us?.latitude
                longitute = it.response.contact_us?.longitude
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
       /* supportMapFragment =
            supportFragmentManager.findFragmentById(com.sugerplus.R.id.mapView) as SupportMapFragment
        supportMapFragment!!.getMapAsync(this)*/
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

            R.id.textView59 -> {
                emailOpen()
            }

/*
            R.id.textView60 -> {
                openPhone()
            }
*/
        }
    }

    private fun twitter() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(twitter))
        startActivity(intent)
    }

    private fun faceBook() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(facebook)
        )
        startActivity(intent)
    }

    private fun instraGram() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(instragram)
        )
        startActivity(intent)
    }

    private fun linkedIn() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://linkedin.com/")
        )
        startActivity(intent)
    }

    private fun emailOpen() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("mailto:$emailSend"))
        intent.putExtra(Intent.EXTRA_SUBJECT, "email_subject")
        intent.putExtra(Intent.EXTRA_TEXT, "email_body")
        startActivity(intent)
    }

    private fun openPhone() {
        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneSend")))
    }
}