package harmanmartin.consult.logic.di

import androidx.room.Room
import harmanmartin.consult.logic.data.database.HRMMLDatabase
import org.koin.dsl.module

private const val DB_NAME = "hrmml_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = HRMMLDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<HRMMLDatabase>().bookingDao()}

}