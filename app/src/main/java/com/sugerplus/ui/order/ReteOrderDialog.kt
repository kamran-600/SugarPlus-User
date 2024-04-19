package com.sugerplus.ui.order

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.ReteImageAdapter
import com.sugerplus.base.BaseDialogFragment
import com.sugerplus.databinding.RatingDialogBinding
import com.sugerplus.ui.other.ImagePickerSheet
import com.sugerplus.util.AppConstant
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.FilePath
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.IOException
import java.text.FieldPosition
import java.text.SimpleDateFormat
import java.util.Date

const val PRODUCT_ID = "order_id"
const val ratingId="ratingid"
private var pos=0

class ReteOrderDialog(var onCross: onCross) : BaseDialogFragment<RatingDialogBinding>(),
    ReteImageAdapter.ImageSelectListener, ImagePickerSheet.CameraGalleryListener {
    private val TAG = ReteOrderDialog::class.java.simpleName
    private var productId: String = ""
    private var ratingId: String = ""
    private var mCurrentPhotoPath: String = ""
    lateinit var viewModel: M2ViewModel
    private val imageList = ArrayList<String>()
    val adapter: ReteImageAdapter by lazy {
        ReteImageAdapter(requireContext(), this)
    }

    private val imagePickerSheet: ImagePickerSheet by lazy {
        ImagePickerSheet.newInstance()
    }

    override fun getViewBinding(container: ViewGroup?): RatingDialogBinding {
        return RatingDialogBinding.inflate(layoutInflater, container, false)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            productId = it.getString(PRODUCT_ID).toString()
            it.getString(ratingId).toString()
            Log.e(TAG, "${id}")
        }
    }

    fun setId(id: String ,orderId:String) {
        productId = id

    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.reviewSubmitBtn.btnAction.text = getString(R.string.submit)
        binding.rvImage.adapter = adapter
        adapter.setData("laxman")


    }

    override fun initControl() {
        binding.ratingCancelIcon.setOnClickListener {
            onCross.onremove()
            (context as ItemOrderDetailsActivity).removeC()
            dismiss()

        }

        binding.reviewSubmitBtn.btnAction.setOnClickListener {
            val rating: Float = binding.star1.rating
            val comment = binding.edtReview.text.toString().trim()
            if (rating < 0.5f) {
                requireContext().showToastMessage(getString(R.string.plz_rate))
            } else if (comment.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_write_about_product))
            } else {
                val params = HashMap<Any?, Any?>()
                params[Enums.order_detail.toString()] = productId
                params[Enums.images.toString()] = imageList
                params[Enums.rating.toString()] = rating
                params[Enums.review.toString()] = comment
                viewModel.rateProduct(sharedPreference.accessToken,sharedPreference.language, params)
            }
        }
    }

    private fun checkCameraGalleryPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    android.Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else ContextCompat.checkSelfPermission(
                requireContext(),
                android.Manifest.permission.READ_MEDIA_IMAGES
            ) == PackageManager.PERMISSION_GRANTED

        } else {
            if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    android.Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    android.Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            )
                false
            else ContextCompat.checkSelfPermission(
                requireContext(),
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    override fun observer() {
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        viewModel.progress.observe(this) {
            CommonUtils.commonActionButton(binding = binding.reviewSubmitBtn, it)
        }

        viewModel.rateProductRes.observe(this) {
            dismiss()
        }

        viewModel.uploadImageRes.observe(this) {
            it.response?.let {
                imageList.add(it)
                adapter.setData(it)
            }
        }

    }

    override fun onImageSelect() {
        if (imageList.size > 4) {
            requireContext().showToastMessage(requireContext().getString(R.string.cant_upload))
            return
        }
        if (!checkCameraGalleryPermission()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ActivityCompat.requestPermissions(
                    requireActivity(),
                    arrayOf(
                        android.Manifest.permission.CAMERA,
                        android.Manifest.permission.READ_MEDIA_IMAGES
                    ),
                    200
                )
            } else {
                ActivityCompat.requestPermissions(
                    requireActivity(),
                    arrayOf(
                        android.Manifest.permission.CAMERA,
                        android.Manifest.permission.READ_EXTERNAL_STORAGE,
                        android.Manifest.permission.WRITE_EXTERNAL_STORAGE
                    ),
                    200
                )
            }
        }
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        imagePickerSheet.show(requireActivity().supportFragmentManager, TAG)
        imagePickerSheet.setListener(this)

    }
    override fun onImageDelete(position: Int) {
        adapter.deleteImage(position)
        imageList.removeAt(position - 1)
    }

    companion object {
        fun newInstance(id: String,position: Int,context: Context) = ReteOrderDialog(object :onCross{
            override fun onremove() {
                ItemOrderDetailsActivity.dposition=position
            }

        }

        ).apply {
            arguments = Bundle().apply {
                putString(PRODUCT_ID, id)
            }
        }
    }

    override fun onCameraClick() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        // Ensure that there's a camera activity to handle the intent
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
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
                    requireContext(),
                    getString(R.string.file_provider_name),
                    photoFile
                )
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(
                    intent,
                    AppConstant.REQUEST_CAMERA_IMAGE_CODE
                )
            }


        }


    }

    override fun onGalleryClick() {
        val intent = Intent()
        intent.type = "image/*"
        intent.action = Intent.ACTION_PICK
        startActivityForResult(
            Intent.createChooser(intent, "Select Picture"),
            AppConstant.REQUEST_GALLERY_IMAGE_CODE
        )
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == AppCompatActivity.RESULT_OK) {
            try {
                when (requestCode) {
                    AppConstant.REQUEST_CAMERA_IMAGE_CODE -> {
                        val imageFile = File(mCurrentPhotoPath)
                        val imageUri = Uri.fromFile(imageFile)
                        //  binding.imgProfile.setImageURI(imageUri)
                        val requestFile: RequestBody = imageFile.getRequestBody()
                        val image = MultipartBody.Part.createFormData(
                            "upload_file",
                            imageFile.name,
                            requestFile
                        )
                        viewModel.uploadImage(sharedPreference.accessToken, image)
                    }

                    AppConstant.REQUEST_GALLERY_IMAGE_CODE -> {
                        val selectedImage = data!!.data
                        try {
                            val imgPath = FilePath.getPath(requireContext(), selectedImage!!)
                            val destination = File(imgPath!!)
                            val imageUri = Uri.fromFile(destination)
                            Log.e(TAG, "onActivityResult: $imageUri")
                            // binding.imgProfile.setImageURI(imageUri)
                            val requestFile: RequestBody = destination.getRequestBody()
                            val image = MultipartBody.Part.createFormData(
                                "upload_file",
                                destination.name,
                                requestFile
                            )
                            // isImageLoading = true
                            viewModel.uploadImage(sharedPreference.accessToken, image)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    else -> {
                        requireContext().showToastMessage(getString(R.string.try_again))
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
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


    @SuppressLint("SimpleDateFormat")
    @Throws(IOException::class)
    private fun createImageFile(): File {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
        val imageFileName = "JPEG_" + timeStamp + "_"
        val storageDir = requireActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val image = File.createTempFile(
            imageFileName,  /* prefix */
            ".jpg",         /* suffix */
            storageDir      /* directory */
        )
        mCurrentPhotoPath = image.absolutePath
        return image
    }


}
interface onCross{
    fun onremove()
}
