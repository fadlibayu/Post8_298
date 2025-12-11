package com.bayu.post8_298

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bayu.post8_298.databinding.ItemTodoBinding

class TodoAdapter(
    private val items: MutableList<Todo>,
    private val onChange: (MutableList<Todo>) -> Unit
) : RecyclerView.Adapter<TodoAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: Todo) {
            binding.tvTitle.text = todo.title
            binding.tvDescription.text = todo.description
            binding.tvRelease.text = "Deadline: ${todo.deadline}"
            binding.checkDone.setOnCheckedChangeListener(null)
            binding.checkDone.isChecked = todo.isDone

            if(todo.isDone){
                binding.root.alpha = 0.5f
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.root.alpha = 1.0f
                binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            binding.checkDone.setOnCheckedChangeListener { _, isChecked ->
                todo.isDone = isChecked
                val index = adapterPosition
                items.removeAt(index)
                if(isChecked){
                    items.add(todo)
                } else {
                    items.add(0, todo)
                }
                notifyDataSetChanged()
                onChange(items)
            }

            //  Fungsi hapus
            binding.ivDelete.setOnClickListener {
                val index = adapterPosition
                items.removeAt(index)
                notifyItemRemoved(index)
                notifyItemRangeChanged(index, items.size)
                onChange(items)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }
}
