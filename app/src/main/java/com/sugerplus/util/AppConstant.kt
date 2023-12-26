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
    const val REQUEST_GALLERY_IMAGE_CODE = 103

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
    const val home_page = "api/user/home_page"
    const val category_list = "api/user/category_list"
    const val sub_category_list = "api/user/sub_category_list"
    const val product_list = "api/user/product_list"
    const val product_details = "api/user/product_detail"
    const val signup = "api/user/signup"
    const val login = "api/user/login"
    const val forgot_password = "api/user/forget_password"
    const val update_profile = "api/user/edit_profile"
    const val profile = "api/user/get_profile_data"
    const val add_favorites_product = "api/user/add_remove_from_favourites"
    const val remove_favorites_product = "api/user/add_remove_from_favourites"
    const val favorites_product_list = "api/user/favourite_product_list"
    const val search = "api/user/search"
    const val resent_search_list = "api/user/resent_search_list"
    const val delete_resent_search = "api/user/delete_resent_search"
    const val clear_resent_search = "api/user/clear_resent_search"
    const val notify_product = "api/user/notify_product"
    const val upload_image = "api/user/upload_image"
    const val cart = "api/user/get_cart_data"
    const val buy_now = "api/user/get_buynow_data"
    const val add_to_cart = "api/user/add_to_cart"
    const val increase_cart_Item = "api/user/increase_cart_Item"
    const val decrease_cart_Item = "api/user/decrease_cart_Item"
    const val clear_cart = "api/user/remove_cart_Item"
    const val add_address = "api/user/add_address"
    const val edit_address = "api/user/edit_address"
    const val get_address = "api/user/get_address"
    const val delete_address = "api/user/delete_address"
    const val make_address_primary = "api/user/make_address_primary"
    const val promocode_list = "api/user/promocode_list"
    const val place_order = "api/user/place_order"
    const val place_order_buy_now = "api/user/place_order_for_buy_now"
    const val confirm_order = "api/user/confirm_order"
    const val order_list = "api/user/order_list"
    const val cancle_order = "api/user/cancle_order"
    const val give_rating = "api/user/give_rating"
    const val generate_invoice = "api/user/generate_invoice"
    const val apply_coupon = "api/user/get_single_promocode"
    const val changePassword="api/user/change_password"
    const val cmsSetting="api/user/get_cms"
    const val faqList="api/user/faq_list"
    const val socialSingUp ="api/user/social_signup"
    const val submitContact_Us="api/user/submit_contact_us"
    const val notificationList="api/user/notification_list"
    const val readNotification ="api/user/mark_as_read_notification"
    const val markAllReadNotification="api/user/mark_as_all_read_notification"
    const val clearAllNotification ="api/user/clear_all_notification"
}
