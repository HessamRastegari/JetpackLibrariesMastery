package com.hr.jetpacklibrariesmastery.worker

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class SyncWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        // Simulate background sync / upload / cleanup
        Thread.sleep(3000)
        return Result.success()
    }
}
