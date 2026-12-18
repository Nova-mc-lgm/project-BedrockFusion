package dev.bedrockfusion

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val MINECRAFT_PACKAGE = "com.mojang.minecraftpe"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val detector = MinecraftInstallDetector(packageManager)
        setContent {
            FusionTheme {
                var installed by remember { mutableStateOf(detector.isInstalled()) }
                var message by remember {
                    mutableStateOf(
                        if (installed) "Minecraft Bedrock was detected."
                        else "Minecraft Bedrock was not detected."
                    )
                }

                FusionHome(
                    minecraftInstalled = installed,
                    statusMessage = message,
                    onRefresh = {
                        installed = detector.isInstalled()
                        message = if (installed) {
                            "Minecraft Bedrock was detected."
                        } else {
                            "Minecraft Bedrock was not detected."
                        }
                    },
                    onLaunch = {
                        try {
                            val launchIntent = packageManager
                                .getLaunchIntentForPackage(MINECRAFT_PACKAGE)
                            if (launchIntent != null) {
                                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                startActivity(launchIntent)
                                message = "Opening Minecraft…"
                            } else {
                                installed = false
                                message = "Minecraft is installed but has no launchable activity."
                            }
                        } catch (_: ActivityNotFoundException) {
                            message = "Could not open Minecraft."
                        } catch (_: SecurityException) {
                            message = "Android blocked the launch request."
                        }
                    }
                )
            }
        }
    }
}

private class MinecraftInstallDetector(
    private val packageManager: PackageManager
) {
    fun isInstalled(): Boolean = try {
        packageManager.getPackageInfo(MINECRAFT_PACKAGE, 0)
        true
    } catch (_: PackageManager.NameNotFoundException) {
        false
    }
}

@Composable
private fun FusionTheme(content: @Composable () -> Unit) {
    val colors = darkColorScheme(
        primary = Color(0xFF9B7BFF),
        secondary = Color(0xFF49DCC5),
        background = Color(0xFF090B12),
        surface = Color(0xFF151927)
    )
    MaterialTheme(colorScheme = colors, content = content)
}

@Composable
private fun FusionHome(
    minecraftInstalled: Boolean,
    statusMessage: String,
    onRefresh: () -> Unit,
    onLaunch: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(18.dp))
            Text(
                text = "BEDROCK FUSION",
                color = Color(0xFFB9A5FF),
                fontSize = 27.sp,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "A modular Bedrock companion client",
                color = Color.LightGray,
                style = MaterialTheme.typography.bodyMedium
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("Minecraft installation", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = statusMessage,
                        color = if (minecraftInstalled) Color(0xFF65D6B3) else Color(0xFFFFC477)
                    )
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onLaunch,
                            enabled = minecraftInstalled
                        ) {
                            Text("Play")
                        }
                        OutlinedButton(onClick = onRefresh) {
                            Text("Refresh")
                        }
                    }
                }
            }

            FeatureCard(
                title = "FPS Monitor",
                description = "Planned: frame-time and performance diagnostics."
            )
            FeatureCard(
                title = "Shader Manager",
                description = "Planned: shader-pack import, inspection and compatibility reports."
            )
            FeatureCard(
                title = "Extensions",
                description = "Planned: documented, permission-checked plugin interfaces."
            )

            Spacer(Modifier.weight(1f))
            Text(
                text = "Prototype 0.1.0 • Launcher only • No game files modified",
                color = Color.Gray,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF111522)
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = Color(0xFF70E0D0))
            Spacer(Modifier.height(5.dp))
            Text(description, style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
        }
    }
}
