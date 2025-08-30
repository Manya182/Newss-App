package com.example.newsapp.data.manager

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.newsapp.domain.manager.LocaluserManager
import com.example.newsapp.util.Constants
import com.example.newsapp.util.Constants.USER_SETTINGS
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class localManagerImp @Inject constructor
    (@ApplicationContext
    private val context: Context) : LocaluserManager{

    override suspend fun saveAppEntry() {
        context.datastore.edit {
            settings->
            settings[PreferencesKys.APP_ENTRY]=true
        }
    }

    override fun readAppEntry(): Flow<Boolean> {
        return context.datastore.data.map {
            preferences->
            preferences[PreferencesKys.APP_ENTRY]?:false
        }
    }
}

private val Context.datastore: DataStore<Preferences> by preferencesDataStore(name="USER_SETTINGS")
private object PreferencesKys{
    val APP_ENTRY= booleanPreferencesKey(name = Constants.APP_ENTRY)
}