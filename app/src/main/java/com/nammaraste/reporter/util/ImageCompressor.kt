package com.nammaraste.reporter.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    private const val MAX_WIDTH = 1280
    private const val MAX_HEIGHT = 1280
    private const val QUALITY = 85
    private const val MAX_FILE_SIZE_KB = 500

    suspend fun compressImage(context: Context, uri: Uri): File? = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return@withContext null

            val options = BitmapFactory.Options().apply {
                inJustDecodeBounds = true
            }
            BitmapFactory.decodeStream(inputStream, null, options)
            inputStream.close()

            val sampleSize = calculateSampleSize(options.outWidth, options.outHeight)

            val decodeOptions = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
            }

            val newInputStream = context.contentResolver.openInputStream(uri) ?: return@withContext null
            val bitmap = BitmapFactory.decodeStream(newInputStream, null, decodeOptions)
            newInputStream.close()

            if (bitmap == null) return@withContext null

            val scaledBitmap = scaleBitmap(bitmap)

            val compressedFile = createCompressedFile(context)
            var quality = QUALITY

            FileOutputStream(compressedFile).use { outputStream ->
                scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
            }

            while (compressedFile.length() > MAX_FILE_SIZE_KB * 1024 && quality > 20) {
                quality -= 10
                FileOutputStream(compressedFile).use { outputStream ->
                    scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
                }
            }

            if (bitmap != scaledBitmap) {
                bitmap.recycle()
            }
            scaledBitmap.recycle()

            compressedFile
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun calculateSampleSize(width: Int, height: Int): Int {
        var sampleSize = 1
        if (width > MAX_WIDTH || height > MAX_HEIGHT) {
            val halfWidth = width / 2
            val halfHeight = height / 2
            while ((halfWidth / sampleSize) >= MAX_WIDTH && (halfHeight / sampleSize) >= MAX_HEIGHT) {
                sampleSize *= 2
            }
        }
        return sampleSize
    }

    private fun scaleBitmap(bitmap: Bitmap): Bitmap {
        val width = bitmap.width
        val height = bitmap.height

        if (width <= MAX_WIDTH && height <= MAX_HEIGHT) {
            return bitmap
        }

        val ratio = minOf(MAX_WIDTH.toFloat() / width, MAX_HEIGHT.toFloat() / height)
        val newWidth = (width * ratio).toInt()
        val newHeight = (height * ratio).toInt()

        return Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true)
    }

    private fun createCompressedFile(context: Context): File {
        val photosDir = File(context.filesDir, "compressed_photos")
        if (!photosDir.exists()) {
            photosDir.mkdirs()
        }
        return File(photosDir, "compressed_${System.currentTimeMillis()}.jpg")
    }
}