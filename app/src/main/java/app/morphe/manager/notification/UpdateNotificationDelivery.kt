/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-manager
 */

package app.morphe.manager.notification

import android.app.Application
import app.morphe.manager.domain.manager.PreferencesManager
import app.morphe.manager.worker.UpdateCheckWorker

/**
 * Delivers local update checks through WorkManager.
 */
class UpdateNotificationDelivery(
    private val app: Application,
    private val prefs: PreferencesManager
) {
    val hasGms: Boolean = false

    /** Schedules or cancels the local background update worker from saved preferences. */
    suspend fun sync() {
        val enabled = prefs.backgroundUpdateNotifications.get()
        if (enabled) {
            UpdateCheckWorker.schedule(app, prefs.updateCheckInterval.get())
        } else {
            UpdateCheckWorker.cancel(app)
        }
    }

}
