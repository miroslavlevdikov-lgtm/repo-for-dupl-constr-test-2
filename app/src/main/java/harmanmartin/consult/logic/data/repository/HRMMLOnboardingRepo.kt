package harmanmartin.consult.logic.data.repository

import harmanmartin.consult.logic.data.datastore.HRMMLOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class HRMMLOnboardingRepo(
    private val hrmmlOnboardingStoreManager: HRMMLOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return hrmmlOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            hrmmlOnboardingStoreManager.setOnboardedState(state)
        }
    }
}