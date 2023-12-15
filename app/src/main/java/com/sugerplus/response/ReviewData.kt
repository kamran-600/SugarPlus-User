package com.sugerplus.response


/** {
"_id": "6576d5426263d7cf551fa029",
"user": {
"_id": "655b0a5fadbccaaee9da0246",
"first_name": "miss",
"last_name": "kid",
"profile_image": "https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/User/2023/11/20/1700477521590_upload_file1700477521.jpeg"
},
"product": "65685eab99209e1ea0a27797",
"order_detail": "6576ab9ac835bd9377af5bff",
"order": "6576ab9ac835bd9377af5bfe",
"images": [
"https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/User/2023/12/11/1702286632673_upload_file1702286632.jpeg"
],
"rating": 3,
"review": "Seeds",
"status": 0,
"createdAt": "2023-12-11T09:24:18.751Z",
"updatedAt": "2023-12-11T09:24:18.751Z"
}*/
data class ReviewData(
    val _id: String?,
    val user:User?,
    val images: List<String>?,
    val rating: Float?,
    val review: String?,
    val createdAt: String?,
)
