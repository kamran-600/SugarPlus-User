package com.sugerplus.response

data class sub_sub_productResponse(
    val message: String?, // Success
    val response: List<Response?>?
) {
    data class Response(
        val _id: String?, // 65a9023b45257d0051dac811
        val add_admin_id: Any?, // null
        val avg_rating: Int?, // 0
        val category: String?, // 659402a17c8dc096267eb767
        val createdAt: String?, // 2024-01-18T10:49:31.419Z
        val description: String?, // <p>Women&#39;s Casual Shoes Chunky Sneakers Breathable Fashion&nbsp;</p><p>Fashion-Forward Design for the Trendsetter - casual shoes Spring Women&#39;s Sneakers feature a mixed color pattern and a stylish sewing element that will make you stand out from the crowd. With a thick bottom platform and med heel height, these shoes are perfect for the fashion-conscious woman who wants both comfort</p>
        val discount: Int?, // 20
        val edit_admin_id: Any?, // null
        val is_available: Boolean?, // true
        val mrp: Int?, // 3999
        val name: String?, // Chunky Sneakers
        val product_id: Long?, // 1705574971414
        val selling_price: Double?, // 3199.2
        val specification: List<Any?>?,
        val status: Int?, // 0
        val sub_category: String?, // 659933854506ba5d03e5acef
        val sub_sub_category: String?, // 65a11aeb5e2ac34c5de4b6e4
        val subtitle: String?, // Breathable Fashion
        val title_image: String?, // https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2024/1/18/1705574836614_Women%27s%20Casual%20Shoes%20Chunky%20Sneakers%20Breathable%20Fashion%20%23G399.jpeg
        val updatedAt: String?, // 2024-01-18T10:49:31.419Z
        val varient: List<Varient?>?
    ) {
        data class Varient(
            val _id: String?, // 65a9023b45257d0051dac812
            val color: String?, // #110303
            val createdAt: String?, // 2024-01-18T10:49:31.416Z
            val image: String?, // https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2024/1/18/1705574939481_Women%27s%20Casual%20Shoes%20Chunky%20Sneakers%20Breathable%20Fashion%20%23G399.jpeg
            val images: List<String?>?,
            val product: String?, // 65a9023b45257d0051dac811
            val shade: String?, // Multicolor
            val size: List<Size?>?,
            val total_available_varient: Int?, // 2500
            val updatedAt: String? // 2024-01-18T10:50:03.240Z
        ) {
            data class Size(
                val _id: String?, // 65a9023b45257d0051dac813
                val quantity: Int?, // 500
                val size: String?, // 4
                val sku_limit: Int? // 400
            )
        }
    }
}