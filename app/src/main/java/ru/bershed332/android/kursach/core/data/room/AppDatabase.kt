package ru.bershed332.android.kursach.core.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.bershed332.android.kursach.core.data.room.dao.VacancyDao
import ru.bershed332.android.kursach.core.data.room.entity.VacancyEntity

@Database(
    entities = [VacancyEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract val vacancyDao: VacancyDao
}
