package com.sugerplus.response

data class HomePageRes (
    val category_list:ArrayList<CategoriesDetails>?,
    val banner_list:ArrayList<BannerData>?,
    val recommendations:ArrayList<ProductDetails>?,
    val latest_product_list:ArrayList<ProductDetails>?
)