package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.data.local.SavedRecommendation
import com.example.ui.components.ClayButton
import com.example.ui.components.ClayCard
import com.example.ui.theme.*
import com.example.ui.viewmodels.StyleViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LandingScreen(
    viewModel: StyleViewModel,
    onNavigateToAnalysis: () -> Unit,
    onNavigateToResults: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val savedHistory by viewModel.savedRecommendations.collectAsState()

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundNight)
    ) {
        // Decorative glowing background elements
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.TopEnd)
                .offset(x = 100.dp, y = (-80).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(ClayLavender.copy(alpha = 0.15f), Color.Transparent)
                    )
                )
        )
        Box(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-80).dp, y = 100.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(ClayPink.copy(alpha = 0.1f), Color.Transparent)
                    )
                )
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            // BRAND LOGO HEADER
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ClayCard(
                            backgroundColor = Color.White,
                            cornerRadius = 14.dp,
                            elevation = 3.dp,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCut,
                                contentDescription = "Logo icon",
                                tint = Color(0xFFD4AF37), // Golden metallic scissor
                                modifier = Modifier.size(20.dp).graphicsLayer(rotationZ = -45f)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "STYLE",
                                color = TextDark,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "AI",
                                color = Color(0xFF4FA095), // Premium teal-green from logo image
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp
                            )
                        }
                    }

                    // Neomorphic menu button from Editorial design
                    ClayCard(
                        backgroundColor = BackgroundNight,
                        cornerRadius = 22.dp,
                        elevation = 4.dp,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Menu,
                            contentDescription = "Menu icon",
                            tint = TextMuted,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // HERO SECTION
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn() + slideInVertically(initialOffsetY = { 40 })
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                    ) {
                        // Small aesthetic pill
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .background(ClayPink)
                                .border(1.dp, Color.Black.copy(alpha = 0.15f), RoundedCornerShape(100.dp))
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = "sparkle",
                                    tint = Color.Black,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "FREE AI HAIR CONSULTANT",
                                    color = Color.Black,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        StyleAiBrandLogo(modifier = Modifier.padding(vertical = 12.dp))

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = "Discover the haircut that fits you perfectly with AI",
                            color = TextWhite,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            lineHeight = 40.sp,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Analyze your face shape, hair density, and lifestyle instantly to receive tailored recommendations from our professional AI stylist.",
                            color = TextMuted,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(26.dp))

                        ClayButton(
                            onClick = {
                                viewModel.resetAnalysis()
                                onNavigateToAnalysis()
                            },
                            backgroundColor = ClayLavender,
                            cornerRadius = 24.dp,
                            elevation = 8.dp,
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                        ) {
                            Text(
                                text = "Find My Perfect Style",
                                color = TextDark,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Rounded.ArrowForward,
                                contentDescription = "Next arrow",
                                tint = TextDark
                            )
                        }
                    }
                }
            }

            // HOW IT WORKS SECTION
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "How It Works",
                        color = TextWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        HowItWorksStep(
                            stepNumber = "1",
                            title = "Snap or Upload a Photo",
                            description = "Take a high-quality portrait facing the camera directly. Your hair details must be fully visible.",
                            icon = Icons.Rounded.CameraAlt,
                            color = ClayPink
                        )
                        HowItWorksStep(
                            stepNumber = "2",
                            title = "Describe Your Routine",
                            description = "Select your daily lifestyle vibe, desired hair length, and style preference in our custom questionnaire.",
                            icon = Icons.Rounded.ListAlt,
                            color = ClayBlue
                        )
                        HowItWorksStep(
                            stepNumber = "3",
                            title = "Deep Feature Scanning",
                            description = "Our vision AI analyzes your specific facial geometry, density ratio, and hair texture characteristics.",
                            icon = Icons.Rounded.Face,
                            color = ClayYellow
                        )
                        HowItWorksStep(
                            stepNumber = "4",
                            title = "Unlock Recommendations",
                            description = "Get three bespoke haircuts modeled for you with step-by-step styling manuals, tools, and warnings.",
                            icon = Icons.Rounded.AutoAwesome,
                            color = ClayMint
                        )
                    }
                }
            }

            // BENEFIT CARDS
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Why StyleAI?",
                        color = TextWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            BenefitCard(
                                title = "Geometry Safe",
                                desc = "Matches cuts strictly against your analyzed facial coordinates.",
                                icon = Icons.Rounded.Architecture,
                                color = ClayPink
                            )
                        }
                        Box(modifier = Modifier.weight(1f)) {
                            BenefitCard(
                                title = "Step Styling",
                                desc = "Provides comprehensive manuals and daily product guides.",
                                icon = Icons.Rounded.MenuBook,
                                color = ClayMint
                            )
                        }
                    }
                }
            }

            // TESTIMONIALS SECTION
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Satisfied Styles",
                        color = TextWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        TestimonialCard(
                            name = "Anirudh",
                            vibe = "Professional / Short",
                            quote = "My barber has been struggling to style my wavy hair for years. StyleAI recommended a modern soft-undercut crop that completely changed my aesthetic. Absolutely perfect analysis!",
                            avatarColor = ClayBlue
                        )
                        TestimonialCard(
                            name = "Nora",
                            vibe = "Trendy / Medium",
                            quote = "I uploaded a photo and was amazed at how accurately the AI identified my diamond face shape. It advised avoiding flat, pin-straight fringes, which I used to have! The new shag layer recommendation is magical.",
                            avatarColor = ClayPink
                        )
                    }
                }
            }

            // PERSISTED HISTORY TRACKER
            if (savedHistory.isNotEmpty()) {
                item {
                    Text(
                        text = "Your Saved Consultations",
                        color = TextWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }

                items(savedHistory) { saved ->
                    HistoryItemCard(
                        saved = saved,
                        onSelect = {
                            viewModel.loadFromHistory(saved)
                            onNavigateToResults()
                        },
                        onDelete = {
                            viewModel.deleteRecommendation(saved)
                        }
                    )
                }
            }

            // FOOTER
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Divider(color = CardNight, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "StyleAI - Your Personal AI Hair Stylist",
                        color = TextMuted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Designed securely offline & locally via Google Gemini API",
                        color = TextMuted.copy(alpha = 0.6f),
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun HowItWorksStep(
    stepNumber: String,
    title: String,
    description: String,
    icon: ImageVector,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(SurfaceNight)
            .padding(14.dp),
        verticalAlignment = Alignment.Top
    ) {
        ClayCard(
            backgroundColor = color,
            cornerRadius = 12.dp,
            elevation = 2.dp,
            modifier = Modifier.size(40.dp)
        ) {
            Text(
                text = stepNumber,
                color = TextDark,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = title,
                    color = TextWhite,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = description,
                color = TextMuted,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun BenefitCard(
    title: String,
    desc: String,
    icon: ImageVector,
    color: Color
) {
    ClayCard(
        backgroundColor = SurfaceNight,
        cornerRadius = 20.dp,
        elevation = 3.dp,
        modifier = Modifier.fillMaxWidth().height(140.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(2.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    color = TextWhite,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = desc,
                    color = TextMuted,
                    fontSize = 11.sp,
                    lineHeight = 14.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun TestimonialCard(
    name: String,
    vibe: String,
    quote: String,
    avatarColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(SurfaceNight)
            .border(1.dp, CardNight, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(avatarColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.take(1).uppercase(Locale.ROOT),
                color = TextDark,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = name,
                    color = TextWhite,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = vibe,
                    color = TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "\"$quote\"",
                color = TextMuted,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

@Composable
fun HistoryItemCard(
    saved: SavedRecommendation,
    onSelect: () -> Unit,
    onDelete: () -> Unit
) {
    val formatter = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()) }
    val dateStr = formatter.format(Date(saved.timestamp))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(SurfaceNight)
            .clickable(onClick = onSelect)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail image
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(CardNight),
            contentAlignment = Alignment.Center
        ) {
            if (saved.imagePath != null && File(saved.imagePath).exists()) {
                Image(
                    painter = rememberAsyncImagePainter(File(saved.imagePath)),
                    contentDescription = "Thumbnail Portrait",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    imageVector = Icons.Rounded.Face,
                    contentDescription = null,
                    tint = ClayLavender,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${saved.gender.replaceFirstChar { it.uppercase() }} • ${saved.faceShape}",
                color = TextWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = "Style: ${saved.preferredStyle} • $dateStr",
                color = TextMuted,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        IconButton(
            onClick = onDelete,
            modifier = Modifier.size(36.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete from history",
                tint = Color.Red.copy(alpha = 0.7f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun StyleAiBrandLogo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo illustration: beautiful layered composition with scissor blades and elegant abstract sparkles
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(SurfaceNight)
                .border(1.5.dp, CardNight, RoundedCornerShape(28.dp))
                .padding(18.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                
                // Color Palette
                val goldColor = Color(0xFFD4AF37) // Metallic gold
                val tealColor = Color(0xFF4FA095) // Teal-green matching the logo branding
                
                // Outer elegant luxury circular ring boundary
                drawCircle(
                    color = goldColor.copy(alpha = 0.35f),
                    radius = w * 0.42f,
                    center = Offset(w * 0.5f, h * 0.5f),
                    style = Stroke(width = 1.5.dp.toPx())
                )
                
                // Left ring of scissors
                drawCircle(
                    color = goldColor,
                    radius = w * 0.08f,
                    center = Offset(w * 0.38f, h * 0.72f),
                    style = Stroke(width = 2.5.dp.toPx())
                )
                
                // Right ring of scissors
                drawCircle(
                    color = goldColor,
                    radius = w * 0.08f,
                    center = Offset(w * 0.62f, h * 0.72f),
                    style = Stroke(width = 2.5.dp.toPx())
                )
                
                // Pivot joint
                drawCircle(
                    color = goldColor,
                    radius = w * 0.03f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                
                // Left blade going up-right
                drawLine(
                    color = goldColor,
                    start = Offset(w * 0.38f, h * 0.72f),
                    end = Offset(w * 0.62f, h * 0.28f),
                    strokeWidth = 3.dp.toPx(),
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                
                // Right blade going up-left
                drawLine(
                    color = goldColor,
                    start = Offset(w * 0.62f, h * 0.72f),
                    end = Offset(w * 0.38f, h * 0.28f),
                    strokeWidth = 3.dp.toPx(),
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                
                // Abstract premium silky hair waves sweeping gracefully
                val waveLeft = Path().apply {
                    moveTo(w * 0.18f, h * 0.48f)
                    quadraticTo(w * 0.22f, h * 0.62f, w * 0.38f, h * 0.82f)
                }
                drawPath(
                    path = waveLeft,
                    color = tealColor.copy(alpha = 0.5f),
                    style = Stroke(width = 2.dp.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
                )
                
                val waveRight = Path().apply {
                    moveTo(w * 0.82f, h * 0.48f)
                    quadraticTo(w * 0.78f, h * 0.62f, w * 0.62f, h * 0.82f)
                }
                drawPath(
                    path = waveRight,
                    color = tealColor.copy(alpha = 0.5f),
                    style = Stroke(width = 2.dp.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
                )
                
                // Four-pointed stars helper function
                fun drawSparkle(center: Offset, starSize: Float) {
                    val starPath = Path().apply {
                        moveTo(center.x, center.y - starSize)
                        quadraticTo(center.x, center.y, center.x + starSize, center.y)
                        quadraticTo(center.x, center.y, center.x, center.y + starSize)
                        quadraticTo(center.x, center.y, center.x - starSize, center.y)
                        quadraticTo(center.x, center.y, center.x, center.y - starSize)
                    }
                    drawPath(starPath, goldColor)
                }
                
                // AI premium sparkles
                drawSparkle(Offset(w * 0.22f, h * 0.35f), w * 0.07f)
                drawSparkle(Offset(w * 0.78f, h * 0.35f), w * 0.07f)
                drawSparkle(Offset(w * 0.5f, h * 0.18f), w * 0.09f)
            }
        }
        
        Spacer(modifier = Modifier.height(14.dp))
        
        // STYLEAI text branding matching logo image
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "STYLE",
                color = TextDark,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )
            Text(
                text = "AI",
                color = Color(0xFF4FA095), // Teal-green metallic color matching 'AI' in the logo image
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )
        }
        
        Text(
            text = "PERSONAL AI HAIR STYLIST",
            color = TextMuted,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
