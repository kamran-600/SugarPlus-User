package com.sugerplus.response

data class SubmitContact_UsResponse(
    val message: String?, // Success..
    val response: Response?
) {
    data class Response(
        val _id: String?, // 6582f4572bdf3fb42a8e2c76
        val contact_number: String?, // 12234444444
        val createdAt: String?, // 2023-12-20T14:04:07.822Z
        val email: String?, // hello@gmail.com
        val full_name: String?, // mohd
        val message: String?, // ddddddddd
        val request_id: String?, // #1703081047821
        val updatedAt: String?, // 2023-12-20T14:04:07.822Z
        val user_id: String? // 6582c56ed705bc3d949b35f4
    )
}