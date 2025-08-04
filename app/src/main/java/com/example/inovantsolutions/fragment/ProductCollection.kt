package com.example.inovantsolutions.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.inovantsolutions.R
import com.example.inovantsolutions.adapter.ProductAdapter
import com.example.inovantsolutions.api.RetrofitHelper
import com.example.inovantsolutions.databinding.FragmentProductCollectionBinding
import com.example.inovantsolutions.repository.CollectionProductRepository
import com.example.inovantsolutions.viewmodel.CollectionProductViewModel
import com.example.inovantsolutions.viewmodelfactory.CollectionProductviewmodelfactory
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter.Companion.factory


class ProductCollection : Fragment() {
    private lateinit var binding: FragmentProductCollectionBinding
    private lateinit var viewModel: CollectionProductViewModel
    private lateinit var productAdapter: ProductAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProductCollectionBinding.bind(inflater.inflate(R.layout.fragment_product_collection,null))
        setupRecyclerView()
        setupViewModel()
        showBottomSheet()
        return binding.root
    }


    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(emptyList())
        binding.recyclerViewProduct.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = productAdapter
        }
    }

    private fun setupViewModel() {
        val apiService = RetrofitHelper.getApiService()
        val repository = CollectionProductRepository(apiService)
        val factory = CollectionProductviewmodelfactory(repository)

        viewModel = ViewModelProvider(this, factory)[CollectionProductViewModel::class.java]
        observeData()
        viewModel.fetchProductCollectios()
    }

    private fun observeData() {
        viewModel.product.observe(viewLifecycleOwner) { response ->
            response?.let {
                productAdapter.updateData(listOf(it))
            }
        }
    }
    private fun showBottomSheet() {
        val bottomSheetFragment = BottomSheetFragment()
        val transaction = childFragmentManager.beginTransaction()
        transaction.replace(R.id.bottomSheetContainer, bottomSheetFragment)
        transaction.commit()
    }
}