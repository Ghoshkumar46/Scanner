package com.example.scanner

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.scanner.Fragment.mainFragment
import com.example.scanner.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null){
            replaceFragment(mainFragment())
        }
    }

    private fun replaceFragment(mainFragment: mainFragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, mainFragment)
            .commit()

    }
}
