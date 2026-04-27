package com.example.ravenchallenge.architecture.data.local.room

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    @TypeConverter
    fun fromStringList(value: ArrayList<String>?): String = Gson().toJson(value)
    @TypeConverter
    fun toStringList(value: String): ArrayList<String> {
        val type = object : TypeToken<ArrayList<String>>() {}.type
        return Gson().fromJson(value, type)
    }

    @TypeConverter
    fun fromIntList(value: ArrayList<Int>?): String = Gson().toJson(value)
    @TypeConverter
    fun toIntList(value: String): ArrayList<Int> {
        val type = object : TypeToken<ArrayList<Int>>() {}.type
        return Gson().fromJson(value, type)
    }
}