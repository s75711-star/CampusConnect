package com.example.campusconnect.partC

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.campusconnect.databinding.ItemUserBinding

class UserAdapter : RecyclerView.Adapter<UserAdapter.VH>() {
    private var items = emptyList<User>()

    fun submit(list: List<User>) {
        items = list
        notifyDataSetChanged()
    }

    class VH(val b: ItemUserBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.b.tvName.text = items[position].name
        holder.b.tvEmail.text = items[position].email
    }
}