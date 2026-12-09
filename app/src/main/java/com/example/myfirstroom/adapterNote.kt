package com.example.myfirstroom

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myfirstroom.database.Note
import com.example.myfirstroom.databinding.RvItemBinding

class adapterNote(private val listNote: MutableList<Note>) :
    RecyclerView.Adapter<adapterNote.ListViewHolder>() {

    var onItemClickCallback: OnItemClickCallback? = null

    interface OnItemClickCallback {
        fun delData(note: Note)
    }

    fun setonItemClickCallBack(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    inner class ListViewHolder(val binding: RvItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = RvItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ListViewHolder(binding)
    }

    override fun getItemCount(): Int = listNote.size

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val note = listNote[position]
        with(holder.binding) {
            tvJudul.text = note.judul.orEmpty()
            tvDeskripsi.text = note.deskripsi.orEmpty()
            tvTanggal.text = note.tanggal.orEmpty()

            btnEdit.setOnClickListener {
                val intent = Intent(root.context, TambahData::class.java).apply {
                    putExtra("noteId", note.id)
                    putExtra("addEdit", 1)
                }
                root.context.startActivity(intent)
            }

            btnDelete.setOnClickListener {
                onItemClickCallback?.delData(note)
            }
        }
    }

    fun isiData(list: List<Note>) {
        listNote.clear()
        listNote.addAll(list)
        notifyDataSetChanged()
    }
}