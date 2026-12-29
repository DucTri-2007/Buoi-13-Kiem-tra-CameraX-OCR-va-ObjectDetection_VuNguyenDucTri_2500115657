package vn.edu.vlsc.kiemtradinhky

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import vn.edu.vlsc.kiemtradinhky.databinding.ItemTextLineBinding

class TextLineAdapter : ListAdapter<String, TextLineAdapter.TextViewHolder>(DiffCallback) {

    class TextViewHolder(
        private val binding: ItemTextLineBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(line: String) {
            binding.tvTextLine.text = line
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TextViewHolder {
        val binding = ItemTextLineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TextViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TextViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private object DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean =
            oldItem == newItem
    }
}
