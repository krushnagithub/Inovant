package com.example.inovantsolutions.api

import com.example.inovantsolutions.model.response.ProuductResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("rest/V1/productdetails/6701/253620?lang=en&store=KWD")
    fun getProductCollection(): Call<ProuductResponse>
}
