package com.example.inovantsolutions.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.inovantsolutions.api.ApiService
import com.example.inovantsolutions.model.response.ProuductResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CollectionProductRepository(private val apiService: ApiService) {

    fun getProductCollection(): LiveData<ProuductResponse?> {
        val data = MutableLiveData<ProuductResponse?>()

        apiService.getProductCollection().enqueue(object : Callback<ProuductResponse> {
            override fun onResponse(
                call: Call<ProuductResponse>,
                response: Response<ProuductResponse>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    data.value = response.body()
                } else {
                    data.value = null
                }
            }

            override fun onFailure(call: Call<ProuductResponse>, t: Throwable) {
                data.value = null
            }
        })

        return data
    }
}