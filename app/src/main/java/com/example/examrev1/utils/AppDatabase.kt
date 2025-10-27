package com.example.examrev1.utils

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.examrev1.components.Matches
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "matches")
data class MatchEntity(
    @PrimaryKey val id: Int,
    val team1: String,
    val team2: String,
    val imageteam1: Int,
    val imageteam2: Int,
    val date: String,
    val time: String
) {
    companion object {
        fun fromMatch(match: Matches) = MatchEntity(
            id = match.id,
            team1 = match.team1,
            team2 = match.team2,
            imageteam1 = match.imageteam1,
            imageteam2 = match.imageteam2,
            date = match.date,
            time = match.time
        )
    }

    // Convert MatchEntity back to Matches for display
    fun toMatches() = Matches(
        id = id,
        team1 = team1,
        team2 = team2,
        imageteam1 = imageteam1,
        imageteam2 = imageteam2,
        date = date,
        time = time,
        isBookmarked = true
    )
}

@Dao
interface MatchDao {
    @Query("SELECT * FROM matches")
    fun getAll(): Flow<List<MatchEntity>> // Flow for live data

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(match: MatchEntity)

    @Delete
    suspend fun delete(match: MatchEntity)

    @Query("SELECT * FROM matches WHERE id = :matchId")
    suspend fun getById(matchId: Int): MatchEntity?

    @Query("DELETE FROM matches WHERE id = :matchId")
    suspend fun deleteById(matchId: Int)
}

@Database(entities = [MatchEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun matchDao(): MatchDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nfl-db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}