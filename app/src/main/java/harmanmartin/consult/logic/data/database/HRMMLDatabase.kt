package harmanmartin.consult.logic.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import harmanmartin.consult.logic.data.dao.BookingDao
import harmanmartin.consult.logic.data.database.converter.Converters
import harmanmartin.consult.logic.data.entity.BookingEntity

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class HRMMLDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

