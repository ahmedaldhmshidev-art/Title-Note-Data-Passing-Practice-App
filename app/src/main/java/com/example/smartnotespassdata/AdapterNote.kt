package com.example.smartnotespassdata

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdapterNote (private val notes : List<String> , private val onClick:(Int,String) ->Unit  , private val onClickLong:(Int)->Unit): RecyclerView.Adapter<AdapterNote.ViewHolderNotes>() {

class ViewHolderNotes (itemView : View):RecyclerView.ViewHolder(itemView){
    val tv : TextView = itemView.findViewById(R.id.tv_showId)
}

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderNotes {
        val view = LayoutInflater.from(parent . context).inflate(R.layout.item_recy , parent , false)
        return ViewHolderNotes(view)
    }

    override fun onBindViewHolder(holder: ViewHolderNotes, position: Int)
    {
        val note = notes[position]
        holder.tv.text = note

        holder.itemView.setOnClickListener{
            onClick( position,note)
        }
        holder.itemView.setOnLongClickListener {
            onClickLong(position)
            true
        }
    }

    override fun getItemCount(): Int
    {
        return notes.size
    }
}