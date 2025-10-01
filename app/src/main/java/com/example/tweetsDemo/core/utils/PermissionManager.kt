package com.example.tweetsDemo.core.utils

import androidx.compose.runtime.Composable
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun PermissionManager(
    permission: String,
    rationale: String,
    content: @Composable (isGranted: Boolean, launchRequest: () -> Unit) -> Unit
) {
    val permissionState = rememberPermissionState(permission)
    if (permissionState.status.isGranted) {
        content(true) {}
    } else {
        content(false) { permissionState.launchPermissionRequest() }
    }
}