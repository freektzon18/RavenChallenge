package com.example.ravenchallenge.architecture.data.local.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ravenchallenge.architecture.data.utils.Constants.LAST_PAGE_FETCHED
import com.example.ravenchallenge.architecture.data.utils.Constants.SETTINGS
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = SETTINGS)

@Singleton
class DataStoreManager @Inject constructor(
    @ApplicationContext private val appContext: Context
) {
    private val PAGE_KEY = intPreferencesKey(LAST_PAGE_FETCHED)

    val lastPage: Flow<Int> = appContext.dataStore.data.map { it[PAGE_KEY] ?: 1 }

    suspend fun savePage(page: Int) {
        appContext.dataStore.edit { it[PAGE_KEY] = page }
    }
}