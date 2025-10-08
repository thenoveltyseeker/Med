package com.medizinertechnology.mediziner.authentication.data


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    @SerialName("accessDeniedMessage")
    val accessDeniedMessage: String,
    @SerialName("accessRights")
    val accessRights: AccessRights,
    @SerialName("avatar")
    val avatar: String,
    @SerialName("email")
    val email: String,
    @SerialName("name")
    val name: String,
    @SerialName("phone")
    val phone: String,
    @SerialName("practices")
    val practices: List<PracticesDto>,
    @SerialName("role")
    val role: String,
    @SerialName("tokens")
    val tokens: Tokens
)


@Serializable
data class AccessRights(
    @SerialName("accessDenied")
    val accessDenied: Boolean,
    @SerialName("denialMessage")
    val denialMessage: String
)

@Serializable
data class Tokens(
    @SerialName("accessToken")
    val accessToken: String,
    @SerialName("refreshToken")
    val refreshToken: String
)

@Serializable
data class PracticesDto(
    @SerialName("name")
    val name: String?
)