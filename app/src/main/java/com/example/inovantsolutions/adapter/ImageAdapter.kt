package com.example.inovantsolutions.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.inovantsolutions.R
import com.example.inovantsolutions.databinding.ItemImageBinding

class ImageAdapter(
    private val images: List<String>,
    private val onImageClick: (Int) -> Unit
) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    private var selectedPosition: Int = 0

    inner class ImageViewHolder(private val binding: ItemImageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(imageUrl: String, position: Int) {
            Glide.with(binding.root)
                .load(imageUrl)
                .centerCrop()
                .into(binding.imageView)

            binding.root.setBackgroundResource(
                if (position == selectedPosition)
                    R.drawable.selected_colour
                else
                    R.drawable.round_background
            )

            binding.root.setOnClickListener {
                if (selectedPosition != position) {
                    val old = selectedPosition
                    selectedPosition = position
                    notifyItemChanged(old)
                    notifyItemChanged(selectedPosition)
                    onImageClick(position)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val binding = ItemImageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.bind(images[position], position)
    }

    override fun getItemCount(): Int = images.size

    fun setSelectedPosition(position: Int) {
        val old = selectedPosition
        selectedPosition = position
        notifyItemChanged(old)
        notifyItemChanged(selectedPosition)
        onImageClick(position)
    }
}
