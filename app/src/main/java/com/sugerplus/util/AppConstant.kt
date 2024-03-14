package com.sugerplus.util

object AppConstant {
    const val PASSWORD_PATTERN =
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[\\\\\\/%§\"&“|`´}{°><:.;#')(@_\$\"!?*=^-]).{8,}\$"
    const val GALLERY = 1111
    const val IMAGE_MAX_SIZE = 1024
    const val VIDEO = 3333
    const val PDF = 1113
    const val CAMERA = 2222
    const val tokenTest="rLtt6JWvbUHDDhsZnfpAhpYk4dxYDQkbcPTyGaKp2TYqQgG7FGZ5Th_WD53Oq8Ebz6A53njUoo1w3pjU1D4vs_ZMqFiz_j0urb_BH9Oq9VZoKFoJEDAbRZepGcQanImyYrry7Kt6MnMdgfG5jn4HngWoRdKduNNyP4kzcp3mRv7x00ahkm9LAK7ZRieg7k1PDAnBIOG3EyVSJ5kK4WLMvYr7sCwHbHcu4A5WwelxYK0GMJy37bNAarSJDFQsJ2ZvJjvMDmfWwDVFEVe_5tOomfVNt6bOg9mexbGjMrnHBnKnZR1vQbBtQieDlQepzTZMuQrSuKn-t5XZM7V6fCW7oP-uXGX-sMOajeX65JOf6XVpk29DP6ro8WTAflCDANC193yof8-f5_EYY-3hXhJj7RBXmizDpneEQDSaSz5sFk0sV5qPcARJ9zGG73vuGFyenjPPmtDtXtpx35A-BVcOSBYVIWe9kndG3nclfefjKEuZ3m4jL9Gg1h2JBvmXSMYiZtp9MR5I6pvbvylU_PP5xJFSjVTIz7IQSjcVGO41npnwIxRXNRxFOdIUHn0tjQ-7LwvEcTXyPsHXcMD8WtgBh-wxR8aKX7WPSsT1O8d8reb2aR7K3rkV3K82K_0OgawImEpwSvp9MNKynEAJQS6ZHe_J_l77652xwPNxMRTMASk1ZsJL"
    const val AUTH_TOKEN ="eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJhY2NvdW50SWQiOiIyN2Y0NWRiZC1kMjYwLTQzZDItYTJlMS1hNWExZjJkNDJjNzkiLCJ0eXBlIjoibWVyY2hhbnQiLCJzYWx0IjoiYjA0Nzc3Yzg0ZWVjODEwN2MwODRkZGNlZGU3OTRmNTgiLCJyb2xlcyI6WyJST0xFX01FUkNIQU5UIl0sImlhdCI6MTcwODAwMzE3MywiaXNzIjoiVGFtYXJhIn0.ujRjM4eYUQuPkZ__nPxOmgt0DZUx9iLlcsek08Tp8C4JrWtECUnoWvEO6iJt0tRAdm4p-ivhK1Mc0V3oBZxfCFbv4TaZWbngFt5tMnfXZsrSDr8QLUoTXA2IAV_9dhWW5jg3wskM2LmvNNRSfCnp8XXQr0lV0xzIQsBMowY6csqTwjz9UpxaNLyP0Aah6KmmyZpinasvZ0rT03fhre4Vw9Daglpsu3322T5e2DkB03bRz_vff84CbH9XLEEc_OsdJMPjPClgHyv7UzJXRO66BAINlyXjOWOwUNSwjqPIi24Tun5q3nSbWCOdTHtKJiNCK5oSTng6hHjh8k9nH7Pigw"
    const val API_URL = "https://api-sandbox.tamara.co"
    const val NOTIFICATION_WEB_HOOK_URL = "https://tamara.co/pushnotification"
    const val NOTIFICATION_TOKEN = "9d62233c-88cc-4038-af92-34cdc9c55c80"
    const val PUBLISH_KEY = "bfe5b29b-3cd4-4af6-a894-ef59c3259c9c"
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
}
