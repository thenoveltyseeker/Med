package com.medizinertechnology.mediziner.authentication.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SignupResponse(
    @SerialName("otpId")
    val otpId: String
)

@Serializable
data class SignupRequest(
    @SerialName("email")
    val email: String,
    @SerialName("name")
    val name: String,
    @SerialName("phone")
    val phone: String,
    @SerialName("password")
    val password: String
)

@Serializable
data class VerifyOtpRequest(
    @SerialName("otpId")
    val otpId: String,
    @SerialName("otp")
    val otp: String
)

