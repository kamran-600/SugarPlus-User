package com.sugerplus.ui.other

import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.sugerplus.R
import com.sugerplus.adapter.ChatAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityChatBinding
import com.sugerplus.request.Chats
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M2ViewModel

class SupportChatActivity : BaseActivity<ActivityChatBinding>(), View.OnClickListener {
    private var sArray = ArrayList<Chats>()
    lateinit var m2ViewModel: M2ViewModel
    private lateinit var chatAdapter: ChatAdapter
    private val database = FirebaseDatabase.getInstance()
    private val supportRef = database.getReference("Support_Chat")
    override fun getViewBinding(): ActivityChatBinding {
        return ActivityChatBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        setStatusBarTransparentNew()
    }

    override fun initControl() {
        if (sharedPreference.language=="ar"){
            binding.tvSupportBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
        }
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.tvSupportBack.setOnClickListener(this)
        binding.ivSendMessage.setOnClickListener(this)
        getMessagesFromUser(
            supportDriver,
            SharedPreferenceUtil.getInstance(this).id + "_" + "admin"
        )
        chatAdapter = ChatAdapter(sArray)
        binding.rvSupportChat.adapter = chatAdapter

    }

    private fun getMessagesFromUser(listener: ChildEventListener, uniqueId: String) {
        supportRef.child("user").child(uniqueId).addChildEventListener(listener)
    }

    override fun observer() {
        m2ViewModel.NotificationSendAdminResponse.observe(this){
        }
    }
    private val supportDriver = object : ChildEventListener {
        override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
            // supportMessage.clear()
            val chatData = snapshot.getValue(Chats::class.java)
            chatData?.let { sArray.add(it) }
            sArray.sortBy { it.timestamp.toString().toLong() }
            // supportMessagesLiveData.value = supportMessage
            chatAdapter.notifyDataSetChanged()
        }
        override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {
        }
        override fun onChildRemoved(snapshot: DataSnapshot) {
        }

        override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {
        }

        override fun onCancelled(error: DatabaseError) {
            // Handle errors
        }
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.tvSupportBack -> {
                onBackPressed()
            }

            R.id.ivSendMessage -> {
                if (!binding.mChatEditText.text.isNullOrEmpty()) {
                    sendSupportMessageFromDriver(
                        unoqueId = SharedPreferenceUtil.getInstance(this).id + "_" + "admin",
                        messgae = binding.mChatEditText.text.toString(),
                        timeStamp = System.currentTimeMillis().toString())
                    m2ViewModel.notificationSendAdmin(access_token = SharedPreferenceUtil.getInstance(this).accessToken,SharedPreferenceUtil.getInstance(this).language)
                    binding.mChatEditText.setText("")
                    binding.rvSupportChat.scrollToPosition(sArray.size)
                }
            }
        }
    }

    fun supportUpdateSeenNode(uniqueId: String, userType: String, nodeId: String) {
        supportRef.child(uniqueId).child(userType).child(nodeId)
            .child("read").setValue(true)
    }

    private fun sendSupportMessageFromDriver(
        unoqueId: String,
        messgae: String,
        timeStamp: String,
    ) {
        val id = supportRef.child(unoqueId).push().key.toString()
        val message = Chats(
            chat_id = unoqueId,
            message = messgae,
            read = false,
            receiverImage = "",
            receiverName = "Admin",
            senderid = SharedPreferenceUtil.getInstance(this).id,
            timestamp = timeStamp,
            uid = id ?: "",
            receiverid = "admin",
            senderName = SharedPreferenceUtil.getInstance(this).firstName + " " + SharedPreferenceUtil.getInstance(
                this
            ).lastName,
            senderImage = SharedPreferenceUtil.getInstance(this).profile_image,
            userName = SharedPreferenceUtil.getInstance(this).firstName + " " + SharedPreferenceUtil.getInstance(
                this
            ).lastName
        )
        supportRef.child("user").child(unoqueId).child(id).setValue(message)
        supportRef.child("recent_message").child(unoqueId).setValue(message)

    }
}