package com.sugerplus.ui.product


import android.content.Intent
import android.os.Build
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.view.WindowInsetsController
import android.view.inputmethod.EditorInfo
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import com.sugerplus.R
import com.sugerplus.adapter.RecentSearchAdapter
import com.sugerplus.adapter.SearchProductAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySearchProductBinding
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel


class SearchProductActivity : BaseActivity<ActivitySearchProductBinding>(),RecentSearchAdapter.RecentItemClickListener,SearchProductAdapter.SearchItemClickListener{
    lateinit var viewModel: M2ViewModel
    private lateinit var adapter: SearchProductAdapter
    val TAG = SearchProductAdapter::class.java.simpleName
    private lateinit var recentSearchAdapter: RecentSearchAdapter


    override fun getViewBinding(): ActivitySearchProductBinding {
       return ActivitySearchProductBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
        }
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
        val layoutManager = FlexboxLayoutManager(this)
        layoutManager.flexDirection = FlexDirection.ROW
        layoutManager.justifyContent = JustifyContent.FLEX_START
        binding.rvRecentSearch.layoutManager = layoutManager
        viewModel.recentSearchList(sharedPreference.accessToken,sharedPreference.language)
        binding.textView27.visibility= View.GONE

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
        }


    /*    binding.searchBox.setOnEditorActionListener { v, actionId, event ->
            if (actionId ==EditorInfo.IME_ACTION_SEARCH){
                val  text = binding.searchBox.text.toString().trim()
                val params = HashMap<Any?,Any?>()
                params[Enums.search_text.toString()]= text
                viewModel.search(sharedPreference.accessToken,sharedPreference.language,params)
                return@setOnEditorActionListener true
            }else{
                return@setOnEditorActionListener false
            }
        }*/
        binding.searchBox.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                val  text = binding.searchBox.text.toString().trim()
                val params = HashMap<Any?,Any?>()
                params[Enums.search_text.toString()]= text
                viewModel.search(sharedPreference.accessToken,sharedPreference.language,params)
            }
            override fun afterTextChanged(p0: Editable?) {}
        })
        binding.tvClear.setOnClickListener {
            viewModel.clearRecentSearch(sharedPreference.accessToken,sharedPreference.language)
        }
    }

    override fun observer() {
        /*viewModel.progress.observe(this){
            if (it)binding.progressBar23323.visibility = View.VISIBLE
            else binding.progressBar23323.visibility =View.INVISIBLE
        }*/
        viewModel.error.observe(this){
            ErrorUtil.handlerGeneralError(this,it)
        }
        viewModel.searchRes.observe(this){
            it.response?.product_data?.let {
                if (it.isNotEmpty()){
                    binding.textView27.visibility =View.VISIBLE
                    adapter =  SearchProductAdapter(this, it)
                    adapter.setListener(this)
                    binding.rvSearch.adapter = adapter
                    adapter.notifyDataSetChanged()

                }

            }

        }

        viewModel.recentSearchRes.observe(this){
            it.response?.let {
              recentSearchAdapter =RecentSearchAdapter(this, it)
                binding.rvRecentSearch.adapter = recentSearchAdapter
                recentSearchAdapter.setListener(this)
                recentSearchAdapter.notifyDataSetChanged()
            }
        }

        viewModel.clearRecentSearch.observe(this){
            it.message?.let { it1 -> showToastMessage("Recent search clear sucessfully") }
        }

        viewModel.deleteRecentSearch.observe(this){
            it.message?.let { it1 -> showToastMessage(it1) }
        }

    }

    override fun onItemClick(text: String) {
        val params = HashMap<Any?,Any?>()
        params[Enums.search_text.toString()]= text
        viewModel.search(sharedPreference.accessToken,sharedPreference.language,params)

    }

    override fun onItemDelete(position: Int,id:String) {
        val params = HashMap<Any?,Any?>()
        params[Enums._id.toString()] = id
        viewModel.deleteRecentSearch(sharedPreference.accessToken,sharedPreference.language, params)

        viewModel.recentSearchList(sharedPreference.accessToken,sharedPreference.language)
    }

    override fun onSearchItemClick(id: String) {
      startActivity(Intent(this,ProductDetailsActivity::class.java)
          .putExtra(Enums.id.toString(),id))
    }
}