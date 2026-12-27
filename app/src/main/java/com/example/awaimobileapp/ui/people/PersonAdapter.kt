package com.example.awaimobileapp.ui.people

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.awaimobileapp.R
import com.example.awaimobileapp.databinding.ItemPersonBinding
import com.example.awaimobileapp.model.Person

private object PersonDiff : DiffUtil.ItemCallback<Person>() {
    override fun areItemsTheSame(oldItem: Person, newItem: Person): Boolean = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: Person, newItem: Person): Boolean = oldItem == newItem
}

class PersonAdapter : ListAdapter<Person, PersonAdapter.Holder>(PersonDiff) {

    var onCall: (Person) -> Unit = {}
    var onEdit: (Person) -> Unit = {}

    class Holder(val binding: ItemPersonBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = ItemPersonBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return Holder(binding)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val person = getItem(position)
        val context = holder.itemView.context
        holder.binding.tvName.text = person.name
        holder.binding.tvRelationship.text = context.getString(
            R.string.relationship_pair,
            context.getString(person.relationship.maoriRes),
            context.getString(person.relationship.englishRes)
        )
        holder.binding.tvPhone.text = person.phone
        holder.binding.tvCall.setOnClickListener { onCall(person) }
        holder.binding.tvEdit.setOnClickListener { onEdit(person) }
    }
}