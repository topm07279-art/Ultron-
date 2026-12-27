package com.seuprojeto.assistente.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seuprojeto.assistente.core.EmergencyState
import com.seuprojeto.assistente.security.EmergencyPhraseGuard

@Composable
fun AssistantScreen(
    onWipeAssistantData: () -> Unit,
    onOpenUninstallSettings: () -> Unit
) {
    var command by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Sistema ativo e pronto.") }
    var emergencyState by remember { mutableStateOf(EmergencyState.NORMAL) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0D12))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = when (emergencyState) {
                EmergencyState.NORMAL -> "Assistente v0.1"
                EmergencyState.ARMED -> "PROTOCOLO ULTRON — CONFIRMAÇÃO"
                EmergencyState.LOCKED_DOWN -> "SISTEMA DESLIGADO"
            },
            color = if (emergencyState == EmergencyState.NORMAL) Color(0xFF00E5FF) else Color(0xFFFF3D57),
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = status,
            color = Color(0xFFE6EDF3),
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        when (emergencyState) {
            EmergencyState.NORMAL -> {
                OutlinedTextField(
                    value = command,
                    onValueChange = { command = it },
                    label = { Text("Digite um comando") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (EmergencyPhraseGuard.matchesTrigger(command)) {
                            emergencyState = EmergencyState.ARMED
                            status = "Gatilho 'pão de queijo' detectado. Confirmar desligamento e limpeza?"
                        } else {
                            status = "Recebido: $command"
                        }
                        command = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Enviar")
                }
            }

            EmergencyState.ARMED -> {
                Button(
                    onClick = {
                        onWipeAssistantData()
                        emergencyState = EmergencyState.LOCKED_DOWN
                        status = "Dados locais do assistente apagados. Contenção ativa."
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF3D57)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Executar desligamento e limpeza")
                }

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(onClick = {
                    emergencyState = EmergencyState.NORMAL
                    status = "Protocolo cancelado. Sistema ativo."
                }) {
                    Text("Cancelar", color = Color.White)
                }
            }

            EmergencyState.LOCKED_DOWN -> {
                Button(
                    onClick = onOpenUninstallSettings,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF3D57)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Abrir tela para remover o app")
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = {
                        emergencyState = EmergencyState.NORMAL
                        status = "Sistema reiniciado manualmente."
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reativar assistente", color = Color.White)
                }
            }
        }
    }
}
