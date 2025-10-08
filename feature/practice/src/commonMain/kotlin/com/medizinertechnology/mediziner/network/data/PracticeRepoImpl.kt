package com.medizinertechnology.mediziner.network.data

import com.medizinertechnology.mediziner.core.practice.model.CityDto
import com.medizinertechnology.mediziner.core.practice.model.CountryDto
import com.medizinertechnology.mediziner.core.practice.model.SpecializationDto
import com.medizinertechnology.mediziner.network.MedizinerAuthApi.client
import com.medizinertechnology.mediziner.network.MedizinerAuthApi.medizinerEndPoint
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PracticeRepoImpl : PracticeRepository {

    override suspend fun getCountryList(): Result<List<Country>> {
        return try {
            withContext(Dispatchers.IO) {
                val response1 = client.get {
                    medizinerEndPoint("mediziner/v1/services/country")
                    println(this.headers)
                }

                println(response1)
                val response = response1.body<List<CountryDto>>()

                Result.success(response.map {
                    Country(it.id, it.name)
                })
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    override suspend fun getCityList(country: Country): Result<List<City>> {
        return try {
            withContext(Dispatchers.IO) {
                val response = client.get {
                    medizinerEndPoint("mediziner/v1/services/city/${country.id}")
                }.body<List<CityDto>>()

                Result.success(response.map {
                    City(it.id, it.name)
                })
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    override suspend fun getSpecialityList(): Result<List<Speciality>> {
        return try {
            withContext(Dispatchers.IO) {
                val response = client.get {
                    medizinerEndPoint("mediziner/v1/services/specialization")
                }.body<List<SpecializationDto>>()

                Result.success(response.map {
                    Speciality(it.id, it.name)
                })
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}