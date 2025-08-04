package com.example.inovantsolutions.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.inovantsolutions.R
import com.example.inovantsolutions.databinding.FragmentBlankBinding

class BottomSheetFragment : Fragment() {
    private lateinit var binding:FragmentBlankBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         binding=FragmentBlankBinding.bind(inflater.inflate(R.layout.fragment_blank,null))
        setuplistners()
        return binding.root
    }
    private fun setuplistners(){
    binding.btnShare.setOnClickListener {
        openShareDialog()
    }

    binding.btAddtobag.setOnClickListener {
        Toast.makeText(context, "Product added to bag", Toast.LENGTH_SHORT).show()
    }
}

private fun openShareDialog() {

    val intent = Intent(Intent.ACTION_SEND)
    intent.type = "text/plain"
    intent.putExtra(Intent.EXTRA_TEXT, " share message")
    startActivity(Intent.createChooser(intent, "Share via"))
}
}