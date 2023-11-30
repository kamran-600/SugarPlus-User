package com.sugerplus.response

/*  "product_id": "655dca312a7020000a0f7501",
    "user": "654df698b5ea8fd319442275",
    "varient_id": "655dca312a7020000a0f7502",
    "size": "30ML",
    "_id": "65682c2e4fca9d43d85591d2",
    "quantity": 1,
    "createdAt": "2023-11-30T06:31:10.746Z",
    "updatedAt": "2023-11-30T06:31:10.746Z"*/
data class AddToCartData(
    val product_id: String?,
    val user: String?,
    val varient_id: String?,
    val _id: String?,
    val size: String?,
    val quantity: Int?,
)
