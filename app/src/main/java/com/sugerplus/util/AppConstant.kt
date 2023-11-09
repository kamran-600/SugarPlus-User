package com.sugerplus.util

object AppConstant {

    const val PASSWORD_PATTERN =
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[\\\\\\/%§\"&“|`´}{°><:.;#')(@_\$\"!?*=^-]).{8,}\$"

    const val GALLERY = 1111
    val IMAGE_MAX_SIZE = 1024
    const val VIDEO = 3333
    const val PDF = 1113
    const val CAMERA = 2222

    // Media Type
    const val MEDIA_TYPE_IMAGE = 1
    const val MEDIA_TYPE_VIDEO = 2

    const val PERSISTABLE_PREFRENCE_NAME = "social_media"

    val SEND: String = "send"
    val RESEND: String = "resend"

    const val REQUEST_CAMERA_IMAGE_CODE = 102
    const val REQUEST_GALLERY_eIMAGE_CODE = 103

    const val EMAIL_PATTERN =
        "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)\$"
    const val NUMBER_PATTERN = "^[0-9]*$"
    const val NAME_PATTERN = "[A-Za-z0-9]"

    // Intents Constants
    const val IS_MOBILE_VERIFIED = "is_mobile_verified"
    const val IS_FORGOT_PASSWORD = "is_forgot_password"
    const val EXTRA_COUNTRY_CODE = "country_code"
    const val EXTRA_MOBILE_NUMBER = "mobile_number"
    const val UP_DATE = "userupdate"
    const val SPLASH_TIME_OUT: Long = 3000
    const val BASE_URL = "http://3.29.249.35:3000/"
    const val banner_list = "api/user/banner_list"
    const val category_list = "api/user/category_list"
    const val sub_category_list = "api/user/sub_category_list"
    const val product_list = "api/user/product_list"
    const val product_details = "api/user/product_detail"
    const val signup = "api/user/signup"
    const val login = "api/user/login"

}