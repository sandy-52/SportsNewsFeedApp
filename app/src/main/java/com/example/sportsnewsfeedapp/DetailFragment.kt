package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DetailFragment : Fragment(R.layout.fragment_detail) {

    private lateinit var item: NewsItem

    companion object {
        private const val ARG_ID = "id"
        private const val ARG_TITLE = "title"
        private const val ARG_DESC = "desc"
        private const val ARG_CATEGORY = "category"
        private const val ARG_IMAGE = "image"

        fun newInstance(item: NewsItem): DetailFragment {
            val fragment = DetailFragment()
            val bundle = Bundle()
            bundle.putInt(ARG_ID, item.id)
            bundle.putString(ARG_TITLE, item.title)
            bundle.putString(ARG_DESC, item.description)
            bundle.putString(ARG_CATEGORY, item.category)
            bundle.putInt(ARG_IMAGE, item.imageResId)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imgDetail: ImageView = view.findViewById(R.id.imgDetail)
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        val txtDescription: TextView = view.findViewById(R.id.txtDescription)
        val btnBookmark: Button = view.findViewById(R.id.btnBookmark)
        val rvRelated: RecyclerView = view.findViewById(R.id.rvRelated)

        item = NewsItem(
            arguments?.getInt(ARG_ID) ?: 0,
            arguments?.getString(ARG_TITLE) ?: "",
            arguments?.getString(ARG_DESC) ?: "",
            arguments?.getString(ARG_CATEGORY) ?: "",
            arguments?.getInt(ARG_IMAGE) ?: R.drawable.ic_launcher_foreground
        )

        imgDetail.setImageResource(item.imageResId)
        txtTitle.text = item.title
        txtDescription.text = item.description

        btnBookmark.setOnClickListener {
            BookmarkManager.addBookmark(requireContext(), item)
        }

        val relatedStories = DummyData.allNews.filter {
            it.category == item.category && it.id != item.id
        }

        rvRelated.layoutManager = LinearLayoutManager(requireContext())
        rvRelated.adapter = NewsAdapter(relatedStories) { selectedItem ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, newInstance(selectedItem))
                .addToBackStack(null)
                .commit()
        }
    }
}
