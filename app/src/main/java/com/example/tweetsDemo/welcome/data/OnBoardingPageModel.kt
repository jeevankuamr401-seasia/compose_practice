package com.example.tweetsDemo.welcome.data

import androidx.annotation.DrawableRes
import com.example.tweetsDemo.R

data class OnBoardingPageModel(
    val title: String,
    val description: String,
    @DrawableRes val image: Int

)

val pages = listOf(
    OnBoardingPageModel(
        title =
            "Forem Ipsum is simply dummy",
        description = "Lorem Ipsum is simply dummy text of the printing and typesetting industry.",
        image = R.drawable.onboarding1
    ),
    OnBoardingPageModel(
        title = "Lorem Ipsum is simply dummy",
        description = "Lorem Ipsum is simply dummy text of the printing and typesetting industry.",
        image = R.drawable.onboarding2
    ),
    OnBoardingPageModel(
        title = "Lorem Ipsum is simply dummy",
        description = "Lorem Ipsum is simply dummy text of the printing and typesetting industry.",
        image = R.drawable.onboarding3)
)