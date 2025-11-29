package ru.netology.nmedia.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.MarkerItemBinding
import ru.netology.nmedia.ui.dto.Marker

class MarkerAdapter(
    private val listener: Listener,
) : ListAdapter<Marker, MarkerAdapter.MarkersViewHolder>(DiffCallback) {

    interface Listener {
        fun onClick(marker: Marker)
        fun onDelete(marker: Marker)
        fun onEdit(marker: Marker)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MarkersViewHolder {
        val binding = MarkerItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        val holder = MarkersViewHolder(binding)

        with(binding) {
            root.setOnClickListener {
                val marker = getItem(holder.adapterPosition)
                listener.onClick(marker)
            }
            menu.setOnClickListener {
                PopupMenu(root.context, it).apply {
                    inflate(R.menu.marker_menu)

                    setOnMenuItemClickListener { item ->
                        val marker = getItem(holder.adapterPosition)
                        when (item.itemId) {
                            R.id.delete -> {
                                listener.onDelete(marker)
                                true
                            }

                            R.id.edit -> {
                                listener.onEdit(marker)
                                true
                            }

                            else -> false
                        }
                    }

                    show()
                }
            }
        }

        return holder
    }

    override fun onBindViewHolder(holder: MarkersViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class MarkersViewHolder(
        private val binding: MarkerItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(marker: Marker) {
            with(binding) {
                title.text = marker.text
            }
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<Marker>() {
        override fun areItemsTheSame(oldItem: Marker, newItem: Marker): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Marker, newItem: Marker): Boolean =
            oldItem == newItem
    }
}