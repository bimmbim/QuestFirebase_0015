package com.example.myfirebase.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.myfirebase.repositori.AplikasiDataSiswa

fun CreationExtras.apilikasiDataSiswa(): AplikasiDataSiswa = (
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataSiswa
)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(apilikasiDataSiswa().container.repositorySiswa) }
        initializer { EntryViewModel(apilikasiDataSiswa().container.repositorySiswa) }
        initializer {
            EditViewModel(apilikasiDataSiswa().container.repositorySiswa, 0)
        }
    }

    fun detailFactory(idSiswa: Long) = viewModelFactory {
        initializer { DetailViewModel(apilikasiDataSiswa().container.repositorySiswa, idSiswa) }
    }

    fun editFactory(idSiswa: Long) = viewModelFactory {
        initializer { EditViewModel(apilikasiDataSiswa().container.repositorySiswa, idSiswa) }
    }
}