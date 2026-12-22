
package com.example.documind.data.remote.model

data class AskRequest(
    val question: String,
    val top_k: Int = 3
)
