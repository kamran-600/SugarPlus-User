package com.sugerplus.ui.auth

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Base64
import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.dietstationrestaurant.Localization.LocaleHelper
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.FacebookSdk
import com.facebook.GraphRequest
import com.facebook.appevents.AppEventsLogger
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider
import com.google.firebase.messaging.FirebaseMessaging
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.model.ErrorModel
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToast
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import com.ticketbee.ticketbee.util.ProgressDialogUtils
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException


class LoginActivity : BaseActivity<ActivityLoginBinding>() {
    private lateinit var viewModel: M2ViewModel
    private val TAG = LoginActivity::class.java.simpleName
    private var mGoogleSignInClient: GoogleSignInClient? = null
    var socialType: String? = ""
    private var callbackManager: CallbackManager? = null

    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)
        binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
            null, null, resources.getDrawable(
                R.drawable.pink_arrow
            ), null
        )

    }
    @SuppressLint("UseCompatLoadingForDrawables")
    override fun initViews() {
        setStatusBarTransparentNew()
        viewModel = ViewModelProvider(this@LoginActivity)[M2ViewModel::class.java]
        SharedPreferenceUtil.getInstance(this)
        if (sharedPreference.language == "ar") {
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_arabic
                )
            )
            binding.tvLang.text =getString(R.string.arr)
        }else{
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_english
                )
            )
            binding.tvLang.text = getString(R.string.eng)

        }
        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.e(TAG, "DEVICE_TOKEN ==>> ${token} ")
                SharedPreferenceUtil.getInstance(this).deviceToken = token
            }
        })
        binding.included.btnAction.text = getString(R.string.login)

        /*...............FacebookCallback......................................*/
        FacebookSdk.sdkInitialize(applicationContext)
        AppEventsLogger.activateApp(application)
        callbackManager = CallbackManager.Factory.create()
        LoginManager.getInstance()
            .registerCallback(callbackManager, object : FacebookCallback<LoginResult> {
                /*................fun Sucess.....................................*/
                override fun onSuccess(result: LoginResult) {
                    requestUserProfile(result)
                    Log.e("####Success", result.toString())
                    showToast("fb Success")
                }

                /*................fun Cancel.....................................*/
                override fun onCancel() {
                    Log.e("####onCancel", "onCancel")
                    showToast("fb onCancel")
                }

                /*................fun Error.....................................*/
                override fun onError(error: FacebookException) {
                    Log.e("####onError", "onError    $error")
                    showToast("fb onCancel")

                }
            })


/*....................LastSignedInAccount........Google SignIn -----------------------------------------------------*/
        val gso =
            GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build()
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso)
        val acct = GoogleSignIn.getLastSignedInAccount(this)
        if (acct != null) {
            /*socialImage = acct.photoUrl.toString()*/
        }
    }
    private fun facebookSignIn() {
        LoginManager.getInstance()
            .logInWithReadPermissions(this, listOf("email", "public_profile", "user_friends"))
    }
    var pg = ProgressDialogUtils.getInstance()
    override fun initControl() {
        binding.included.btnAction.setOnClickListener { doLogin() }
        binding.tvForgot.setOnClickListener { moveActivity(ForgetPasswordActivity::class.java) }
        binding.tvBack.setOnClickListener { moveActivity(HomeActivity::class.java) }
        binding.tvDnotHaveAccount.setOnClickListener { moveActivity(SignupActivity::class.java) }

        binding.imageView12.setOnClickListener {
            CommonUtils.showHidePass(binding.imageView12, binding.edtPassword, this)
        }
        binding.google.setOnClickListener {
            socialType = "1"
            signIn()
        }
        binding.facebook.setOnClickListener {
            socialType = "2"
            facebookSignIn()
        }
        binding.apple.setOnClickListener {
           // pg.showProgress(this, true)
            socialType = "3"
            var id = ""
            var userName = ""
            var mail = ""
            val provider = OAuthProvider.newBuilder("apple.com")
            provider.scopes = arrayOf("email", "name").toMutableList()
            provider.addCustomParameter("locale", "en")
            val auth: FirebaseAuth = FirebaseAuth.getInstance()
            val pending = auth.pendingAuthResult
            pending?.addOnSuccessListener { authResult ->
                authResult.user
                //success
            }?.addOnFailureListener { e ->
                pg.hideProgress()
                Log.e("Apple addOnFailureListener -> ", e.message.toString())
            }
            auth.startActivityForSignInWithProvider(this, provider.build())
                .addOnSuccessListener { authResult ->
                    pg.hideProgress()
                    // Sign-in successful!
                    val user = authResult.user
                    val abc = user!!.providerData[1]
                    if (abc.uid != "") {
                        id = abc.uid
                    }
                    userName = if (!user.displayName.isNullOrEmpty()) {
                        user.displayName!!
                    } else {
                        ""
                    }
                    if (user.email != "") {
                        mail = user.email!!
                    }
                    viewModel.socialLogin(
                        sharedPreference.language,
                        social_id = user.uid,
                        social_type = socialType.toString(),
                        device_token = SharedPreferenceUtil.getInstance(this).deviceToken,
                        device_type = "1",
                        full_name =userName,
                        email =user.uid,
                        first_name = userName,
                        last_name = userName,
                        profile_image = user.photoUrl.toString())

                    // logA("Apple Sign In Success -> “
                }
                .addOnFailureListener { e ->
                    pg.hideProgress()
                    // logA("Apple Sign In Fail -> " + e.message)
                    e.printStackTrace()
                }

        }
        binding.imgLanguage.setOnClickListener {
            if (binding.includedLanguage.mainLayout11.isVisible) {
                binding.includedLanguage.mainLayout11.visibility = View.GONE
            } else {
                binding.includedLanguage.mainLayout11.visibility = View.VISIBLE
            }
        }
        binding.includedLanguage.layoutArbic.setOnClickListener {
            sharedPreference.language = "ar"
            // viewModel.changeLanguage(access_token = sharedPreference.accessToken, language = "ar")
            recreate()
            LocaleHelper.setLocale(this, sharedPreference.language)
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_arabic
                )
            )
            binding.tvLang.text = getString(R.string.arr)
            binding.includedLanguage.mainLayout11.visibility = View.GONE
        }
        binding.includedLanguage.layoutEnglish.setOnClickListener {
            sharedPreference.language = "en"
            //  viewModel.changeLanguage(access_token = sharedPreference.accessToken, language = "en")
            recreate()
            LocaleHelper.setLocale(this, sharedPreference.language)
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_english
                )
            )
            binding.tvLang.text = getString(R.string.eng)
            binding.includedLanguage.mainLayout11.visibility = View.GONE
        }
    }

    private fun doLogin() {
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString().trim()
        if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (password.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_password))
        } else if (password.length < 6) {
            showToastMessage(getString(R.string.plz_enter_valid_password))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.email.toString()] = email
            params[Enums.password.toString()] = password
            params[Enums.latitude.toString()] = "28.2233"
            params[Enums.longitude.toString()] = "77.23243"
            params[Enums.language.toString()] = sharedPreference.language
            params[Enums.device_token.toString()] =
                SharedPreferenceUtil.getInstance(this).deviceToken
            viewModel.doLogin(params, language = sharedPreference.language)
        }
    }

    override fun observer() {
        viewModel.changeLanguageResponse.observe(this) {
            //  sharedPreference.language =it.response?.language.toString()
            showToast(it.message.toString())
        }
        viewModel.responseSocialLogin.observe(this) {
            startActivity(Intent(this, HomeActivity::class.java))
            it.response?.let { it ->
                val jsonString = Gson().toJson(it)
                if (it.status == 0) {
                    moveActivity(HomeActivity::class.java)
                    sharedPreference.userDetails = jsonString
                    sharedPreference.firstName = it.firstName ?: ""
                    sharedPreference.lastName = it.lastName ?: ""
                    sharedPreference.email_id = it.email ?: ""
                    sharedPreference.accessToken = it.accessToken ?: ""
                    sharedPreference.mobileNumber = it.mobileNumber ?: ""
                    sharedPreference.profile_image = it.profileImage
                    sharedPreference.id = it.id.toString()
                    sharedPreference.isLogin = true
                    finish()
                } else {
                    //       showToastMessage(getString(R.string.your_id_is_blocked))
                }

            }
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressCircular11.visibility = View.VISIBLE
            } else {
                binding.progressCircular11.visibility = View.GONE
            }
        }
        viewModel.progress.observe(this@LoginActivity) {
            CommonUtils.commonActionButton(binding.included, it)
        }
        viewModel.error.observe(this@LoginActivity) {
            val string = Gson().toJson(it)
            val errorModel: ErrorModel? = Gson().fromJson(string, ErrorModel::class.java)
            errorModel?.let {
                if (it.code == 405) {
                    //        showToastMessage(getString(R.string.your_id_is_blocked))
                } else if (it.code == 400) {
                    showToastMessage(getString(R.string.user_does_not_exit))
                } else {
                    showToastMessage(it.message ?: "")
                }
            }

        }
        viewModel.loginRes.observe(this@LoginActivity) {
            if (it.response?.status==1){
                showToast(getString(R.string.your_access_has_been_restricted_please_contact_admin)+" "+it.response?.contact_us_mail)
            }
            it.response?.let {
                val jsonString = Gson().toJson(it)
                if (it.status == 0) {
                    moveActivity(HomeActivity::class.java)
                    sharedPreference.userDetails = jsonString
                    sharedPreference.accessToken = it.access_token ?: ""
                    sharedPreference.firstName = it.first_name ?: ""
                    sharedPreference.lastName = it.last_name ?: ""
                    sharedPreference.email_id = it.email ?: ""
                    sharedPreference.mobileNumber = it.mobile_number ?: ""
                    sharedPreference.id = it._id.toString()
                    sharedPreference.isLogin = true
                    finish()
                } else {
                    //       showToastMessage(getString(R.string.your_id_is_blocked))
                }

            } ?: kotlin.run {
                it.message?.let { it1 -> showToastMessage(it1) }

            }

        }

    }

    /*.....................Google Sign................................*/
    private fun signIn() {
        val intent = mGoogleSignInClient!!.signInIntent
        startActivityForResult(intent, 1000)
    }

    /*.....................GoogleSignIn onActivityResult................................*/
    override fun onActivityResult(
        requestCode: Int, resultCode: Int, data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1000) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account: GoogleSignInAccount? = task.getResult(ApiException::class.java)
                /*   ............Api   hit social login .......................*/
                viewModel.socialLogin(
                    sharedPreference.language,
                    social_id = account?.id.toString(),
                    social_type = socialType.toString(),
                    device_token = SharedPreferenceUtil.getInstance(this).deviceToken,
                    device_type = "1",
                    full_name = account?.displayName.toString(),
                    email = account?.email.toString(),
                    first_name = account?.givenName.toString(),
                    last_name = account?.familyName.toString(),
                    profile_image = account?.photoUrl.toString()
                )
            } catch (e: ApiException) {
                Log.e("TAG", getString(R.string.signinresult_failed_code) + e.message)
            }
        }
    }
    /*...........callBack in .........facebookSignIn............................*/
    private fun requestUserProfile(loginResult: LoginResult) {
        val graphRequest = GraphRequest.newMeRequest(
            loginResult.accessToken
        ) { me, response ->
            var socialname = me?.getString("first_name")
            socialname += " " + me?.getString("last_name")
            var socialEmail = me?.optString("email")
            var socialImage = me?.getString("profileImage")
            if (socialEmail != null) {
                showToast(socialEmail)
            }
            val socialId = me?.getString("id")
            /*............Api   hit social login .facebook......................*/
            viewModel.socialLogin(
                sharedPreference.language,
                social_id = socialId.toString(),
                social_type = socialType.toString(),
                device_token = SharedPreferenceUtil.getInstance(this).deviceToken,
                device_type = "1",
                full_name =socialname.toString(),
                email = socialEmail.toString(),
                first_name = socialname.toString(),
                last_name = socialname.toString(),
                profile_image = socialImage.toString()
            )
            Log.e("Facebook", socialId!!)
            Log.e("SocialEmail", response.toString())
        }
        val bundle = Bundle()
        bundle.putString("fields", "picture.type(large),id, first_name,email,last_name, gender")
        graphRequest.parameters = bundle
        graphRequest.executeAsync()
    }
}