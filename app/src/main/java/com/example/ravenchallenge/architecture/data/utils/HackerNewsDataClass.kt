package com.example.ravenchallenge.architecture.data.utils

import com.example.ravenchallenge.architecture.data.hackernews.Hits

object HackerNewsDataClass {

    private var hitSelection: Hits? = null

    fun saveHitSelection(hit: Hits){
        this.hitSelection = hit
    }

    fun getHitSelection(): Hits{
        return this.hitSelection ?: Hits()
    }
}