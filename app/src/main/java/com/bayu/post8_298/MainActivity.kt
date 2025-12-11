package com.bayu.post8_298

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bayu.post8_298.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val listTodo = mutableListOf<Todo>()
    private lateinit var adapterTodo: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapterTodo = TodoAdapter(listTodo) {
            updateEmptyState()
        }

        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        binding.rvBooks.adapter = adapterTodo

        binding.fabAddBooks.setOnClickListener {
            AddTodoDialog(this) { newTodo ->
                listTodo.add(0, newTodo)
                adapterTodo.notifyDataSetChanged()
                updateEmptyState()
            }.show()
        }

        updateEmptyState()
    }

    private fun updateEmptyState() {
        binding.tvEmpty.visibility = if (listTodo.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }
}
