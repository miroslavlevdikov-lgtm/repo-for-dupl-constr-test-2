package harmanmartin.consult.logic

import android.app.Application
import harmanmartin.consult.logic.di.dataModule
import harmanmartin.consult.logic.di.dispatcherModule
import harmanmartin.consult.logic.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class HRMMLApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@MHLApplication)
            modules(appModules)
        }
    }
}
