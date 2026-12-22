
package com.example.documind.data.remote.model

data class Source(
    val filename: String,
    val page: Int
)

data class AskResponse(
    val question: String,
    val answer: String,
    val sources: List<Source>
)
