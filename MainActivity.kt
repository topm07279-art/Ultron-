package com.seuprojeto.assistente

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.seuprojeto.assistente.ui.AssistantScreen
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AssistantScreen(
                onWipeAssistantData = { wipeAssistantLocalData() },
                onOpenUninstallSettings = { openAppDetailsForRemoval() }
            )
        }
    }

    private fun wipeAssistantLocalData() {
        deleteRecursivelySafe(cacheDir)
        File(filesDir.parentFile, "shared_prefs").let(::deleteRecursivelySafe)
        File(filesDir.parentFile, "databases").let(::deleteRecursivelySafe)
        deleteRecursivelySafe(filesDir)
    }

    private fun deleteRecursivelySafe(target: File?) {
        if (target == null || !target.exists()) return
        target.deleteRecursively()
    }

    private fun openAppDetailsForRemoval() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
        }
        startActivity(intent)
    }
}
