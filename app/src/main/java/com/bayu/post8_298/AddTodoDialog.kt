package com.bayu.post8_298


import android.app.DatePickerDialog
import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import com.bayu.post8_298.databinding.UploadTodoBinding
import java.util.*

class AddTodoDialog(
    private val context: Context,
    private val onSubmit: (Todo) -> Unit
) {

    fun show() {
        val binding = UploadTodoBinding.inflate(LayoutInflater.from(context))

        val dialog = AlertDialog.Builder(context)
            .setView(binding.root)
            .setCancelable(true)
            .create()

        val calendar = Calendar.getInstance()

        binding.editTextRelease.setOnClickListener {
            val datePicker = DatePickerDialog(
                context,
                { _, year, month, day ->
                    binding.editTextRelease.setText("$day-${month + 1}-$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            // ❌ Tidak bisa memilih tanggal yang sudah lewat
            datePicker.datePicker.minDate = System.currentTimeMillis()
            datePicker.show()
        }

        dialog.setButton(AlertDialog.BUTTON_POSITIVE, "Simpan") { _, _ ->
            val todo = Todo(
                id = UUID.randomUUID().toString(),
                title = binding.editTextTitleBook.text.toString(),
                description = binding.editTextDescription.text.toString(),
                deadline = binding.editTextRelease.text.toString(),
                isDone = false
            )
            onSubmit(todo)
        }

        dialog.setButton(AlertDialog.BUTTON_NEGATIVE, "Batal") { _, _ -> }

        dialog.show()
    }
}
