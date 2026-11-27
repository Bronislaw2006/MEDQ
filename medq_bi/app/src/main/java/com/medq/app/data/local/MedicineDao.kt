package com.medq.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.medq.app.data.model.DoseStatus
import com.medq.app.data.model.Medicine
import com.medq.app.data.model.MedicineDose
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {
    @Query("SELECT * FROM medicines WHERE patientId = :patientId")
    fun getMedicinesForPatient(patientId: String): Flow<List<Medicine>>

    @Query("SELECT * FROM medicines WHERE id = :id")
    suspend fun getMedicineById(id: String): Medicine?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicine(medicine: Medicine)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicines(medicines: List<Medicine>)

    @Update
    suspend fun updateMedicine(medicine: Medicine)

    @Delete
    suspend fun deleteMedicine(medicine: Medicine)

    @Query("SELECT * FROM medicine_doses WHERE date = :date")
    fun getDosesForDate(date: String): Flow<List<MedicineDose>>

    @Query("SELECT * FROM medicine_doses")
    fun getAllDoses(): Flow<List<MedicineDose>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoses(doses: List<MedicineDose>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDose(dose: MedicineDose)

    @Query("UPDATE medicine_doses SET status = :status WHERE id = :doseId")
    suspend fun updateDoseStatus(doseId: String, status: DoseStatus)

    @Query("UPDATE medicines SET isTakenToday = :taken WHERE id = :medicineId")
    suspend fun setMedicineTakenToday(medicineId: String, taken: Boolean)
}
