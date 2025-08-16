package com.unistrong.database.dao


import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.unistrong.database.entity.Ntrip
import kotlinx.coroutines.flow.Flow

@Dao
interface NtripDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(ntrip: Ntrip)

    @Query("select * from Ntrip")
    fun getAll(): List<Ntrip>

    @Delete()
    fun deleteAll(ntrip: Ntrip)

    @Update
    fun update(ntrip: Ntrip)

    //使用LiveData关联 Room
    @Query("select * from Ntrip")
    fun getAllNtripList(): LiveData<List<Ntrip>>

    //使用LiveData关联 Room
    @Query("select * from Ntrip where pid = :pid")
    fun getAllNtrip(pid: Int): Flow<Ntrip>

}