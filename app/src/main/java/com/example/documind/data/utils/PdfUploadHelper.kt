
package com.example.documind.data.utils

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

suspend fun createPdfMultipartPart(
    context: Context,
    uri: Uri
): MultipartBody.Part = withContext(Dispatchers.IO) {

    val fileName = context.contentResolver.query(
        uri,
        null,
        null,
        null,
        null
    )?.use { cursor ->

        val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)

        if (cursor.moveToFirst() && nameIndex >= 0) {
            cursor.getString(nameIndex)
        } else {
            null
        }

    } ?: "document.pdf"

    val file = File.createTempFile(
        "documind_",
        ".pdf",
        context.cacheDir
    )

    try {
        val inputStream = context.contentResolver.openInputStream(uri)
            ?: throw IllegalStateException("Unable to read selected PDF")

        inputStream.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        val requestBody = file.asRequestBody(
            "application/pdf".toMediaType()
        )

        MultipartBody.Part.createFormData(
            "file",
            fileName,
            requestBody
        )

    } catch (e: Exception) {
        file.delete()
        throw e
    }
}
