package com.example.sportsnewsfeedapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object BookmarkManager {
    private const val PREF_NAME = "bookmark_pref"
    private const val KEY_BOOKMARKS = "bookmarks"

    fun addBookmark(context: Context, item: NewsItem) {
        val currentList = getBookmarks(context).toMutableList()
        if (currentList.none { it.id == item.id }) {
            currentList.add(item)
            saveBookmarks(context, currentList)
        }
    }

    fun getBookmarks(context: Context): List<NewsItem> {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = sharedPreferences.getString(KEY_BOOKMARKS, null) ?: return emptyList()
        val type = object : TypeToken<List<NewsItem>>() {}.type
        return Gson().fromJson(json, type)
    }

    private fun saveBookmarks(context: Context, list: List<NewsItem>) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(list)
        sharedPreferences.edit().putString(KEY_BOOKMARKS, json).apply()
    }
}
