package cl.mpazpro.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitProvider {
    private val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logger)
        .build()

    private fun retrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val users: UsersApi = retrofit(ApiConfig.USERS_URL).create(UsersApi::class.java)
    val contents: ContentsApi = retrofit(ApiConfig.CONTENT_URL).create(ContentsApi::class.java)
    val activities: ActivitiesApi = retrofit(ApiConfig.ACTIVITIES_URL).create(ActivitiesApi::class.java)
    val progress: ProgressApi = retrofit(ApiConfig.PROGRESS_URL).create(ProgressApi::class.java)
}
