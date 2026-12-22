
package com.example.documind.data.repository

import com.example.documind.data.remote.DocuMindApi
import com.example.documind.data.remote.model.AskRequest
import okhttp3.MultipartBody

class DocuMindRepository(
    private val api: DocuMindApi
) {

    suspend fun uploadPdf(
        file: MultipartBody.Part
    ) = api.uploadPdf(file)

    suspend fun askQuestion(
        question: String
    ) = api.askQuestion(AskRequest(question))
}
