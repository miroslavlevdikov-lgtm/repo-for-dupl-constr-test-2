package harmanmartin.consult.logic.di

import harmanmartin.consult.logic.data.datastore.HRMMLOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { HRMMLOnboardingPrefs(androidContext()) }
}