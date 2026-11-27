package com.medq.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.medq.app.data.model.DiagnosticCenter
import com.medq.app.data.model.DiagnosticTest
import kotlinx.coroutines.flow.Flow

@Dao
interface DiagnosticDao {
    @Query("SELECT * FROM diagnostic_centers")
    fun getAllCenters(): Flow<List<DiagnosticCenter>>

    @Query("SELECT * FROM diagnostic_centers")
    suspend fun getAllCentersList(): List<DiagnosticCenter>

    @Query("SELECT * FROM diagnostic_centers WHERE id = :id")
    suspend fun getCenterById(id: String): DiagnosticCenter?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCenters(centers: List<DiagnosticCenter>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCenter(center: DiagnosticCenter)

    @Query("SELECT * FROM diagnostic_tests")
    fun getAllTests(): Flow<List<DiagnosticTest>>

    @Query("SELECT * FROM diagnostic_tests WHERE centerId = :centerId")
    fun getTestsForCenter(centerId: String): Flow<List<DiagnosticTest>>

    @Query("SELECT * FROM diagnostic_tests WHERE id = :id")
    suspend fun getTestById(id: String): DiagnosticTest?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTests(tests: List<DiagnosticTest>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTest(test: DiagnosticTest)

    @Update
    suspend fun updateTest(test: DiagnosticTest)

    @Delete
    suspend fun deleteTest(test: DiagnosticTest)
}
