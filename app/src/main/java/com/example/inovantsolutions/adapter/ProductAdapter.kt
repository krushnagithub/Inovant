package com.example.inovantsolutions.adapter

import android.content.Intent
import android.text.Html
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.inovantsolutions.R
import com.example.inovantsolutions.databinding.ProductItemBinding
import com.example.inovantsolutions.model.response.ProuductResponse

class ProductAdapter(private var productList: List<ProuductResponse>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(private val binding: ProductItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private lateinit var imageAdapter: ImageAdapter
        private var currentSelectedPosition: Int = 0

        fun bind(product: ProuductResponse) {
            val imageList = product.data.images

            val thumbnailViews = listOf(
                binding.imageViewColour,
                binding.imageViewColour1,
                binding.imageViewColour2,
                binding.imageViewColour3,
                binding.imageViewColour4,
                binding.imageViewColour5,
                binding.imageViewColour6
            )

            if (imageList.isNotEmpty()) {
                for (view in thumbnailViews) {
                    view.visibility = View.VISIBLE
                    Glide.with(binding.root)
                        .load(imageList[0])
                        .centerCrop()
                        .into(view)
                }
            } else {
                for (view in thumbnailViews) {
                    view.visibility = View.GONE
                }
            }

            // Initialize RecyclerView for horizontal image preview
            imageAdapter = ImageAdapter(imageList) { selectedPosition ->
                currentSelectedPosition = selectedPosition
                updateIndicators(selectedPosition)
            }

            val layoutManager = LinearLayoutManager(binding.root.context, LinearLayoutManager.HORIZONTAL, false)
            binding.imageViewProduct.layoutManager = layoutManager
            binding.imageViewProduct.adapter = imageAdapter

            binding.imageViewProduct.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    super.onScrollStateChanged(recyclerView, newState)
                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        val center = layoutManager.findFirstVisibleItemPosition()
                        if (center != RecyclerView.NO_POSITION && center != currentSelectedPosition) {
                            currentSelectedPosition = center
                            imageAdapter.setSelectedPosition(center)
                            updateIndicators(center)
                        }
                    }
                }
            })

            setupDotClickListeners(imageList)

            currentSelectedPosition = 0
            updateIndicators(0)

            var isFavorited = false
            binding.imageViewHeart.setOnClickListener {
                isFavorited = !isFavorited
                if (isFavorited) {
                    binding.imageViewHeart.setImageResource(R.drawable.heart_red)
                } else {
                    binding.imageViewHeart.setImageResource(R.drawable.heart)
                }
            }

            binding.imageViewShare.setOnClickListener {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "Check this product")
                    putExtra(Intent.EXTRA_TEXT, "${product.data.name} - ${product.data.final_price}\n${product.data.description}")
                }
                binding.root.context.startActivity(Intent.createChooser(shareIntent, "Share via"))
            }

            binding.imageViewShopping.setOnClickListener {
                Toast.makeText(binding.root.context, "${product.data.name} added to cart", Toast.LENGTH_SHORT).show()
            }

            binding.textViewProductName.text = product.data.name
            binding.txtCollections.text = product.data.name
            binding.txtSku1.text = product.data.sku
            binding.txtBrand.text = product.data.brand_name
            binding.txtPrice.text = product.data.price
            binding.finalPrice.text = product.data.final_price
            binding.txtProductInformation1.text = Html.fromHtml(product.data.description).toString()

            var quantity = 1
            binding.txtproduct.text = quantity.toString()

            binding.txtPlus.setOnClickListener {
                quantity++
                binding.txtproduct.text = quantity.toString()
            }

            binding.txtminus.setOnClickListener {
                if (quantity > 1) {
                    quantity--
                    binding.txtproduct.text = quantity.toString()
                }
            }
        }

        private fun setupDotClickListeners(imageList: List<String>) {
            val indicators = listOf(
                binding.image1, binding.image2, binding.image3, binding.image4, binding.image5,
                binding.image6, binding.image7, binding.image8, binding.image9, binding.image10,
                binding.image11, binding.image12, binding.image13, binding.image14, binding.image15,
                binding.image16, binding.image17, binding.image18, binding.image19, binding.image20
            )

            val thumbnailViews = listOf(
                binding.imageViewColour,
                binding.imageViewColour1,
                binding.imageViewColour2,
                binding.imageViewColour3,
                binding.imageViewColour4,
                binding.imageViewColour5,
                binding.imageViewColour6
            )

            for ((index, view) in indicators.withIndex()) {
                if (index < imageList.size) {
                    view.visibility = View.VISIBLE
                    view.setOnClickListener {
                        // Load the same image in all thumbnail views
                        for (thumbView in thumbnailViews) {
                            thumbView.visibility = View.VISIBLE
                            Glide.with(binding.root)
                                .load(imageList[index])
                                .centerCrop()
                                .into(thumbView)
                        }

                        currentSelectedPosition = index
                        imageAdapter.setSelectedPosition(index)
                        updateIndicators(index)
                        binding.imageViewProduct.smoothScrollToPosition(index)
                    }
                } else {
                    view.visibility = View.GONE
                }
            }
        }


        private fun updateIndicators(selectedPosition: Int) {
            val indicators = listOf(
                binding.image1, binding.image2, binding.image3, binding.image4, binding.image5,
                binding.image6, binding.image7, binding.image8, binding.image9, binding.image10,
                binding.image11, binding.image12, binding.image13, binding.image14, binding.image15,
                binding.image16, binding.image17, binding.image18, binding.image19, binding.image20
            )

            for ((index, view) in indicators.withIndex()) {
                view.setBackgroundResource(
                    if (index == selectedPosition) R.drawable.selected_colour
                    else R.drawable.round_background
                )
            }

            binding.imageViewProduct.smoothScrollToPosition(selectedPosition)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ProductItemBinding.inflate(inflater, parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(productList[position])
    }

    override fun getItemCount(): Int = productList.size

    fun updateData(newList: List<ProuductResponse>) {
        productList = newList
        notifyDataSetChanged()
    }
}
