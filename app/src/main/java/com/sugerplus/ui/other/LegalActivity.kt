package com.sugerplus.ui.other

import android.text.Editable
import android.text.Html
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLegalBinding
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M7ViewModel
import org.checkerframework.checker.guieffect.qual.UI
import org.xml.sax.XMLReader
import java.net.URISyntaxException

class LegalActivity : BaseActivity<ActivityLegalBinding>(), View.OnClickListener {
    private lateinit var viewModel: M7ViewModel
    override fun getViewBinding(): ActivityLegalBinding {
        return ActivityLegalBinding.inflate(layoutInflater)
    }

    override fun initControl() {
        setStatusBarTransparentNew()
    }

    override fun initViews() {
        binding.tvReject.setOnClickListener(this)
        binding.tvAccept.setOnClickListener(this)
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )

        }
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
        if (intent.hasExtra("TermsCondition")) {
            binding.tvName.text = getString(R.string.terms_conditions)
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "0"
            )
        } else if (intent.hasExtra("PrivacyPolicy")) {
            binding.tvName.text = getString(R.string.privacy_policy_)
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "1"
            )
        } else if (intent.hasExtra("Legal")) {
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "2"
            )
        } else if (intent.hasExtra("Help")) {
            binding.tvName.text = getString(R.string.help_setting)
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "3"
            )
        } else if (intent.hasExtra("AboutUs")) {
            binding.tvName.text = getString(R.string.about_us)
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "5"
            )
        } else if (intent.hasExtra("signUpLegal")) {
            binding.ll.visibility = View.VISIBLE
            binding.tvBack.visibility = View.INVISIBLE
            binding.tvName.text = getString(R.string.terms_conditions)
            viewModel.privacyPolicy(
                access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                sharedPreference.language,
                status = "0"
            )
        }
        binding.tvBack.setOnClickListener { onBackPressed() }

    }

    override fun observer() {
        viewModel.responsePrvacy.observe(this) {
            if (!it.response?.terms_and_condition.isNullOrEmpty()) {
               // binding.webview.text = Html.fromHtml(it.response?.terms_and_condition)
                binding.webview.loadData(it.response?.terms_and_condition.toString(),"text/html","UTF-8")
            } else if (!it.response?.privacy_policy.isNullOrEmpty()) {
                binding.webview.loadData(it.response?.privacy_policy.toString(),"text/html","UTF-8")

                //  binding.webview.text = Html.fromHtml(it.response?.privacy_policy)
            } else if (!it.response?.legal.isNullOrEmpty()) {
                binding.webview.loadData(it.response?.legal.toString(),"text/html","UTF-8")

                // binding.webview.text = Html.fromHtml(it.response?.legal)
            } else if (!it.response?.help.isNullOrEmpty()) {
                binding.webview.loadData(it.response?.help.toString(),"text/html","UTF-8")

                // binding.webview.text = Html.fromHtml(it.response?.help)
            } else if (!it.response?.about_us.isNullOrEmpty()) {
                binding.webview.loadData(it.response?.about_us.toString(),"text/html","UTF-8")

                // binding.webview.text = Html.fromHtml(it.response?.about_us)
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

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.tvBack -> {
                onBackPressed()
            }
            R.id.tvReject -> {
                sharedPreference.termCondition = false
                finish()
            }
            R.id.tvAccept -> {
                sharedPreference.termCondition = true
                finish()
            }
        }
    }

    fun htmlToString(html: String): String {
        // Replace line breaks and extra white spaces with a single space
        val cleanedHtml = html.replace(Regex("\\s+"), " ")
            .replace(Regex("(\\n|\\r)+"), "")
        return android.text.Html.fromHtml(cleanedHtml).toString()
    }
}
class UlTagHandler : Html.TagHandler {
    override fun handleTag(opening: Boolean, tag: String, output: Editable, xmlReader: XMLReader) {
        if (tag.equals("ul", ignoreCase = true) && !opening) {
            output.append("\n")
        }
    }
}