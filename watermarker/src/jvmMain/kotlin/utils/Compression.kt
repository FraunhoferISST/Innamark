/*
 * SPDX-FileCopyrightText: 2023-2026 Fraunhofer-Gesellschaft zur Förderung der angewandten Forschung e.V.
 * SPDX-License-Identifier: LicenseRef-Fraunhofer-Gesellschaft
 *
 * This work is licensed under the Fraunhofer License, based on the MIT License. See the LICENSE file for the full license text.
 */

package de.fraunhofer.isst.innamark.watermarker.utils

import de.fraunhofer.isst.innamark.watermarker.types.responses.Result
import java.io.ByteArrayOutputStream
import java.util.zip.Deflater
import java.util.zip.Inflater

actual object Compression {
    /** Compresses [data] using the deflate algorithm */
    actual fun inflate(data: ByteArray): Result<ByteArray> {
        val input = data
        val outputStream = ByteArrayOutputStream()

        val inflater = Inflater(true)
        inflater.setInput(input)

        val buffer = ByteArray(1024)
        var count = -1
        try {
            while (count != 0) {
                count = inflater.inflate(buffer)
                outputStream.write(buffer, 0, count)
            }
        } catch (e: Exception) {
            return InflationError(e.message ?: e.stackTraceToString()).into<_>()
        }
        inflater.end()

        return Result.success(outputStream.toByteArray())
    }

    /** Uncompresses [data] using the inflate algorithm */
    actual fun deflate(data: ByteArray): ByteArray {
        val input = data

        // Compress the bytes - 1 to 4 bytes/char for UTF-8
        val deflater =
            Deflater(COMPRESSION_LEVEL, true).apply {
                setInput(input)
                finish()
            }
        val output = ByteArray(input.size * 4)
        val compressedLength = deflater.deflate(output)
        return output.copyOfRange(0, compressedLength)
    }
}
