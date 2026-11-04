package cl.mpazpro.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ResultDao {
    @Insert
    suspend fun insert(result: ResultEntity)

    @Query("SELECT * FROM results ORDER BY completedAt DESC")
    fun observeAll(): Flow<List<ResultEntity>>

    @Query("SELECT COUNT(*) FROM results WHERE lessonId = :lessonId")
    suspend fun countAttempts(lessonId: String): Int
}
