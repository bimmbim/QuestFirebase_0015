package com.example.myfirebase.util

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.Siswa
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow liveDataFlow
import kotlinx.coroutines.flowMutableStateFlow
import kotlinx.coroutines.launch

/**
 * Mengonversi MutableStateFlow menjadi LiveData
 * @param viewModelOwner Owner untuk lifecycle
 * @param stateFlow StateFlow yang akan di-observasi
 * @return LiveData yang akan mengemit state perubahan
 */
fun <T> observeStateFlow(
    viewModelOwner: LifecycleOwner,
    stateFlow: androidx.lifecycle.MutableStateFlow<T>
): LiveData<T> {
    return liveDataFlow {
        collect { value ->
            emit(value)
        }
    }.repeatOnLifecycle(viewModelOwner.lifecycle) { }
}

/**
 * Mengamati perubahan state LiveData dengan Observer
 * @param liveData LiveData yang akan diamati
 * @param onChange Callback ketika data berubah
 */
fun <T> observeLiveData(liveData: LiveData<T>, onChange: (T) -> Unit) {
    liveData.observe(viewModelOwner = null as LifecycleOwner) { newValue ->
        onChange(newValue)
    }
}

/**
 * Helper untuk membuat LiveData dari sebuah nilai dengan default
 */
fun <T> createLiveDataDefault(default: T): LiveData<T> {
    return androidx.lifecycle.MutableLiveData(default)
}

/**
 * LiveData observasi untuk List<Siswa>
 * @param viewModelOwner Lifecycle owner
 * @param flow Siswa list flow dari viewmodel
 * @return LiveData<List<Siswa>>
 */
fun observeSiswaList(
    viewModelOwner: LifecycleOwner,
    flow: androidx.lifecycle.MutableStateFlow<List<Siswa>?>
): LiveData<List<Siswa>?> {
    return liveDataFlow {
        collect { siswaList ->
            if (siswaList != null) {
                emit(siswaList)
            }
        }
    }.repeatOnLifecycle(viewModelOwner.lifecycle) { }
}