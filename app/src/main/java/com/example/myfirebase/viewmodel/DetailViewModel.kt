package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.Siswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface StatusUiDetail {
    data class Success(val siswa: Siswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(
    private val repositorySiswa: RepositorySiswa,
    private val idSiswa: Long
) : ViewModel() {
    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetail.Loading
            statusUiDetail = try {
                val siswa = repositorySiswa.getSiswaById(idSiswa)
                if (siswa != null) StatusUiDetail.Success(siswa) else StatusUiDetail.Error
            } catch (e: IOException) {
                StatusUiDetail.Error
            } catch (e: Exception) {
                StatusUiDetail.Error
            }
        }
    }

    suspend fun deleteSiswa() {
        try {
            repositorySiswa.deleteDataSiswa(idSiswa)
        } catch (e: Exception) {
            // ignore
        }
    }
}