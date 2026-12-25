package com.example.myfirebase.util

import com.example.myfirebase.modeldata.Siswa

object UtilHelper {

    /**
     * Mengonversi Siswa menjadi DetailSiswa
     */
    fun Siswa.toDetailSiswa(): com.example.myfirebase.modeldata.DetailSiswa = com.example.myfirebase.modeldata.DetailSiswa(
        id = this.id,
        nama = this.nama,
        alamat = this.alamat,
        telpon = this.telpon
    )

    /**
     * Memeriksa apakah data siswa kosong
     */
    fun isDataSiswaEmpty(list: List<Siswa>?): Boolean {
        return list == null || list.isEmpty()
    }

    /**
     * Mendapatkan nama lengkap atau fallback jika kosong
     */
    fun getNamaSiswa(siswa: Siswa): String {
        return siswa.nama.isNotBlank() ? siswa.nama : "Siswa Tanpa Nama"
    }

    /**
     * Mendapatkan format telepon atau fallback
     */
    fun getTelponSiswa(siswa: Siswa): String {
        return siswa.telpon.isNotBlank() ? siswa.telpon : "-"
    }

    /**
     * Mendapatkan format alamat atau fallback
     */
    fun getAlamatSiswa(siswa: Siswa): String {
        return siswa.alamat.isNotBlank() ? siswa.alamat : "-"
    }

    /**
     * Validasi formulir input siswa sebelum submit
     * @param nama Nama siswa
     * @param alamat Alamat siswa
     * @param telpon Telepon siswa
     * @return Pair(valid, errorMessage)
     */
    fun validateSiswaForm(nama: String, alamat: String, telpon: String): Pair<Boolean, String?> {
        return with(nama, alamat, telpon) {
            if (nama.isBlank()) {
                false, "Nama wajib diisi"
            } else if (alamat.isBlank()) {
                false, "Alamat wajib diisi"
            } else if (telpon.isBlank()) {
                false, "Telepon wajib diisi"
            } else if (telpon.length < 8) {
                false, "Telepon minimal 8 digit"
            } else {
                true, null
            }
        }
    }
}