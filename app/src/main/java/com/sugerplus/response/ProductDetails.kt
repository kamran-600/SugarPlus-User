package com.sugerplus.response

/*{
      "_id": "6544b4acbb3fc1bace2b586d",
      "category": "6541e5bb57982f075b15c620",
      "sub_category": "6541e66657982f075b15c634",
      "name": "3333",
      "specification": [
        "333"
      ],
      "mrp": 10,
      "selling_price": 9.8,
      "discount": 2,
      "description": "dd",
      "title_image": "https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2023/11/3/1699001486609_download%20%283%29.jpeg",
      "varient": [

      ],
      "status": 0,
      "product_id": 1699001516120,
      "add_admin_id": null,
      "edit_admin_id": null,
      "createdAt": "2023-11-03T08:51:56.123Z",
      "updatedAt": "2023-11-04T04:11:13.143Z"
    }*/
data class ProductDetails(
    val _id: String?,
    val category: String?,
    val sub_category: String?,
    val name: String?,
    val name_ar:String,
    val subtitle: String?,
    val subtitle_ar: String?,
    val mrp: Double?,
    val selling_price: Double?,
    val discount: String?,
    val description: String?,
    val description_ar: String?,
    val title_image: String?,
    val image: String?,
    val product_id: String?,
    val specification: ArrayList<Specification>?,
    val similar_product_list: ArrayList<ProductDetails>?,
    val rating_review: ArrayList<ReviewData>?,
    val varient: List<Varient>?,
    var is_favourite: Boolean? = false,
    var is_available: Boolean? = true,
    val avg_rating: Double?

)