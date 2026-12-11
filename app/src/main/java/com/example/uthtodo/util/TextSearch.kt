package com.example.uthtodo.util

import java.text.Normalizer

/** Tiện ích hỗ trợ tìm kiếm văn bản chuẩn hóa (loại bỏ dấu tiếng Việt và chữ hoa/thường). */
object TextSearch {
    private val DIACRITICS_REGEX = "\\p{Mn}+".toRegex()

    fun fold(text: String): String {
        val normalized = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
        return DIACRITICS_REGEX.replace(normalized, "").replace('đ', 'd')
    }

    fun matches(text: String, query: String): Boolean {
        val cleanQuery = query.trim()
        if (cleanQuery.isEmpty()) return true
        return fold(text).contains(fold(cleanQuery))
    }
}
