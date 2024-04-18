package com.sugerplus.ui.auth


import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.util.Patterns
import android.view.View
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityUserProfileBinding
import com.sugerplus.util.AppConstant
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.FilePath
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Objects

class UserProfileActivity : BaseActivity<ActivityUserProfileBinding>() {

    private lateinit var viewModel: M2ViewModel
    private val TAG: String = UserProfileActivity::class.java.simpleName
    private lateinit var imageSheet: BottomSheetBehavior<View>
    var mCurrentPhotoPath: String? = null
    var image: MultipartBody.Part? = null
    private var isImageLoading = false
    private var profile_image = ""
    private var mobileNumber = ""

    override fun getViewBinding(): ActivityUserProfileBinding {
        return ActivityUserProfileBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        setStatusBarTransparentNew()
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        viewModel.getProfile(sharedPreference.accessToken, language = sharedPreference.language)
        binding.included2.btnAction.text = getString(R.string.save)
        imageSheet = BottomSheetBehavior.from(binding.includedSheet.mainLayout)

        hideSheet()

        /*
                if (!checkCameraGalleryPermission()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        ActivityCompat.requestPermissions(
                            this,
                            arrayOf(
                                android.Manifest.permission.CAMERA,
                                android.Manifest.permission.READ_MEDIA_IMAGES
                            ),
                            200
                        )
                    } else {
                        ActivityCompat.requestPermissions(
                            this,
                            arrayOf(
                                android.Manifest.permission.CAMERA,
                                android.Manifest.permission.READ_EXTERNAL_STORAGE,
                                android.Manifest.permission.WRITE_EXTERNAL_STORAGE
                            ),
                            200
                        )
                    }
                }
        */
    }

    fun <T> T?.getRequestBody(): RequestBody {
        val result: T? = this
        if (result is File) {
            return RequestBody.create("multipart/form-data".toMediaTypeOrNull(), (result as File))
        } else if (result is String) {
            return RequestBody.create("multipart/form-data".toMediaTypeOrNull(), (result as String))
        }
        throw Exception("Invalid Format !! Pass String and File Only")
    }


    override fun initControl() {
        binding.included2.btnAction.setOnClickListener {
            doUpdate()
        }

        binding.tvBack.setOnClickListener { finish() }

        binding.imgChoose.setOnClickListener {
            if (!checkCameraGalleryPermission()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(
                            android.Manifest.permission.CAMERA,
                            android.Manifest.permission.READ_MEDIA_IMAGES
                        ),
                        200
                    )
                } else {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(
                            android.Manifest.permission.CAMERA,
                            android.Manifest.permission.READ_EXTERNAL_STORAGE,
                            android.Manifest.permission.WRITE_EXTERNAL_STORAGE
                        ),
                        200
                    )
                }
            } else
                imageSheet.state = BottomSheetBehavior.STATE_EXPANDED
        }

        binding.includedSheet.tvCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            // Ensure that there's a camera activity to handle the intent
            if (intent.resolveActivity(this.packageManager) != null) {
                // Create the File where the photo should go
                var photoFile: File? = null;
                try {
                    photoFile = createImageFile()
                } catch (ex: IOException) {
                    ex.printStackTrace()
                }
                // Continue only if the File was successfully created
                if (photoFile != null) {
                    val photoURI = FileProvider.getUriForFile(
                        this,
                        getString(R.string.file_provider_name),
                        photoFile
                    )
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                    startActivityForResult(
                        intent,
                        AppConstant.REQUEST_CAMERA_IMAGE_CODE
                    )
                }
                hideSheet()
            }
        }
        binding.includedSheet.tvGallery.setOnClickListener {
            val intent = Intent()
            intent.type = "image/*"
            intent.action = Intent.ACTION_PICK
            startActivityForResult(
                Intent.createChooser(intent, "Select Picture"),
                AppConstant.REQUEST_GALLERY_IMAGE_CODE
            )
            hideSheet()
        }
        binding.includedSheet.tvCancel.setOnClickListener {
            hideSheet()
        }
    }

    @SuppressLint("SimpleDateFormat")
    @Throws(IOException::class)
    private fun createImageFile(): File {
        // Create an image file name
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
        val imageFileName = "JPEG_" + timeStamp + "_"
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val image = File.createTempFile(
            imageFileName,  /* prefix */
            ".jpg",         /* suffix */
            storageDir      /* directory */
        )
        mCurrentPhotoPath = image.absolutePath
        return image
    }


    private fun hideSheet() {
        imageSheet.apply {
            isHideable = true
            setPeekHeight(0, true)
            state = BottomSheetBehavior.STATE_HIDDEN
        }
    }

    private fun doUpdate() {
        val firstName = binding.edtFirstName.text.toString()
        val lastName = binding.edtLastName.text.toString()
        val email = binding.edtEmail.text.toString()
        val mobileNumber = binding.edtMobileNumber.text.toString().trim()
        if (firstName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_first_name))
        } else if (lastName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_last_name))
        } else if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToastMessage(getString(R.string.plz_enter_valid_email))
        } else if (mobileNumber.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_mobile_number))
        } else if (mobileNumber.length < 7 || mobileNumber.length > 13) {
            showToastMessage(getString(R.string.plz_enter_valid_mobile_number))
        } else if (profile_image.isEmpty()) {
            showToastMessage(getString(R.string.plz_upload_profile_image))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.first_name.toString()] = firstName
            params[Enums.last_name.toString()] = lastName
            params[Enums.mobile_number.toString()] = mobileNumber
            params[Enums.country_code.toString()] = "+91"
            params[Enums.profile_image.toString()] = profile_image
            viewModel.doUpdate(
                sharedPreference.accessToken,
                params,
                language = sharedPreference.language
            )
        }
    }

    override fun observer() {

        viewModel.progress.observe(this) {
            if (isImageLoading) {
                if (it) binding.progressImage.visibility = View.VISIBLE
                else binding.progressImage.visibility = View.GONE
            } else
                CommonUtils.commonActionButton(binding.included2, it)
        }

        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

        viewModel.updateRes.observe(this) {
            // showToastMessage(it.message ?: "Update Success")
            it.response?.let {
                sharedPreference.mobileNumber = it.mobile_number ?: ""
                sharedPreference.firstName = it.first_name ?: ""
                sharedPreference.lastName = it.last_name ?: ""
                sharedPreference.email_id = it.email ?: ""
                sharedPreference.profile_image = it.profile_image ?: ""
                profile_image = it.profile_image ?: ""
                finish()
            }
        }

        viewModel.getProfileRes.observe(this) {
            it.response?.let {
                sharedPreference.mobileNumber = it.mobile_number ?: ""
                sharedPreference.firstName = it.first_name ?: ""
                sharedPreference.lastName = it.last_name ?: ""
                sharedPreference.email_id = it.email ?: ""
                sharedPreference.profile_image = it.profile_image ?: ""
                profile_image = it.profile_image ?: ""
                binding.edtFirstName.setText(it.first_name ?: "")
                binding.edtLastName.setText(it.last_name ?: "")
                binding.edtEmail.setText(it.email ?: "")
                binding.edtMobileNumber.setText(it.mobile_number ?: "")
                profile_image = sharedPreference.profile_image
                Glide.with(this).load(it.profile_image ?: "").placeholder(R.drawable.user)
                    .into(binding.imgProfile)
            }
        }

        viewModel.uploadImageRes.observe(this) {
            it.response?.let {
                sharedPreference.profile_image = it
                profile_image = it
                Glide.with(this).load(it).placeholder(R.drawable.user)
                    .into(binding.imgProfile)
            }
        }

    }

    private fun checkCameraGalleryPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else ContextCompat.checkSelfPermission(
                this,
                android.Manifest.permission.READ_MEDIA_IMAGES
            ) == PackageManager.PERMISSION_GRANTED

        } else {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else ContextCompat.checkSelfPermission(
                this,
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun getRealPathFromURI(contentUri: Uri): String {
        val proj = arrayOf(MediaStore.Audio.Media.DATA)
        val cursor =
            Objects.requireNonNull(this)
                .managedQuery(contentUri, proj, null, null, null)
        val column_index = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA)
        cursor.moveToFirst()
        return cursor.getString(column_index)
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK) {
            try {
                when (requestCode) {
                    AppConstant.REQUEST_CAMERA_IMAGE_CODE -> {
                        val imageFile = File(mCurrentPhotoPath)
                        val imageUri = Uri.fromFile(imageFile)
                        binding.imgProfile.setImageURI(imageUri)
                        val requestFile: RequestBody = imageFile.getRequestBody()
                        val image = MultipartBody.Part.createFormData(
                            "upload_file",
                            imageFile.name,
                            requestFile
                        )

                        isImageLoading = true
                        viewModel.uploadImage(sharedPreference.accessToken, image)
                    }

                    AppConstant.REQUEST_GALLERY_IMAGE_CODE -> {
                        val selectedImage = data!!.data
                        try {
                            val imgPath = FilePath.getPath(this, selectedImage!!)
                            val destination = File(imgPath!!)
                            val imageUri = Uri.fromFile(destination)
                            Log.e(TAG, "onActivityResult: $imageUri")
                            binding.imgProfile.setImageURI(imageUri)
                            val requestFile: RequestBody = destination.getRequestBody()
                            val image = MultipartBody.Part.createFormData(
                                "upload_file",
                                destination.name,
                                requestFile
                            )
                            isImageLoading = true
                            viewModel.uploadImage(sharedPreference.accessToken, image)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    else -> {
                        showToastMessage("try again")
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


}