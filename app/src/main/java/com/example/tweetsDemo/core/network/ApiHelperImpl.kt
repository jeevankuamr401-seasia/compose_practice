package com.example.tweetsDemo.core.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {




    // -------- GET --------
    override suspend fun get(url: String) = apiService.get(url)
    override suspend fun getWithQuery(url: String, query: Map<String, String>) = apiService.getWithQuery(url, query)
    override suspend fun getWithHeader(url: String, token: String) = apiService.getWithHeader(url, token)
    override suspend fun getWithHeaderAndQuery(url: String, token: String, query: Map<String, String>) =
        apiService.getWithHeaderAndQuery(url, token, query)

    // -------- POST (RAW BODY) --------
    override suspend fun postBody(url: String, body: Any) = apiService.postBody(url, body)
    override suspend fun postBodyWithHeader(url: String, token: String, body: Any) = apiService.postBodyWithHeader(url, token, body)
    override suspend fun postBodyWithQuery(url: String, query: Map<String, String>, body: Any) = apiService.postBodyWithQuery(url, query, body)
    override suspend fun postBodyWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, body: Any) =
        apiService.postBodyWithHeaderAndQuery(url, token, query, body)

    // -------- POST (FORM DATA) --------
    override suspend fun postForm(url: String, fields: Map<String, String>) = apiService.postForm(url, fields)
    override suspend fun postFormWithHeader(url: String, token: String, fields: Map<String, String>) = apiService.postFormWithHeader(url, token, fields)
    override suspend fun postFormWithQuery(url: String, query: Map<String, String>, fields: Map<String, String>) = apiService.postFormWithQuery(url, query, fields)
    override suspend fun postFormWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, fields: Map<String, String>) =
        apiService.postFormWithHeaderAndQuery(url, token, query, fields)

    // -------- PUT --------
    override suspend fun putBody(url: String, body: Any) = apiService.putBody(url, body)
    override suspend fun putBodyWithHeader(url: String, token: String, body: Any) = apiService.putBodyWithHeader(url, token, body)
    override suspend fun putBodyWithQuery(url: String, query: Map<String, String>, body: Any) = apiService.putBodyWithQuery(url, query, body)
    override suspend fun putBodyWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, body: Any) =
        apiService.putBodyWithHeaderAndQuery(url, token, query, body)

    // -------- DELETE --------
    override suspend fun delete(url: String) = apiService.delete(url)
    override suspend fun deleteWithHeader(url: String, token: String) = apiService.deleteWithHeader(url, token)
    override suspend fun deleteWithQuery(url: String, query: Map<String, String>) = apiService.deleteWithQuery(url, query)
    override suspend fun deleteWithHeaderAndQuery(url: String, token: String, query: Map<String, String>) =
        apiService.deleteWithHeaderAndQuery(url, token, query)
    override suspend fun deleteWithBody(url: String, body: Any) = apiService.deleteWithBody(url, body)
    override suspend fun deleteWithHeaderAndBody(url: String, token: String, body: Any) = apiService.deleteWithHeaderAndBody(url, token, body)
    override suspend fun deleteWithHeaderQueryAndBody(url: String, token: String, query: Map<String, String>, body: Any) =
        apiService.deleteWithHeaderQueryAndBody(url, token, query, body)

    // -------- MULTIPART --------
    override suspend fun uploadMultipart(url: String, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>) =
        apiService.uploadMultipart(url, parts, files)

    override suspend fun uploadMultipartWithHeader(url: String, token: String, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>) =
        apiService.uploadMultipartWithHeader(url, token, parts, files)

    override suspend fun uploadMultipartWithQuery(url: String, query: Map<String, String>, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>) =
        apiService.uploadMultipartWithQuery(url, query, parts, files)

    override suspend fun uploadMultipartWithHeaderAndQuery(url: String, token: String, query: Map<String, String>, parts: Map<String, RequestBody>, files: List<MultipartBody.Part>) =
        apiService.uploadMultipartWithHeaderAndQuery(url, token, query, parts, files)





}