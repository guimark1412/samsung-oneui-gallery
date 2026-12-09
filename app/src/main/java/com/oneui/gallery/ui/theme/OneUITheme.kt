package com.oneui.gallery.ui.theme

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.LocalOverscrollConfiguration
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sign

data class OneUIColorPalette(
    val isDark: Boolean,
    val background: Color,
    val surfaceCard: Color,
    val surfaceElevated: Color,
    val popupMenu: Color,
    val floatingPill: Color,
    val floatingBorder: Color,
    val primaryBlue: Color,
    val galleryRose: Color,
    val aiAccent: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color,
    val bottomBar: Color,
    val selectionScrim: Color
)

// Paleta escura profunda (#09090B / #121215 / #1C1C20)
val DarkOneUIColors = OneUIColorPalette(
    isDark = true,
    background = Color(0xFF09090B),
    surfaceCard = Color(0xFF121215),
    surfaceElevated = Color(0xFF1C1C20),
    popupMenu = Color(0xFF17171B),
    floatingPill = Color(0xF0121215),
    floatingBorder = Color(0xFF1C1C20),
    primaryBlue = Color(0xFF4785FF),
    galleryRose = Color(0xFFF53855),
    aiAccent = Color(0xFF4785FF),
    textPrimary = Color(0xFFF4F4F5),
    textSecondary = Color(0xFF8E8E93),
    divider = Color(0xFF1C1C20),
    bottomBar = Color(0xF0121215),
    selectionScrim = Color(0x384785FF)
)

val LightOneUIColors = OneUIColorPalette(
    isDark = false,
    background = Color(0xFFF4F5F8),
    surfaceCard = Color(0xFFFFFFFF),
    surfaceElevated = Color(0xFFE7E9F0),
    popupMenu = Color(0xFFFCFCFE),
    floatingPill = Color(0xF0FFFFFF),
    floatingBorder = Color(0x18000000),
    primaryBlue = Color(0xFF0072DE),
    galleryRose = Color(0xFFF53855),
    aiAccent = Color(0xFF0072DE),
    textPrimary = Color(0xFF0F1014),
    textSecondary = Color(0xFF6B6F7B),
    divider = Color(0xFFE2E4EC),
    bottomBar = Color(0xEBFAFBFD),
    selectionScrim = Color(0x300072DE)
)

val LocalOneUIColors = staticCompositionLocalOf { DarkOneUIColors }

val OneUIShapeLarge = RoundedCornerShape(28.dp)
val OneUIShapeMenu = RoundedCornerShape(22.dp)
val OneUIShapeMedium = RoundedCornerShape(20.dp)
val OneUIShapeSmall = RoundedCornerShape(10.dp)
val OneUIShapeGridDense = RoundedCornerShape(0.dp)

@Composable
fun OneUITheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkOneUIColors else LightOneUIColors
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = palette.primaryBlue,
            secondary = palette.galleryRose,
            background = palette.background,
            surface = palette.surfaceCard,
            surfaceVariant = palette.surfaceElevated,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary,
            onSurfaceVariant = palette.textSecondary
        )
    } else {
        lightColorScheme(
            primary = palette.primaryBlue,
            secondary = palette.galleryRose,
            background = palette.background,
            surface = palette.surfaceCard,
            surfaceVariant = palette.surfaceElevated,
            onBackground = palette.textPrimary,
            onSurface = palette.textPrimary,
            onSurfaceVariant = palette.textSecondary
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = palette.background.toArgb()
                window.navigationBarColor = palette.background.toArgb()
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    CompositionLocalProvider(LocalOneUIColors provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content
        )
    }
}

/**
 * Apple UIScrollView rubber-band curve:
 * result = (1 - (1 / ((x * c / d) + 1))) * d
 */
private fun iosRubberBand(offset: Float, dimension: Float, coeff: Float = 0.45f): Float {
    val x = abs(offset)
    if (x < 0.01f || dimension <= 1f) return 0f
    val result = (1f - (1f / ((x * coeff / dimension) + 1f))) * dimension
    return sign(offset) * result
}

/**
 * Inverse of iosRubberBand so reversing drag direction shrinks smoothly 1:1 from stretched state.
 */
private fun inverseIosRubberBand(rubberOffset: Float, dimension: Float, coeff: Float = 0.45f): Float {
    val y = abs(rubberOffset).coerceAtMost(dimension * 0.96f)
    if (y < 0.01f || dimension <= 1f) return 0f
    val raw = dimension * y / (coeff * (dimension - y))
    return sign(rubberOffset) * raw
}

/**
 * Samsung One UI 7 / 8 Ergonomic Collapsing Header Scaffold with iOS-style GPU Rubber-banding & inertial bounce.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OneUICollapsingScaffold(
    title: String,
    subtitle: String? = null,
    onTitleLongClick: (() -> Unit)? = null,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    headerExtra: (@Composable () -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    content: @Composable () -> Unit
) {
    val colors = LocalOneUIColors.current
    val density = LocalDensity.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val maxExpandPx = with(density) { 158.dp.toPx() }
    val rubberDimensionPx = with(density) { 115.dp.toPx() }

    var collapseOffsetPx by remember { mutableFloatStateOf(0f) }
    var rawOverscrollPx by remember { mutableFloatStateOf(0f) }
    var dragRubberPx by remember { mutableFloatStateOf(0f) }
    var isRubberDragging by remember { mutableStateOf(false) }
    var wasDraggedIntoRubber by remember { mutableStateOf(false) }
    var releasedInPreFling by remember { mutableStateOf(false) }
    var rubberJob by remember { mutableStateOf<Job?>(null) }
    val rubberBandAnim = remember { Animatable(0f) }

    fun releaseRubberBand(initialVelocity: Float = 0f) {
        val start = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
        rubberJob?.cancel()
        rawOverscrollPx = 0f
        if (abs(start) > 0.5f || abs(initialVelocity) > 260f) {
            rubberJob = scope.launch {
                rubberBandAnim.snapTo(start)
                isRubberDragging = false
                dragRubberPx = 0f
                val spec = if (abs(initialVelocity) > 260f) {
                    spring<Float>(dampingRatio = 0.90f, stiffness = 135f)
                } else {
                    spring<Float>(dampingRatio = 0.95f, stiffness = 140f)
                }
                rubberBandAnim.animateTo(
                    targetValue = 0f,
                    initialVelocity = initialVelocity.coerceIn(-1600f, 1600f),
                    animationSpec = spec
                )
            }
        } else {
            isRubberDragging = false
            dragRubberPx = 0f
        }
    }

    LaunchedEffect(title) {
        rubberJob?.cancel()
        collapseOffsetPx = 0f
        rawOverscrollPx = 0f
        dragRubberPx = 0f
        isRubberDragging = false
        wasDraggedIntoRubber = false
        releasedInPreFling = false
        rubberBandAnim.snapTo(0f)
    }

    val nestedScrollConnection = remember(maxExpandPx, rubberDimensionPx) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                var delta = available.y
                var consumedY = 0f
                val currentRubber = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
                // 1. Se estava esticado (ou voltando do bounce) e o dedo reverteu o sentido, recolhe suavemente 1:1
                if (source == NestedScrollSource.Drag && (abs(rawOverscrollPx) > 0.5f || abs(currentRubber) > 0.5f)) {
                    val activeOffset = if (abs(rawOverscrollPx) > 0.5f) {
                        rawOverscrollPx
                    } else {
                        inverseIosRubberBand(currentRubber, rubberDimensionPx).also {
                            rawOverscrollPx = it
                        }
                    }
                    if ((activeOffset > 0f && delta < 0f) || (activeOffset < 0f && delta > 0f)) {
                        rubberJob?.cancel()
                        releasedInPreFling = false
                        val nextRaw = if (activeOffset > 0f) {
                            (activeOffset + delta).coerceAtLeast(0f)
                        } else {
                            (activeOffset + delta).coerceAtMost(0f)
                        }
                        val used = nextRaw - activeOffset
                        rawOverscrollPx = nextRaw
                        if (abs(nextRaw) <= 0.5f) {
                            rawOverscrollPx = 0f
                            isRubberDragging = false
                            dragRubberPx = 0f
                            wasDraggedIntoRubber = false
                            if (abs(rubberBandAnim.value) > 0.01f) {
                                scope.launch { rubberBandAnim.snapTo(0f) }
                            }
                            consumedY += used
                            delta -= used
                        } else {
                            isRubberDragging = true
                            dragRubberPx = iosRubberBand(nextRaw, rubberDimensionPx)
                            return Offset(0f, used)
                        }
                    }
                }
                // 2. Recolhe o cabeçalho One UI antes de rolar a lista para baixo
                if (delta < 0f && collapseOffsetPx < maxExpandPx) {
                    val prev = collapseOffsetPx
                    collapseOffsetPx = (collapseOffsetPx - delta).coerceIn(0f, maxExpandPx)
                    consumedY += -(collapseOffsetPx - prev)
                }
                return if (consumedY != 0f) Offset(0f, consumedY) else Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y
                // 1. Expande o cabeçalho One UI quando a lista chega no topo
                if (delta > 0f && collapseOffsetPx > 0f) {
                    val prev = collapseOffsetPx
                    collapseOffsetPx = (collapseOffsetPx - delta).coerceIn(0f, maxExpandPx)
                    val used = -(collapseOffsetPx - prev)
                    val remaining = delta - used
                    if (source == NestedScrollSource.Drag && remaining > 0.5f && collapseOffsetPx <= 0.5f) {
                        rubberJob?.cancel()
                        releasedInPreFling = false
                        if (abs(rawOverscrollPx) < 0.5f && abs(rubberBandAnim.value) > 0.5f) {
                            rawOverscrollPx = inverseIosRubberBand(rubberBandAnim.value, rubberDimensionPx)
                        }
                        rawOverscrollPx = (rawOverscrollPx + remaining)
                            .coerceIn(-rubberDimensionPx * 2.5f, rubberDimensionPx * 2.5f)
                        isRubberDragging = true
                        wasDraggedIntoRubber = true
                        dragRubberPx = iosRubberBand(rawOverscrollPx, rubberDimensionPx)
                        return Offset(0f, delta)
                    }
                    return Offset(0f, used)
                }
                // 2. Rubber-banding estilo iOS ao puxar além do topo ou da base (com limite curto)
                if (source == NestedScrollSource.Drag && abs(delta) > 0.2f) {
                    val atTopPullDown = delta > 0f && collapseOffsetPx <= 0.5f
                    val atBottomPullUp = delta < 0f && collapseOffsetPx >= maxExpandPx - 0.5f
                    if (atTopPullDown || atBottomPullUp) {
                        rubberJob?.cancel()
                        releasedInPreFling = false
                        if (abs(rawOverscrollPx) < 0.5f && abs(rubberBandAnim.value) > 0.5f) {
                            rawOverscrollPx = inverseIosRubberBand(rubberBandAnim.value, rubberDimensionPx)
                        }
                        rawOverscrollPx = (rawOverscrollPx + delta)
                            .coerceIn(-rubberDimensionPx * 2.5f, rubberDimensionPx * 2.5f)
                        isRubberDragging = true
                        wasDraggedIntoRubber = true
                        dragRubberPx = iosRubberBand(rawOverscrollPx, rubberDimensionPx)
                        return Offset(0f, delta)
                    }
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                if (wasDraggedIntoRubber || isRubberDragging) {
                    wasDraggedIntoRubber = false
                    releasedInPreFling = true
                    releaseRubberBand(initialVelocity = 0f)
                    return available
                }
                return Velocity.Zero
            }

            override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
                if (releasedInPreFling) {
                    releasedInPreFling = false
                    return Velocity.Zero
                }
                val dragged = wasDraggedIntoRubber
                wasDraggedIntoRubber = false
                rawOverscrollPx = 0f
                val excessVy = available.y
                if (!dragged && abs(excessVy) > 260f) {
                    if (excessVy > 0f && collapseOffsetPx > 0f) {
                        collapseOffsetPx = 0f
                    }
                    releaseRubberBand(initialVelocity = excessVy * 0.12f)
                } else {
                    releaseRubberBand()
                }
                return Velocity.Zero
            }
        }
    }

    val collapseFraction by animateFloatAsState(
        targetValue = (collapseOffsetPx / maxExpandPx).coerceIn(0f, 1f),
        animationSpec = spring(
            dampingRatio = 0.92f,
            stiffness = 260f
        ),
        label = "oneui_collapse"
    )
    val expandedHeightDp = with(density) {
        ((maxExpandPx * (1f - collapseFraction)).roundToInt()).toDp()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
            .nestedScroll(nestedScrollConnection)
            .pointerInput(maxExpandPx, rubberDimensionPx) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Final)
                    var totalDx = 0f
                    var totalDy = 0f
                    var engaged = false
                    var touchedRubber = false
                    try {
                        do {
                            val event = awaitPointerEvent(pass = PointerEventPass.Final)
                            val pressed = event.changes.filter { it.pressed }
                            if (pressed.size == 1) {
                                val ch = pressed[0]
                                if (!ch.isConsumed) {
                                    val delta = ch.positionChange()
                                    totalDx += delta.x
                                    totalDy += delta.y
                                    if (!engaged && abs(totalDy) > 14f && abs(totalDy) > abs(totalDx) * 1.25f) {
                                        engaged = true
                                    }
                                    if (engaged && delta.y != 0f) {
                                        var remY = delta.y
                                        // 1. Se estava esticado (rubber), recolhe primeiro antes de colapsar/expandir
                                        val curRb = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
                                        if (abs(rawOverscrollPx) > 0.5f || abs(curRb) > 0.5f) {
                                            val active = if (abs(rawOverscrollPx) > 0.5f) {
                                                rawOverscrollPx
                                            } else {
                                                inverseIosRubberBand(curRb, rubberDimensionPx).also {
                                                    rawOverscrollPx = it
                                                }
                                            }
                                            if ((active > 0f && remY < 0f) || (active < 0f && remY > 0f)) {
                                                rubberJob?.cancel()
                                                releasedInPreFling = false
                                                touchedRubber = true
                                                val nextRaw = if (active > 0f) {
                                                    (active + remY).coerceAtLeast(0f)
                                                } else {
                                                    (active + remY).coerceAtMost(0f)
                                                }
                                                val used = nextRaw - active
                                                rawOverscrollPx = nextRaw
                                                remY -= used
                                                if (abs(nextRaw) <= 0.5f) {
                                                    rawOverscrollPx = 0f
                                                    isRubberDragging = false
                                                    dragRubberPx = 0f
                                                    if (abs(rubberBandAnim.value) > 0.01f) {
                                                        scope.launch { rubberBandAnim.snapTo(0f) }
                                                    }
                                                } else {
                                                    isRubberDragging = true
                                                    dragRubberPx = iosRubberBand(nextRaw, rubberDimensionPx)
                                                }
                                            }
                                        }
                                        // 2. Aplica delta restante no colapso/expansão e, se sobrar, estica com limite curto
                                        if (abs(remY) > 0.05f) {
                                            val prev = collapseOffsetPx
                                            collapseOffsetPx = (collapseOffsetPx - remY).coerceIn(0f, maxExpandPx)
                                            val unused = remY + (collapseOffsetPx - prev)
                                            if (abs(unused) > 0.2f) {
                                                rubberJob?.cancel()
                                                releasedInPreFling = false
                                                touchedRubber = true
                                                if (abs(rawOverscrollPx) < 0.5f && abs(rubberBandAnim.value) > 0.5f) {
                                                    rawOverscrollPx = inverseIosRubberBand(rubberBandAnim.value, rubberDimensionPx)
                                                }
                                                rawOverscrollPx = (rawOverscrollPx + unused)
                                                    .coerceIn(-rubberDimensionPx * 2.5f, rubberDimensionPx * 2.5f)
                                                isRubberDragging = true
                                                dragRubberPx = iosRubberBand(rawOverscrollPx, rubberDimensionPx)
                                            }
                                        }
                                    }
                                } else {
                                    engaged = false
                                }
                            } else {
                                engaged = false
                            }
                        } while (event.changes.any { it.pressed })
                    } finally {
                        if (engaged || touchedRubber) {
                            releaseRubberBand()
                        }
                    }
                }
            }
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Viewing Area (One UI Top Reachability Region)
            if (expandedHeightDp > 1.dp) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(expandedHeightDp)
                        .padding(horizontal = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val expandedAlpha = (1f - collapseFraction * 2.25f).coerceIn(0f, 1f)
                    val titleScale = 1f - collapseFraction * 0.12f
                    if (expandedAlpha > 0.005f) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .wrapContentHeight(unbounded = true)
                                .graphicsLayer {
                                    val rb = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
                                    val extraScale = (rb / rubberDimensionPx).coerceIn(0f, 0.08f) * 0.55f
                                    alpha = expandedAlpha
                                    clip = false
                                    scaleX = titleScale + extraScale
                                    scaleY = titleScale + extraScale
                                    translationY = if (rb > 0f) rb * 0.35f else 0f
                                }
                        ) {
                            Text(
                                text = title,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Light,
                                letterSpacing = (-0.5).sp,
                                color = colors.textPrimary,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = if (onTitleLongClick != null) {
                                    Modifier.combinedClickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                        onClick = {},
                                        onLongClick = {
                                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                            onTitleLongClick()
                                        }
                                    )
                                } else Modifier
                            )
                            if (!subtitle.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = colors.surfaceCard,
                                    border = BorderStroke(0.6.dp, colors.divider)
                                ) {
                                    Text(
                                        text = subtitle,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = colors.textSecondary,
                                        textAlign = TextAlign.Center,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Compact Interaction Action Bar (54.dp) — slides down smoothly with top rubber-banding
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .padding(horizontal = 10.dp)
                    .graphicsLayer {
                        val rb = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
                        translationY = if (rb > 0f) rb else 0f
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (navigationIcon != null) {
                    navigationIcon()
                }
                val collapsedTitleAlpha = ((collapseFraction - 0.42f) * 1.9f).coerceIn(0f, 1f)
                Text(
                    text = title,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = if (navigationIcon != null) 4.dp else 12.dp)
                        .alpha(collapsedTitleAlpha)
                        .then(
                            if (onTitleLongClick != null) {
                                Modifier.combinedClickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                    onClick = {},
                                    onLongClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onTitleLongClick()
                                    }
                                )
                            } else Modifier
                        )
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    content = actions
                )
            }

            // Search bar (headerExtra) + Content area move together with GPU iOS Rubber-banding (clipped below Action Bar)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clipToBounds()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            translationY = if (isRubberDragging) dragRubberPx else rubberBandAnim.value
                        }
                ) {
                    if (headerExtra != null) {
                        headerExtra()
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        CompositionLocalProvider(LocalOverscrollConfiguration provides null) {
                            content()
                        }
                    }
                }
            }
        }

        // Floating Bottom Bar overlaid at the bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            bottomBar()
        }
    }
}

@Composable
fun OneUISectionCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val colors = LocalOneUIColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = OneUIShapeLarge,
        color = colors.surfaceCard,
        border = BorderStroke(0.75.dp, colors.divider),
        tonalElevation = 0.dp
    ) {
        content()
    }
}
