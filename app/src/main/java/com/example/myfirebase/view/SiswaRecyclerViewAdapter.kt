package com.example.myfirebase.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myfirebase.modeldata.Siswa

class SiswaRecyclerViewAdapter(
    private val siswaList: List<Siswa>,
    private val onSiswaClick: (Siswa) -> Unit
) : RecyclerView.Adapter<SiswaRecyclerViewAdapter.SiswaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SiswaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return SiswaViewHolder(view)
    }

    override fun onBindViewHolder(holder: SiswaViewHolder, position: Int) {
        val siswa = siswaList[position]
        holder.bind(siswa)
    }

    override fun getItemCount(): Int = siswaList.size

    class SiswaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val text1: TextView = itemView.findViewById(android.R.id.text1)
        private val text2: TextView = itemView.findViewById(android.R.id.text2)

        fun bind(siswa: Siswa) {
            text1.text = siswa.nama
            text2.text = "ID: ${siswa.id}"
            itemView.setOnClickListener { onSiswaClick(siswa) }
        }
    }
}