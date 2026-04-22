package harmanmartin.consult.logic.di

import harmanmartin.consult.logic.data.repository.BookingRepository
import harmanmartin.consult.logic.data.repository.HRMMLOnboardingRepo
import harmanmartin.consult.logic.data.repository.ServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        HRMMLOnboardingRepo(
            hrmmlOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ServiceRepository() }

    single{
        BookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}