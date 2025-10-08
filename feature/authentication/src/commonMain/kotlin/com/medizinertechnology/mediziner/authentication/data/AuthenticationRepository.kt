package com.medizinertechnology.mediziner.authentication.data

import com.medizinertechnology.mediziner.network.MedizinerAuthApi
import com.medizinertechnology.mediziner.network.MedizinerAuthApi.client
import com.medizinertechnology.mediziner.network.MedizinerAuthApi.medizinerEndPoint
import io.ktor.client.call.body
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.UnknownHostException

interface AuthenticationRepository {

    suspend fun signup(
        name: String,
        email: String,
        phoneNumber: String,
        password: String
    ): Result<String>

    suspend fun verifyOtp(
        otpId: String,
        otp: String,
    ): Result<Boolean>

    suspend fun login(email: String, password: String): Result<Boolean>
}

class AuthenticationRepositoryImpl : AuthenticationRepository {

    override suspend fun signup(
        name: String,
        email: String,
        phoneNumber: String,
        password: String
    ): Result<String> {

        val request = SignupRequest(
            email = email, name = name, phone = phoneNumber, password = password
        )
        return try {
            withContext(Dispatchers.IO) {
                val response = client.post {
                    medizinerEndPoint("mediziner/v1/services/auth/sign-up")
                    setBody(request)
                }.body<SignupResponse>()
                println(response.otpId)
                Result.success(response.otpId)
            }
        } catch (exception: Exception) {
            if (exception is UnknownHostException || exception is ConnectTimeoutException || exception is SocketTimeoutException) {
                Result.failure(Throwable("Please check your Internet connection"))
            } else {
                Result.failure(Throwable(exception.cause?.message))
            }
        }
    }

    override suspend fun verifyOtp(otpId: String, otp: String): Result<Boolean> {

        return try {
            withContext(Dispatchers.IO) {

                val response = client.post {
                    medizinerEndPoint("mediziner/v1/services/auth/sign-up-verify")
                    setBody(
                        VerifyOtpRequest(
                            otpId = otpId, otp = otp
                        )
                    )
                }
                println(response.body<Any>())
                Result.success(response.status.isSuccess())
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }

    override suspend fun login(email: String, password: String): Result<Boolean> =
        try {
            withContext(Dispatchers.IO) {

                val response = client.post {
                    medizinerEndPoint("mediziner/v1/services/auth/sign-in")
                    setBody(LoginRequest(email = email, password = password))
                }
                val loginResponse = response.body<LoginResponse>()
                println(loginResponse)
                MedizinerAuthApi.updateToken(loginResponse.tokens.accessToken)
                Result.success(response.status.isSuccess())
            }
        } catch (exception: Exception) {
            Result.failure(exception)
        }
}