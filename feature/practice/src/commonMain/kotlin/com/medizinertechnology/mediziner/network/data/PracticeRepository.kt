package com.medizinertechnology.mediziner.network.data


interface PracticeRepository {

    suspend fun getCountryList(): Result<List<Country>>

    suspend fun getCityList(country: Country): Result<List<City>>

    suspend fun getSpecialityList(): Result<List<Speciality>>
}

data class Country(
    val id: String,
    val name: String
)

data class City(
    val id: String,
    val name: String
)

data class Speciality(
    val id: String,
    val name: String
)