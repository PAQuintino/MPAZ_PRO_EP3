package cl.mpazpro.network

data class UserRequest(
    val name: String,
    val role: String
)

data class UserResponse(
    val id: Long,
    val name: String,
    val role: String
)

data class ContentResponse(
    val id: Long,
    val title: String,
    val description: String
)

data class ActivityResponse(
    val id: Long,
    val title: String,
    val subject: String,
    val maxAttempts: Int
)

data class ProgressRequest(
    val studentId: Long,
    val activityId: Long,
    val correctAnswers: Int,
    val totalQuestions: Int
)

data class ProgressResponse(
    val id: Long,
    val studentId: Long,
    val activityId: Long,
    val correctAnswers: Int,
    val totalQuestions: Int
)
