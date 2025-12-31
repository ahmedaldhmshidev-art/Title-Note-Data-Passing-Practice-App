package com.example.smartnotespassdata

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.DialogFragmentNavigator
import com.example.smartnotespassdata.databinding.FragmentAddEditNoteBinding



class AddEditNoteFragment : DialogFragment(R.layout.fragment_add_edit_note) {

    private lateinit var binding:FragmentAddEditNoteBinding


    private var position : Int = -1
    private  var note     :String? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        binding = FragmentAddEditNoteBinding . inflate(inflater , container , false)

        arguments?.let {
            position = it.getInt("POSITION")
            note     = it.getString("NOTE")
        }

        note?.let {
            binding.titleNoteId.setText(note)
            binding.btnSaveIdNotes.setText("Update")
            binding.tvDialog.setText("Update")
        }

        binding.btnSaveIdNotes.setOnClickListener {
            val updateNote = binding.titleNoteId.text.toString()
            if (updateNote.isBlank()) {
                return@setOnClickListener

            }


            val resultBundle = Bundle().apply {
                putInt("POSITION", position)
                putString("UPDATE_NOTE", updateNote)
            }
//            تsetFragmentResultترسل كائن الباندل  resultBundle الي setFragmentResultListener في الفراجمنت المستقبلة
            parentFragmentManager.setFragmentResult("requestKey" , resultBundle)
            dismiss()

            }
        return binding.root
    }

    companion object {
        fun newInstance(position: Int, note: String?): AddEditNoteFragment{
            val fragment = AddEditNoteFragment()
            val bundle = Bundle().apply{
               putInt("POSITION" , position)
               putString("NOTE" , note)
            }
            fragment.arguments = bundle
            return fragment
        }
    }


}