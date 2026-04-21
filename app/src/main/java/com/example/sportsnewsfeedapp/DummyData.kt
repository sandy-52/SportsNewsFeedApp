package com.example.sportsnewsfeedapp

object DummyData {
    val allNews = listOf(
        NewsItem(
            1,
            "Football Finals Heat Up",
            "The football finals are entering an exciting stage with top teams battling for the trophy.",
            "Football",
            R.drawable.ic_launcher_foreground,
            false
        ),
        NewsItem(
            2,
            "Basketball Team Wins Championship",
            "A thrilling basketball final ended with a dramatic last-second shot.",
            "Basketball",
            R.drawable.ic_launcher_foreground,
            false
        ),
        NewsItem(
            3,
            "Cricket Series Ends in Surprise Victory",
            "The underdogs secured an unforgettable cricket series win.",
            "Cricket",
            R.drawable.ic_launcher_foreground,
            false
        ),
        NewsItem(
            4,
            "Featured Match: Lions vs Tigers",
            "A much-anticipated football match between Lions and Tigers.",
            "Football",
            R.drawable.ic_launcher_foreground,
            true
        ),
        NewsItem(
            5,
            "Featured Match: Hawks vs Bulls",
            "A key basketball clash this weekend.",
            "Basketball",
            R.drawable.ic_launcher_foreground,
            true
        )
    )

    fun getFeaturedMatches(): List<NewsItem> = allNews.filter { it.isFeatured }

    fun getLatestNews(): List<NewsItem> = allNews.filter { !it.isFeatured }
}

