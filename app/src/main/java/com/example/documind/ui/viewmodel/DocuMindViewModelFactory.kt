
package com.example.documind.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.documind.data.remote.RetrofitClient
import com.example.documind.data.repository.DocuMindRepository

class DocuMindViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(DocuMindViewModel::class.java)) {

            val repository = DocuMindRepository(RetrofitClient.api)

            @Suppress("UNCHECKED_CAST")
            return DocuMindViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
