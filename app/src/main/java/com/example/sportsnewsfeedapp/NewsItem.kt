package com.example.sportsnewsfeedapp

data class NewsItem(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val imageResId: Int,
    val isFeatured: Boolean = false
)