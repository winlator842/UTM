package com.winlator842.utm.platform.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.winlator842.utm.config.ArchType
import com.winlator842.utm.config.VMConfig

@Composable
fun VMSettingsScreen(
    config: VMConfig,
    onSave: (VMConfig) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(config.name) }
    var memory by remember { mutableStateOf(config.memoryMB.toString()) }
    var cpus by remember { mutableStateOf(config.cpus.toString()) }
    var arch by remember { mutableStateOf(config.architecture) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("编辑虚拟机") }) },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                    Text("取消")
                }
                Button(onClick = {
                    onSave(config.copy(
                        name = name,
                        memoryMB = memory.toIntOrNull() ?: 2048,
                        cpus = cpus.toIntOrNull() ?: 4,
                        architecture = arch
                    ))
                }, modifier = Modifier.weight(1f)) {
                    Text("保存")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("名称") }, modifier = Modifier.fillMaxWidth()
            )

            Text("架构", style = MaterialTheme.typography.labelLarge)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                ArchType.values().forEach { a ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = arch == a, onClick = { arch = a })
                        Text(a.name)
                    }
                }
            }

            OutlinedTextField(
                value = memory, onValueChange = { memory = it },
                label = { Text("内存 (MB)") }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = cpus, onValueChange = { cpus = it },
                label = { Text("CPU 核心数") }, modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
