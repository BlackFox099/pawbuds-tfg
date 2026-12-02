package com.example.pawbuds.data.local.converter

import androidx.room.TypeConverter
import org.json.JSONArray

class Converters {
    @TypeConverter
    fun fromStringList(list: List<String>): String {
        val jsonArray = JSONArray()
        list.forEach { jsonArray.put(it) }
        return jsonArray.toString()
    }

    @TypeConverter
    fun toStringList(data: String): List<String> {
        if (data.isBlank()) return emptyList()
        val jsonArray = JSONArray(data)
        return List(jsonArray.length()) { index -> jsonArray.getString(index) }
    }
}