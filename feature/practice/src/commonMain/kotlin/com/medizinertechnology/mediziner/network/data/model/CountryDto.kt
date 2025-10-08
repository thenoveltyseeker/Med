package com.medizinertechnology.mediziner.core.practice.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountryDto(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String
)