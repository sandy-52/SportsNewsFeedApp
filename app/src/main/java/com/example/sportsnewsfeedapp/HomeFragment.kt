package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var spinnerCategory: Spinner
    private lateinit var btnBookmarks: Button
    private lateinit var rvFeatured: RecyclerView
    private lateinit var rvLatest: RecyclerView

    private lateinit var featuredAdapter: FeaturedAdapter
    private lateinit var newsAdapter: NewsAdapter

    private val categories = listOf("All", "Football", "Basketball", "Cricket")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        spinnerCategory = view.findViewById(R.id.spinnerCategory)
        btnBookmarks = view.findViewById(R.id.btnBookmarks)
        rvFeatured = view.findViewById(R.id.rvFeatured)
        rvLatest = view.findViewById(R.id.rvLatest)

        featuredAdapter = FeaturedAdapter(emptyList()) { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, DetailFragment.newInstance(item))
                .addToBackStack(null)
                .commit()
        }

        newsAdapter = NewsAdapter(emptyList()) { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, DetailFragment.newInstance(item))
                .addToBackStack(null)
                .commit()
        }

        rvFeatured.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvFeatured.adapter = featuredAdapter

        rvLatest.layoutManager = LinearLayoutManager(requireContext())
        rvLatest.adapter = newsAdapter

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )
        spinnerCategory.adapter = spinnerAdapter

        spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                loadData(categories[position])
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnBookmarks.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, BookmarksFragment())
                .addToBackStack(null)
                .commit()
        }

        loadData("All")
    }

    private fun loadData(category: String) {
        val featured = if (category == "All") {
            DummyData.getFeaturedMatches()
        } else {
            DummyData.getFeaturedMatches().filter { it.category == category }
        }

        val latest = if (category == "All") {
            DummyData.getLatestNews()
        } else {
            DummyData.getLatestNews().filter { it.category == category }
        }

        featuredAdapter.updateList(featured)
        newsAdapter.updateList(latest)
    }
}