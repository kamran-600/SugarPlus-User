package com.sugerplus.util

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.sugerplus.util.AppConstant.PERSISTABLE_PREFRENCE_NAME


class SharedPreferenceUtil
private constructor(val context: Context) {
    val TAG = SharedPreferenceUtil::class.java.simpleName

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PERSISTABLE_PREFRENCE_NAME, Context.MODE_PRIVATE)

    private val editor: SharedPreferences.Editor = sharedPreferences.edit()

    companion object {

        @SuppressLint("StaticFieldLeak")
        private var instance: SharedPreferenceUtil? = null

        fun getInstance(ctx: Context): SharedPreferenceUtil {
            if (instance == null) {
                instance = SharedPreferenceUtil(ctx)
            }
            return instance!!
        }
    }

    var deviceToken: String
        get() = sharedPreferences["deviceToken",""]!!
        set(value) = sharedPreferences.set("deviceToken", value)
    var companyName: String
        get() = sharedPreferences["companyName", ""]!!
        set(value) = sharedPreferences.set("companyName", value)


    var isLogin: Boolean
        get() = sharedPreferences["isLogin", false]!!
        set(value) = sharedPreferences.set("isLogin", value)

    var isFrom: String
        get() = sharedPreferences["isFrom", ""]!!
        set(value) = sharedPreferences.set("isFrom", value)


    var userName: String
        get() = sharedPreferences["userName", ""]!!
        set(value) = sharedPreferences.set("userName", value)


    var latitude: String
        get() = sharedPreferences["latitude", ""]!!
        set(value) = sharedPreferences.set("latitude", value)

    var longitude: String
        get() = sharedPreferences["longitude", ""]!!
        set(value) = sharedPreferences.set("longitude", value)

    var profile_image: String
        get() = sharedPreferences["profile_image", ""]!!
        set(value) = sharedPreferences.set("profile_image", value)

    var accessToken: String
        get() = sharedPreferences["accessToken", ""]!!
        set(value) = sharedPreferences.set("accessToken", value)


    var hashCode: String
        get() = sharedPreferences["hashCode", ""]!!
        set(value) = sharedPreferences.set("hashCode", value)


    var email_id: String
        get() = sharedPreferences["email_id", ""]!!
        set(value) = sharedPreferences.set("email_id", value)

    var mobileNumber: String
        get() = sharedPreferences["mobileNumber", ""]!!
        set(value) = sharedPreferences.set("mobileNumber", value)

    var id: String
        get() = sharedPreferences["id", ""]!!
        set(value) = sharedPreferences.set("id", value)


    var firstName: String
        get() = sharedPreferences["firstName", ""]!!
        set(value) = sharedPreferences.set("firstName", value)

    var lastName: String
        get() = sharedPreferences["lastName", ""]!!
        set(value) = sharedPreferences.set("lastName", value)

    var nextUser: String
        get() = sharedPreferences["nextUser", ""]!!
        set(value) = sharedPreferences.set("nextUser", value)


    var language: String
        get() = sharedPreferences["language", "en"]!!
        set(value) = sharedPreferences.set("language", value)
    var termCondition: Boolean
        get() = sharedPreferences["termCondition", false]!!
        set(value) = sharedPreferences.set("termCondition", value)


    var cartCount: Int?
        get() = sharedPreferences["cartCount", 0]
        set(value) = sharedPreferences.set("cartCount", value)
    var userDetails: String?
        get() = sharedPreferences["user_details", ""]
        set(value) = sharedPreferences.set("user_details", value)

    /**
     * puts a key value pair in shared prefs if doesn't exists, otherwise updates value on given [key]
     */
    operator fun SharedPreferences.set(key: String, value: Any?) {
        when (value) {
            is String? -> edit { it.putString(key, value) }
            is Int -> edit { it.putInt(key, value) }
            is Boolean -> edit { it.putBoolean(key, value) }
            is Float -> edit { it.putFloat(key, value) }
            is Long -> edit { it.putLong(key, value) }
            else -> Log.e(TAG, "Setting shared pref failed for key: $key and value: $value ")
        }
    }

    private inline fun SharedPreferences.edit(operation: (SharedPreferences.Editor) -> Unit) {
        val editor = this.edit()
        operation(editor)
        editor.apply()
    }

    /**
     * finds value on given key.
     * [T] is the type of value
     * @param defaultValue optional default value - will take null for strings, false for bool and -1 for numeric values if [defaultValue] is not specified
     */
    inline operator fun <reified T : Any> SharedPreferences.get(
        key: String,
        defaultValue: T? = null
    ): T? {
        return when (T::class) {
            String::class -> getString(key, defaultValue as? String) as T?
            Int::class -> getInt(key, defaultValue as? Int ?: -1) as T?
            Boolean::class -> getBoolean(key, defaultValue as? Boolean ?: false) as T?
            Float::class -> getFloat(key, defaultValue as? Float ?: -1f) as T?
            Long::class -> getLong(key, defaultValue as? Long ?: -1) as T?
            else -> throw UnsupportedOperationException("Not yet implemented")
        }
    }

    fun clearPreferences() {
        editor.clear()
        editor.apply()
        editor.commit()
    }
}