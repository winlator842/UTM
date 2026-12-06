package com.winlator842.utm.platform.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.winlator842.utm.config.VMConfig
import com.winlator842.utm.services.VMState
import com.winlator842.utm.services.UTMVirtualMachineViewModel

@Composable
fun VMListScreen(
    vms: List<Pair<VMConfig, UTMVirtualMachineViewModel>>,
    onVMClick: (Int) -> Unit,
    onCreateNew: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("UTM Android") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreateNew) { Text("+") }
        }
    ) { padding ->
        if (vms.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("没有虚拟机，点 + 创建")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(vms.size) { index ->
                    val (config, vmVM) = vms[index]
                    VMListItem(config, vmVM.state.value) { onVMClick(index) }
                }
            }
        }
    }
}

@Composable
fun VMListItem(config: VMConfig, state: VMState, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (state) {
                    VMState.RUNNING -> MaterialIcons.Default.PlayCircle
                    VMState.PAUSED -> MaterialIcons.Default.PauseCircle
                    else -> MaterialIcons.Default.StopCircle
                },
                contentDescription = null
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = config.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${config.architecture.name} | ${config.memoryMB}MB | ${config.cpus} CPU",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(
                text = when (state) {
                    VMState.RUNNING -> "运行中"
                    VMState.PAUSED -> "已暂停"
                    VMState.STARTING -> "启动中"
                    VMState.ERROR -> "错误"
                    else -> "已停止"
                },
                color = when (state) {
                    VMState.RUNNING -> MaterialTheme.colorScheme.primary
                    VMState.ERROR -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
