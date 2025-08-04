package com.example.inovantsolutions.viewmodelfactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.inovantsolutions.repository.CollectionProductRepository
import com.example.inovantsolutions.viewmodel.CollectionProductViewModel

class CollectionProductviewmodelfactory (private val repository: CollectionProductRepository):
    ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CollectionProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CollectionProductViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}