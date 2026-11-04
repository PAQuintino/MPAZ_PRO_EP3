package cl.mpazpro.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "results")
data class ResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: String,
    val subjectTitle: String,
    val lessonId: String,
    val lessonTitle: String,
    val correctAnswers: Int,
    val totalQuestions: Int = 1,
    val completedAt: Long = System.currentTimeMillis()
)
