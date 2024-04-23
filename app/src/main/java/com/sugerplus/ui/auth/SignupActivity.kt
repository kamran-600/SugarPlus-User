package com.sugerplus.ui.auth

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.View
import androidx.lifecycle.ViewModelProvider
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySignupBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.ui.other.LegalActivity
import com.sugerplus.ui.splash.SplashActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToast
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import com.ticketbee.ticketbee.util.ProgressDialogUtils

class SignupActivity : BaseActivity<ActivitySignupBinding>(), View.OnClickListener {
    private lateinit var viewModel: M2ViewModel
    private var mGoogleSignInClient: GoogleSignInClient? = null
    var socialType: String? = ""
    val TAG = SplashActivity::class.java.simpleName
    private var callbackManager: CallbackManager? = null


    override fun getViewBinding(): ActivitySignupBinding {
        return ActivitySignupBinding.inflate(layoutInflater)
    }
    override fun onResume() {
        super.onResume()
        binding.tvCheckBox.isChecked = sharedPreference.termCondition
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun initViews() {
        setStatusBarTransparentNew()
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )
        }
        binding.included2.btnAction.text = getString(R.string.sign_up)
        viewModel = ViewModelProvider(this@SignupActivity)[M2ViewModel::class.java]
        /*....................LastSignedInAccount........Google SignIn -----------------------------------------------------*/
        val gso =
            GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().build()
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso)
        val acct = GoogleSignIn.getLastSignedInAccount(this)
        if (acct != null) {
            /*socialImage = acct.photoUrl.toString()*/
        }
    }

    override fun initControl() {
        var pg = ProgressDialogUtils.getInstance()
        binding.tvCheckBox.setOnClickListener(this)
        binding.google.setOnClickListener {
            socialType = "1"
            signIn()
        }
        binding.facebook.setOnClickListener {
            socialType = "2"
            facebookSignIn()
        }
        binding.apple.setOnClickListener {
            socialType="3"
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
                    if (!user!!.displayName.isNullOrEmpty()) {
                        userName = user!!.displayName!!
                    } else {
                        userName = ""
                    }
                    if (user!!.email != "") {
                        mail = user!!.email!!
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
        binding.tvBack.setOnClickListener { finish() }
        binding.included2.btnAction.setOnClickListener { signup() }
        CommonUtils.showHidePass(binding.imageView15, binding.edtPassword, this)
        CommonUtils.showHidePass(binding.imageView16, binding.confirmPassword, this)

        /* binding.language.setOnClickListener {
             if (binding.includedLanguage.mainLayout11.isVisible) {
                 binding.includedLanguage.mainLayout11.visibility = View.GONE
             } else {
                 binding.includedLanguage.mainLayout11.visibility = View.VISIBLE
             }
         }


         binding.includedLanguage.layoutArbic.setOnClickListener {
             binding.imgLanguage.setImageDrawable(
                 ContextCompat.getDrawable(
                     this,
                     R.drawable.language_flag_arabic
                 )
             )
             binding.includedLanguage.mainLayout11.visibility = View.GONE
         }

         binding.includedLanguage.layoutEnglish.setOnClickListener {
             binding.imgLanguage.setImageDrawable(
                 ContextCompat.getDrawable(
                     this,
                     R.drawable.language_flag_english
                 )
             )
             binding.includedLanguage.mainLayout11.visibility = View.GONE

         }*/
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
    }
    private fun facebookSignIn() {
        LoginManager.getInstance()
            .logInWithReadPermissions(this, listOf("email", "public_profile", "user_friends"))
    }

    override fun observer() {
        viewModel.responseSocialLogin.observe(this) {
            startActivity(Intent(this, HomeActivity::class.java))
            it.response?.let {
                val jsonString = Gson().toJson(it)
                moveActivity(HomeActivity::class.java)
                sharedPreference.isLogin = true
                sharedPreference.userDetails = jsonString
                sharedPreference.firstName = it.firstName ?: ""
                sharedPreference.lastName = it.lastName ?: ""
                sharedPreference.email_id = it.email ?: ""
                sharedPreference.accessToken = it.accessToken ?: ""
                sharedPreference.mobileNumber = it.mobileNumber ?: ""
                sharedPreference.profile_image = it.profileImage
                sharedPreference.id = it.id.toString()
            }
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressCircular11.visibility = View.VISIBLE
            } else {
                binding.progressCircular11.visibility = View.GONE
            }
        }
        viewModel.progress.observe(this@SignupActivity) {
            CommonUtils.commonActionButton(binding.included2, it)
        }
        viewModel.error.observe(this@SignupActivity) {
            ErrorUtil.handlerGeneralError(this, it)
            if (it.message?.trim() == "HTTP 400 Bad Request") {
                showToastMessage(getString(R.string.this_email_is_already_exist_please_use_another_email_id))
            }
        }
        viewModel.signupRes.observe(this@SignupActivity) {
            Log.e(TAG, "laxman: ${it.message}")
            it.response?.let {
                val jsonString = Gson().toJson(it)
                moveActivity(HomeActivity::class.java)
                sharedPreference.isLogin = true
                sharedPreference.userDetails = jsonString
                sharedPreference.accessToken = it.access_token ?: ""
                sharedPreference.firstName = it.first_name ?: ""
                sharedPreference.lastName = it.last_name ?: ""
                sharedPreference.email_id = it.email ?: ""
                sharedPreference.mobileNumber = it.mobile_number ?: ""
                sharedPreference.id = it._id.toString()
            }
        }
    }

    private fun signup() {
        val firstName = binding.edtFirstName.text.toString()
        val lastName = binding.edtLastName.text.toString()
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString().trim()
        val confirmPassword = binding.confirmPassword.text.toString().trim()
        if (firstName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_first_name))
        } else if (lastName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_last_name))
        } else if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToastMessage(getString(R.string.plz_enter_valid_email))
        } else if (password.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_password))
        } else if (password.length < 6) {
            showToastMessage(getString(R.string.plz_enter_valid_password))
        } else if (confirmPassword.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_confirm_password))
        } else if (confirmPassword != password) {
            showToastMessage(getString(R.string.match_password))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.first_name.toString()] = firstName
            params[Enums.last_name.toString()] = lastName
            params[Enums.email.toString()] = email
            params[Enums.password.toString()] = password
            params[Enums.latitude.toString()] = "28.3444"
            params[Enums.longitude.toString()] = "77.4354"
            params[Enums.device_token.toString()] = sharedPreference.deviceToken
            params[Enums.confirm_password.toString()] = confirmPassword
            viewModel.doSignup(params, language = sharedPreference.language)
        }
    }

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
                Log.e("TAG", "signInResult:failed code=" + e.message)
            }
        }
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.tvCheckBox -> {
                binding.tvCheckBox.isChecked = sharedPreference.termCondition
                val intent = Intent(this, LegalActivity::class.java)
                    .putExtra("signUpLegal", "signUpLegal")
                startActivityForResult(intent, 2)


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