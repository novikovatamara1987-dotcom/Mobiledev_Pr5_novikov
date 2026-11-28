package com.example.sportlife

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.SportsBasketball
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sportlife.ui.theme.SportLifeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SportLifeTheme { SportLifeApp() } }
    }
}

private data class SportMessage(
    val author: String,
    val time: String,
    val body: String,
    val details: String,
    val tag: String
)

private val sampleMessages = listOf(
    SportMessage("Алексей Морозов", "09:15", "Утренняя пробежка — отличный старт дня!", "Сегодня пробежал 5 км в спокойном темпе. Главное — регулярность, правильная разминка и постепенное увеличение нагрузки. Кто присоединится к следующей тренировке?", "БЕГ"),
    SportMessage("Мария Волкова", "08:42", "Поделитесь упражнениями для спины", "После долгой работы за компьютером полезно уделить время мягкой разминке. Я начинаю с круговых движений плечами, сведения лопаток и лёгкой растяжки. Выполняйте упражнения без резкой боли.", "СОВЕТЫ"),
    SportMessage("Денис Крылов", "Вчера", "Наша команда готова к матчу!", "В субботу встречаемся на площадке в 10:00. Возьмите воду, удобную обувь и хорошее настроение. После игры обсудим результаты и план следующей тренировки.", "КОМАНДА"),
    SportMessage("Екатерина Смирнова", "Вчера", "Маленькие цели приводят к большим результатам", "На этой неделе поставила себе цель заниматься три раза. Отмечаю каждую тренировку и стараюсь не сравнивать свой прогресс с чужим. Важно двигаться в собственном темпе.", "МОТИВАЦИЯ"),
    SportMessage("Илья Петров", "Пн", "Восстановление — часть тренировки", "Сон, вода и дни отдыха помогают организму адаптироваться к нагрузке. Не забывайте прислушиваться к своему самочувствию и чередовать интенсивные занятия с восстановлением.", "ЗДОРОВЬЕ")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportLifeApp() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(34.dp).clip(RoundedCornerShape(11.dp)).background(MaterialTheme.colorScheme.primary), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary, modifier = Modifier.size(21.dp))
                        }
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("SPORTLIFE", fontWeight = FontWeight.Black, letterSpacing = 1.5.sp, fontSize = 18.sp)
                            Text("СООБЩЕСТВО АКТИВНЫХ", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, letterSpacing = 1.sp)
                        }
                    }
                },
                actions = {
                    Icon(Icons.Default.NotificationsNone, contentDescription = "Уведомления", modifier = Modifier.padding(horizontal = 16.dp), tint = MaterialTheme.colorScheme.onSurface)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        BoxWithConstraints(Modifier.fillMaxSize().padding(innerPadding)) {
            val tablet = maxWidth >= 600.dp
            if (tablet) {
                Row(Modifier.fillMaxSize().padding(horizontal = 28.dp, vertical = 18.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Column(Modifier.weight(0.85f)) {
                        WelcomePanel()
                        Spacer(Modifier.height(16.dp))
                        StatsPanel()
                        Spacer(Modifier.height(16.dp))
                        Text("НАВИГАЦИЯ", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        NavigationTile("Лента сообщества", "Обсуждения и советы", Icons.Default.Forum)
                        NavigationTile("Тренировки", "Планы и достижения", Icons.Default.SportsBasketball)
                    }
                    Column(Modifier.weight(1.35f)) {
                        FeedHeading()
                        MessageFeed(Modifier.weight(1f))
                    }
                }
            } else {
                Column(Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
                    WelcomePanel()
                    Spacer(Modifier.height(14.dp))
                    StatsPanel()
                    Spacer(Modifier.height(20.dp))
                    FeedHeading()
                    MessageFeed(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun WelcomePanel() {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("ТВОЙ РИТМ. ТВОИ ПРАВИЛА.", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = .78f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Spacer(Modifier.height(7.dp))
                Text("Двигайся\nк своей цели", color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, lineHeight = 34.sp)
                Spacer(Modifier.height(8.dp))
                Text("Общайся, делись опытом и вдохновляйся", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = .85f), style = MaterialTheme.typography.bodySmall)
            }
            Box(Modifier.size(76.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondary), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondary, modifier = Modifier.size(40.dp))
            }
        }
    }
}

@Composable
private fun StatsPanel() {
    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(vertical = 16.dp, horizontal = 10.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            StatItem("1 240", "УЧАСТНИКОВ")
            Divider(Modifier.height(38.dp).width(1.dp), color = MaterialTheme.colorScheme.outlineVariant)
            StatItem("86", "ТРЕНИРОВОК")
            Divider(Modifier.height(38.dp).width(1.dp), color = MaterialTheme.colorScheme.outlineVariant)
            StatItem("24/7", "ПОДДЕРЖКА")
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp, letterSpacing = .5.sp)
    }
}

@Composable
private fun FeedHeading() {
    Row(Modifier.fillMaxWidth().padding(bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("Лента сообщества", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Идеи, опыт и поддержка", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(50)) {
            Text("НОВОЕ", modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), color = MaterialTheme.colorScheme.onSecondaryContainer, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun MessageFeed(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 22.dp)) {
        items(sampleMessages) { message -> MessageCard(message) }
    }
}

@Composable
private fun MessageCard(message: SportMessage) {
    var expanded by remember { mutableStateOf(false) }
    val background by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        label = "messageBackground"
    )
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = background),
        elevation = CardDefaults.cardElevation(defaultElevation = if (expanded) 2.dp else 1.dp)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
            Image(
                painter = painterResource(R.drawable.avatar_runner),
                contentDescription = "Аватар участника ${message.author}",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(48.dp).clip(CircleShape)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(message.author, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text(message.time, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(7.dp))
                Text(message.body, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(9.dp))
                if (expanded) {
                    Text(message.details, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(10.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(7.dp)) {
                        Text(message.tag, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.weight(1f))
                    Text(if (expanded) "Свернуть" else "Читать далее", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun NavigationTile(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(Modifier.fillMaxWidth().padding(vertical = 5.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(26.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true, name = "Телефон — светлая тема")
@Composable
private fun SportLifePreview() { SportLifeTheme(darkTheme = false) { SportLifeApp() } }

@Preview(showBackground = true, name = "Телефон — тёмная тема", uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun SportLifeDarkPreview() { SportLifeTheme(darkTheme = true) { SportLifeApp() } }
