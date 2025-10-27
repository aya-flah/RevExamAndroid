package com.example.examrev1.data

import com.example.examapp.R
import com.example.examrev1.components.Matches
import com.example.examrev1.components.News

object SampleData {


    val news = listOf(
        News(
            id = 1,
            title = "Top 10 Gaming News of the day",
            description = "Here's the latest news from the gaming and e-sports world.",
            imageRes = R.drawable.ic_news1
        ),
        News(
            id = 2,
            title = "The Legend of Zelda",
            description = "New updates and DLC announced for the beloved franchise.",
            imageRes = R.drawable.ic_news2
        ),
        News(
            id = 3,
            title = "PlayStation 5 Restock",
            description = "Major retailers announce PS5 availability this week.",
            imageRes = R.drawable.ic_news3
        ),
        News(
            id = 4,
            title = "E-Sports Championship 2024",
            description = "Global tournament dates and prize pool revealed.",
            imageRes = R.drawable.ic_news3
        )
    )
    val matches = listOf(

        Matches(id = 1,
            team1 = "Bills",
            team2 ="bengals ", date =  "03/11/2024 - 14:00",
            imageteam1 = R.drawable.ic_bills,
            imageteam2 = R.drawable.ic_bengals,
            isBookmarked = true,
            time = "14:00"),

        Matches(id = 2,
            team1 = "Bills",
            team2 ="bengals ", date =  "03/11/2024 - 15:00",
            imageteam1 = R.drawable.ic_lions,
            imageteam2 = R.drawable.ic_sf,
            isBookmarked = true,
            time = "14:00"),
        Matches(id = 3,
            team1 = "Bills",
            team2 ="bengals ", date =  "03/11/2024 - 5:00",
            imageteam1 = R.drawable.ic_bills,
            imageteam2 = R.drawable.ic_titans,
            isBookmarked = true,
            time = "14:00"),
        Matches(id = 4,
            team1 = "Bills",
            team2 ="bengals ", date =  "03/11/2024 - 9:00",
            imageteam1 = R.drawable.ic_lions,
            imageteam2 = R.drawable.ic_bengals,
            isBookmarked = true,
            time = "14:00"




        ),
        Matches(id = 5,
            team1 = "Bills",
            team2 ="bengals ", date =  "03/11/2024 - 8:00",
            imageteam1 = R.drawable.ic_titans,
            imageteam2 = R.drawable.ic_sf,
            isBookmarked = true,
            time = "14:00"




        ),


        )

    fun toggleBookmark(matchId: Int) {
        val matche = matches.find { it.id == matchId }
        matche?.let {
            it.isBookmarked = !it.isBookmarked
        }
    }






}