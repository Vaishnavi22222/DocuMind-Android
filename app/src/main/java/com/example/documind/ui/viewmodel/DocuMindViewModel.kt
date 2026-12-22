package com.example.documind.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.documind.data.repository.DocuMindRepository
import com.example.documind.data.remote.model.AskResponse
import com.example.documind.data.remote.model.UploadResponse
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import retrofit2.Response
import java.net.SocketTimeoutException

class DocuMindViewModel(
    private val repository: DocuMindRepository
) : ViewModel() {

    private val _uploadResult = MutableStateFlow<UploadResponse?>(null)
    val uploadResult: StateFlow<UploadResponse?> = _uploadResult

    private val _answer = MutableStateFlow<AskResponse?>(null)
    val answer: StateFlow<AskResponse?> = _answer

    private val _isUploading = MutableStateFlow(false)
    val isUploading: StateFlow<Boolean> = _isUploading

    private val _isAsking = MutableStateFlow(false)
    val isAsking: StateFlow<Boolean> = _isAsking

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage


    fun uploadPdf(file: MultipartBody.Part) {
        viewModelScope.launch {
            _isUploading.value = true
            _errorMessage.value = null

            try {
                val response = repository.uploadPdf(file)
                _uploadResult.value = response.bodyOrThrow("PDF upload failed")
                _errorMessage.value = null

            } catch (e: CancellationException) {
                throw e
            } catch (e: SocketTimeoutException) {
                _errorMessage.value = "Request timed out. Please try again."
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Something went wrong"
            } finally {
                _isUploading.value = false
            }
        }
    }

    fun askQuestion(question: String) {
        viewModelScope.launch {
            _isAsking.value = true
            _errorMessage.value = null

            try {
                val response = repository.askQuestion(question)
                _answer.value = response.bodyOrThrow("Unable to get an answer")
                _errorMessage.value = null

            } catch (e: CancellationException) {
                throw e
            } catch (e: SocketTimeoutException) {
                _errorMessage.value = "Request timed out. Please try again."
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Something went wrong"
            } finally {
                _isAsking.value = false
            }
        }
    }


    private fun <T : Any> Response<T>.bodyOrThrow(
        defaultMessage: String
    ): T {
        if (!isSuccessful) {
            val error = errorBody()?.string()
            throw Exception(error ?: defaultMessage)
        }

        return body() ?: throw Exception(defaultMessage)
    }
}
