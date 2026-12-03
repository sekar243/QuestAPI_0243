package com.example.questapi.repositori

import com.example.questapi.apiservice.ServiceApiSiswa
import com.example.questapi.modeldata.DataSiswa

interface RepositoryDataSiswa {
    suspend fun getDataSiswa() : List<DataSiswa>
    suspend fun postdataSiswa(dataSiswa: DataSiswa):retrofit2.Response<Void>
    suspend fun getStatusSiswa(id: Int): DataSiswa
    suspend fun editStatusSiswa(id: Int, dataSiswa: DataSiswa): retrofit2.Response<Void>
    suspend fun hapusSatuSiswa(id: Int): retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa{
    override suspend fun getDataSiswa(): List<DataSiswa> = serviceApiSiswa.getSiswa()
    override suspend fun postdataSiswa(dataSiswa: DataSiswa): retrofit2.Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getStatusSiswa(id: Int): DataSiswa = serviceApiSiswa.getStatusSiswa(id)
    override suspend fun editStatusSiswa(id: Int, dataSiswa: DataSiswa): retrofit2.Response<Void> =
        serviceApiSiswa.putSiswa(id, dataSiswa)
    override suspend fun hapusSatuSiswa(id: Int): retrofit2.Response<Void> =
        serviceApiSiswa.hapusSatuSiswa(id)
}
