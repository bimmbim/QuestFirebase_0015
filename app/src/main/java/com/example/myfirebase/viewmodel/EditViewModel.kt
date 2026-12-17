package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.DetailSiswa
import com.example.myfirebase.modeldata.UIStateSiswa
import com.example.myfirebase.modeldata.toDataSiswa
import com.example.myfirebase.modeldata.toDetailSiswa
import com.example.myfirebase.modeldata.toUiStateSiswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch
import java.io.IOException

class EditViewModel(
    private val repositorySiswa: RepositorySiswa,
    private val idSiswa: Long
) : ViewModel() {
    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetail.Loading
            statusUiDetail = try {
                val siswa = repositorySiswa.getSiswaById(idSiswa)
                if (siswa != null) {
                    val detail = siswa.toDetailSiswa()
                    uiStateSiswa = siswa.toUiStateSiswa(isEntryValid = validasiInput(detail))
                    StatusUiDetail.Success(siswa)
                } else {
                    StatusUiDetail.Error
                }
            } catch (e: IOException) {
                StatusUiDetail.Error
            } catch (e: Exception) {
                StatusUiDetail.Error
            }
        }
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    suspend fun updateSiswa() {
        if (validasiInput()) {
            repositorySiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa().copy(id = idSiswa)
            )
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.deleteDataSiswa(idSiswa)
    }

    suspend fun editSatuSiswa(): Boolean {
        if (validasiInput()) {
            repositorySiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa().copy(id = idSiswa)
            )
            return true
        }
        return false
    }
}