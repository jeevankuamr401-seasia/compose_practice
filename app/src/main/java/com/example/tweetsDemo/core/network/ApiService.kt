package com.example.tweetsDemo.core.network

import com.google.gson.JsonObject
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.FieldMap
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.QueryMap
import retrofit2.http.Url

interface ApiService {
    // ======================= GET =======================

    @GET
    suspend fun get(
        @Url url: String
    ): Response<JsonObject>

    @GET
    suspend fun getWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>
    ): Response<JsonObject>

    @GET
    suspend fun getWithHeader(
        @Url url: String,
        @Header("Authorization") token: String
    ): Response<JsonObject>

    @GET
    suspend fun getWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>
    ): Response<JsonObject>


    // ======================= POST (RAW BODY) =======================

    @POST
    suspend fun postBody(
        @Url url: String,
        @Body body: Any
    ): Response<JsonObject>

    @POST
    suspend fun postBodyWithHeader(
        @Url url: String,
        @Header("Authorization") token: String,
        @Body body: Any
    ): Response<JsonObject>

    @POST
    suspend fun postBodyWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @Body body: Any
    ): Response<JsonObject>

    @POST
    suspend fun postBodyWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @Body body: Any
    ): Response<JsonObject>


    // ======================= POST (FORM URLENCODED) =======================

    @FormUrlEncoded
    @POST
    suspend fun postForm(
        @Url url: String,
        @FieldMap(encoded = true) fields: Map<String, String>
    ): Response<JsonObject>

    @FormUrlEncoded
    @POST
    suspend fun postFormWithHeader(
        @Url url: String,
        @Header("Authorization") token: String,
        @FieldMap(encoded = true) fields: Map<String, String>
    ): Response<JsonObject>

    @FormUrlEncoded
    @POST
    suspend fun postFormWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @FieldMap(encoded = true) fields: Map<String, String>
    ): Response<JsonObject>

    @FormUrlEncoded
    @POST
    suspend fun postFormWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @FieldMap(encoded = true) fields: Map<String, String>
    ): Response<JsonObject>


    // ======================= PUT =======================

    @PUT
    suspend fun putBody(
        @Url url: String,
        @Body body: Any
    ): Response<JsonObject>

    @PUT
    suspend fun putBodyWithHeader(
        @Url url: String,
        @Header("Authorization") token: String,
        @Body body: Any
    ): Response<JsonObject>

    @PUT
    suspend fun putBodyWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @Body body: Any
    ): Response<JsonObject>

    @PUT
    suspend fun putBodyWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @Body body: Any
    ): Response<JsonObject>


    // ======================= DELETE =======================

    @DELETE
    suspend fun delete(
        @Url url: String
    ): Response<JsonObject>

    @DELETE
    suspend fun deleteWithHeader(
        @Url url: String,
        @Header("Authorization") token: String
    ): Response<JsonObject>

    @DELETE
    suspend fun deleteWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>
    ): Response<JsonObject>

    @DELETE
    suspend fun deleteWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>
    ): Response<JsonObject>

    @HTTP(method = "DELETE", hasBody = true)
    suspend fun deleteWithBody(
        @Url url: String,
        @Body body: Any
    ): Response<JsonObject>

    @HTTP(method = "DELETE", hasBody = true)
    suspend fun deleteWithHeaderAndBody(
        @Url url: String,
        @Header("Authorization") token: String,
        @Body body: Any
    ): Response<JsonObject>

    @HTTP(method = "DELETE", hasBody = true)
    suspend fun deleteWithHeaderQueryAndBody(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @Body body: Any
    ): Response<JsonObject>


    // ======================= MULTIPART (UPLOAD) =======================

    @Multipart
    @POST
    suspend fun uploadMultipart(
        @Url url: String,
        @PartMap parts: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part files: List<MultipartBody.Part>
    ): Response<JsonObject>

    @Multipart
    @POST
    suspend fun uploadMultipartWithHeader(
        @Url url: String,
        @Header("Authorization") token: String,
        @PartMap parts: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part files: List<MultipartBody.Part>
    ): Response<JsonObject>

    @Multipart
    @POST
    suspend fun uploadMultipartWithQuery(
        @Url url: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @PartMap parts: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part files: List<MultipartBody.Part>
    ): Response<JsonObject>

    @Multipart
    @POST
    suspend fun uploadMultipartWithHeaderAndQuery(
        @Url url: String,
        @Header("Authorization") token: String,
        @QueryMap(encoded = true) query: Map<String, String>,
        @PartMap parts: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part files: List<MultipartBody.Part>
    ): Response<JsonObject>
}
