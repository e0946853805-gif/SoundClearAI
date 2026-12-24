package com.soundclear.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B1020)
private val Panel = Color(0xFF171F33)
private val Accent = Color(0xFF63D6C5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SoundClearScreen() }
    }
}

@Composable
fun SoundClearScreen() {
    var audioEnabled by remember { mutableStateOf(false) }
    var subtitleEnabled by remember { mutableStateOf(false) }
    var musicReduction by remember { mutableFloatStateOf(45f) }
    var voiceBoost by remember { mutableFloatStateOf(55f) }
    var sourceLanguage by remember { mutableStateOf("ตรวจจับอัตโนมัติ") }
    var targetLanguage by remember { mutableStateOf("ไทย") }
    var subtitleMode by remember { mutableStateOf("สองภาษา") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Accent,
        background = Bg,
        surface = Panel
    )) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Bg)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("SoundClear AI", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("AUDIO & SUBTITLE ASSISTANT", color = Accent, fontSize = 11.sp)

            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("ระบบลดเสียงเพลง", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Switch(checked = audioEnabled, onCheckedChange = { audioEnabled = it })
                    }
                    Text("ลดเสียงเพลงประกอบ", color = Color.LightGray)
                    Slider(value = musicReduction, onValueChange = { musicReduction = it }, enabled = audioEnabled)
                    Text("เพิ่มความชัดเสียงพูด", color = Color.LightGray)
                    Slider(value = voiceBoost, onValueChange = { voiceBoost = it }, enabled = audioEnabled)
                    Text(
                        if (audioEnabled) "สถานะ: เปิดการควบคุม (ยังไม่ได้เชื่อมระบบประมวลผลเสียง)"
                        else "สถานะ: ปิด",
                        color = if (audioEnabled) Accent else Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("AI แปลคำบรรยาย", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Switch(checked = subtitleEnabled, onCheckedChange = { subtitleEnabled = it })
                    }
                    Text("ภาษาต้นฉบับ", color = Color.LightGray)
                    LanguageMenu(sourceLanguage, listOf("ตรวจจับอัตโนมัติ", "ญี่ปุ่น", "อังกฤษ", "เกาหลี", "จีน", "ฝรั่งเศส", "สเปน", "เยอรมัน")) { sourceLanguage = it }
                    Text("แปลเป็น", color = Color.LightGray)
                    LanguageMenu(targetLanguage, listOf("ไทย", "อังกฤษ", "ญี่ปุ่น", "เกาหลี", "จีน")) { targetLanguage = it }
                    Text("รูปแบบซับ", color = Color.LightGray)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("ต้นฉบับ", "แปลภาษา", "สองภาษา").forEach { option ->
                            FilterChip(
                                selected = subtitleMode == option,
                                onClick = { subtitleMode = option },
                                label = { Text(option) }
                            )
                        }
                    }
                    Text(
                        if (subtitleEnabled) "สถานะ: เปิดการตั้งค่าแปลซับ (ยังไม่ได้เชื่อมระบบอ่าน/แปลซับ)"
                        else "สถานะ: ปิด",
                        color = if (subtitleEnabled) Accent else Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF202B43)), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("หมายเหตุการใช้งาน", color = Color.White, fontWeight = FontWeight.Bold)
                    Text(
                        "แอปต้นทางต้องอนุญาตให้จับเสียงหรือเข้าถึงคำบรรยายได้ บางบริการ เช่น แอปสตรีมมิงที่มี DRM อาจป้องกันการจับเสียง/ซับ ฟังก์ชัน AI ยังต้องพัฒนาและเชื่อมต่อเพิ่มเติม",
                        color = Color(0xFFCAD3E3),
                        fontSize = 13.sp
                    )
                }
            }
            Text("Prototype UI • Version 0.1.0", color = Color.Gray, fontSize = 11.sp)
        }
    }
}

@Composable
fun LanguageMenu(value: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text(value, modifier = Modifier.weight(1f))
            Text("⌄")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = { onSelect(option); expanded = false }
                )
            }
        }
    }
}
