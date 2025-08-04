package com.example.inovantsolutions.model.response

import com.example.inovantsolutions.model.request.Data

 data class ProuductResponse (
    val `data`: Data,
    val message: String,
    val status: Int
)