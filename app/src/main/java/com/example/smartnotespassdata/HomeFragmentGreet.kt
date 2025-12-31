package com.example.smartnotespassdata

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.smartnotespassdata.databinding.FragmentHomeGreetBinding

class HomeFragmentGreet : Fragment() {

    private lateinit var binding : FragmentHomeGreetBinding
    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeGreetBinding.inflate(inflater , container , false)

        binding.btnGoToNotesIdHome.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragmentGreet_to_notesFragmentView)
        }
        return binding.root

    }

}