package com.winlator842.utm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.winlator842.utm.platform.ui.VMListScreen
import com.winlator842.utm.config.VMConfig
import com.winlator842.utm.services.UTMVirtualMachineViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val demoVMs = listOf(
                VMConfig(name = "Win11 ARM") to UTMVirtualMachineViewModel(),
                VMConfig(name = "Ubuntu Server") to UTMVirtualMachineViewModel(),
            )

            VMListScreen(
                vms = demoVMs,
                onVMClick = { /* TODO: 跳转设置或 VNC */ },
                onCreateNew = { /* TODO: 创建新 VM */ }
            )
        }
    }
}
