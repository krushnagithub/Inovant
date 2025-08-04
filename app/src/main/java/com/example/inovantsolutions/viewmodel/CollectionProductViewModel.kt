package com.example.inovantsolutions.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.inovantsolutions.model.response.ProuductResponse
import com.example.inovantsolutions.repository.CollectionProductRepository
import java.util.ServiceLoader.Provider

class CollectionProductViewModel(private val repository: CollectionProductRepository) : ViewModel(){

    private val _profit= MutableLiveData<ProuductResponse?>()
    val product: MutableLiveData<ProuductResponse?> get() = _profit

    fun fetchProductCollectios() {
        repository.getProductCollection().observeForever { response ->
            _profit.value = response
        }

    }
}

