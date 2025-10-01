package com.example.tweetsDemo.main.data


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

class TweetsModel : ArrayList<TweetsModel.TweetsModelItem>(){
    @Serializable
    data class TweetsModelItem(
        @SerialName("category")
        val category: String?,
        @SerialName("text")
        val text: String?
    )
}