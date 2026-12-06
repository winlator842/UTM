package com.winlator842.utm.platform.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.winlator842.utm.services.VMState
import kotlinx.coroutines.delay

@Composable
fun VMVncScreen(
    vncHost: String,
    vncPort: Int,
    state: VMState,
    onStop: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("VNC: $vncHost:$vncPort") },
                actions = {
                    IconButton(onClick = onStop) {
                        Icon(
                            imageVector = MaterialIcons.Default.Stop,
                            contentDescription = "停止"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Black)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = { /* TODO: 发送触摸坐标到 VNC */ },
                        onLongPress = { /* TODO: 发送右键/中键事件 */ }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                VMState.RUNNING -> {
                    // TODO: 接入真实 VNC 客户端渲染帧
                    // 这里先用占位，后续接 libvncclient JNI 或 WebSocket VNC
                    CircularProgressIndicator(color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text("正在连接 $vncHost:$vncPort ...", color = Color.White)
                }
                VMState.PAUSED -> Text("已暂停", color = Color.White)
                VMState.ERROR -> Text("连接失败", color = Color.Red)
                else -> Text("未启动", color = Color.Gray)
            }
        }
    }
}
