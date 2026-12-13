package com.amma.tailoring.utils

import android.content.Context
import android.net.Uri
import java.io.FileOutputStream

object BackupUtils {
    fun backupDatabase(context: Context, destination: Uri): Boolean = try {
        com.amma.tailoring.data.database.AppDatabase.closeDatabase()
        context.contentResolver.openOutputStream(destination)?.use { output ->
            context.getDatabasePath(com.amma.tailoring.data.database.AppDatabase.DATABASE_NAME).inputStream().use { input -> input.copyTo(output) }
        }
        com.amma.tailoring.data.database.AppDatabase.getDatabase(context)
        true
    } catch (_: Exception) { false }

    fun restoreDatabase(context: Context, source: Uri): Boolean = try {
        com.amma.tailoring.data.database.AppDatabase.closeDatabase()
        val dbFile = context.getDatabasePath(com.amma.tailoring.data.database.AppDatabase.DATABASE_NAME)
        context.contentResolver.openInputStream(source)?.use { input ->
            FileOutputStream(dbFile).use { output -> input.copyTo(output) }
        }
        com.amma.tailoring.data.database.AppDatabase.getDatabase(context)
        true
    } catch (_: Exception) { false }
}
