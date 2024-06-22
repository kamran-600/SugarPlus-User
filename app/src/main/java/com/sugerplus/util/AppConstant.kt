package com.sugerplus.util

object AppConstant {
    const val PASSWORD_PATTERN =
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[\\\\\\/%§\"&“|`´}{°><:.;#')(@_\$\"!?*=^-]).{8,}\$"
    const val GALLERY = 1111
    const val IMAGE_MAX_SIZE = 1024
    const val VIDEO = 3333
    const val PDF = 1113
    const val CAMERA = 2222
    const val tokenTest="ZS3W7rQjAueAAwfpHEdvaL8sALPN-6Xsi4XBfdSNvtThi1rV2rqnf6jGLs8WKBKa4B4gIFimFlxqU4Qgya4uPNvZjB6PdJAV4ooZoOsHSjg23-APBcxEPdB59wHcDl_tPN626R0QhGU8jumqWOKn_3YjDuLzoJcVfEVyu4z13SvNEc5jEk_ZP-XcQRNTEbD1WR_C6AihWs5fAvyG-JsjlDYuAYIsSvC2HTkZG-lHok_A7NQEvZ4wI0-LU1qffK__GcTovt2uUeWSWfQx15PNSRwCwzEAQLdeP_klrJ4W0fK1CvrQIW9scAXRdIjvS-OKb_Upj9Dtx3FsqyLsPn30eITRzZQWz2QYJuik9Rwyk_b0JXlqLrXefsvu7Ei5PGJ-cwqygvkMSjSXEEC6MrUAwDfXMnS6N1WgPQD-ed8Db-E1XIV_PreuU-AXeWfELeSZF7R0LFgfcUu7aYF-gji8c6blo3b5l2_e3EvGXSm4uWVuGLpeVwSUvyu0XGhhvrGWn-1XLLlx5JDUCIK4yeHlc6VybAmw4RvgyLETwRd7r9wrQIpt4L_PFrSOncVlJza1IXWEK9j7xTIBF-ur4QQ4dCosK3l2JrZUauUu0z9ome2xs_36wXKvcyBD_QUrp809gSlnXbahDlajbz72dUFi7IPYEvc9zZa3SGIi_wnhvEDSUb5CrIEr04jQsPhbMIzkXsyHTw"


    const val API_URL = "https://api-sandbox.tamara.co/"
    const val AUTH_TOKEN ="eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJhY2NvdW50SWQiOiJmY2ZiYzk3ZC0wYmIwLTRkYTItYmY3ZS02MjhlOTRkMzM0M2EiLCJ0eXBlIjoibWVyY2hhbnQiLCJzYWx0IjoiNzQxMmZkZjI1NGZiMWJhNmY5N2FmMmY1N2YxYzA1MDYiLCJpYXQiOjE2Nzc4MzIzNzQsImlzcyI6IlRhbWFyYSJ9.WVn2sf3LrW_YI3c2pNrbcOa--tRDAVm9p2GOBRdn7d671QIuqPvDgI9Gz7MNzBirUDnVLATCrL9uvMxDY_1OzXe3Sn1Gawckw-NE2EfL_Kjnl8GcNqwMcMvcin9XGxGRhbDDusgFCFzxaiEYae3DpA-pO0TpyQbEXl49ZLT4a9sEW75Taxc2ofZ-DJ_ciblImk1aJ6p9YhQowvzAVHz6yG-ZRfosxc96t8BK15bVTvTLnT9hzEnCqifqKO7vSu1e2mKEG8lC46pZHSr-ZpvfjSytrMX2QAZuXqxtlvbg3aRZeGiJ-SKVcbRdlId1wSRTZ5lntrw3pyrLS1dpxcfSOA"
    const val NOTIFICATION_WEB_HOOK_URL = "https://tamara.co/pushnotification"
    const val NOTIFICATION_TOKEN = "aeae44a2-5f57-475e-a384-0e9b8a802326"
    const val PUBLISH_KEY = "d36c6279-90c2-4239-b4e2-2c91bfda0fe4"
    // Media Type
    const val MEDIA_TYPE_IMAGE = 1
    const val MEDIA_TYPE_VIDEO = 2
    const val PERSISTABLE_PREFRENCE_NAME = "social_media"

    const val SEND: String = "send"
    const val RESEND: String = "resend"

    const val REQUEST_CAMERA_IMAGE_CODE = 102
    const val REQUEST_GALLERY_IMAGE_CODE = 103

    const val EMAIL_PATTERN =
        "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)\$"
    const val NUMBER_PATTERN = "^[0-9]*$"
    const val NAME_PATTERN = "[A-Za-z0-9]"

//..................... Intents Constants...............................................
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
    const val subsubCategorylist="api/user/sub_sub_category_list"
    const val notificationSendForAdmin="api/user/send_notification_to_admin_for_support_chat"
    const val changeLanguage="api/user/change_language"
    const val getTamaraPaymentGateway ="api/user/get_tamara_paymentgateway_link"
    const val shipmentOrderTrack="api/user/shipment_order_track"
    const val tamaraPaymentSucess="api/user/tamara_payent_authorise_order"
    const val stateListAPi="api/user/shipment_city_list"
    const val delete="api/user/delete_account"

}
