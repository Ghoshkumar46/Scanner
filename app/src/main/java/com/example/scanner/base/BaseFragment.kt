package com.example.onetask.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding

abstract class BaseFragment<viewBinding : ViewBinding>(
    private val bindingInflater : (inflater: LayoutInflater) -> viewBinding
):Fragment() {
    private var binding:viewBinding? =null
    private val _binding :viewBinding
    get() = binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding =bindingInflater.invoke(inflater)
        return _binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    abstract fun inflateBinding(inflater: LayoutInflater, container: ViewGroup?): viewBinding
}