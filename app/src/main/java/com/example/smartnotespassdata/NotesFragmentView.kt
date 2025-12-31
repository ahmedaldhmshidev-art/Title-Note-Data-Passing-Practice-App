package com.example.smartnotespassdata

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smartnotespassdata.databinding.FragmentNotesViewBinding

class NotesFragmentView : Fragment() {

    private lateinit var binding : FragmentNotesViewBinding
    private lateinit var adapterNote: AdapterNote
    private val note = mutableListOf("Note One","Note Tew","Note Free")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
//        viewModel = ViewModelProvider(this). get (ViewModelNote::class.java)
        binding = FragmentNotesViewBinding.inflate(inflater , container , false)

        binding.btnAddNoteIdNots.setOnClickListener {
            val dialog2 = AddEditNoteFragment.newInstance(position = -1 , note = null)
            dialog2.show(parentFragmentManager, "Add title note")


        }
        adapterNote = AdapterNote(note , onClick ={
            position , note ->
            openDialogEditF(position , note)
        }, onClickLong = { position ->
            deletedNote(position)
        })

        binding.RvNotsIdNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.RvNotsIdNotes.adapter = adapterNote


//   setFragmentResultListener تستقبل كائن الباندل المحمل بالبيانات من دالة setFragmentResult
        parentFragmentManager.setFragmentResultListener("requestKey" , viewLifecycleOwner)
        { key, bundle ->
            val position   = bundle.getInt("POSITION")
            val updateNote = bundle.getString("UPDATE_NOTE") ?: return@setFragmentResultListener
//هنا شرط اذا الposition =-1 يعني ان لايوجد قيمة اضيف قيمة
            if (position == -1) {
                note.add(updateNote)
                adapterNote.notifyItemInserted(note.size - 1)
            } else {
//            تحديث القائمة
                note[position] = updateNote
//            تحديث العنصر فقط في ريساكل فيو
                adapterNote.notifyItemChanged(position)
            }
        }
        return binding.root
    }

    private fun deletedNote(position: Int) {
        note.removeAt(position)
        adapterNote.notifyItemRemoved(position)

    }

    private fun openDialogEditF(position: Int, note: String) {
        val dialog = AddEditNoteFragment.newInstance(position , note)
        dialog.show(parentFragmentManager ,"EditDialog")
    }
}