package com.example.myfirebase.repositori

import com.example.myfirebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun deleteDataSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    private fun DocumentSnapshot.toSiswa(): Siswa = Siswa(
        id = getLong("id") ?: 0L,
        nama = getString("nama") ?: "",
        alamat = getString("alamat") ?: "",
        telpon = getString("telpon") ?: ""
    )

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { it.toSiswa() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun getSiswaById(id: Long): Siswa? {
        return try {
            // Cari berdasarkan FIELD "id", bukan document ID.
            // Dokumen dibuat dengan auto-generated ID oleh Firestore,
            // jadi document ID tidak sama dengan field "id".
            collection.whereEqualTo("id", id).get().await().documents
                .firstOrNull()?.toSiswa()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        // Cari dokumen yang field "id"-nya sama.
        // Kalau ada -> UPDATE. Kalau tidak -> TAMBAH dokumen baru.
        val docs = collection.whereEqualTo("id", siswa.id).get().await().documents
        val docRef = docs.firstOrNull()?.reference ?: collection.document()
        val newId = siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode().toLong()

        val data = hashMapOf(
            "id" to newId,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    override suspend fun deleteDataSiswa(id: Long) {
        // Hapus berdasarkan field "id" (bukan document ID)
        val docs = collection.whereEqualTo("id", id).get().await().documents
        for (doc in docs) {
            doc.reference.delete().await()
        }
    }
}