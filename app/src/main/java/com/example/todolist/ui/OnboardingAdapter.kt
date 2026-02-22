package com.example.todolist.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.data.model.OnboardingItem
import com.example.todolist.databinding.ItemOnboardingBinding

class OnboardingAdapter(private val onboardingItems: List<OnboardingItem>) :
            RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

            class OnboardingViewHolder(private val binding: ItemOnboardingBinding) :
                        RecyclerView.ViewHolder(binding.root) {
                        fun bind(item: OnboardingItem) {
                                    binding.tvTitle.text = item.title
                                    binding.tvDescription.text = item.description
                                    binding.ivOnboarding.setImageResource(item.imageRes)
                        }
            }

            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
                        return OnboardingViewHolder(
                                    ItemOnboardingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                        )
            }

            override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
                        holder.bind(onboardingItems[position])
            }

            override fun getItemCount(): Int = onboardingItems.size
}
