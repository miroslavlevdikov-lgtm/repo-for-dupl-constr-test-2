package harmanmartin.consult.logic.di

import harmanmartin.consult.logic.ui.viewmodel.BookingViewModel
import harmanmartin.consult.logic.ui.viewmodel.CheckoutViewModel
import harmanmartin.consult.logic.ui.viewmodel.HRMMLOnboardingVM
import harmanmartin.consult.logic.ui.viewmodel.ServiceDetailsViewModel
import harmanmartin.consult.logic.ui.viewmodel.ServiceViewModel
import harmanmartin.consult.logic.ui.viewmodel.HRMMLSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        HRMMLSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        HRMMLOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        BookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            bookingRepository = get(),
        )
    }
}