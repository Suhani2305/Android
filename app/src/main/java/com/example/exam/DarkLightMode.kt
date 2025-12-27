package com.example.exam

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ThemeToggleScreen() {
    var isDark by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isProfileVisible by remember { mutableStateOf(false) }

    // Girly Palette
    val softPink = Color(0xFFFFD1DC)
    val deepPink = Color(0xFFFF69B4)
    val hotPink = Color(0xFFFF1493)
    val cosmicPurple = Color(0xFF2D1B4E)
    val darkNight = Color(0xFF121212)

    val colorscheme = if (isDark) {
        darkColorScheme(
            primary = hotPink,
            onPrimary = Color.White,
            surface = Color(0xFF1E1E1E),
            onSurface = Color.White
        )
    } else {
        lightColorScheme(
            primary = deepPink,
            onPrimary = Color.White,
            background = softPink,
            onBackground = Color.White,
            surface = Color.White.copy(alpha = 0.95f),
            onSurface = hotPink
        )
    }

    MaterialTheme(colorScheme = colorscheme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        if (isDark) listOf(cosmicPurple, Color.Black)
                        else listOf(softPink, Color(0xFFFCE4EC))
                    )
                )
        ) {
            // Floating Hearts in Background
            repeat(15) { index ->
                FloatingHeart(
                    index = index,
                    color = if (isDark) hotPink.copy(alpha = 0.4f) else deepPink.copy(alpha = 0.3f)
                )
            }

            AnimatedContent(
                targetState = isProfileVisible,
                transitionSpec = {
                    (fadeIn() + scaleIn()).togetherWith(fadeOut() + scaleOut())
                },
                label = "navAnim"
            ) { showProfile ->
                if (showProfile) {
                    ProfileScreen(
                        name = name,
                        email = email,
                        password = password,
                        isDark = isDark,
                        onBack = { isProfileVisible = false }
                    )
                } else {
                    LoginForm(
                        isDark = isDark,
                        name = name,
                        onNameChange = { name = it },
                        email = email,
                        onEmailChange = { email = it },
                        password = password,
                        onPasswordChange = { password = it },
                        onModeToggle = { isDark = it },
                        onSparkleClick = { isProfileVisible = true }
                    )
                }
            }
        }
    }
}

@Composable
fun LoginForm(
    isDark: Boolean,
    name: String,
    onNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    onModeToggle: (Boolean) -> Unit,
    onSparkleClick: () -> Unit
) {
    val hotPink = Color(0xFFFF1493)
    val deepPink = Color(0xFFFF69B4)
    val cosmicPurple = Color(0xFF2D1B4E)

    val scale by animateFloatAsState(
        targetValue = if (isDark) 1.05f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Animated Header
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (isDark) "🌌 Mystic Queen 🌌" else "💖 Barbie World 💖",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp,
                    fontSize = 32.sp
                ),
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (isDark) "Diamonds in the dark" else "Stay sweet & fabulous",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.8f)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Mode Switcher
        Card(
            shape = RoundedCornerShape(50),
            colors = CardDefaults.cardColors(
                containerColor = if (isDark) Color.White.copy(alpha = 0.1f) else Color.White.copy(alpha = 0.5f)
            )
        ) {
            Switch(
                checked = isDark,
                onCheckedChange = onModeToggle,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = hotPink,
                    checkedTrackColor = hotPink.copy(alpha = 0.3f),
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color.White.copy(alpha = 0.3f)
                )
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .scale(scale),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isDark) Color(0xFF1A1A1A).copy(alpha = 0.8f) else Color.White.copy(alpha = 0.9f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 20.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GirlyTextField(value = name, onValueChange = onNameChange, label = "Goddess Name", icon = Icons.Default.Person, isDark = isDark)
                Spacer(modifier = Modifier.height(20.dp))
                GirlyTextField(value = email, onValueChange = onEmailChange, label = "Royal Email", icon = Icons.Default.Email, isDark = isDark)
                Spacer(modifier = Modifier.height(20.dp))
                GirlyTextField(value = password, onValueChange = onPasswordChange, label = "Secret Key", icon = Icons.Default.Lock, isDark = isDark)
                
                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onSparkleClick,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues()
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize().background(
                            Brush.horizontalGradient(if (isDark) listOf(hotPink, cosmicPurple) else listOf(deepPink, hotPink))
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Sparkle Now ✨", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    name: String,
    email: String,
    password: String,
    isDark: Boolean,
    onBack: () -> Unit
) {
    val hotPink = Color(0xFFFF1493)
    val deepPink = Color(0xFFFF69B4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Profile Image (Girly Circle with img_3)
        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .background(Brush.sweepGradient(listOf(hotPink, deepPink, Color.White, hotPink)))
                .border(4.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_3),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Hello, Queen $name! 👑",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Info Cards
        ProfileInfoCard(label = "Royal Email", value = email, icon = Icons.Default.Email, isDark = isDark)
        Spacer(modifier = Modifier.height(16.dp))
        ProfileInfoCard(label = "Secret Key", value = "••••••••", icon = Icons.Default.Lock, isDark = isDark)

        Spacer(modifier = Modifier.height(40.dp))

        // Pyaari Pyaari Bateein Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isDark) Color.White.copy(alpha = 0.1f) else Color.White.copy(alpha = 0.2f)
            )
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Star, contentDescription = null, tint = Color.Yellow, modifier = Modifier.size(30.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Aap kitni pyaari ho! ✨\nAlways remember that you are special, unique, and destined for greatness. Keep shining like the diamond you are! 💖",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Made with Love 💖", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
    }
}

@Composable
fun ProfileInfoCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, isDark: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF2A2A2A) else Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFFFF1493), modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = label, fontSize = 12.sp, color = if (isDark) Color.Gray else Color.DarkGray)
                Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = if (isDark) Color.White else Color.Black)
            }
        }
    }
}

@Composable
fun FloatingHeart(index: Int, color: Color) {
    val infiniteTransition = rememberInfiniteTransition(label = "heartAnim")
    val xOffset = remember { (10..400).random().dp }
    val duration = remember { (4000..8000).random() }
    val delay = remember { (0..3000).random() }

    val yPos by infiniteTransition.animateFloat(
        initialValue = 1200f,
        targetValue = -300f,
        animationSpec = infiniteRepeatable(
            animation = tween(duration, delayMillis = delay, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "yPos"
    )

    val alpha by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(duration / 2, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Icon(
        imageVector = Icons.Default.Favorite,
        contentDescription = null,
        tint = color,
        modifier = Modifier
            .offset(x = xOffset, y = yPos.dp)
            .size((15..45).random().dp)
            .alpha(alpha)
    )
}

@Composable
fun GirlyTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isDark: Boolean
) {
    val hotPink = Color(0xFFFF1493)
    val lightPink = Color(0xFFFFB6C1)

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        leadingIcon = { Icon(imageVector = icon, contentDescription = null, tint = if (isDark) lightPink else hotPink) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = hotPink,
            unfocusedBorderColor = if (isDark) Color.DarkGray else lightPink.copy(alpha = 0.5f),
            focusedLabelColor = hotPink,
            unfocusedLabelColor = if (isDark) Color.Gray else hotPink.copy(alpha = 0.7f),
            cursorColor = hotPink,
            focusedTextColor = if (isDark) Color.White else Color.Black,
            unfocusedTextColor = if (isDark) Color.White else Color.Black,
            focusedContainerColor = if (isDark) Color.Black.copy(alpha = 0.3f) else Color.White.copy(alpha = 0.5f),
            unfocusedContainerColor = if (isDark) Color.Black.copy(alpha = 0.1f) else Color.Transparent
        ),
        singleLine = true
    )
}
