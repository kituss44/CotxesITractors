package com.marcromagueradam.cotxesitractors.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TractorDAO {

    // Consultes
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun afegirTractor(tractor: Tractor)

    // select all
    @Query("SELECT * FROM Tractor ORDER BY year DESC")
    fun obtenirTractors(): LiveData<List<Tractor>>
}