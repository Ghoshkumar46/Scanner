package com.example.scanner.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.onetask.base.BaseFragment
import com.example.scanner.databinding.FrontPageBinding

class mainFragment: BaseFragment<FrontPageBinding>(FrontPageBinding::inflate) {
    lateinit var binding: FrontPageBinding
    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    )= FrontPageBinding.inflate(inflater,container,false)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FrontPageBinding.inflate(inflater,container,false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }

}