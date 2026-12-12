package com.phantom.mobilelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val Bg = Color(0xFF070B0A)
private val Panel = Color(0xFF101916)
private val Green = Color(0xFF39F58A)
private val Muted = Color(0xFF8BA69A)
private val Amber = Color(0xFFFFC857)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PhantomApp() }
    }
}

private data class Scenario(
    val title: String,
    val category: String,
    val description: String,
    val steps: List<String>,
    val lesson: String
)

private val scenarios = listOf(
    Scenario(
        "Phishing Awareness", "SOCIAL ENGINEERING",
        "A safe walkthrough of how a deceptive sign-in message tries to create urgency.",
        listOf("Loading fictional message…", "Checking sender identity…", "Inspecting destination domain…", "Looking for urgency and impersonation cues…", "Simulation complete — no credentials were entered."),
        "Verify the sender and domain independently. Never enter credentials after following an unexpected link; open the official app or site yourself."
    ),
    Scenario(
        "Permission Abuse", "APP PRIVACY",
        "Understand why an app may request access that does not match its purpose.",
        listOf("Loading fictional app profile…", "Reviewing camera permission request…", "Reviewing microphone permission request…", "Comparing requested access with app purpose…", "Simulation complete — no device permissions were changed."),
        "Grant only the permissions needed for a feature. Revisit Android Settings → Privacy → Permission manager to review real app access."
    ),
    Scenario(
        "Malware Behavior", "THREAT ANALYSIS",
        "A fictional event trace showing common warning signs of a malicious app.",
        listOf("Loading synthetic event trace…", "Unexpected background activity detected…", "Unusual battery and data usage flagged…", "Unknown installation source noted…", "Simulation complete — no files or processes were touched."),
        "Install apps from trusted sources, keep Android updated, and investigate unexpected battery, data, or permission behavior."
    ),
    Scenario(
        "Network Safety", "NETWORK HYGIENE",
        "Learn how to recognize unsafe network situations without probing any network.",
        listOf("Loading fictional Wi-Fi profile…", "Checking encryption label…", "Reviewing captive-portal warning…", "Evaluating public-network risks…", "Simulation complete — no network traffic was sent."),
        "Prefer trusted networks, avoid sensitive activity on unknown public Wi-Fi, and use HTTPS. This module does not scan or attack networks."
    )
)

@Composable
private fun PhantomApp() {
    var selected by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }
    var step by remember { mutableIntStateOf(0) }
    var logs by remember { mutableStateOf(listOf("[READY] Phantom Mobile Lab initialized", "[INFO] Training mode: local simulation only")) }
    val scenario = scenarios[selected]

    LaunchedEffect(running, selected) {
        if (running) {
            step = 0
            logs = listOf("[START] ${scenario.title}", "[MODE] Synthetic training events only")
            scenario.steps.forEachIndexed { index, line ->
                delay(850)
                step = index + 1
                logs = logs + "[${(index + 1).toString().padStart(2, '0')}] $line"
            }
            logs = logs + "[DONE] Review the lesson below."
            running = false
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Green,
        onBackground = Color(0xFFE7F4ED), onSurface = Color(0xFFE7F4ED)
    )) {
        Column(
            Modifier.fillMaxSize().background(Bg).statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp)
        ) {
            Row(Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(42.dp).background(Color(0xFF10251A), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Shield, contentDescription = null, tint = Green)
                }
                Spacer(Modifier.width(11.dp))
                Column(Modifier.weight(1f)) {
                    Text("PHANTOM", color = Green, fontSize = 19.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text("MOBILE LAB  /  ANDROID TRAINING", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
                }
                Text("V1.0", color = Muted, fontSize = 10.sp, fontFamily = FontFamily.Monospace)
            }

            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(12.dp)).border(1.dp, Color(0xFF1D3529), RoundedCornerShape(12.dp)).padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(8.dp).background(Green, RoundedCornerShape(50)))
                Spacer(Modifier.width(9.dp))
                Text("LAB STATUS: ONLINE", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.weight(1f))
                Text("OFFLINE SIMULATION", color = Muted, fontSize = 9.sp)
            }

            Text("TRAINING MODULES", color = Muted, fontSize = 10.sp, letterSpacing = 1.6.sp, modifier = Modifier.padding(top = 22.dp, bottom = 9.dp))
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                items(scenarios.indices.toList()) { index ->
                    val item = scenarios[index]
                    val active = selected == index
                    Row(
                        Modifier.fillMaxWidth().background(if (active) Color(0xFF13271C) else Panel, RoundedCornerShape(12.dp))
                            .border(1.dp, if (active) Green.copy(alpha = .65f) else Color(0xFF1D3028), RoundedCornerShape(12.dp))
                            .clickable(enabled = !running) { selected = index; step = 0 }
                            .padding(13.dp), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(when(index) { 0 -> Icons.Default.Link; 1 -> Icons.Default.AdminPanelSettings; 2 -> Icons.Default.BugReport; else -> Icons.Default.Wifi }, null, tint = if (active) Green else Muted, modifier = Modifier.size(23.dp))
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, color = Color(0xFFE7F4ED), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text(item.category, color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
                        }
                        if (active) Icon(Icons.Default.CheckCircle, null, tint = Green, modifier = Modifier.size(18.dp))
                    }
                }

                item {
                    Column(Modifier.fillMaxWidth().padding(top = 8.dp).background(Panel, RoundedCornerShape(14.dp)).border(1.dp, Color(0xFF1D3529), RoundedCornerShape(14.dp)).padding(15.dp)) {
                        Text("${scenario.category}  /  SELECTED MODULE", color = Green, fontSize = 9.sp, letterSpacing = 1.sp)
                        Text(scenario.title, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 6.dp))
                        Text(scenario.description, color = Muted, fontSize = 12.sp, lineHeight = 18.sp, modifier = Modifier.padding(top = 6.dp, bottom = 13.dp))
                        Button(
                            onClick = { if (!running) { running = true } },
                            enabled = !running,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF041109), disabledContainerColor = Color(0xFF31523D))
                        ) {
                            Icon(Icons.Default.PlayArrow, null)
                            Spacer(Modifier.width(6.dp))
                            Text(if (running) "SIMULATION RUNNING…" else "RUN SIMULATION", fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                        }
                        if (running || step > 0) {
                            Spacer(Modifier.height(10.dp))
                            LinearProgressIndicator(progress = { step.toFloat() / scenario.steps.size.coerceAtLeast(1) }, modifier = Modifier.fillMaxWidth(), color = Green, trackColor = Color(0xFF26382F))
                        }
                    }
                }

                item {
                    Column(Modifier.fillMaxWidth().background(Color(0xFF050907), RoundedCornerShape(12.dp)).border(1.dp, Color(0xFF1D3529), RoundedCornerShape(12.dp)).padding(13.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Terminal, null, tint = Green, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(7.dp))
                            Text("LIVE TRAINING LOG", color = Green, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                            Spacer(Modifier.weight(1f))
                            Text("${logs.size} EVENTS", color = Muted, fontSize = 9.sp)
                        }
                        Spacer(Modifier.height(10.dp))
                        logs.takeLast(8).forEach { line ->
                            Text(line, color = if (line.contains("DONE") || line.contains("READY")) Green else Color(0xFFB4C9BC), fontSize = 10.sp, fontFamily = FontFamily.Monospace, lineHeight = 16.sp)
                        }
                    }
                }
                item {
                    Column(Modifier.fillMaxWidth().background(Color(0xFF17170F), RoundedCornerShape(12.dp)).border(1.dp, Color(0xFF554821), RoundedCornerShape(12.dp)).padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Lightbulb, null, tint = Amber, modifier = Modifier.size(17.dp))
                            Spacer(Modifier.width(7.dp))
                            Text("SECURITY TAKEAWAY", color = Amber, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        }
                        Text(scenario.lesson, color = Color(0xFFE8E0C8), fontSize = 12.sp, lineHeight = 18.sp, modifier = Modifier.padding(top = 8.dp))
                    }
                }
                item {
                    Text("EDUCATIONAL DEMO ONLY • NO CREDENTIALS • NO NETWORK SCANNING • NO BACKGROUND COLLECTION", color = Muted, fontSize = 8.sp, lineHeight = 13.sp, letterSpacing = .4.sp, modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp))
                }
            }
        }
    }
}
