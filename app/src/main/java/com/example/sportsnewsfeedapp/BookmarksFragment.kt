package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BookmarksFragment : Fragment(R.layout.fragment_bookmarks) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvBookmarks: RecyclerView = view.findViewById(R.id.rvBookmarks)
        val bookmarks = BookmarkManager.getBookmarks(requireContext())

        rvBookmarks.layoutManager = LinearLayoutManager(requireContext())
        rvBookmarks.adapter = NewsAdapter(bookmarks) { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, DetailFragment.newInstance(item))
                .addToBackStack(null)
                .commit()
        }
    }
}

