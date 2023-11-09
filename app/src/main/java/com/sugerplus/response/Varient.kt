package com.sugerplus.response

/*{
        "_id": "654c7eb509ae1cd37d84e5ae",
        "product": "654c7eb509ae1cd37d84e5ad",
        "color": "#9e0e0e",
        "shade": "red",
        "image": "https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2023/11/9/1699511976868_download%20%283%29.jpeg",
        "images": [
          "https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2023/11/9/1699511976868_download%20%283%29.jpeg"
        ],
        "size": [

        ],
        "total_available_varient": 2,
        "createdAt": "2023-11-09T06:39:49.707Z",
        "updatedAt": "2023-11-09T08:40:33.011Z"
      }*/
data class Varient(
    val _id:String?,
    val product:String?,
    val color:String?,
    val shade:String?,
    val image:String?,
    val images:List<String>?,
    val size:List<Size1>?,
    val total_available_varient:Int?
)
