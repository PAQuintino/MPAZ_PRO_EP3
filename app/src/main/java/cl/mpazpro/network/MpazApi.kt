package cl.mpazpro.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UsersApi {
    @POST("api/usuarios")
    suspend fun createUser(@Body request: UserRequest): Response<UserResponse>

    @GET("api/usuarios/{id}")
    suspend fun getUser(@Path("id") id: Long): Response<UserResponse>
}

interface ContentsApi {
    @GET("api/contenidos")
    suspend fun getContents(): Response<List<ContentResponse>>
}

interface ActivitiesApi {
    @GET("api/actividades")
    suspend fun getActivities(): Response<List<ActivityResponse>>
}

interface ProgressApi {
    @POST("api/progresos")
    suspend fun saveProgress(@Body request: ProgressRequest): Response<ProgressResponse>

    @GET("api/progresos/estudiante/{studentId}")
    suspend fun getStudentProgress(
        @Path("studentId") studentId: Long
    ): Response<List<ProgressResponse>>
}
