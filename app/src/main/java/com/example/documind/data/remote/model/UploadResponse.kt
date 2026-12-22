package com.example.documind.data.remote.model

data class UploadResponse(
    val filename: String,
    val total_pages: Int,
    val total_chunks: Int,
    val message: String
)