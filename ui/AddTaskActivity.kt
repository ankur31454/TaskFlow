package com.example.taskflow.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.taskflow.data.Task
import com.example.taskflow.databinding.ActivityAddTaskBinding
import com.example.taskflow.viewmodel.TaskViewModel

class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val priorities = listOf("Low", "Medium", "High")
        binding.spinnerPriority.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities)

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val priority = binding.spinnerPriority.selectedItem.toString()
            if (title.isNotEmpty()) {
                viewModel.addTask(Task(title = title, priority = priority))
                finish()
            } else {
                binding.etTitle.error = "Enter title"
            }
        }
    }
}
