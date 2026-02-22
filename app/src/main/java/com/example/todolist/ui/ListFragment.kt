package com.example.todolist.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.view.animation.AlphaAnimation
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.R
import com.example.todolist.TodoApplication
import com.example.todolist.data.Task
import com.example.todolist.databinding.FragmentListBinding
import com.example.todolist.viewmodel.TaskViewModel
import com.example.todolist.viewmodel.TaskViewModelFactory

class ListFragment : Fragment(R.layout.fragment_list) {

            private lateinit var viewModel: TaskViewModel
            private lateinit var binding: FragmentListBinding
            private var fullTaskList: List<Task> = emptyList()

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentListBinding.bind(view)

                        // ===== ViewModel Initialization =====
                        val repository = (requireActivity().application as TodoApplication).repository
                        val factory = TaskViewModelFactory(repository)

                        viewModel = ViewModelProvider(requireActivity(), factory)[TaskViewModel::class.java]

                        val adapter = TaskAdapter(
                                    onItemClicked = { task ->
                                                (activity as MainActivity).navigateToAddEdit(task)
                                    },
                                    onTaskStatusChanged = { updatedTask ->
                                                viewModel.update(updatedTask)
                                    },
                                    onDeleteClicked = { task ->
                                                showDeleteConfirmationDialog(task)
                                    }
                        )

                        binding.recyclerView.apply {
                                    layoutManager = LinearLayoutManager(requireContext())
                                    this.adapter = adapter
                        }

                        // Auto-scroll to top when new item inserted
                        adapter.registerAdapterDataObserver(object :
                                    RecyclerView.AdapterDataObserver() {
                                    override fun onItemRangeInserted(
                                                positionStart: Int,
                                                itemCount: Int
                                    ) {
                                                super.onItemRangeInserted(positionStart, itemCount)
                                                if (positionStart == 0) {
                                                            binding.recyclerView.smoothScrollToPosition(0)
                                                }
                                    }
                        })

                        // Observe tasks
                        viewModel.allTasks.observe(viewLifecycleOwner) { tasks ->
                                    fullTaskList = tasks
                                    filterTasks(binding.searchView.query.toString(), adapter)
                        }

                        binding.fabAdd.setOnClickListener {
                                    (activity as MainActivity).navigateToAddEdit(null)
                        }

                        setupSearchBar(adapter)
            }

            private fun setupSearchBar(adapter: TaskAdapter) {
                        binding.searchView.setOnQueryTextListener(
                                    object : SearchView.OnQueryTextListener {

                                                override fun onQueryTextSubmit(query: String?): Boolean {
                                                            filterTasks(query, adapter)
                                                            return true
                                                }

                                                override fun onQueryTextChange(newText: String?): Boolean {
                                                            filterTasks(newText, adapter)
                                                            return true
                                                }
                                    })
            }

            private fun filterTasks(query: String?, adapter: TaskAdapter) {
                        val currentQuery = query?.trim() ?: ""

                        val filteredList = if (currentQuery.isEmpty()) {
                                    fullTaskList
                        } else {
                                    fullTaskList.filter { task ->
                                                task.title.contains(currentQuery, ignoreCase = true)
                                    }
                        }

                        adapter.submitList(filteredList)

                        updateEmptyState(filteredList.isEmpty())
            }

            private fun updateEmptyState(isEmpty: Boolean) {
                        if (isEmpty) {
                                    if (binding.layoutEmptyState.visibility != View.VISIBLE) {

                                                val fadeIn = AlphaAnimation(0f, 1f)
                                                fadeIn.duration = 300
                                                binding.layoutEmptyState.startAnimation(fadeIn)

                                                binding.layoutEmptyState.visibility = View.VISIBLE
                                                binding.recyclerView.visibility = View.GONE
                                    }
                        } else {
                                    binding.layoutEmptyState.visibility = View.GONE
                                    binding.recyclerView.visibility = View.VISIBLE
                        }
            }

            private fun showDeleteConfirmationDialog(task: Task) {
                        AlertDialog.Builder(requireContext())
                                    .setTitle("Delete Task")
                                    .setMessage("Are you sure you want to delete:\n'${task.title}' ?")
                                    .setPositiveButton("Yes") { dialog, _ ->
                                                viewModel.delete(task)
                                                Toast.makeText(
                                                            requireContext(),
                                                            "${task.title} deleted successfully",
                                                            Toast.LENGTH_SHORT
                                                ).show()
                                                dialog.dismiss()
                                    }
                                    .setNegativeButton("No") { dialog, _ ->
                                                dialog.dismiss()
                                    }
                                    .create()
                                    .show()
            }
}
