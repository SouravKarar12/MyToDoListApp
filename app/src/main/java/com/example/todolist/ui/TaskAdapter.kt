package com.example.todolist.ui

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.R
import com.example.todolist.data.Task
import com.example.todolist.databinding.ItemTaskBinding
import com.example.todolist.utils.DateUtils

class TaskAdapter(
            private val onItemClicked: (Task) -> Unit,
            private val onTaskStatusChanged: (Task) -> Unit,
            private val onDeleteClicked: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(DiffCallback()) {

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
                        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                        return TaskViewHolder(binding)
            }

            override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
                        val item = getItem(position)
                        holder.bind(item)
            }

            inner class TaskViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {

                        fun bind(task: Task) {
                                    binding.apply {
                                                tvTitle.text = task.title
                                                tvDesc.text = task.description
                                                tvCreatedAt.text = "Created: ${DateUtils.formatDate(task.createdAt)}"

                                                if (task.dueDateTime != null) {
                                                            tvDueDate.text = "Due: ${DateUtils.formatDate(task.dueDateTime)}"
                                                            tvDueDate.visibility = View.VISIBLE
                                                } else {
                                                            tvDueDate.visibility = View.GONE
                                                }

                                                // Remove listeners before state restore to prevent infinite loops
                                                cbCompleted.setOnCheckedChangeListener(null)
                                                cbFailed.setOnCheckedChangeListener(null)

                                                cbCompleted.isChecked = task.isCompleted
                                                cbFailed.isChecked = task.isFailed

                                                applyVisualState(task)

                                                // COMPLETED checkbox
                                                cbCompleted.setOnCheckedChangeListener { _, isChecked ->
                                                            val updatedTask = if (isChecked) {
                                                                        task.copy(isCompleted = true, isFailed = false)
                                                            } else {
                                                                        task.copy(isCompleted = false)
                                                            }
                                                            onTaskStatusChanged(updatedTask)
                                                }

                                                // FAILED checkbox
                                                cbFailed.setOnCheckedChangeListener { _, isChecked ->
                                                            val updatedTask = if (isChecked) {
                                                                        task.copy(isFailed = true, isCompleted = false)
                                                            } else {
                                                                        task.copy(isFailed = false)
                                                            }
                                                            onTaskStatusChanged(updatedTask)
                                                }

                                                root.setOnClickListener { onItemClicked(task) }
                                                btnDelete.setOnClickListener { onDeleteClicked(task) }
                                    }
                        }

                        private fun applyVisualState(task: Task) {
                                    val context = binding.root.context

                                    when {
                                                task.isCompleted -> {
                                                            binding.tvTitle.text = "${task.title} ✅"
                                                            binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                                                            binding.tvDesc.paintFlags = binding.tvDesc.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                                                }

                                                task.isFailed -> {
                                                            binding.tvTitle.paintFlags = binding.tvTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                                                            binding.tvDesc.paintFlags = binding.tvDesc.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                                                }

                                                else -> {
                                                            binding.tvTitle.paintFlags = binding.tvTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                                                            binding.tvDesc.paintFlags = binding.tvDesc.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                                                }
                                    }
                        }
            }

            class DiffCallback : DiffUtil.ItemCallback<Task>() {
                        override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
                        override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
            }
}
