package com.medq.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.medq.app.data.model.Department
import com.medq.app.data.model.StaffMember
import kotlinx.coroutines.flow.Flow

@Dao
interface HospitalAdminDao {
    @Query("SELECT * FROM departments")
    fun getAllDepartments(): Flow<List<Department>>

    @Query("SELECT * FROM departments WHERE id = :id")
    suspend fun getDepartmentById(id: String): Department?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDepartments(departments: List<Department>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDepartment(department: Department)

    @Update
    suspend fun updateDepartment(department: Department)

    @Delete
    suspend fun deleteDepartment(department: Department)

    @Query("SELECT * FROM staff_members")
    fun getAllStaff(): Flow<List<StaffMember>>

    @Query("SELECT * FROM staff_members WHERE id = :id")
    suspend fun getStaffById(id: String): StaffMember?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStaffMembers(staff: List<StaffMember>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStaff(member: StaffMember)

    @Update
    suspend fun updateStaff(member: StaffMember)

    @Delete
    suspend fun deleteStaff(member: StaffMember)
}
