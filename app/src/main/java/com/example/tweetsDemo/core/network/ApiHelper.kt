package com.example.tweetsDemo.core.network

import com.google.gson.JsonObject
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response

interface ApiHelper {

    // -------- GET --------
    suspend fun get(url: String): Response<JsonObject>
    suspend fun getWithQuery(url: String, query: Map<String, String>): Response<JsonObject>
    suspend fun getWithHeader(url: String, token: String): Response<JsonObject>
    suspend fun getWithHeaderAndQuery(url: String, token: String, query: Map<String, String>): Response<JsonObject>

    // -------- POST (RAW BODY) --------
    suspend fun postBody(url: String, body: Any): Response<JsonObject>
    suspend fun postBodyWithHeader(url: String, token: String, body: Any): Response<JsonObject>
    suspend fun postBodyWithQuery(url: String, query: Map<String, String>, body: Any): Response<JsonObject>
    suspend fun postBodyWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, body: Any): Response<JsonObject>

    // -------- POST (FORM DATA) --------
    suspend fun postForm(url: String, fields: Map<String, String>): Response<JsonObject>
    suspend fun postFormWithHeader(url: String, token: String, fields: Map<String, String>): Response<JsonObject>
    suspend fun postFormWithQuery(url: String, query: Map<String, String>, fields: Map<String, String>): Response<JsonObject>
    suspend fun postFormWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, fields: Map<String, String>): Response<JsonObject>

    // -------- PUT --------
    suspend fun putBody(url: String, body: Any): Response<JsonObject>
    suspend fun putBodyWithHeader(url: String, token: String, body: Any): Response<JsonObject>
    suspend fun putBodyWithQuery(url: String, query: Map<String, String>, body: Any): Response<JsonObject>
    suspend fun putBodyWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, body: Any): Response<JsonObject>

    // -------- DELETE --------
    suspend fun delete(url: String): Response<JsonObject>
    suspend fun deleteWithHeader(url: String, token: String): Response<JsonObject>
    suspend fun deleteWithQuery(url: String, query: Map<String, String>): Response<JsonObject>
    suspend fun deleteWithHeaderAndQuery(url: String, token: String, query: Map<String, String>): Response<JsonObject>
    suspend fun deleteWithBody(url: String, body: Any): Response<JsonObject>
    suspend fun deleteWithHeaderAndBody(url: String, token: String, body: Any): Response<JsonObject>
    suspend fun deleteWithHeaderQueryAndBody(url: String, token: String, query: Map<String, String>, body: Any): Response<JsonObject>

    // -------- MULTIPART --------
    suspend fun uploadMultipart(url: String, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>): Response<JsonObject>
    suspend fun uploadMultipartWithHeader(url: String, token: String, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>): Response<JsonObject>
    suspend fun uploadMultipartWithQuery(url: String, query: Map<String, String>, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>): Response<JsonObject>
    suspend fun uploadMultipartWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>): Response<JsonObject>

}