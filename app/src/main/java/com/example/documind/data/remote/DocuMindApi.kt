
package com.example.documind.data.remote

import com.example.documind.data.remote.model.AskRequest
import com.example.documind.data.remote.model.AskResponse
import com.example.documind.data.remote.model.UploadResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface DocuMindApi {

    @Multipart
    @POST("upload-pdf")
    suspend fun uploadPdf(
        @Part file: MultipartBody.Part
    ): Response<UploadResponse>

    @POST("ask")
    suspend fun askQuestion(
        @Body request: AskRequest
    ): Response<AskResponse>
}
