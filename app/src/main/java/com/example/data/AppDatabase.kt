package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.model.*

@Database(
    entities = [
        User::class,
        Announcement::class,
        Project::class,
        Event::class,
        LearningResource::class,
        GalleryItem::class,
        Certificate::class,
        AttendanceRecord::class,
        ActivityLog::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun announcementDao(): AnnouncementDao
    abstract fun projectDao(): ProjectDao
    abstract fun eventDao(): EventDao
    abstract fun learningResourceDao(): LearningResourceDao
    abstract fun galleryDao(): GalleryDao
    abstract fun certificateDao(): CertificateDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun activityLogDao(): ActivityLogDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nhmsc_science_club.db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
