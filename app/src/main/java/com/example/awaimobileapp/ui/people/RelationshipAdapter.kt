package com.example.awaimobileapp.ui.people

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AbsListView
import android.widget.BaseAdapter
import android.widget.TextView
import com.example.awaimobileapp.R
import com.example.awaimobileapp.model.Relationship

class RelationshipAdapter(private val context: Context) : BaseAdapter() {

    private val items: List<Relationship?> = listOf<Relationship?>(null) + Relationship.values().toList()
    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): Relationship? = items[position]

    override fun getItemId(position: Int): Long = position.toLong()

    fun positionOf(relationship: Relationship): Int = items.indexOf(relationship)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = inflater.inflate(R.layout.spinner_item, parent, false) as TextView
        val relationship = items[position]
        if (relationship == null) {
            view.setText(R.string.select_relationship)
            view.setTextColor(context.getColor(R.color.people_hint))
        } else {
            view.setText(relationship.englishRes)
            view.setTextColor(context.getColor(R.color.people_text_dark))
        }
        return view
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        val relationship = items[position]
        if (relationship == null) {
            return View(context).apply {
                layoutParams = AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0)
                visibility = View.GONE
            }
        }
        val view = inflater.inflate(R.layout.spinner_dropdown_item, parent, false)
        view.findViewById<TextView>(R.id.tvDropEnglish).setText(relationship.englishRes)
        view.findViewById<TextView>(R.id.tvDropMaori).setText(relationship.maoriRes)
        return view
    }
}