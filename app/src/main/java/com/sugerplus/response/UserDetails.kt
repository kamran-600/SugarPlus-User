package com.sugerplus.response
/*
* {
    "location": {
      "type": "Point",
      "coordinates": [

      ]
    },
    "email": "laxmankumar10198@gmail.com",
    "password": "$2b$10$F0RThAXFYO4FXcZki3TnTO8gGof.54FIo82bFXkiCjKt9ynqnwhcO",
    "first_name": "Laxman",
    "last_name": "Poddar",
    "profile_image": "",
    "otp": 0,
    "device_token": "uhiruiur",
    "latitude": 28.3444,
    "longitude": 77.4354,
    "access_token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJlbWFpbCI6ImxheG1hbmt1bWFyMTAxOThAZ21haWwuY29tIiwiaWF0IjoxNjk5NjA4MjE2fQ.9eHKL7OjMWokxW76Z8GxXldLM5MLJNAdxeFKpcaf7iY",
    "last_login": 1699607331222,
    "status": 0,
    "_id": "654df698b5ea8fd319442275",
    "createdAt": "2023-11-10T09:23:36.570Z",
    "updatedAt": "2023-11-10T09:23:36.570Z"
  }
* */
data class UserDetails (
    val _id:String?,
    val first_name:String?,
    val last_name:String?,
    val email:String?,
    val mobile_number:String?,
    val profile_image:String?,
    val device_token:String?,
    val latitude:Double?,
    val longitude:Double?,
    val access_token:String?,
    val last_login:Long?,
    val status:Int?,
    val contact_us_mail:String?

)