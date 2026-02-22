package com.example.todolist.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.todolist.R
import com.example.todolist.TodoApplication
import com.example.todolist.data.Task
import com.example.todolist.databinding.FragmentAddEditBinding
import com.example.todolist.utils.DateUtils
import com.example.todolist.viewmodel.TaskViewModel
import com.example.todolist.viewmodel.TaskViewModelFactory
import java.util.*

class AddEditFragment : Fragment(R.layout.fragment_add_edit) {

            private lateinit var viewModel: TaskViewModel
            private lateinit var binding: FragmentAddEditBinding

            private var taskToEdit: Task? = null
            private var selectedDueDateTime: Long? = null

            companion object {
                        fun newInstance(task: Task?): AddEditFragment {
                                    val fragment = AddEditFragment()
                                    val args = Bundle()
                                    if (task != null) {
                                                args.putSerializable("task", task)
                                    }
                                    fragment.arguments = args
                                    return fragment
                        }
            }

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentAddEditBinding.bind(view)

                        //  ViewModel Initialization (Using Centralized Repository)
                        val repository = (requireActivity().application as TodoApplication).repository
                        val factory = TaskViewModelFactory(repository)

                        viewModel = ViewModelProvider(requireActivity(), factory)[TaskViewModel::class.java]

                        // Get Task (if editing)
                        @Suppress("DEPRECATION")
                        taskToEdit = arguments?.getSerializable("task") as? Task

                        setupUI()
                        setupListeners()
            }

            private fun setupUI() {
                        taskToEdit?.let { task ->

                                    binding.etTitle.setText(task.title)
                                    binding.etDesc.setText(task.description)

                                    if (task.dueDateTime != null) {
                                                selectedDueDateTime = task.dueDateTime
                                                binding.tvDateTimeSelected.text =
                                                            DateUtils.formatDate(task.dueDateTime)
                                    } else {
                                                binding.tvDateTimeSelected.text = "No due date"
                                    }

                                    binding.btnSave.text = "Update Task"
                        }
            }

            private fun setupListeners() {

                        binding.btnPickDateTime.setOnClickListener {
                                    showDateTimePicker()
                        }

                        binding.btnSave.setOnClickListener {
                                    saveTask()
                        }
            }

            private fun saveTask() {

                        val title = binding.etTitle.text.toString().trim()
                        val desc = binding.etDesc.text.toString().trim()

                        if (title.isBlank()) {
                                    Toast.makeText(
                                                context,
                                                "Title cannot be empty",
                                                Toast.LENGTH_SHORT
                                    ).show()
                                    return
                        }

                        taskToEdit?.let { existingTask ->

                                    // UPDATE
                                    val updatedTask = existingTask.copy(
                                                title = title,
                                                description = desc,
                                                dueDateTime = selectedDueDateTime
                                    )

                                    viewModel.update(updatedTask)

                                    Toast.makeText(
                                                context,
                                                "${updatedTask.title} updated successfully",
                                                Toast.LENGTH_SHORT
                                    ).show()

                        } ?: run {

                                    // CREATE
                                    val newTask = Task(
                                                title = title,
                                                description = desc,
                                                createdAt = System.currentTimeMillis(),
                                                dueDateTime = selectedDueDateTime
                                    )

                                    viewModel.insert(newTask)

                                    Toast.makeText(
                                                context,
                                                "${newTask.title} created successfully",
                                                Toast.LENGTH_SHORT
                                    ).show()
                        }

                        parentFragmentManager.popBackStack()
            }

            private fun showDateTimePicker() {

                        val calendar = Calendar.getInstance()

                        val datePickerDialog = DatePickerDialog(
                                    requireContext(),
                                    { _, selectedYear, selectedMonth, selectedDay ->

                                                val timeCalendar = Calendar.getInstance()
                                                val hour = timeCalendar.get(Calendar.HOUR_OF_DAY)
                                                val minute = timeCalendar.get(Calendar.MINUTE)

                                                TimePickerDialog(
                                                            requireContext(),
                                                            { _, selectedHour, selectedMinute ->

                                                                        val pickedCalendar = Calendar.getInstance()
                                                                        pickedCalendar.set(
                                                                                    selectedYear,
                                                                                    selectedMonth,
                                                                                    selectedDay,
                                                                                    selectedHour,
                                                                                    selectedMinute
                                                                        )

                                                                        if (pickedCalendar.timeInMillis < System.currentTimeMillis()) {
                                                                                    Toast.makeText(
                                                                                                context,
                                                                                                "Cannot select past time",
                                                                                                Toast.LENGTH_SHORT
                                                                                    ).show()
                                                                                    return@TimePickerDialog
                                                                        }

                                                                        selectedDueDateTime = pickedCalendar.timeInMillis

                                                                        binding.tvDateTimeSelected.text =
                                                                                    DateUtils.formatDate(selectedDueDateTime!!)

                                                            },
                                                            hour,
                                                            minute,
                                                            false
                                                ).show()
                                    },
                                    calendar.get(Calendar.YEAR),
                                    calendar.get(Calendar.MONTH),
                                    calendar.get(Calendar.DAY_OF_MONTH)
                        )

                        datePickerDialog.datePicker.minDate = System.currentTimeMillis()
                        datePickerDialog.show()
            }
}
