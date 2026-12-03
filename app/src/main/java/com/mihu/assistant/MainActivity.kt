package com.mihu.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF080B14)
private val Panel = Color(0xFF121827)
private val Cyan = Color(0xFF63E6F5)
private val Violet = Color(0xFF9B8CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MihuApp() }
    }
}

@Composable
private fun MihuApp() {
    var input by remember { mutableStateOf("") }
    var floating by remember { mutableStateOf(false) }
    var voice by remember { mutableStateOf(false) }
    val messages = remember { mutableStateListOf("হাই! আমি মিহু। কী নিয়ে কথা বলতে চাও?" ) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF11182B), Ink, Color(0xFF090D18)))
            ).padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(24.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(46.dp).background(Brush.linearGradient(listOf(Cyan, Violet)), CircleShape), contentAlignment = Alignment.Center) {
                    Text("M", color = Ink, fontSize = 24.sp, fontWeight = FontWeight.Black)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("MIHU", fontSize = 22.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("YOUR PERSONAL AI COMPANION", color = Cyan, fontSize = 9.sp, letterSpacing = 1.4.sp)
                }
                Surface(color = Color(0xFF15313A), shape = RoundedCornerShape(20.dp)) {
                    Text("● READY", Modifier.padding(horizontal = 11.dp, vertical = 7.dp), color = Cyan, fontSize = 10.sp)
                }
            }
            Spacer(Modifier.height(26.dp))
            Text("তোমার দিনটা কেমন যাচ্ছে?", fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
            Text("আমি শুনছি। এখান থেকেই শুরু করি।", color = Color(0xFF9AA8BC), fontSize = 13.sp)
            Spacer(Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FeatureChip("CHAT", true)
                FeatureChip("VOICE", voice) { voice = !voice }
                FeatureChip("FLOATING", floating) { floating = !floating }
            }
            Spacer(Modifier.height(18.dp))
            Surface(Modifier.weight(1f).fillMaxWidth(), color = Panel.copy(alpha = .92f), shape = RoundedCornerShape(24.dp)) {
                LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Text("CONVERSATION", color = Violet, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                    }
                    items(messages) { message ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                            Surface(color = Color(0xFF202B40), shape = RoundedCornerShape(4.dp, 18.dp, 18.dp, 18.dp)) {
                                Text(message, Modifier.padding(14.dp), color = Color(0xFFE7EDF7), fontSize = 14.sp)
                            }
                        }
                    }
                    item {
                        Text("Gemini সংযোগ ও স্থায়ী মেমোরি সেটআপ সম্পন্ন হলে এখানে AI উত্তর আসবে।", color = Color(0xFF8492A8), fontSize = 11.sp)
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input, onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("মিহুকে কিছু বলো…", color = Color(0xFF75839A)) },
                    shape = RoundedCornerShape(18.dp), singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan, unfocusedBorderColor = Color(0xFF344158),
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White
                    )
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { if (input.isNotBlank()) { messages.add(input.trim()); input = "" } },
                    shape = RoundedCornerShape(16.dp), contentPadding = PaddingValues(15.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Cyan, contentColor = Ink)
                ) { Text("➤", fontSize = 18.sp) }
            }
            Spacer(Modifier.height(10.dp))
            Text("প্রাথমিক UI • Gemini API এখনো সংযুক্ত নয়", Modifier.align(Alignment.CenterHorizontally), color = Color(0xFF65738A), fontSize = 10.sp)
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FeatureChip(label: String, active: Boolean, onClick: () -> Unit = {}) {
    Surface(onClick = onClick, color = if (active) Color(0xFF17343D) else Panel,
        shape = RoundedCornerShape(30.dp), border = androidx.compose.foundation.BorderStroke(1.dp, if (active) Cyan.copy(alpha = .6f) else Color(0xFF29364B))) {
        Text(label, Modifier.padding(horizontal = 14.dp, vertical = 9.dp), color = if (active) Cyan else Color(0xFF9AA8BC), fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}
