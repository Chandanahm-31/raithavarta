package com.raithavarta.database

import androidx.room.*
import com.raithavarta.model.FarmingTip
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmingTipDao {
    @Query("SELECT * FROM farming_tips ORDER BY id ASC")
    fun getAllTips(): Flow<List<FarmingTip>>

    @Query("SELECT * FROM farming_tips WHERE category = :category ORDER BY id ASC")
    fun getTipsByCategory(category: String): Flow<List<FarmingTip>>

    @Query("SELECT * FROM farming_tips WHERE isFavorite = 1 ORDER BY id ASC")
    fun getFavoriteTips(): Flow<List<FarmingTip>>

    @Query("SELECT * FROM farming_tips WHERE tipTitle LIKE '%' || :query || '%' OR cropName LIKE '%' || :query || '%'")
    fun searchTips(query: String): Flow<List<FarmingTip>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tips: List<FarmingTip>)

    @Update
    suspend fun update(tip: FarmingTip)

    @Query("UPDATE farming_tips SET isFavorite = :isFavorite WHERE id = :tipId")
    suspend fun updateFavorite(tipId: Int, isFavorite: Boolean)

    @Query("SELECT COUNT(*) FROM farming_tips")
    suspend fun getCount(): Int
}