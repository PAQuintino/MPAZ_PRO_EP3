package cl.mpazpro.data.repository

import cl.mpazpro.data.local.ResultDao
import cl.mpazpro.data.local.ResultEntity
import kotlinx.coroutines.flow.Flow

class ResultRepository(private val dao: ResultDao) {
    fun observeResults(): Flow<List<ResultEntity>> = dao.observeAll()
    suspend fun saveResult(result: ResultEntity) = dao.insert(result)
    suspend fun countAttempts(lessonId: String): Int = dao.countAttempts(lessonId)
}
