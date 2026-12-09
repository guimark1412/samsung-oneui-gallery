package com.oneui.gallery.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.fragment.app.FragmentActivity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.DriveFileMove
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocationOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SelectAll
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RestoreFromTrash
import androidx.compose.material.icons.rounded.Slideshow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.platform.LocalHapticFeedback
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.exp
import kotlin.math.hypot
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.compose.ui.zIndex
import androidx.compose.animation.core.animate
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.withFrameNanos
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.oneui.gallery.data.MediaRepository
import com.oneui.gallery.model.AlbumItem
import com.oneui.gallery.model.MediaItem
import com.oneui.gallery.model.StoryItem
import com.oneui.gallery.ui.theme.LocalOneUIColors
import com.oneui.gallery.ui.theme.OneUICollapsingScaffold
import com.oneui.gallery.ui.theme.OneUISectionCard
import com.oneui.gallery.ui.theme.OneUIShapeLarge
import com.oneui.gallery.ui.theme.OneUIShapeMedium
import com.oneui.gallery.ui.theme.OneUIShapeMenu
import com.oneui.gallery.ui.theme.OneUITheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

private enum class GalleryTab(val label: String) {
    PICTURES("Fotos"),
    ALBUMS("Álbuns"),
    STORIES("Histórias"),
    MENU("Menu")
}

private enum class TimelineScale(
    val label: String,
    val columns: Int,
    val cornerDp: Int,
    val spacingDp: Float
) {
    DAY("Por Dia", 3, 0, 2f),
    WEEK("Por Semana", 4, 0, 2f),
    MONTH("Por Mês", 5, 0, 1.5f),
    YEAR("Por Ano", 6, 0, 1.5f)
}

private data class UndoBannerState(
    val message: String,
    val onUndo: () -> Unit
)

private fun groupMediaByTimelineScale(
    items: List<MediaItem>,
    scale: TimelineScale
): List<Pair<String, List<MediaItem>>> {
    if (items.isEmpty()) return emptyList()
    val ptBr = Locale("pt", "BR")
    val now = Calendar.getInstance()
    val curYear = now.get(Calendar.YEAR)
    val curDayOfYear = now.get(Calendar.DAY_OF_YEAR)
    val curWeek = now.get(Calendar.WEEK_OF_YEAR)

    val daySameYearFmt = SimpleDateFormat("d 'de' MMMM", ptBr)
    val dayOtherYearFmt = SimpleDateFormat("d 'de' MMM 'de' yyyy", ptBr)
    val weekBoundFmt = SimpleDateFormat("d 'de' MMM", ptBr)
    val monthFmt = SimpleDateFormat("MMMM 'de' yyyy", ptBr)

    val groups = LinkedHashMap<String, MutableList<MediaItem>>()
    // Cache de rótulos por "balde" de data: formata cada dia/semana/mês uma única vez
    val labelCache = HashMap<Int, String>()
    val cal = Calendar.getInstance()
    val weekStartCal = Calendar.getInstance()
    val weekEndCal = Calendar.getInstance()
    val nowMs = System.currentTimeMillis()

    for (item in items) {
        val ts = if (item.dateTaken > 0L) item.dateTaken else nowMs
        cal.timeInMillis = ts
        val year = cal.get(Calendar.YEAR)
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val week = cal.get(Calendar.WEEK_OF_YEAR)
        val bucket = when (scale) {
            TimelineScale.DAY -> year * 1000 + dayOfYear
            TimelineScale.WEEK -> year * 100 + week
            TimelineScale.MONTH -> year * 100 + cal.get(Calendar.MONTH)
            TimelineScale.YEAR -> year
        }

        val key = labelCache.getOrPut(bucket) {
            when (scale) {
                TimelineScale.DAY -> when {
                    year == curYear && dayOfYear == curDayOfYear -> "Hoje"
                    year == curYear && dayOfYear == curDayOfYear - 1 -> "Ontem"
                    year == curYear -> daySameYearFmt.format(Date(ts))
                    else -> dayOtherYearFmt.format(Date(ts))
                }
                TimelineScale.WEEK -> {
                    if (year == curYear && week == curWeek) {
                        "Esta semana"
                    } else if (year == curYear && week == curWeek - 1) {
                        "Semana passada"
                    } else {
                        weekStartCal.timeInMillis = ts
                        weekStartCal.set(Calendar.DAY_OF_WEEK, weekStartCal.firstDayOfWeek)
                        weekEndCal.timeInMillis = weekStartCal.timeInMillis
                        weekEndCal.add(Calendar.DAY_OF_YEAR, 6)
                        val s = weekBoundFmt.format(weekStartCal.time)
                        val e = weekBoundFmt.format(weekEndCal.time)
                        "Semana de $s – $e"
                    }
                }
                TimelineScale.MONTH -> monthFmt.format(Date(ts)).replaceFirstChar { it.titlecase(ptBr) }
                TimelineScale.YEAR -> year.toString()
            }
        }
        groups.getOrPut(key) { mutableListOf() }.add(item)
    }
    return groups.entries.map { it.key to it.value }
}

private sealed interface CollectionRoute {
    data class Album(val album: AlbumItem) : CollectionRoute
    data object Favorites : CollectionRoute
    data object Videos : CollectionRoute
    data object Recent : CollectionRoute
    data object Trash : CollectionRoute
    data object Private : CollectionRoute
}

@Composable
fun GalleryApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isDarkMode by remember {
        mutableStateOf(MediaRepository.isDarkMode(context) ?: true)
    }

    val requiredPermissions = remember {
        when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> arrayOf(
                Manifest.permission.READ_MEDIA_IMAGES,
                Manifest.permission.READ_MEDIA_VIDEO
            )
            Build.VERSION.SDK_INT <= Build.VERSION_CODES.Q -> arrayOf(
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            )
            else -> arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    fun checkHasPermission(): Boolean {
        return requiredPermissions.any {
            ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
        }
    }

    var hasPermission by remember { mutableStateOf(checkHasPermission()) }
    var allMedia by remember { mutableStateOf<List<MediaItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    var currentTab by remember { mutableStateOf(GalleryTab.PICTURES) }
    var timelineScale by remember { mutableStateOf(TimelineScale.WEEK) }
    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var showOverflowMenu by remember { mutableStateOf(false) }

    var selectionMode by remember { mutableStateOf(false) }
    val selectedIds = remember { mutableStateListOf<Long>() }

    var collectionRoute by remember { mutableStateOf<CollectionRoute?>(null) }
    var viewerRequest by remember { mutableStateOf<Triple<List<MediaItem>, Int, Boolean>?>(null) }
    val thumbnailBounds = remember { HashMap<Long, Rect>() }
    var editingItem by remember { mutableStateOf<MediaItem?>(null) }
    var editingCollageItems by remember { mutableStateOf<List<MediaItem>?>(null) }
    var activeStory by remember { mutableStateOf<StoryItem?>(null) }

    var showPinDialogMode by remember { mutableStateOf<String?>(null) } // "unlock_private" or "change_pin"
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf<String?>(null) }

    var customAlbumsVersion by remember { mutableIntStateOf(0) }
    var hideScreenshots by remember { mutableStateOf(MediaRepository.isHideScreenshots(context)) }
    var scrollToTopTrigger by remember { mutableIntStateOf(0) }
    var undoBanner by remember { mutableStateOf<UndoBannerState?>(null) }
    val dropZoneBounds = remember { HashMap<String, Rect>() }
    var hoveredDropZone by remember { mutableStateOf<String?>(null) }
    var albumMenuTarget by remember { mutableStateOf<AlbumItem?>(null) }
    var coverPickerAlbum by remember { mutableStateOf<AlbumItem?>(null) }

    var pendingTrashItems by remember { mutableStateOf<List<MediaItem>?>(null) }
    var pendingPermanentDeleteItems by remember { mutableStateOf<List<MediaItem>?>(null) }
    var albumActionMode by remember { mutableStateOf<String?>(null) } // "move" or "copy"
    var showCreateAlbumDialog by remember { mutableStateOf(false) }
    var newAlbumName by remember { mutableStateOf("") }
    var showSelectionMoreMenu by remember { mutableStateOf(false) }

    LaunchedEffect(undoBanner) {
        if (undoBanner != null) {
            delay(4200L)
            undoBanner = null
        }
    }

    fun refreshMedia() {
        if (!hasPermission) return
        scope.launch {
            isLoading = true
            allMedia = MediaRepository.loadMedia(context)
            isLoading = false
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        hasPermission = grants.values.any { it } || checkHasPermission()
        if (hasPermission) {
            refreshMedia()
        }
    }

    LaunchedEffect(hasPermission) {
        if (hasPermission) {
            refreshMedia()
        }
    }

    fun shareItems(items: List<MediaItem>) {
        if (items.isEmpty()) return
        runCatching {
            val intent = if (items.size == 1) {
                Intent(Intent.ACTION_SEND).apply {
                    type = items.first().mimeType
                    putExtra(Intent.EXTRA_STREAM, items.first().uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
            } else {
                Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                    type = "*/*"
                    putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(items.map { it.uri }))
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
            }
            context.startActivity(Intent.createChooser(intent, "Compartilhar mídia"))
        }
    }

    fun shareItemsClean(items: List<MediaItem>) {
        if (items.isEmpty()) return
        scope.launch {
            val cleanUris = MediaRepository.createExifStrippedShareUris(context, items)
            if (cleanUris.isEmpty()) {
                Toast.makeText(context, "Não foi possível preparar mídia sem EXIF.", Toast.LENGTH_SHORT).show()
                return@launch
            }
            runCatching {
                val intent = if (cleanUris.size == 1) {
                    Intent(Intent.ACTION_SEND).apply {
                        type = items.first().mimeType
                        putExtra(Intent.EXTRA_STREAM, cleanUris.first())
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                } else {
                    Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                        type = "*/*"
                        putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(cleanUris))
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                }
                context.startActivity(Intent.createChooser(intent, "Compartilhar sem metadados EXIF"))
            }
        }
    }

    fun performMoveToTrashWithUndo(targets: List<MediaItem>) {
        if (targets.isEmpty()) return
        val ids = targets.map { it.id }
        MediaRepository.moveToTrash(context, ids)
        refreshMedia()
        val msg = if (ids.size == 1) "Movido para a Lixeira" else "${ids.size} itens movidos para a Lixeira"
        undoBanner = UndoBannerState(
            message = msg,
            onUndo = {
                MediaRepository.restoreFromTrash(context, ids)
                refreshMedia()
                Toast.makeText(context, "Movimentação desfeita", Toast.LENGTH_SHORT).show()
            }
        )
    }

    fun performMoveToAlbumWithUndo(targets: List<MediaItem>, targetAlbumId: String, targetAlbumName: String) {
        if (targets.isEmpty()) return
        val prevBucketById = targets.map { it to (it.bucketId to it.bucketName) }
        val movedIds = targets.map { it.id }
        MediaRepository.moveItemsToAlbum(
            context = context,
            ids = movedIds,
            targetAlbumId = targetAlbumId,
            targetAlbumName = targetAlbumName
        )
        customAlbumsVersion++
        refreshMedia()
        undoBanner = UndoBannerState(
            message = "${movedIds.size} item(ns) movido(s) para $targetAlbumName",
            onUndo = {
                prevBucketById.groupBy({ it.second }, { it.first.id }).forEach { (bucketPair, ids) ->
                    MediaRepository.moveItemsToAlbum(
                        context = context,
                        ids = ids,
                        targetAlbumId = bucketPair.first,
                        targetAlbumName = bucketPair.second
                    )
                }
                customAlbumsVersion++
                refreshMedia()
                Toast.makeText(context, "Movimentação desfeita", Toast.LENGTH_SHORT).show()
            }
        )
    }

    fun pasteEditsToTargets(targets: List<MediaItem>) {
        val recipe = MediaRepository.copiedEditRecipe
        if (recipe == null) {
            Toast.makeText(context, "Copie um estilo de edição no editor primeiro.", Toast.LENGTH_SHORT).show()
            return
        }
        val photos = targets.filter { !it.isVideo }
        if (photos.isEmpty()) {
            Toast.makeText(context, "Selecione ao menos uma foto.", Toast.LENGTH_SHORT).show()
            return
        }
        scope.launch {
            Toast.makeText(context, "Aplicando edições em ${photos.size} foto(s)...", Toast.LENGTH_SHORT).show()
            val savedCount = MediaRepository.applyEditRecipeToBatch(context, photos, recipe)
            selectionMode = false
            selectedIds.clear()
            refreshMedia()
            Toast.makeText(context, "$savedCount foto(s) salva(s) em Galeria Editadas!", Toast.LENGTH_SHORT).show()
        }
    }

    OneUITheme(darkTheme = isDarkMode) {
        val colors = LocalOneUIColors.current

        val activeItems = remember(allMedia) { allMedia.filter { !it.isTrashed && !it.isPrivate } }
        val privateItems = remember(allMedia) { allMedia.filter { !it.isTrashed && it.isPrivate } }
        val trashedItems = remember(allMedia) { allMedia.filter { it.isTrashed } }
        val albums = remember(activeItems, customAlbumsVersion) {
            MediaRepository.buildAlbums(
                activeItems = activeItems,
                customAlbums = MediaRepository.getCustomAlbums(context),
                pinnedAlbumIds = MediaRepository.getPinnedAlbumIds(context),
                customCovers = MediaRepository.getCustomAlbumCovers(context)
            )
        }
        var storiesVersion by remember { mutableIntStateOf(0) }
        var storyToSaveItems by remember { mutableStateOf<List<MediaItem>?>(null) }
        var storyTitleInput by remember { mutableStateOf("") }
        var storyDeleteTarget by remember { mutableStateOf<StoryItem?>(null) }
        val stories = remember(activeItems, storiesVersion) { MediaRepository.buildStories(activeItems, context) }

        val lifecycleOwner = context as? LifecycleOwner
        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                if (event == Lifecycle.Event.ON_PAUSE) {
                    if (collectionRoute is CollectionRoute.Private) {
                        viewerRequest = null
                        editingItem = null
                        selectionMode = false
                        selectedIds.clear()
                        collectionRoute = null
                    }
                    if (showPinDialogMode == "unlock_private") {
                        showPinDialogMode = null
                    }
                }
            }
            lifecycleOwner?.lifecycle?.addObserver(observer)
            onDispose { lifecycleOwner?.lifecycle?.removeObserver(observer) }
        }

        fun openPinFallback() {
            pinInput = ""
            pinError = null
            showPinDialogMode = "unlock_private"
        }

        fun openPrivateAlbum() {
            val activity = context as? FragmentActivity
            val bm = BiometricManager.from(context)
            val canAuth = bm.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.BIOMETRIC_WEAK
            ) == BiometricManager.BIOMETRIC_SUCCESS

            if (activity != null && canAuth) {
                val prompt = BiometricPrompt(
                    activity,
                    ContextCompat.getMainExecutor(context),
                    object : BiometricPrompt.AuthenticationCallback() {
                        override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                            showPinDialogMode = null
                            collectionRoute = CollectionRoute.Private
                        }

                        override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                            openPinFallback()
                        }
                    }
                )
                val info = BiometricPrompt.PromptInfo.Builder()
                    .setTitle("Álbum Privado")
                    .setSubtitle("Use sua biometria ou toque em Usar PIN")
                    .setNegativeButtonText("Usar PIN")
                    .build()
                prompt.authenticate(info)
            } else {
                openPinFallback()
            }
        }

        fun openChangePrivatePin() {
            pinInput = ""
            pinError = null
            showPinDialogMode = "change_pin"
        }

        val searchMonthYearFmt = remember { SimpleDateFormat("MMMM yyyy", Locale("pt", "BR")) }
        val displayedPictures = remember(activeItems, searchQuery, hideScreenshots) {
            val base = if (hideScreenshots && !searchQuery.contains("screenshot", ignoreCase = true) && !searchQuery.contains("captura", ignoreCase = true)) {
                activeItems.filterNot {
                    it.bucketName.contains("Screenshot", ignoreCase = true) ||
                        it.name.startsWith("Screenshot", ignoreCase = true)
                }
            } else {
                activeItems
            }
            if (searchQuery.isBlank()) base
            else base.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                    it.bucketName.contains(searchQuery, ignoreCase = true) ||
                    it.dateGroupLabel.contains(searchQuery, ignoreCase = true) ||
                    (it.dateTaken > 0L && searchMonthYearFmt.format(Date(it.dateTaken)).contains(searchQuery, ignoreCase = true)) ||
                    (searchQuery.equals("Favoritos", ignoreCase = true) && it.isFavorite) ||
                    ((searchQuery.equals("Vídeos", ignoreCase = true) || searchQuery.equals("Videos", ignoreCase = true)) && it.isVideo) ||
                    (searchQuery.equals("Editadas", ignoreCase = true) && (
                        it.bucketName.contains("Galeria Editadas", ignoreCase = true) ||
                            it.name.startsWith("Editada_", ignoreCase = true) ||
                            it.name.startsWith("QuickCrop_", ignoreCase = true)
                        ))
            }
        }

        BackHandler(
            enabled = editingItem != null || editingCollageItems != null ||
                activeStory != null || collectionRoute != null || selectionMode || showSearch ||
                showPinDialogMode != null || pendingTrashItems != null ||
                pendingPermanentDeleteItems != null || albumActionMode != null || showCreateAlbumDialog ||
                albumMenuTarget != null || coverPickerAlbum != null || storyToSaveItems != null ||
                storyDeleteTarget != null
        ) {
            when {
                storyDeleteTarget != null -> storyDeleteTarget = null
                storyToSaveItems != null -> storyToSaveItems = null
                coverPickerAlbum != null -> coverPickerAlbum = null
                albumMenuTarget != null -> albumMenuTarget = null
                showCreateAlbumDialog -> showCreateAlbumDialog = false
                albumActionMode != null -> albumActionMode = null
                pendingPermanentDeleteItems != null -> pendingPermanentDeleteItems = null
                pendingTrashItems != null -> pendingTrashItems = null
                showPinDialogMode != null -> showPinDialogMode = null
                editingItem != null -> editingItem = null
                editingCollageItems != null -> editingCollageItems = null
                activeStory != null -> activeStory = null
                selectionMode -> {
                    selectionMode = false
                    selectedIds.clear()
                }
                collectionRoute != null -> collectionRoute = null
                showSearch -> {
                    showSearch = false
                    searchQuery = ""
                }
            }
        }

        if (!hasPermission) {
            PermissionOnboardingScreen(
                onRequest = { permissionLauncher.launch(requiredPermissions) }
            )
            return@OneUITheme
        }

        var lastEditingItem by remember { mutableStateOf<MediaItem?>(null) }
        if (editingItem != null) lastEditingItem = editingItem
        var lastCollageItems by remember { mutableStateOf<List<MediaItem>?>(null) }
        if (editingCollageItems != null) lastCollageItems = editingCollageItems
        var lastStory by remember { mutableStateOf<StoryItem?>(null) }
        if (activeStory != null) lastStory = activeStory

        val currentViewer = viewerRequest

        Box(modifier = Modifier.fillMaxSize()) {
            AnimatedContent(
                targetState = collectionRoute,
                contentKey = { r ->
                    when (r) {
                        null -> "main"
                        is CollectionRoute.Album -> "album_${r.album.id}"
                        else -> r::class.simpleName ?: "route"
                    }
                },
                transitionSpec = {
                    val slideSpec = spring<IntOffset>(
                        dampingRatio = 0.90f,
                        stiffness = 320f
                    )
                    if (targetState != null && initialState == null) {
                        (slideInHorizontally(slideSpec) { (it * 0.24f).roundToInt() } +
                            fadeIn(tween(240, easing = FastOutSlowInEasing)) +
                            scaleIn(initialScale = 0.985f, animationSpec = tween(240, easing = FastOutSlowInEasing))) togetherWith
                            (slideOutHorizontally(slideSpec) { -(it * 0.08f).roundToInt() } +
                                fadeOut(tween(200, easing = FastOutSlowInEasing)))
                    } else if (targetState == null && initialState != null) {
                        (slideInHorizontally(slideSpec) { -(it * 0.08f).roundToInt() } +
                            fadeIn(tween(240, easing = FastOutSlowInEasing))) togetherWith
                            (slideOutHorizontally(slideSpec) { (it * 0.24f).roundToInt() } +
                                fadeOut(tween(200, easing = FastOutSlowInEasing)))
                    } else {
                        fadeIn(tween(220, easing = FastOutSlowInEasing)) togetherWith
                            fadeOut(tween(180, easing = FastOutSlowInEasing))
                    }
                },
                label = "collection_route_transition"
            ) { route ->
            if (route != null) {
                val isPrivateRoute = route is CollectionRoute.Private
                val (routeTitle, routeItems, isTrashRoute) = when (route) {
                is CollectionRoute.Album -> Triple(
                    route.album.name,
                    activeItems.filter { it.bucketId == route.album.id },
                    false
                )
                CollectionRoute.Favorites -> Triple(
                    "Favoritos",
                    activeItems.filter { it.isFavorite },
                    false
                )
                CollectionRoute.Videos -> Triple(
                    "Vídeos",
                    activeItems.filter { it.isVideo },
                    false
                )
                CollectionRoute.Recent -> Triple(
                    "Recentes",
                    activeItems.take(30),
                    false
                )
                CollectionRoute.Trash -> Triple(
                    "Lixeira",
                    trashedItems,
                    true
                )
                CollectionRoute.Private -> Triple(
                    "Álbum Privado",
                    privateItems,
                    false
                )
            }

            val trashDaysMap = remember(trashedItems, isTrashRoute) {
                if (isTrashRoute) MediaRepository.getTrashDaysRemainingMap(context) else null
            }

            OneUICollapsingScaffold(
                title = if (selectionMode) "${selectedIds.size} selecionado(s)" else routeTitle,
                subtitle = when {
                    selectionMode -> "Toque para marcar ou desmarcar"
                    isTrashRoute -> "${routeItems.size} ${if (routeItems.size == 1) "item" else "itens"} • Auto-exclusão em 30d"
                    else -> "${routeItems.size} ${if (routeItems.size == 1) "item" else "itens"}"
                },
                navigationIcon = {
                    if (selectionMode) {
                        IconButton(onClick = {
                            selectionMode = false
                            selectedIds.clear()
                        }) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Cancelar seleção",
                                tint = colors.textPrimary
                            )
                        }
                    } else {
                        IconButton(onClick = {
                            selectionMode = false
                            selectedIds.clear()
                            collectionRoute = null
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Voltar",
                                tint = colors.textPrimary
                            )
                        }
                    }
                },
                actions = {
                    if (selectionMode) {
                        IconButton(onClick = {
                            if (selectedIds.size == routeItems.size && routeItems.isNotEmpty()) {
                                selectedIds.clear()
                            } else {
                                selectedIds.clear()
                                selectedIds.addAll(routeItems.map { it.id })
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Outlined.SelectAll,
                                contentDescription = "Selecionar tudo",
                                tint = colors.primaryBlue
                            )
                        }
                        if (!isTrashRoute) {
                            Box {
                                IconButton(onClick = { showSelectionMoreMenu = true }) {
                                    Icon(
                                        imageVector = Icons.Rounded.MoreVert,
                                        contentDescription = "Mais ações",
                                        tint = colors.textPrimary
                                    )
                                }
                                SelectionMoreMenu(
                                    expanded = showSelectionMoreMenu,
                                    onDismiss = { showSelectionMoreMenu = false },
                                    sourceItems = routeItems,
                                    selectedIds = selectedIds,
                                    onMoveToAlbum = { albumActionMode = "move" },
                                    onCopyToAlbum = { albumActionMode = "copy" },
                                    onCreateAlbumWithSelected = {
                                        newAlbumName = ""
                                        albumActionMode = "move"
                                        showCreateAlbumDialog = true
                                    },
                                    onPasteEdits = { photos -> pasteEditsToTargets(photos) },
                                    onShareClean = { targets -> shareItemsClean(targets) },
                                    onPlaySlideshow = { photos ->
                                        if (photos.isNotEmpty()) {
                                            activeStory = StoryItem(
                                                id = "selection_story_${System.currentTimeMillis()}",
                                                title = "Seleção (${photos.size})",
                                                subtitle = "${photos.size} ${if (photos.size == 1) "foto" else "fotos"}",
                                                coverUri = photos.first().uri,
                                                items = photos
                                            )
                                        } else {
                                            Toast.makeText(context, "Selecione ao menos uma foto.", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                )
                            }
                        }
                    } else if (isTrashRoute && routeItems.isNotEmpty()) {
                        TextButton(onClick = {
                            MediaRepository.restoreFromTrash(context, routeItems.map { it.id })
                            refreshMedia()
                            Toast.makeText(context, "Todos os itens restaurados", Toast.LENGTH_SHORT).show()
                        }) {
                            Text("Restaurar", color = colors.primaryBlue, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        }
                        TextButton(onClick = {
                            pendingPermanentDeleteItems = routeItems
                        }) {
                            Text("Esvaziar", color = colors.galleryRose, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        }
                    } else if (isPrivateRoute) {
                        TextButton(onClick = { openChangePrivatePin() }) {
                            Text("PIN", color = colors.primaryBlue, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        }
                        if (routeItems.isNotEmpty()) {
                            TextButton(onClick = {
                                MediaRepository.removeFromPrivate(context, routeItems.map { it.id })
                                refreshMedia()
                                Toast.makeText(context, "Itens desbloqueados para a galeria", Toast.LENGTH_SHORT).show()
                            }) {
                                Text("Desbloquear", color = colors.primaryBlue, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                },
                bottomBar = {
                    if (selectionMode) {
                        val selectedRouteItems = routeItems.filter { selectedIds.contains(it.id) }
                        if (isTrashRoute) {
                            TrashSelectionBottomBar(
                                selectedCount = selectedRouteItems.size,
                                onRestore = {
                                    MediaRepository.restoreFromTrash(context, selectedRouteItems.map { it.id })
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                    Toast.makeText(context, "${selectedRouteItems.size} item(ns) restaurado(s)", Toast.LENGTH_SHORT).show()
                                },
                                onDeleteForever = {
                                    pendingPermanentDeleteItems = selectedRouteItems
                                }
                            )
                        } else {
                            val selectedPhotos = selectedRouteItems.filter { !it.isVideo }
                            SelectionBottomBar(
                                selectedCount = selectedRouteItems.size,
                                canCollage = selectedPhotos.size in 2..6,
                                isPrivateRoute = isPrivateRoute,
                                dropZoneBounds = dropZoneBounds,
                                hoveredDropZone = hoveredDropZone,
                                onShare = { shareItems(selectedRouteItems) },
                                onMoveToAlbum = { albumActionMode = "move" },
                                onFavorite = {
                                    MediaRepository.setFavorites(context, selectedRouteItems.map { it.id }, true)
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                    Toast.makeText(context, "Adicionado aos Favoritos", Toast.LENGTH_SHORT).show()
                                },
                                onCollage = { editingCollageItems = selectedPhotos },
                                onPrivate = {
                                    if (isPrivateRoute) {
                                        MediaRepository.removeFromPrivate(context, selectedRouteItems.map { it.id })
                                        Toast.makeText(context, "Removido do Álbum Privado", Toast.LENGTH_SHORT).show()
                                    } else {
                                        MediaRepository.moveToPrivate(context, selectedRouteItems.map { it.id })
                                        Toast.makeText(context, "Movido para o Álbum Privado", Toast.LENGTH_SHORT).show()
                                    }
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                },
                                onDelete = { pendingTrashItems = selectedRouteItems }
                            )
                        }
                    }
                }
            ) {
                if (routeItems.isEmpty()) {
                    EmptyStateCard(
                        icon = when {
                            isTrashRoute -> Icons.Outlined.DeleteSweep
                            isPrivateRoute -> Icons.Outlined.Lock
                            else -> Icons.Outlined.PhotoLibrary
                        },
                        title = when {
                            isTrashRoute -> "Lixeira vazia"
                            isPrivateRoute -> "Álbum Privado vazio"
                            else -> "Nenhum item em $routeTitle"
                        },
                        subtitle = when {
                            isTrashRoute -> "Itens excluídos ficam aqui antes da remoção permanente."
                            isPrivateRoute -> "Selecione fotos ou toque em Privado no visualizador para ocultar itens com PIN."
                            else -> "As mídias correspondentes aparecerão aqui."
                        },
                        actionLabel = null,
                        onAction = null
                    )
                } else {
                    MediaGridContent(
                        items = routeItems,
                        timelineScale = timelineScale,
                        onTimelineScaleChange = { timelineScale = it },
                        selectionMode = selectionMode,
                        selectedIds = selectedIds,
                        thumbnailBounds = thumbnailBounds,
                        trashDaysMap = trashDaysMap,
                        dropZoneBounds = if (!isTrashRoute) dropZoneBounds else null,
                        onHoveredDropZoneChange = { hoveredDropZone = it },
                        onDropOnZone = { zone ->
                            val targets = routeItems.filter { selectedIds.contains(it.id) }
                            when (zone) {
                                "move" -> albumActionMode = "move"
                                "favorite" -> {
                                    MediaRepository.setFavorites(context, targets.map { it.id }, true)
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                    Toast.makeText(context, "Adicionado aos Favoritos", Toast.LENGTH_SHORT).show()
                                }
                                "private" -> {
                                    if (isPrivateRoute) {
                                        MediaRepository.removeFromPrivate(context, targets.map { it.id })
                                        Toast.makeText(context, "Removido do Álbum Privado", Toast.LENGTH_SHORT).show()
                                    } else {
                                        MediaRepository.moveToPrivate(context, targets.map { it.id })
                                        Toast.makeText(context, "Movido para o Álbum Privado", Toast.LENGTH_SHORT).show()
                                    }
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                }
                                "delete" -> pendingTrashItems = targets
                            }
                        },
                        onToggleSelect = { id ->
                            if (selectedIds.contains(id)) selectedIds.remove(id) else selectedIds.add(id)
                            if (selectedIds.isEmpty()) selectionMode = false
                        },
                        onEnterSelection = { id ->
                            selectionMode = true
                            if (!selectedIds.contains(id)) selectedIds.add(id)
                        },
                        onItemClick = { idx ->
                            viewerRequest = Triple(routeItems, idx, isTrashRoute)
                        }
                    )
                }
            }
            } else {
        // Main Samsung One UI 7 / 8 Gallery 4-Tab Scaffold
        val tabTitle = when {
            selectionMode -> "${selectedIds.size} selecionado(s)"
            currentTab == GalleryTab.PICTURES -> "Galeria"
            else -> currentTab.label
        }
        val tabSubtitle = when (currentTab) {
            GalleryTab.PICTURES -> "${displayedPictures.size} ${if (displayedPictures.size == 1) "item" else "itens"} • ${timelineScale.label}"
            GalleryTab.ALBUMS -> "${albums.size} ${if (albums.size == 1) "álbum" else "álbuns"}"
            GalleryTab.STORIES -> "${stories.size} ${if (stories.size == 1) "história" else "histórias"}"
            GalleryTab.MENU -> "One UI • Estúdio & Privacidade"
        }

        OneUICollapsingScaffold(
            title = tabTitle,
            subtitle = if (selectionMode) "Toque para marcar ou desmarcar" else tabSubtitle,
            onTitleLongClick = if (!selectionMode) ({ openPrivateAlbum() }) else null,
            navigationIcon = if (selectionMode) {
                {
                    IconButton(onClick = {
                        selectionMode = false
                        selectedIds.clear()
                    }) {
                        Icon(Icons.Outlined.Close, contentDescription = "Cancelar seleção", tint = colors.textPrimary)
                    }
                }
            } else null,
            actions = {
                if (selectionMode) {
                    IconButton(onClick = {
                        if (selectedIds.size == displayedPictures.size && displayedPictures.isNotEmpty()) {
                            selectedIds.clear()
                        } else {
                            selectedIds.clear()
                            selectedIds.addAll(displayedPictures.map { it.id })
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.SelectAll,
                            contentDescription = "Selecionar tudo",
                            tint = colors.primaryBlue
                        )
                    }
                    Box {
                        IconButton(onClick = { showSelectionMoreMenu = true }) {
                            Icon(
                                imageVector = Icons.Rounded.MoreVert,
                                contentDescription = "Mais ações",
                                tint = colors.textPrimary
                            )
                        }
                        SelectionMoreMenu(
                            expanded = showSelectionMoreMenu,
                            onDismiss = { showSelectionMoreMenu = false },
                            sourceItems = displayedPictures,
                            selectedIds = selectedIds,
                            onMoveToAlbum = { albumActionMode = "move" },
                            onCopyToAlbum = { albumActionMode = "copy" },
                            onCreateAlbumWithSelected = {
                                newAlbumName = ""
                                albumActionMode = "move"
                                showCreateAlbumDialog = true
                            },
                            onPasteEdits = { photos -> pasteEditsToTargets(photos) },
                            onShareClean = { targets -> shareItemsClean(targets) },
                            onPlaySlideshow = { photos ->
                                if (photos.isNotEmpty()) {
                                    activeStory = StoryItem(
                                        id = "selection_story_${System.currentTimeMillis()}",
                                        title = "Seleção (${photos.size})",
                                        subtitle = "${photos.size} ${if (photos.size == 1) "foto" else "fotos"}",
                                        coverUri = photos.first().uri,
                                        items = photos
                                    )
                                } else {
                                    Toast.makeText(context, "Selecione ao menos uma foto.", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 6.dp)
                    ) {
                        if (currentTab == GalleryTab.PICTURES) {
                            OneUICircularGlassAction(
                                icon = Icons.Outlined.Search,
                                description = "Pesquisar",
                                tint = if (showSearch) colors.primaryBlue else colors.textPrimary,
                                onClick = {
                                    showSearch = !showSearch
                                    if (!showSearch) searchQuery = ""
                                }
                            )
                        } else if (currentTab == GalleryTab.ALBUMS) {
                            OneUICircularGlassAction(
                                icon = Icons.Rounded.Add,
                                description = "Criar novo álbum",
                                tint = colors.textPrimary,
                                onClick = {
                                    newAlbumName = ""
                                    albumActionMode = null
                                    showCreateAlbumDialog = true
                                }
                            )
                        }

                        // Overflow Menu (⋮)
                        Box {
                            OneUICircularGlassAction(
                                icon = Icons.Rounded.MoreVert,
                                description = "Mais opções",
                                tint = colors.textPrimary,
                                onClick = { showOverflowMenu = true }
                            )
                            DropdownMenu(
                                expanded = showOverflowMenu,
                                onDismissRequest = { showOverflowMenu = false },
                                modifier = Modifier
                                    .background(colors.popupMenu, OneUIShapeMenu)
                                    .clip(OneUIShapeMenu)
                            ) {
                                if (currentTab == GalleryTab.PICTURES && displayedPictures.isNotEmpty()) {
                                    DropdownMenuItem(
                                        text = { Text("Editar / Selecionar", color = colors.textPrimary, fontSize = 15.sp) },
                                        leadingIcon = { Icon(Icons.Outlined.CheckCircle, null, tint = colors.textPrimary) },
                                        onClick = {
                                            showOverflowMenu = false
                                            selectionMode = true
                                            selectedIds.clear()
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = {
                                            val nextScale = TimelineScale.entries[(timelineScale.ordinal + 1) % TimelineScale.entries.size]
                                            Text("Visualização: ${nextScale.label}", color = colors.textPrimary, fontSize = 15.sp)
                                        },
                                        leadingIcon = { Icon(Icons.Outlined.GridView, null, tint = colors.textPrimary) },
                                        onClick = {
                                            showOverflowMenu = false
                                            timelineScale = TimelineScale.entries[(timelineScale.ordinal + 1) % TimelineScale.entries.size]
                                        }
                                    )
                                }
                                if (currentTab == GalleryTab.PICTURES) {
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                if (hideScreenshots) "Mostrar capturas de tela" else "Ocultar capturas de tela",
                                                color = colors.textPrimary,
                                                fontSize = 15.sp
                                            )
                                        },
                                        leadingIcon = {
                                            Icon(
                                                if (hideScreenshots) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                                null,
                                                tint = colors.textPrimary
                                            )
                                        },
                                        onClick = {
                                            showOverflowMenu = false
                                            hideScreenshots = !hideScreenshots
                                            MediaRepository.setHideScreenshots(context, hideScreenshots)
                                        }
                                    )
                                }
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            if (isDarkMode) "Mudar para Tema Claro" else "Mudar para Tema Escuro",
                                            color = colors.textPrimary,
                                            fontSize = 15.sp
                                        )
                                    },
                                    leadingIcon = { Icon(Icons.Outlined.DarkMode, null, tint = colors.textPrimary) },
                                    onClick = {
                                        showOverflowMenu = false
                                        isDarkMode = !isDarkMode
                                        MediaRepository.setDarkMode(context, isDarkMode)
                                    }
                                )
                            }
                        }
                    }
                }
            },
            headerExtra = {
                AnimatedVisibility(visible = showSearch && currentTab == GalleryTab.PICTURES) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Buscar por nome, álbum ou categoria...", fontSize = 14.sp) },
                            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = colors.primaryBlue) },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Outlined.Close, contentDescription = "Limpar")
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(26.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = colors.surfaceCard,
                                unfocusedContainerColor = colors.surfaceCard,
                                focusedBorderColor = colors.primaryBlue,
                                unfocusedBorderColor = colors.divider,
                                focusedTextColor = colors.textPrimary,
                                unfocusedTextColor = colors.textPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )
                        // One UI 8 Smart Search Chips
                        val smartQueries = listOf("Câmera", "Viagem", "Vídeos", "Editadas", "Screenshots", "Downloads", "Favoritos")
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(smartQueries) { chip ->
                                val selected = searchQuery.equals(chip, ignoreCase = true)
                                FilterChip(
                                    selected = selected,
                                    onClick = { searchQuery = if (selected) "" else chip },
                                    label = { Text(chip, fontSize = 12.sp) },
                                    shape = RoundedCornerShape(18.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = colors.primaryBlue,
                                        selectedLabelColor = Color.White,
                                        containerColor = colors.surfaceCard,
                                        labelColor = colors.textSecondary
                                    ),
                                    border = null
                                )
                            }
                        }
                    }
                }
            },
            bottomBar = {
                AnimatedContent(
                    targetState = selectionMode,
                    transitionSpec = {
                        (slideInVertically(spring(dampingRatio = 0.88f, stiffness = 360f)) { it / 2 } +
                            fadeIn(tween(200, easing = FastOutSlowInEasing))) togetherWith
                            (slideOutVertically(tween(160, easing = FastOutSlowInEasing)) { it / 2 } +
                                fadeOut(tween(150, easing = FastOutSlowInEasing)))
                    },
                    label = "main_bottom_bar_transition"
                ) { inSelection ->
                    if (inSelection) {
                        val selectedMainItems = displayedPictures.filter { selectedIds.contains(it.id) }
                        val selectedPhotos = selectedMainItems.filter { !it.isVideo }
                        SelectionBottomBar(
                            selectedCount = selectedMainItems.size,
                            canCollage = selectedPhotos.size in 2..6,
                            isPrivateRoute = false,
                            dropZoneBounds = dropZoneBounds,
                            hoveredDropZone = hoveredDropZone,
                            onShare = { shareItems(selectedMainItems) },
                            onMoveToAlbum = { albumActionMode = "move" },
                            onFavorite = {
                                MediaRepository.setFavorites(context, selectedMainItems.map { it.id }, true)
                                selectionMode = false
                                selectedIds.clear()
                                refreshMedia()
                                Toast.makeText(context, "Adicionado aos Favoritos", Toast.LENGTH_SHORT).show()
                            },
                            onCollage = {
                                editingCollageItems = selectedPhotos
                            },
                            onPrivate = {
                                MediaRepository.moveToPrivate(context, selectedMainItems.map { it.id })
                                selectionMode = false
                                selectedIds.clear()
                                refreshMedia()
                                Toast.makeText(context, "Movido para o Álbum Privado", Toast.LENGTH_SHORT).show()
                            },
                            onDelete = {
                                pendingTrashItems = selectedMainItems
                            }
                        )
                    } else {
                        OneUIFloatingCapsuleBottomBar(
                            currentTab = currentTab,
                            isSearchOpen = showSearch,
                            onSelectTab = { tab ->
                                if (tab == GalleryTab.PICTURES && currentTab == GalleryTab.PICTURES) {
                                    scrollToTopTrigger++
                                } else {
                                    currentTab = tab
                                }
                                if (tab != GalleryTab.PICTURES) showSearch = false
                            },
                            onToggleSearch = {
                                currentTab = GalleryTab.PICTURES
                                showSearch = !showSearch
                                if (!showSearch) searchQuery = ""
                            }
                        )
                    }
                }
            }
        ) {
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = {
                    val forward = targetState.ordinal >= initialState.ordinal
                    val slideSpec = spring<IntOffset>(dampingRatio = 0.90f, stiffness = 340f)
                    val enterOffset: (Int) -> Int = { w -> if (forward) (w * 0.05f).roundToInt() else -(w * 0.05f).roundToInt() }
                    val exitOffset: (Int) -> Int = { w -> if (forward) -(w * 0.05f).roundToInt() else (w * 0.05f).roundToInt() }
                    (slideInHorizontally(slideSpec, enterOffset) +
                        scaleIn(initialScale = 0.985f, animationSpec = tween(260, easing = FastOutSlowInEasing)) +
                        fadeIn(tween(260, easing = FastOutSlowInEasing))) togetherWith
                        (slideOutHorizontally(slideSpec, exitOffset) +
                            fadeOut(tween(180, easing = FastOutSlowInEasing)))
                },
                label = "main_tab_transition"
            ) { activeTab ->
            when (activeTab) {
                GalleryTab.PICTURES -> {
                    when {
                        isLoading && activeItems.isEmpty() -> {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(color = colors.primaryBlue)
                            }
                        }
                        displayedPictures.isEmpty() -> {
                            EmptyStateCard(
                                icon = Icons.Outlined.PhotoLibrary,
                                title = if (searchQuery.isNotBlank()) "Nenhum resultado" else "Sua Galeria está vazia",
                                subtitle = if (searchQuery.isNotBlank()) {
                                    "Tente outro termo de pesquisa."
                                } else {
                                    "Nenhuma foto ou vídeo encontrado no dispositivo."
                                },
                                actionLabel = null,
                                onAction = null
                            )
                        }
                        else -> {
                            MediaGridContent(
                                items = displayedPictures,
                                timelineScale = timelineScale,
                                onTimelineScaleChange = { newScale -> timelineScale = newScale },
                                selectionMode = selectionMode,
                                selectedIds = selectedIds,
                                thumbnailBounds = thumbnailBounds,
                                scrollToTopTrigger = scrollToTopTrigger,
                                dropZoneBounds = dropZoneBounds,
                                onHoveredDropZoneChange = { hoveredDropZone = it },
                                onRequestAlbumsTab = { currentTab = GalleryTab.ALBUMS },
                                onDropOnZone = { zone ->
                                    val targets = displayedPictures.filter { selectedIds.contains(it.id) }
                                    when (zone) {
                                        "move" -> albumActionMode = "move"
                                        "favorite" -> {
                                            MediaRepository.setFavorites(context, targets.map { it.id }, true)
                                            selectionMode = false
                                            selectedIds.clear()
                                            refreshMedia()
                                            Toast.makeText(context, "Adicionado aos Favoritos", Toast.LENGTH_SHORT).show()
                                        }
                                        "private" -> {
                                            MediaRepository.moveToPrivate(context, targets.map { it.id })
                                            selectionMode = false
                                            selectedIds.clear()
                                            refreshMedia()
                                            Toast.makeText(context, "Movido para o Álbum Privado", Toast.LENGTH_SHORT).show()
                                        }
                                        "delete" -> pendingTrashItems = targets
                                    }
                                },
                                onToggleSelect = { id ->
                                    if (selectedIds.contains(id)) selectedIds.remove(id) else selectedIds.add(id)
                                    if (selectedIds.isEmpty()) selectionMode = false
                                },
                                onEnterSelection = { id ->
                                    selectionMode = true
                                    if (!selectedIds.contains(id)) selectedIds.add(id)
                                },
                                onItemClick = { idx ->
                                    viewerRequest = Triple(displayedPictures, idx, false)
                                }
                            )
                        }
                    }
                }

                GalleryTab.ALBUMS -> {
                    AlbumsTabContent(
                        albums = albums,
                        activeItems = activeItems,
                        privateCount = privateItems.size,
                        trashedCount = trashedItems.size,
                        selectionMode = selectionMode,
                        selectedCount = selectedIds.size,
                        onAlbumClick = { album ->
                            if (selectionMode && selectedIds.isNotEmpty()) {
                                val targets = allMedia.filter { selectedIds.contains(it.id) }
                                selectionMode = false
                                selectedIds.clear()
                                performMoveToAlbumWithUndo(targets, album.id, album.name)
                            } else {
                                collectionRoute = CollectionRoute.Album(album)
                            }
                        },
                        onAlbumLongClick = { album -> albumMenuTarget = album },
                        onOpenFavorites = { collectionRoute = CollectionRoute.Favorites },
                        onOpenVideos = { collectionRoute = CollectionRoute.Videos },
                        onOpenRecent = { collectionRoute = CollectionRoute.Recent },
                        onOpenPrivate = { openPrivateAlbum() },
                        onOpenTrash = { collectionRoute = CollectionRoute.Trash }
                    )
                }

                GalleryTab.STORIES -> {
                    StoriesTabContent(
                        stories = stories,
                        onPlayStory = { story -> activeStory = story },
                        onDeleteCustomStory = { story -> storyDeleteTarget = story }
                    )
                }

                GalleryTab.MENU -> {
                    MenuTabContent(
                        favoritesCount = activeItems.count { it.isFavorite },
                        videosCount = activeItems.count { it.isVideo },
                        recentCount = activeItems.take(30).size,
                        privateCount = privateItems.size,
                        trashCount = trashedItems.size,
                        isDarkMode = isDarkMode,
                        onOpenFavorites = { collectionRoute = CollectionRoute.Favorites },
                        onOpenVideos = { collectionRoute = CollectionRoute.Videos },
                        onOpenRecent = { collectionRoute = CollectionRoute.Recent },
                        onOpenPrivate = { openPrivateAlbum() },
                        onChangePrivatePin = { openChangePrivatePin() },
                        onOpenTrash = { collectionRoute = CollectionRoute.Trash },
                        onToggleDarkMode = { dark ->
                            isDarkMode = dark
                            MediaRepository.setDarkMode(context, dark)
                        }
                    )
                }
            }
            }
        }

        if (showPinDialogMode != null) {
            val isChanging = showPinDialogMode == "change_pin"
            AlertDialog(
                onDismissRequest = { showPinDialogMode = null },
                containerColor = colors.surfaceCard,
                shape = OneUIShapeMedium,
                title = {
                    Text(
                        text = if (isChanging) "Alterar PIN do Álbum Privado" else "Álbum Privado",
                        color = colors.textPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = if (isChanging) {
                                "Digite um novo PIN de 4 dígitos para proteger suas fotos privadas."
                            } else {
                                "Digite o PIN de 4 dígitos (padrão: 0000)."
                            },
                            color = colors.textSecondary,
                            fontSize = 13.sp
                        )
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = { v ->
                                val digits = v.filter { it.isDigit() }.take(4)
                                pinInput = digits
                                pinError = null
                            },
                            singleLine = true,
                            label = { Text("PIN (4 dígitos)") },
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            isError = pinError != null,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (pinError != null) {
                            Text(
                                text = pinError!!,
                                color = colors.galleryRose,
                                fontSize = 12.sp
                            )
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (isChanging) {
                                if (pinInput.length == 4) {
                                    MediaRepository.setPrivatePin(context, pinInput)
                                    showPinDialogMode = null
                                    Toast.makeText(context, "PIN atualizado!", Toast.LENGTH_SHORT).show()
                                } else {
                                    pinError = "O PIN deve ter exatamente 4 números."
                                }
                            } else {
                                val expected = MediaRepository.getPrivatePin(context)
                                if (pinInput == expected) {
                                    showPinDialogMode = null
                                    collectionRoute = CollectionRoute.Private
                                } else {
                                    pinError = "PIN incorreto. Tente novamente."
                                }
                            }
                        }
                    ) {
                        Text(
                            text = if (isChanging) "Salvar" else "Desbloquear",
                            color = colors.primaryBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showPinDialogMode = null }) {
                        Text("Cancelar", color = colors.textSecondary)
                    }
                }
            )
        }
            }
            }

            val trashTargets = pendingTrashItems
            if (trashTargets != null && trashTargets.isNotEmpty()) {
                AlertDialog(
                    onDismissRequest = { pendingTrashItems = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = if (trashTargets.size == 1) "Mover para a Lixeira?" else "Mover ${trashTargets.size} itens para a Lixeira?",
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    text = {
                        Text(
                            text = "Os itens selecionados serão movidos para a Lixeira e poderão ser restaurados depois.",
                            color = colors.textSecondary
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                pendingTrashItems = null
                                selectionMode = false
                                selectedIds.clear()
                                performMoveToTrashWithUndo(trashTargets)
                            }
                        ) {
                            Text("Mover para a Lixeira", color = colors.galleryRose, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { pendingTrashItems = null }) {
                            Text("Cancelar", color = colors.primaryBlue)
                        }
                    }
                )
            }

            val permTargets = pendingPermanentDeleteItems
            if (permTargets != null && permTargets.isNotEmpty()) {
                AlertDialog(
                    onDismissRequest = { pendingPermanentDeleteItems = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = if (permTargets.size == 1) "Excluir permanentemente?" else "Excluir ${permTargets.size} itens permanentemente?",
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    text = {
                        Text(
                            text = "Esta ação não pode ser desfeita. Os itens selecionados serão apagados definitivamente do dispositivo.",
                            color = colors.textSecondary
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                pendingPermanentDeleteItems = null
                                scope.launch {
                                    MediaRepository.deletePermanently(context, permTargets)
                                    selectionMode = false
                                    selectedIds.clear()
                                    refreshMedia()
                                    Toast.makeText(
                                        context,
                                        if (permTargets.size == 1) "Item excluído permanentemente" else "${permTargets.size} itens excluídos permanentemente",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        ) {
                            Text("Excluir permanentemente", color = colors.galleryRose, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { pendingPermanentDeleteItems = null }) {
                            Text("Cancelar", color = colors.primaryBlue)
                        }
                    }
                )
            }

            val pickerActionMode = albumActionMode
            if (pickerActionMode != null && !showCreateAlbumDialog) {
                val actionTargets = allMedia.filter { selectedIds.contains(it.id) }
                AlertDialog(
                    onDismissRequest = { albumActionMode = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = if (pickerActionMode == "copy") "Copiar para álbum" else "Mover para álbum",
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    text = {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 320.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            item(key = "create_new_album_row") {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(colors.primaryBlue.copy(alpha = 0.12f))
                                        .clickable {
                                            newAlbumName = ""
                                            showCreateAlbumDialog = true
                                        }
                                        .padding(horizontal = 12.dp, vertical = 12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CreateNewFolder,
                                        contentDescription = null,
                                        tint = colors.primaryBlue,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = "+ Criar novo álbum",
                                        color = colors.primaryBlue,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            items(albums, key = { it.id }) { album ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable(enabled = actionTargets.isNotEmpty()) {
                                            albumActionMode = null
                                            selectionMode = false
                                            selectedIds.clear()
                                            if (pickerActionMode == "copy") {
                                                scope.launch {
                                                    val copied = MediaRepository.copyItemsToAlbum(
                                                        context = context,
                                                        items = actionTargets,
                                                        targetAlbumId = album.id,
                                                        targetAlbumName = album.name
                                                    )
                                                    customAlbumsVersion++
                                                    refreshMedia()
                                                    Toast.makeText(
                                                        context,
                                                        if (copied > 0) "$copied foto(s) copiada(s) para ${album.name}" else "Apenas fotos podem ser copiadas",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                            } else {
                                                performMoveToAlbumWithUndo(
                                                    targets = actionTargets,
                                                    targetAlbumId = album.id,
                                                    targetAlbumName = album.name
                                                )
                                            }
                                        }
                                        .padding(horizontal = 12.dp, vertical = 10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Folder,
                                        contentDescription = null,
                                        tint = colors.textPrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = album.name,
                                        color = colors.textPrimary,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = "${album.items.size}",
                                        color = colors.textSecondary,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    },
                    confirmButton = {},
                    dismissButton = {
                        TextButton(onClick = { albumActionMode = null }) {
                            Text("Cancelar", color = colors.textSecondary)
                        }
                    }
                )
            }

            if (showCreateAlbumDialog) {
                AlertDialog(
                    onDismissRequest = { showCreateAlbumDialog = false },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = "Criar novo álbum",
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    text = {
                        OutlinedTextField(
                            value = newAlbumName,
                            onValueChange = { newAlbumName = it },
                            singleLine = true,
                            label = { Text("Nome do álbum") },
                            placeholder = { Text("Ex.: Viagem, Favoritas...") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    confirmButton = {
                        TextButton(
                            enabled = newAlbumName.trim().isNotEmpty(),
                            onClick = {
                                val (createdId, createdName) = MediaRepository.createCustomAlbum(context, newAlbumName)
                                val actionTargets = allMedia.filter { selectedIds.contains(it.id) }
                                val pendingMode = albumActionMode
                                showCreateAlbumDialog = false
                                albumActionMode = null
                                newAlbumName = ""
                                customAlbumsVersion++
                                if (actionTargets.isNotEmpty() && (pendingMode != null || selectionMode)) {
                                    selectionMode = false
                                    selectedIds.clear()
                                    if (pendingMode == "copy") {
                                        scope.launch {
                                            val copied = MediaRepository.copyItemsToAlbum(
                                                context = context,
                                                items = actionTargets,
                                                targetAlbumId = createdId,
                                                targetAlbumName = createdName
                                            )
                                            customAlbumsVersion++
                                            refreshMedia()
                                            Toast.makeText(
                                                context,
                                                "Álbum \"$createdName\" criado com $copied foto(s)!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    } else {
                                        performMoveToAlbumWithUndo(
                                            targets = actionTargets,
                                            targetAlbumId = createdId,
                                            targetAlbumName = createdName
                                        )
                                    }
                                } else {
                                    Toast.makeText(context, "Álbum \"$createdName\" criado!", Toast.LENGTH_SHORT).show()
                                }
                            }
                        ) {
                            Text("Criar", color = colors.primaryBlue, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showCreateAlbumDialog = false }) {
                            Text("Cancelar", color = colors.textSecondary)
                        }
                    }
                )
            }

            if (currentViewer != null) {
                val (viewerList, initialIdx, isTrash) = currentViewer
                val isPrivateRouteViewer = collectionRoute is CollectionRoute.Private && !isTrash
                val syncedList = remember(viewerList, allMedia, isPrivateRouteViewer) {
                    val map = allMedia.associateBy { it.id }
                    viewerList.mapNotNull { map[it.id] }.filter {
                        when {
                            isTrash -> it.isTrashed
                            isPrivateRouteViewer -> !it.isTrashed && it.isPrivate
                            else -> !it.isTrashed && !it.isPrivate
                        }
                    }
                }
                if (syncedList.isEmpty()) {
                    viewerRequest = null
                } else {
                    ViewerScreen(
                        items = syncedList,
                        initialIndex = initialIdx.coerceIn(0, syncedList.lastIndex),
                        thumbnailBounds = thumbnailBounds,
                        thumbnailCornerDp = timelineScale.cornerDp,
                        isTrashMode = isTrash,
                        isPrivateMode = isPrivateRouteViewer,
                        onBack = { viewerRequest = null },
                        onToggleFavorite = { item ->
                            MediaRepository.toggleFavorite(context, item.id)
                            refreshMedia()
                        },
                        onTogglePrivate = { item ->
                            if (item.isPrivate) {
                                MediaRepository.removeFromPrivate(context, listOf(item.id))
                                Toast.makeText(context, "Removido do Álbum Privado", Toast.LENGTH_SHORT).show()
                            } else {
                                MediaRepository.moveToPrivate(context, listOf(item.id))
                                Toast.makeText(context, "Movido para o Álbum Privado", Toast.LENGTH_SHORT).show()
                            }
                            refreshMedia()
                        },
                        onEdit = { item -> editingItem = item },
                        onShare = { item -> shareItems(listOf(item)) },
                        onShareClean = { item -> shareItemsClean(listOf(item)) },
                        onMediaChanged = { refreshMedia() },
                        onTrashOrRestore = { item ->
                            if (isTrash) {
                                MediaRepository.restoreFromTrash(context, listOf(item.id))
                                refreshMedia()
                                Toast.makeText(context, "Restaurado para a galeria", Toast.LENGTH_SHORT).show()
                            } else {
                                performMoveToTrashWithUndo(listOf(item))
                            }
                        },
                        onPermanentDelete = { item ->
                            scope.launch {
                                MediaRepository.deletePermanently(context, listOf(item))
                                refreshMedia()
                            }
                        }
                    )
                }
            }

            AnimatedVisibility(
                visible = editingItem != null,
                enter = fadeIn(tween(240, easing = FastOutSlowInEasing)) +
                    slideInVertically(spring(dampingRatio = 0.90f, stiffness = 320f)) { it / 14 } +
                    scaleIn(initialScale = 0.97f, animationSpec = tween(240, easing = FastOutSlowInEasing)),
                exit = fadeOut(tween(180, easing = FastOutSlowInEasing)) +
                    slideOutVertically(tween(200, easing = FastOutSlowInEasing)) { it / 18 } +
                    scaleOut(targetScale = 0.97f, animationSpec = tween(200, easing = FastOutSlowInEasing))
            ) {
                val item = lastEditingItem
                if (item != null) {
                    EditorScreen(
                        item = item,
                        onBack = { editingItem = null },
                        onSaved = {
                            editingItem = null
                            viewerRequest = null
                            refreshMedia()
                        }
                    )
                }
            }

            AnimatedVisibility(
                visible = editingCollageItems != null,
                enter = fadeIn(tween(240, easing = FastOutSlowInEasing)) +
                    slideInVertically(spring(dampingRatio = 0.90f, stiffness = 320f)) { it / 14 } +
                    scaleIn(initialScale = 0.97f, animationSpec = tween(240, easing = FastOutSlowInEasing)),
                exit = fadeOut(tween(180, easing = FastOutSlowInEasing)) +
                    slideOutVertically(tween(200, easing = FastOutSlowInEasing)) { it / 18 } +
                    scaleOut(targetScale = 0.97f, animationSpec = tween(200, easing = FastOutSlowInEasing))
            ) {
                val collage = lastCollageItems
                if (collage != null) {
                    CollageScreen(
                        items = collage,
                        onBack = { editingCollageItems = null },
                        onSaved = {
                            editingCollageItems = null
                            selectionMode = false
                            selectedIds.clear()
                            refreshMedia()
                        }
                    )
                }
            }

            AnimatedVisibility(
                visible = activeStory != null,
                enter = fadeIn(tween(260, easing = FastOutSlowInEasing)) +
                    scaleIn(initialScale = 0.96f, animationSpec = spring(dampingRatio = 0.90f, stiffness = 320f)),
                exit = fadeOut(tween(200, easing = FastOutSlowInEasing)) +
                    scaleOut(targetScale = 0.96f, animationSpec = tween(200, easing = FastOutSlowInEasing))
            ) {
                val story = lastStory
                if (story != null) {
                    StoryPlayerOverlay(
                        story = story,
                        canSave = story.id.startsWith("selection_story_"),
                        onSaveStory = {
                            activeStory = null
                            storyTitleInput = ""
                            storyToSaveItems = story.items
                        },
                        onClose = { activeStory = null }
                    )
                }
            }

            val savingStoryItems = storyToSaveItems
            if (savingStoryItems != null) {
                AlertDialog(
                    onDismissRequest = { storyToSaveItems = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text("Salvar na aba Histórias", color = colors.textPrimary, fontWeight = FontWeight.SemiBold)
                    },
                    text = {
                        OutlinedTextField(
                            value = storyTitleInput,
                            onValueChange = { storyTitleInput = it },
                            singleLine = true,
                            label = { Text("Nome da história") },
                            placeholder = { Text("Ex.: Fim de semana, Família...") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                val saved = MediaRepository.saveCustomStory(
                                    context = context,
                                    title = storyTitleInput,
                                    mediaIds = savingStoryItems.map { it.id }
                                )
                                storyToSaveItems = null
                                selectionMode = false
                                selectedIds.clear()
                                if (saved != null) {
                                    storiesVersion++
                                    currentTab = GalleryTab.STORIES
                                    Toast.makeText(context, "História \"${saved.title}\" salva!", Toast.LENGTH_SHORT).show()
                                }
                            }
                        ) {
                            Text("Salvar", color = colors.primaryBlue, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { storyToSaveItems = null }) {
                            Text("Cancelar", color = colors.textSecondary)
                        }
                    }
                )
            }

            val deletingStory = storyDeleteTarget
            if (deletingStory != null) {
                AlertDialog(
                    onDismissRequest = { storyDeleteTarget = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text("Remover história salva?", color = colors.textPrimary, fontWeight = FontWeight.SemiBold)
                    },
                    text = {
                        Text(
                            "A história \"${deletingStory.title}\" será removida da aba Histórias, sem apagar suas fotos.",
                            color = colors.textSecondary
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                MediaRepository.deleteCustomStory(context, deletingStory.id)
                                storiesVersion++
                                storyDeleteTarget = null
                                Toast.makeText(context, "História removida", Toast.LENGTH_SHORT).show()
                            }
                        ) {
                            Text("Remover", color = colors.galleryRose, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { storyDeleteTarget = null }) {
                            Text("Cancelar", color = colors.textSecondary)
                        }
                    }
                )
            }

            val targetAlbumMenu = albumMenuTarget
            if (targetAlbumMenu != null) {
                AlertDialog(
                    onDismissRequest = { albumMenuTarget = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = targetAlbumMenu.name,
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        val nowPinned = MediaRepository.togglePinAlbum(context, targetAlbumMenu.id)
                                        customAlbumsVersion++
                                        albumMenuTarget = null
                                        Toast.makeText(
                                            context,
                                            if (nowPinned) "Álbum fixado no topo" else "Álbum desafixado",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                    .padding(horizontal = 10.dp, vertical = 12.dp)
                            ) {
                                Icon(Icons.Rounded.PushPin, null, tint = colors.primaryBlue, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = if (targetAlbumMenu.isPinned) "Desafixar do topo" else "Fixar no topo",
                                    color = colors.textPrimary,
                                    fontSize = 15.sp
                                )
                            }
                            if (targetAlbumMenu.items.isNotEmpty()) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable {
                                            coverPickerAlbum = targetAlbumMenu
                                            albumMenuTarget = null
                                        }
                                        .padding(horizontal = 10.dp, vertical = 12.dp)
                                ) {
                                    Icon(Icons.Outlined.PhotoLibrary, null, tint = colors.textPrimary, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = "Alterar capa do álbum",
                                        color = colors.textPrimary,
                                        fontSize = 15.sp
                                    )
                                }
                            }
                        }
                    },
                    confirmButton = {},
                    dismissButton = {
                        TextButton(onClick = { albumMenuTarget = null }) {
                            Text("Fechar", color = colors.textSecondary)
                        }
                    }
                )
            }

            val pickingCoverFor = coverPickerAlbum
            if (pickingCoverFor != null) {
                AlertDialog(
                    onDismissRequest = { coverPickerAlbum = null },
                    containerColor = colors.surfaceCard,
                    shape = OneUIShapeMedium,
                    title = {
                        Text(
                            text = "Capa: ${pickingCoverFor.name}",
                            color = colors.textPrimary,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    text = {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 290.dp)
                        ) {
                            items(pickingCoverFor.items.take(36), key = { it.id }) { candidate ->
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(candidate.uri)
                                        .size(180)
                                        .allowRgb565(true)
                                        .crossfade(false)
                                        .build(),
                                    contentDescription = candidate.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable {
                                            MediaRepository.setCustomAlbumCover(context, pickingCoverFor.id, candidate.uri.toString())
                                            customAlbumsVersion++
                                            coverPickerAlbum = null
                                            Toast.makeText(context, "Capa do álbum atualizada!", Toast.LENGTH_SHORT).show()
                                        }
                                )
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                MediaRepository.setCustomAlbumCover(context, pickingCoverFor.id, null)
                                customAlbumsVersion++
                                coverPickerAlbum = null
                                Toast.makeText(context, "Capa restaurada para padrão", Toast.LENGTH_SHORT).show()
                            }
                        ) {
                            Text("Padrão", color = colors.primaryBlue)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { coverPickerAlbum = null }) {
                            Text("Cancelar", color = colors.textSecondary)
                        }
                    }
                )
            }

            AnimatedVisibility(
                visible = undoBanner != null,
                enter = fadeIn(tween(200)) + slideInVertically { it / 2 },
                exit = fadeOut(tween(180)) + slideOutVertically { it / 2 },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 86.dp, start = 16.dp, end = 16.dp)
            ) {
                val banner = undoBanner
                if (banner != null) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = colors.surfaceElevated,
                        shadowElevation = 10.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.6.dp, colors.floatingBorder, RoundedCornerShape(24.dp))
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 6.dp, bottom = 6.dp)
                        ) {
                            Text(
                                text = banner.message,
                                color = colors.textPrimary,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(
                                onClick = {
                                    val action = banner.onUndo
                                    undoBanner = null
                                    action()
                                }
                            ) {
                                Text("Desfazer", color = colors.primaryBlue, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OneUICircularGlassAction(
    icon: ImageVector,
    description: String,
    tint: Color,
    onClick: () -> Unit
) {
    val colors = LocalOneUIColors.current
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = colors.floatingPill,
        modifier = Modifier
            .size(38.dp)
            .border(0.6.dp, colors.floatingBorder, CircleShape)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = description,
                tint = tint,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

private class SlotRectHolder(var rect: Rect? = null)

/** Estado do arraste para selecionar várias fotos (seleção por "deslizar o dedo"). */
private class DragSelectState {
    var dragging by mutableStateOf(false)
    var anchorIdx = -1
    var lastIdx = -1
    var lastX = 0f
    var lastY = 0f
    var edgeSpeed = 0f
    val added = HashSet<Long>()
}

/**
 * Efeito "cobra": as fotos selecionadas seguem o dedo em cadeia (cada segmento persegue o anterior).
 * A cadeia é atualizada por frame e lida apenas na fase de desenho dos thumbnails.
 */
private class SnakeState {
    companion object {
        const val K = 14
    }

    var active by mutableStateOf(false)
    var tick by mutableIntStateOf(0)
    val progress = Animatable(0f)
    val chainX = FloatArray(K)
    val chainY = FloatArray(K)
    var fingerX = 0f
    var fingerY = 0f
    val ranks = HashMap<Long, Int>()

    fun reset(x: Float, y: Float) {
        fingerX = x
        fingerY = y
        for (i in 0 until K) {
            chainX[i] = x
            chainY[i] = y
        }
    }

    fun step(dtSec: Float) {
        val a = 1f - exp(-dtSec * 17f)
        chainX[0] += (fingerX - chainX[0]) * (1f - exp(-dtSec * 26f))
        chainY[0] += (fingerY - chainY[0]) * (1f - exp(-dtSec * 26f))
        for (i in 1 until K) {
            chainX[i] += (chainX[i - 1] - chainX[i]) * a
            chainY[i] += (chainY[i - 1] - chainY[i]) * a
        }
        tick++
    }
}

private class GridFlipTracker {
    val currentBounds = HashMap<Long, Rect>()
    val visualBounds = HashMap<Long, Rect>()
    val previousBounds = HashMap<Long, Rect>()
    var activeScale: TimelineScale? = null
    var isZoomingOut: Boolean = false
    var generation: Int = 0

    fun onScaleSync(newScale: TimelineScale) {
        val prev = activeScale
        if (prev != null && prev != newScale) {
            isZoomingOut = newScale.ordinal > prev.ordinal
            previousBounds.clear()
            if (visualBounds.isNotEmpty()) {
                previousBounds.putAll(visualBounds)
            } else {
                previousBounds.putAll(currentBounds)
            }
            generation++
        }
        activeScale = newScale
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MediaGridContent(
    items: List<MediaItem>,
    timelineScale: TimelineScale,
    onTimelineScaleChange: (TimelineScale) -> Unit,
    selectionMode: Boolean,
    selectedIds: List<Long>,
    thumbnailBounds: MutableMap<Long, Rect>,
    trashDaysMap: Map<Long, Int>? = null,
    scrollToTopTrigger: Int = 0,
    dropZoneBounds: Map<String, Rect>? = null,
    onHoveredDropZoneChange: (String?) -> Unit = {},
    onDropOnZone: (String) -> Unit = {},
    onRequestAlbumsTab: (() -> Unit)? = null,
    onToggleSelect: (Long) -> Unit,
    onEnterSelection: (Long) -> Unit,
    onItemClick: (Int) -> Unit
) {
    val colors = LocalOneUIColors.current
    val density = LocalDensity.current
    val gridState = rememberLazyGridState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(scrollToTopTrigger) {
        if (scrollToTopTrigger > 0) {
            runCatching { gridState.animateScrollToItem(0) }
        }
    }

    val indexById = remember(items) {
        items.mapIndexed { index, item -> item.id to index }.toMap()
    }
    // O(1) por item em vez de List.contains (O(n)) em cada célula
    val selectedSet by remember(selectedIds) { derivedStateOf { selectedIds.toHashSet() } }

    // ---- Agrupamentos: escala atual síncrona, demais pré-calculadas em background ----
    val groupingCache = remember(items) { HashMap<TimelineScale, List<Pair<String, List<MediaItem>>>>() }
    val grouped = groupingCache.getOrPut(timelineScale) { groupMediaByTimelineScale(items, timelineScale) }
    LaunchedEffect(items) {
        val missing = TimelineScale.entries.filter { !groupingCache.containsKey(it) }
        if (missing.isNotEmpty()) {
            val computed = withContext(Dispatchers.Default) {
                missing.associateWith { groupMediaByTimelineScale(items, it) }
            }
            computed.forEach { (k, v) -> if (!groupingCache.containsKey(k)) groupingCache[k] = v }
        }
    }

    // ---- Transição FLIP lida apenas na fase de desenho (zero recomposições por frame) ----
    val flipTracker = remember { GridFlipTracker() }
    flipTracker.onScaleSync(timelineScale)
    val generation = flipTracker.generation
    val flipAnim = remember(generation) { Animatable(if (generation == 0) 1f else 0f) }
    LaunchedEffect(generation) {
        if (generation > 0) {
            flipAnim.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.84f,
                    stiffness = 300f
                )
            )
        }
    }
    val flipProgressProvider: () -> Float = remember(flipAnim) {
        { flipAnim.value.coerceIn(0f, 1f) }
    }

    // ---- Pinça: valor visual lido apenas na fase de desenho ----
    val pinchVisual = remember { mutableFloatStateOf(1f) }
    val pinchScaleProvider: () -> Float = remember(pinchVisual) {
        { pinchVisual.floatValue }
    }
    val releaseJob = remember { arrayOfNulls<Job>(1) }
    val currentScale by rememberUpdatedState(timelineScale)
    val currentOnScaleChange by rememberUpdatedState(onTimelineScaleChange)

    // ---- Seleção por arraste + efeito cobra ----
    val haptic = LocalHapticFeedback.current
    val dragSel = remember { DragSelectState() }
    val snake = remember { SnakeState() }
    val currentItems by rememberUpdatedState(items)
    val currentIndexById by rememberUpdatedState(indexById)
    val currentOnToggle by rememberUpdatedState(onToggleSelect)
    val currentOnEnter by rememberUpdatedState(onEnterSelection)
    val currentDropZoneBounds by rememberUpdatedState(dropZoneBounds)
    val currentOnHoveredDropChange by rememberUpdatedState(onHoveredDropZoneChange)
    val currentOnDropOnZone by rememberUpdatedState(onDropOnZone)
    var boxRoot by remember { mutableStateOf(Offset.Zero) }

    fun hitTestItem(x: Float, y: Float): Long? {
        val xi = x.roundToInt()
        val yi = y.roundToInt()
        for (info in gridState.layoutInfo.visibleItemsInfo) {
            val key = info.key as? Long ?: continue
            val o = info.offset
            val s = info.size
            if (xi >= o.x && xi < o.x + s.width && yi >= o.y && yi < o.y + s.height) return key
        }
        return null
    }

    fun applyDragSelection(x: Float, y: Float) {
        val id = hitTestItem(x, y) ?: return
        val idx = currentIndexById[id] ?: return
        if (idx == dragSel.lastIdx || dragSel.anchorIdx < 0) return
        dragSel.lastIdx = idx
        val lo = minOf(dragSel.anchorIdx, idx)
        val hi = maxOf(dragSel.anchorIdx, idx)
        val list = currentItems
        val range = HashSet<Long>()
        for (i in lo..hi) {
            if (i in list.indices) range.add(list[i].id)
        }
        range.forEach { rid ->
            if (!selectedIds.contains(rid)) {
                currentOnToggle(rid)
                dragSel.added.add(rid)
            }
        }
        dragSel.added.toList().forEach { rid ->
            if (rid !in range) {
                if (selectedIds.contains(rid)) currentOnToggle(rid)
                dragSel.added.remove(rid)
            }
        }
    }

    // Rolagem automática ao arrastar perto das bordas
    LaunchedEffect(dragSel.dragging) {
        if (dragSel.dragging) {
            while (true) {
                withFrameNanos { }
                val v = dragSel.edgeSpeed
                if (v != 0f) {
                    gridState.dispatchRawDelta(v)
                    applyDragSelection(dragSel.lastX, dragSel.lastY)
                }
            }
        }
    }

    // Atualização da cadeia da cobra a cada frame enquanto ativa
    LaunchedEffect(snake.active) {
        if (snake.active) {
            var last = 0L
            while (true) {
                withFrameNanos { now ->
                    val dt = if (last == 0L) 0.016f else ((now - last) / 1_000_000_000f).coerceIn(0.001f, 0.05f)
                    last = now
                    snake.step(dt)
                }
            }
        }
    }

    // Índices para o Fast Scrubber na borda direita
    val scrubberIndexData = remember(grouped) {
        val offsets = ArrayList<Pair<Int, String>>(grouped.size)
        var cursor = 0
        for ((label, groupItems) in grouped) {
            offsets.add(cursor to label)
            cursor += 1 + groupItems.size
        }
        offsets to cursor.coerceAtLeast(1)
    }
    val groupOffsets = scrubberIndexData.first
    val totalGridEntries = scrubberIndexData.second

    var isScrubberDragging by remember { mutableStateOf(false) }
    var scrubberFraction by remember { mutableFloatStateOf(0f) }
    var scrubberActiveLabel by remember { mutableStateOf("") }
    var showScrubber by remember { mutableStateOf(false) }
    var trackHeightPx by remember { mutableFloatStateOf(1f) }

    LaunchedEffect(gridState.isScrollInProgress, isScrubberDragging) {
        if (gridState.isScrollInProgress || isScrubberDragging) {
            showScrubber = true
        } else {
            delay(1300L)
            showScrubber = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { boxRoot = it.positionInRoot() }
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                    val pointerId = down.id
                    val slop = viewConfiguration.touchSlop
                    var canceled = false
                    var curX = down.position.x
                    var curY = down.position.y
                    withTimeoutOrNull(viewConfiguration.longPressTimeoutMillis) {
                        while (!canceled) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            if (event.changes.count { it.pressed } >= 2) {
                                canceled = true
                            } else {
                                val ch = event.changes.firstOrNull { it.id == pointerId }
                                if (ch == null || !ch.pressed) {
                                    canceled = true
                                } else {
                                    curX = ch.position.x
                                    curY = ch.position.y
                                    if (hypot(curX - down.position.x, curY - down.position.y) > slop) {
                                        canceled = true
                                    }
                                }
                            }
                        }
                    }
                    if (canceled) return@awaitEachGesture

                    val hitId = hitTestItem(curX, curY) ?: return@awaitEachGesture
                    val hitIdx = currentIndexById[hitId] ?: return@awaitEachGesture
                    val startSnake = selectedIds.contains(hitId)
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)

                    if (startSnake) {
                        val center = thumbnailBounds[hitId]?.center
                        snake.ranks.clear()
                        if (center != null) {
                            selectedIds
                                .mapNotNull { sid -> thumbnailBounds[sid]?.let { r -> sid to hypot(r.center.x - center.x, r.center.y - center.y) } }
                                .sortedBy { it.second }
                                .forEachIndexed { i, p -> snake.ranks[p.first] = i }
                        }
                        snake.reset(boxRoot.x + curX, boxRoot.y + curY)
                        snake.active = true
                        scope.launch {
                            snake.progress.animateTo(
                                1f,
                                spring(dampingRatio = 0.80f, stiffness = 380f)
                            )
                        }
                    } else {
                        if (!selectedIds.contains(hitId)) currentOnEnter(hitId)
                        dragSel.added.clear()
                        dragSel.anchorIdx = hitIdx
                        dragSel.lastIdx = hitIdx
                        dragSel.lastX = curX
                        dragSel.lastY = curY
                        dragSel.edgeSpeed = 0f
                        dragSel.dragging = true
                    }

                    val edgePx = 88.dp.toPx()
                    val maxSpeed = 24f
                    var lastHoveredZone: String? = null
                    try {
                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            val ch = event.changes.firstOrNull { it.id == pointerId } ?: break
                            ch.consume()
                            if (!ch.pressed) break
                            curX = ch.position.x
                            curY = ch.position.y
                            if (startSnake) {
                                val absX = boxRoot.x + curX
                                val absY = boxRoot.y + curY
                                snake.fingerX = absX
                                snake.fingerY = absY
                                val hitZone = currentDropZoneBounds?.entries?.firstOrNull { (_, rect) ->
                                    rect.contains(Offset(absX, absY))
                                }?.key
                                if (hitZone != lastHoveredZone) {
                                    lastHoveredZone = hitZone
                                    currentOnHoveredDropChange(hitZone)
                                    if (hitZone != null) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                }
                            } else {
                                dragSel.lastX = curX
                                dragSel.lastY = curY
                                val h = size.height.toFloat()
                                dragSel.edgeSpeed = when {
                                    curY < edgePx -> -((edgePx - curY) / edgePx).coerceIn(0f, 1f) * maxSpeed
                                    curY > h - edgePx -> ((curY - (h - edgePx)) / edgePx).coerceIn(0f, 1f) * maxSpeed
                                    else -> 0f
                                }
                                applyDragSelection(curX, curY)
                            }
                        }
                    } finally {
                        if (startSnake) {
                            val droppedZone = lastHoveredZone
                            lastHoveredZone = null
                            currentOnHoveredDropChange(null)
                            if (droppedZone != null) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                currentOnDropOnZone(droppedZone)
                            }
                            scope.launch {
                                snake.progress.animateTo(
                                    0f,
                                    spring(dampingRatio = 0.78f, stiffness = 300f)
                                )
                                snake.active = false
                            }
                        } else {
                            dragSel.dragging = false
                            dragSel.edgeSpeed = 0f
                            dragSel.anchorIdx = -1
                            dragSel.added.clear()
                        }
                    }
                }
            }
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    var accum = 1f
                    try {
                        do {
                            val event = awaitPointerEvent()
                            if (!snake.active && event.changes.count { it.pressed } >= 2) {
                                val zoom = event.calculateZoom()
                                if (zoom != 1f) {
                                    releaseJob[0]?.cancel()
                                    accum = (accum * zoom).coerceIn(0.65f, 1.45f)
                                    val s = currentScale
                                    if (accum > 1.20f && s.ordinal > 0) {
                                        currentOnScaleChange(TimelineScale.entries[s.ordinal - 1])
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        accum = 1f
                                    } else if (accum < 0.82f && s.ordinal < TimelineScale.entries.lastIndex) {
                                        currentOnScaleChange(TimelineScale.entries[s.ordinal + 1])
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        accum = 1f
                                    }
                                    pinchVisual.floatValue = (1f + (accum - 1f) * 0.14f).coerceIn(0.90f, 1.10f)
                                    event.changes.forEach { if (it.positionChanged()) it.consume() }
                                }
                            }
                        } while (event.changes.any { it.pressed })
                    } finally {
                        val from = pinchVisual.floatValue
                        if (from != 1f) {
                            releaseJob[0] = scope.launch {
                                animate(
                                    initialValue = from,
                                    targetValue = 1f,
                                    animationSpec = spring(
                                        dampingRatio = 0.8f,
                                        stiffness = Spring.StiffnessMedium
                                    )
                                ) { v, _ -> pinchVisual.floatValue = v }
                            }
                        }
                    }
                }
            }
    ) {
        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Fixed(timelineScale.columns),
            contentPadding = PaddingValues(start = 0.dp, end = 0.dp, top = 4.dp, bottom = 112.dp),
            horizontalArrangement = Arrangement.spacedBy(timelineScale.spacingDp.dp),
            verticalArrangement = Arrangement.spacedBy(timelineScale.spacingDp.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            grouped.forEach { (dateLabel, groupItems) ->
                item(
                    span = { GridItemSpan(timelineScale.columns) },
                    key = "header_${timelineScale.name}_$dateLabel",
                    contentType = "header"
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .zIndex(0f)
                            .graphicsLayer {
                                val p = flipProgressProvider()
                                alpha = p
                                translationY = (1f - p) * (if (flipTracker.isZoomingOut) 18f else -18f)
                            }
                            .padding(start = 10.dp, end = 10.dp, top = 16.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = dateLabel,
                            color = colors.textPrimary,
                            fontSize = if (timelineScale == TimelineScale.YEAR || timelineScale == TimelineScale.MONTH) 18.sp else 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        if (selectionMode) {
                            val allGroupSelected = groupItems.all { selectedSet.contains(it.id) }
                            Text(
                                text = if (allGroupSelected) "Desmarcar" else "Selecionar",
                                color = colors.primaryBlue,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.clickable {
                                    if (allGroupSelected) {
                                        groupItems.forEach { if (selectedSet.contains(it.id)) onToggleSelect(it.id) }
                                    } else {
                                        groupItems.forEach { if (!selectedSet.contains(it.id)) onToggleSelect(it.id) }
                                    }
                                }
                            )
                        } else {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = colors.surfaceCard
                            ) {
                                Text(
                                    text = "${groupItems.size}",
                                    color = colors.textSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }

                items(
                    items = groupItems,
                    key = { it.id },
                    contentType = { "photo" }
                ) { media ->
                    val isSel = selectedSet.contains(media.id)
                    val snakeZ = if (snake.active && isSel) {
                        2f + (SnakeState.K - (snake.ranks[media.id] ?: (SnakeState.K - 1)).coerceAtMost(SnakeState.K - 1)) * 0.01f
                    } else 1f
                    OneUIGridThumbnail(
                        media = media,
                        cornerDp = timelineScale.cornerDp,
                        decodeSizePx = if (timelineScale.columns >= 5) 200 else 280,
                        isSelected = isSel,
                        selectionMode = selectionMode,
                        flipTracker = flipTracker,
                        flipProgress = flipProgressProvider,
                        pinchScale = pinchScaleProvider,
                        snake = snake,
                        thumbnailBounds = thumbnailBounds,
                        trashDaysLeft = trashDaysMap?.get(media.id),
                        onClick = {
                            if (selectionMode) onToggleSelect(media.id)
                            else onItemClick(indexById[media.id] ?: 0)
                        },
                        onLongClick = { onEnterSelection(media.id) },
                        modifier = Modifier.zIndex(snakeZ)
                    )
                }
            }
        }

        // Fast Scrubber lateral direita com pílula de data + háptico por grupo
        if (items.size >= 18 && !snake.active) {
            val thumbHeightPx = with(density) { 46.dp.toPx() }
            val activeFrac = if (isScrubberDragging) {
                scrubberFraction
            } else {
                (gridState.firstVisibleItemIndex.toFloat() / (totalGridEntries - 1).coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
            }
            AnimatedVisibility(
                visible = showScrubber || isScrubberDragging,
                enter = fadeIn(tween(150)),
                exit = fadeOut(tween(260)),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(top = 56.dp, bottom = 118.dp, end = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(34.dp)
                        .onSizeChanged { trackHeightPx = it.height.toFloat().coerceAtLeast(1f) }
                        .pointerInput(totalGridEntries, groupOffsets) {
                            var dragY = 0f
                            detectVerticalDragGestures(
                                onDragStart = { start ->
                                    isScrubberDragging = true
                                    dragY = start.y
                                    val usable = (trackHeightPx - thumbHeightPx).coerceAtLeast(1f)
                                    val f = ((dragY - thumbHeightPx / 2f) / usable).coerceIn(0f, 1f)
                                    scrubberFraction = f
                                    val targetIdx = (f * (totalGridEntries - 1)).roundToInt().coerceIn(0, totalGridEntries - 1)
                                    scrubberActiveLabel = groupOffsets.lastOrNull { it.first <= targetIdx }?.second
                                        ?: groupOffsets.firstOrNull()?.second.orEmpty()
                                    scope.launch { gridState.scrollToItem(targetIdx) }
                                },
                                onDragEnd = { isScrubberDragging = false },
                                onDragCancel = { isScrubberDragging = false },
                                onVerticalDrag = { change, dragAmount ->
                                    change.consume()
                                    dragY += dragAmount
                                    val usable = (trackHeightPx - thumbHeightPx).coerceAtLeast(1f)
                                    val f = ((dragY - thumbHeightPx / 2f) / usable).coerceIn(0f, 1f)
                                    scrubberFraction = f
                                    val targetIdx = (f * (totalGridEntries - 1)).roundToInt().coerceIn(0, totalGridEntries - 1)
                                    val newLabel = groupOffsets.lastOrNull { it.first <= targetIdx }?.second
                                        ?: groupOffsets.firstOrNull()?.second.orEmpty()
                                    if (newLabel.isNotEmpty() && newLabel != scrubberActiveLabel) {
                                        scrubberActiveLabel = newLabel
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    }
                                    scope.launch { gridState.scrollToItem(targetIdx) }
                                }
                            )
                        }
                ) {
                    val thumbOffsetY = ((trackHeightPx - thumbHeightPx).coerceAtLeast(0f) * activeFrac).roundToInt()
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset { IntOffset(0, thumbOffsetY) }
                    ) {
                        if (isScrubberDragging && scrubberActiveLabel.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = colors.floatingPill,
                                shadowElevation = 8.dp,
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = 36.dp)
                                    .border(0.6.dp, colors.floatingBorder, RoundedCornerShape(18.dp))
                            ) {
                                Text(
                                    text = scrubberActiveLabel,
                                    color = colors.textPrimary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isScrubberDragging) colors.primaryBlue else colors.floatingPill,
                            shadowElevation = 6.dp,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .width(22.dp)
                                .height(46.dp)
                                .border(0.6.dp, colors.floatingBorder, RoundedCornerShape(14.dp))
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Box(
                                    modifier = Modifier
                                        .width(3.dp)
                                        .height(18.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(if (isScrubberDragging) Color.White else colors.textSecondary)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Pílula de atalho no topo enquanto segura a cobra
        AnimatedVisibility(
            visible = snake.active,
            enter = fadeIn(tween(180)) + slideInVertically { -it / 2 },
            exit = fadeOut(tween(150)) + slideOutVertically { -it / 2 },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = colors.floatingPill,
                shadowElevation = 8.dp,
                modifier = Modifier.border(0.6.dp, colors.floatingBorder, RoundedCornerShape(24.dp))
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                ) {
                    Text(
                        text = "Solte nos botões abaixo",
                        color = colors.textPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    if (onRequestAlbumsTab != null) {
                        Spacer(modifier = Modifier.width(10.dp))
                        Surface(
                            onClick = onRequestAlbumsTab,
                            shape = RoundedCornerShape(16.dp),
                            color = colors.primaryBlue
                        ) {
                            Text(
                                text = "Ir para Álbuns",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Emblema numérico preso na cabeça da cobra
        if (snake.active && selectedIds.isNotEmpty()) {
            val badgeHalfW = with(density) { 16.dp.toPx() }
            val badgeOffsetY = with(density) { 46.dp.toPx() }
            Surface(
                shape = CircleShape,
                color = colors.primaryBlue,
                shadowElevation = 6.dp,
                modifier = Modifier.offset {
                    snake.tick
                    val lx = (snake.chainX[0] - boxRoot.x - badgeHalfW).roundToInt()
                    val ly = (snake.chainY[0] - boxRoot.y - badgeOffsetY).roundToInt()
                    IntOffset(lx, ly)
                }
            ) {
                Text(
                    text = "${selectedIds.size}",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun OneUIGridThumbnail(
    media: MediaItem,
    cornerDp: Int,
    decodeSizePx: Int,
    isSelected: Boolean,
    selectionMode: Boolean,
    flipTracker: GridFlipTracker,
    flipProgress: () -> Float,
    pinchScale: () -> Float,
    snake: SnakeState,
    thumbnailBounds: MutableMap<Long, Rect>,
    trashDaysLeft: Int? = null,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current
    val slotRectHolder = remember(media.id) { SlotRectHolder() }
    DisposableEffect(media.id, thumbnailBounds) {
        onDispose {
            thumbnailBounds.remove(media.id)
        }
    }
    // Request estável e decodificado proporcionalmente à célula (RGB_565 = metade da RAM)
    val request = remember(media.uri, decodeSizePx) {
        ImageRequest.Builder(context)
            .data(media.uri)
            .size(decodeSizePx)
            .allowRgb565(true)
            .crossfade(false)
            .build()
    }

    val shrinkScale by animateFloatAsState(
        targetValue = if (selectionMode && isSelected) 0.86f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "oneui_select_scale"
    )
    val shape = if (cornerDp == 0 && !(selectionMode && isSelected)) {
        RectangleShape
    } else {
        val cornerRadius by animateDpAsState(
            targetValue = if (selectionMode && isSelected) 8.dp else cornerDp.dp,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium
            ),
            label = "oneui_select_corner"
        )
        RoundedCornerShape(cornerRadius)
    }

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .onGloballyPositioned { coords ->
                if (coords.isAttached) {
                    val rect = Rect(coords.positionInRoot(), coords.size.toSize())
                    slotRectHolder.rect = rect
                    thumbnailBounds[media.id] = rect
                    flipTracker.currentBounds[media.id] = rect
                    if (flipProgress() >= 0.999f) {
                        flipTracker.visualBounds[media.id] = rect
                    }
                }
            }
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    val p = flipProgress()
                    val inv = 1f - p
                    val livePinch = pinchScale()
                    val newRect = slotRectHolder.rect
                    val oldRect = flipTracker.previousBounds[media.id]

                    if (newRect != null && newRect.width > 0f && newRect.height > 0f && inv > 0.001f) {
                        if (oldRect != null) {
                            val dx = (oldRect.center.x - newRect.center.x) * inv
                            val dy = (oldRect.center.y - newRect.center.y) * inv
                            val sx = 1f + ((oldRect.width / newRect.width) - 1f) * inv
                            val sy = 1f + ((oldRect.height / newRect.height) - 1f) * inv
                            translationX = dx
                            translationY = dy
                            scaleX = shrinkScale * livePinch * sx
                            scaleY = shrinkScale * livePinch * sy
                            alpha = 1f

                            val curW = newRect.width * sx
                            val curH = newRect.height * sy
                            val curCx = newRect.center.x + dx
                            val curCy = newRect.center.y + dy
                            flipTracker.visualBounds[media.id] = Rect(
                                offset = Offset(curCx - curW / 2f, curCy - curH / 2f),
                                size = Size(curW, curH)
                            )
                        } else {
                            val dy = (if (flipTracker.isZoomingOut) 160f else -100f) * inv
                            val s = 1f + ((if (flipTracker.isZoomingOut) 1.22f else 0.82f) - 1f) * inv
                            translationX = 0f
                            translationY = dy
                            scaleX = shrinkScale * livePinch * s
                            scaleY = shrinkScale * livePinch * s
                            alpha = (0.2f + 0.8f * p).coerceIn(0f, 1f)
                        }
                    } else {
                        translationX = 0f
                        translationY = 0f
                        scaleX = shrinkScale * livePinch
                        scaleY = shrinkScale * livePinch
                        alpha = 1f
                        if (newRect != null) {
                            flipTracker.visualBounds[media.id] = newRect
                        }
                    }

                    // Efeito cobra: fotos selecionadas seguem o dedo em cadeia
                    val sp = snake.progress.value
                    if (isSelected && sp > 0.001f) {
                        snake.tick // observa a atualização por frame (fase de desenho)
                        val rect = slotRectHolder.rect
                        if (rect != null) {
                            val rank = (snake.ranks[media.id] ?: (SnakeState.K - 1)).coerceIn(0, SnakeState.K - 1)
                            translationX += (snake.chainX[rank] - rect.center.x) * sp
                            translationY += (snake.chainY[rank] - rect.center.y) * sp
                            val shrink = 1f - 0.46f * sp
                            scaleX *= shrink
                            scaleY *= shrink
                        }
                    }
                }
                .clip(shape)
                .background(colors.surfaceCard)
                .then(
                    if (cornerDp > 0 || (selectionMode && isSelected)) {
                        Modifier.border(0.4.dp, colors.floatingBorder.copy(alpha = 0.35f), shape)
                    } else Modifier
                )
        ) {
            AsyncImage(
                model = request,
                contentDescription = media.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            if (media.isFavorite) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(5.dp)
                        .size(13.dp)
                )
            }

            if (media.isVideo) {
                Surface(
                    color = Color(0x99000000),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(2.dp).size(12.dp)
                    )
                }
            }

            if (trashDaysLeft != null) {
                Surface(
                    color = Color(0xB3000000),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                ) {
                    Text(
                        text = "${trashDaysLeft}d",
                        color = if (trashDaysLeft <= 5) colors.galleryRose else Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                    )
                }
            }

            if (selectionMode && isSelected) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.selectionScrim)
                )
            }

            if (selectionMode) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp)
                        .size(21.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) colors.primaryBlue else Color(0x55000000))
                        .border(1.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AlbumsTabContent(
    albums: List<AlbumItem>,
    activeItems: List<MediaItem>,
    privateCount: Int,
    trashedCount: Int,
    selectionMode: Boolean = false,
    selectedCount: Int = 0,
    onAlbumClick: (AlbumItem) -> Unit,
    onAlbumLongClick: (AlbumItem) -> Unit = {},
    onOpenFavorites: () -> Unit,
    onOpenVideos: () -> Unit,
    onOpenRecent: () -> Unit,
    onOpenPrivate: () -> Unit,
    onOpenTrash: () -> Unit
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current

    val recentItems = remember(activeItems) { activeItems.take(30) }
    val favItems = remember(activeItems) { activeItems.filter { it.isFavorite } }
    val videoItems = remember(activeItems) { activeItems.filter { it.isVideo } }

    if (albums.isEmpty() && activeItems.isEmpty()) {
        EmptyStateCard(
            icon = Icons.Outlined.Folder,
            title = "Nenhum álbum encontrado",
            subtitle = "Seus álbuns e pastas aparecerão aqui automaticamente.",
            actionLabel = null,
            onAction = null
        )
    } else {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 110.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            if (selectionMode && selectedCount > 0) {
                item(
                    span = { GridItemSpan(3) },
                    key = "albums_move_banner"
                ) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = colors.primaryBlue.copy(alpha = 0.14f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(0.6.dp, colors.primaryBlue.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.DriveFileMove, null, tint = colors.primaryBlue, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Toque em um álbum para mover $selectedCount item(ns)",
                                color = colors.textPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
            if (activeItems.isNotEmpty()) {
                item(
                    span = { GridItemSpan(3) },
                    key = "albums_top_cards"
                ) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 2.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item {
                            OneUI8StackedCard(
                                title = "Recentes",
                                count = recentItems.size,
                                coverUri = recentItems.firstOrNull()?.uri,
                                icon = Icons.Outlined.History,
                                accent = colors.primaryBlue,
                                onClick = onOpenRecent
                            )
                        }
                        item {
                            OneUI8StackedCard(
                                title = "Favoritos",
                                count = favItems.size,
                                coverUri = favItems.firstOrNull()?.uri,
                                icon = Icons.Outlined.FavoriteBorder,
                                accent = colors.galleryRose,
                                onClick = onOpenFavorites
                            )
                        }
                        item {
                            OneUI8StackedCard(
                                title = "Vídeos",
                                count = videoItems.size,
                                coverUri = videoItems.firstOrNull()?.uri,
                                icon = Icons.Outlined.VideoLibrary,
                                accent = Color(0xFF34C759),
                                onClick = onOpenVideos
                            )
                        }
                        item {
                            OneUI8StackedCard(
                                title = "Lixeira",
                                count = trashedCount,
                                coverUri = null,
                                icon = Icons.Outlined.Delete,
                                accent = colors.textSecondary,
                                onClick = onOpenTrash
                            )
                        }
                    }
                }
            }

            items(albums, key = { it.id }) { album ->
                    val isCamera = album.name.contains("Camera", ignoreCase = true) ||
                        album.name.contains("Câmera", ignoreCase = true)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .combinedClickable(
                                onClick = { onAlbumClick(album) },
                                onLongClick = { onAlbumLongClick(album) }
                            )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .clip(OneUIShapeMedium)
                                .background(colors.surfaceCard)
                                .border(0.5.dp, colors.divider, OneUIShapeMedium),
                            contentAlignment = Alignment.Center
                        ) {
                            if (album.items.isEmpty()) {
                                Icon(
                                    imageVector = Icons.Outlined.Folder,
                                    contentDescription = album.name,
                                    tint = colors.primaryBlue,
                                    modifier = Modifier.size(36.dp)
                                )
                            } else {
                                val coverRequest = remember(album.coverUri) {
                                    ImageRequest.Builder(context)
                                        .data(album.coverUri)
                                        .size(320)
                                        .allowRgb565(true)
                                        .crossfade(false)
                                        .build()
                                }
                                AsyncImage(
                                    model = coverRequest,
                                    contentDescription = album.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            if (isCamera) {
                                Surface(
                                    color = Color(0x77000000),
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(6.dp)
                                        .size(22.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.CameraAlt,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                }
                            }
                            if (album.isPinned) {
                                Surface(
                                    color = Color(0xAA000000),
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp)
                                        .size(22.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.PushPin,
                                            contentDescription = "Fixado",
                                            tint = Color.White,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = album.name,
                            color = colors.textPrimary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 2.dp)
                        )
                        Text(
                            text = "${album.items.size}",
                            color = colors.textSecondary,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(horizontal = 2.dp)
                        )
                    }
                }
            }
        }
}

/**
 * One UI 8 Stacked Card: subtle stacked depth layers behind a rounded squircle cover.
 */
@Composable
private fun OneUI8StackedCard(
    title: String,
    count: Int,
    coverUri: Any?,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(86.dp)
            .clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.BottomCenter,
            modifier = Modifier
                .width(86.dp)
                .height(86.dp)
        ) {
            // Stacked back layer
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .width(68.dp)
                    .height(20.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(colors.surfaceElevated)
            )
            // Front squircle card
            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .fillMaxSize()
                    .clip(OneUIShapeMedium)
                    .background(colors.surfaceCard)
                    .border(0.6.dp, colors.divider, OneUIShapeMedium),
                contentAlignment = Alignment.Center
            ) {
                if (coverUri != null) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(coverUri)
                            .size(220)
                            .crossfade(true)
                            .build(),
                        contentDescription = title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0x55000000))
                    )
                }
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (coverUri != null) Color.White else accent,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = title,
            color = colors.textPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "$count",
            color = colors.textSecondary,
            fontSize = 11.sp
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun StoriesTabContent(
    stories: List<StoryItem>,
    onPlayStory: (StoryItem) -> Unit,
    onDeleteCustomStory: (StoryItem) -> Unit = {}
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current
    val haptic = LocalHapticFeedback.current

    if (stories.isEmpty()) {
        EmptyStateCard(
            icon = Icons.Outlined.AutoStories,
            title = "Sem histórias ainda",
            subtitle = "As histórias são geradas automaticamente a partir das suas fotos e favoritos.",
            actionLabel = null,
            onAction = null
        )
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(stories, key = { it.id }) { story ->
            val isSavedCustom = story.id.startsWith("custom_story_")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(OneUIShapeLarge)
                    .background(colors.surfaceCard)
                    .combinedClickable(
                        onClick = { onPlayStory(story) },
                        onLongClick = {
                            if (isSavedCustom) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onDeleteCustomStory(story)
                            }
                        }
                    )
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(story.coverUri)
                        .size(720)
                        .crossfade(true)
                        .build(),
                    contentDescription = story.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0x44000000), Color(0xD9000000))
                            )
                        )
                )
                if (isSavedCustom) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colors.primaryBlue.copy(alpha = 0.88f),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(14.dp)
                    ) {
                        Text(
                            text = "Salva",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = story.title,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = story.subtitle,
                            color = Color(0xCCFFFFFF),
                            fontSize = 13.sp
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color(0x44FFFFFF),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = "Reproduzir história",
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryPlayerOverlay(
    story: StoryItem,
    canSave: Boolean = false,
    onSaveStory: () -> Unit = {},
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current
    var currentIndex by remember(story.id) { mutableIntStateOf(0) }
    var progress by remember(story.id, currentIndex) { mutableFloatStateOf(0f) }
    val kenBurnsScale = remember(story.id, currentIndex) { Animatable(1.0f) }

    LaunchedEffect(story.id, currentIndex) {
        kenBurnsScale.snapTo(1.0f)
        launch {
            kenBurnsScale.animateTo(
                targetValue = 1.10f,
                animationSpec = tween(durationMillis = 3500, easing = LinearEasing)
            )
        }
        progress = 0f
        val steps = 70
        for (i in 1..steps) {
            delay(50)
            progress = i / steps.toFloat()
        }
        if (currentIndex < story.items.lastIndex) {
            currentIndex++
        } else {
            onClose()
        }
    }

    val currentMedia = story.items[currentIndex]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(currentIndex) {
                detectTapGestures { offset ->
                    if (offset.x < size.width * 0.35f) {
                        if (currentIndex > 0) currentIndex--
                    } else {
                        if (currentIndex < story.items.lastIndex) currentIndex++ else onClose()
                    }
                }
            }
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(currentMedia.uri)
                .crossfade(true)
                .build(),
            contentDescription = currentMedia.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = kenBurnsScale.value
                    scaleY = kenBurnsScale.value
                }
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(Color(0xBB000000), Color.Transparent))
                )
                .statusBarsPadding()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                story.items.forEachIndexed { idx, _ ->
                    val barProgress = when {
                        idx < currentIndex -> 1f
                        idx == currentIndex -> progress
                        else -> 0f
                    }
                    LinearProgressIndicator(
                        progress = { barProgress },
                        color = Color.White,
                        trackColor = Color(0x55FFFFFF),
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .clip(RoundedCornerShape(2.dp))
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = story.title,
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${currentIndex + 1} de ${story.items.size}",
                        color = Color(0xCCFFFFFF),
                        fontSize = 12.sp
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (canSave) {
                        Surface(
                            onClick = onSaveStory,
                            shape = RoundedCornerShape(18.dp),
                            color = colors.primaryBlue.copy(alpha = 0.88f),
                            modifier = Modifier.padding(end = 6.dp)
                        ) {
                            Text(
                                text = "Salvar",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                    IconButton(onClick = onClose) {
                        Icon(Icons.Outlined.Close, contentDescription = "Fechar", tint = Color.White)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MenuTabContent(
    favoritesCount: Int,
    videosCount: Int,
    recentCount: Int,
    privateCount: Int,
    trashCount: Int,
    isDarkMode: Boolean,
    onOpenFavorites: () -> Unit,
    onOpenVideos: () -> Unit,
    onOpenRecent: () -> Unit,
    onOpenPrivate: () -> Unit,
    onChangePrivatePin: () -> Unit,
    onOpenTrash: () -> Unit,
    onToggleDarkMode: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val colors = LocalOneUIColors.current
    val haptic = LocalHapticFeedback.current

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            OneUISectionCard {
                Column {
                    OneUIMenuRow(
                        icon = Icons.Outlined.FavoriteBorder,
                        iconTint = colors.galleryRose,
                        title = "Favoritos",
                        trailingValue = "$favoritesCount",
                        onClick = onOpenFavorites
                    )
                    HorizontalDivider(color = colors.divider, modifier = Modifier.padding(horizontal = 20.dp))
                    OneUIMenuRow(
                        icon = Icons.Outlined.VideoLibrary,
                        iconTint = colors.primaryBlue,
                        title = "Vídeos",
                        trailingValue = "$videosCount",
                        onClick = onOpenVideos
                    )
                    HorizontalDivider(color = colors.divider, modifier = Modifier.padding(horizontal = 20.dp))
                    OneUIMenuRow(
                        icon = Icons.Outlined.History,
                        iconTint = Color(0xFF34C759),
                        title = "Recentes",
                        trailingValue = "$recentCount",
                        onClick = onOpenRecent
                    )
                    HorizontalDivider(color = colors.divider, modifier = Modifier.padding(horizontal = 20.dp))
                    OneUIMenuRow(
                        icon = Icons.Outlined.Delete,
                        iconTint = colors.textSecondary,
                        title = "Lixeira",
                        trailingValue = "$trashCount",
                        onClick = onOpenTrash
                    )
                }
            }
        }

        item {
            OneUISectionCard {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onToggleDarkMode(!isDarkMode) }
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.DarkMode,
                            contentDescription = null,
                            tint = colors.primaryBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Modo Escuro One UI",
                                color = colors.textPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = if (isDarkMode) "Grafite Moderno ativado" else "Tema Claro ativado",
                                color = colors.textSecondary,
                                fontSize = 12.sp
                            )
                        }
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onToggleDarkMode,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = colors.primaryBlue
                            )
                        )
                    }
                }
            }
        }

        item {
            OneUISectionCard(
                modifier = Modifier.combinedClickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {},
                    onLongClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onOpenPrivate()
                    }
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Galeria One UI",
                        color = colors.textPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Uma galeria alternativa moderna, leve e fluida inspirada na Samsung One UI — com navegação em pinça suave (Dia, Semana, Mês e Ano), Editor completo com recorte interativo e Estúdio de Colagens.",
                        color = colors.textSecondary,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(colors.galleryRose.copy(alpha = 0.12f))
                            .border(
                                width = 1.dp,
                                color = colors.galleryRose.copy(alpha = 0.30f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = colors.galleryRose,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Para Manuela Almeida",
                                color = colors.textPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Galeria feita especialmente e unicamente para Manuela Almeida — um espaço leve e organizado para suas fotos e lembranças.",
                            color = colors.textPrimary.copy(alpha = 0.88f),
                            fontSize = 13.sp,
                            lineHeight = 19.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Quaisquer recomendações de atualização do software, sugestões ou melhorias, entre em contato:",
                        color = colors.textSecondary,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = {
                            val msg = "Olá, estive usando o app Galeria One UI e solicito as seguintes alterações: "
                            val url = "https://wa.me/559294635601?text=${Uri.encode(msg)}"
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                }
                                context.startActivity(intent)
                            }.onFailure {
                                Toast.makeText(context, "Não foi possível abrir o WhatsApp.", Toast.LENGTH_SHORT).show()
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF25D366),
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Entrar em contato no WhatsApp",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OneUIMenuRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    trailingValue: String,
    onClick: () -> Unit
) {
    val colors = LocalOneUIColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            color = colors.textPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = trailingValue,
            color = colors.textSecondary,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.width(6.dp))
        Icon(
            imageVector = Icons.Rounded.ChevronRight,
            contentDescription = null,
            tint = colors.textSecondary,
            modifier = Modifier.size(20.dp)
        )
    }
}

/**
 * Samsung One UI 7 / 8 Floating Capsule Bottom Navigation Bar:
 * Rounded floating pill container with [Fotos | Álbuns | Histórias] + [🔍] + [☰]
 */
@Composable
private fun OneUIFloatingCapsuleBottomBar(
    currentTab: GalleryTab,
    isSearchOpen: Boolean,
    onSelectTab: (GalleryTab) -> Unit,
    onToggleSearch: () -> Unit
) {
    val colors = LocalOneUIColors.current
    val mainTabs = listOf(GalleryTab.PICTURES, GalleryTab.ALBUMS, GalleryTab.STORIES)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(34.dp),
            color = colors.floatingPill,
            shadowElevation = 10.dp,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(0.7.dp, colors.floatingBorder, RoundedCornerShape(34.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    mainTabs.forEach { tab ->
                        val selected = tab == currentTab
                        val pillBg by animateColorAsState(
                            targetValue = if (selected) colors.surfaceElevated else Color.Transparent,
                            animationSpec = tween(220, easing = FastOutSlowInEasing),
                            label = "tab_pill_bg"
                        )
                        val tabTextColor by animateColorAsState(
                            targetValue = if (selected) colors.textPrimary else colors.textSecondary,
                            animationSpec = tween(220, easing = FastOutSlowInEasing),
                            label = "tab_text_color"
                        )
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .clip(RoundedCornerShape(24.dp))
                                .background(pillBg)
                                .clickable { onSelectTab(tab) }
                                .padding(horizontal = 14.dp, vertical = 9.dp)
                        ) {
                            Text(
                                text = tab.label,
                                color = tabTextColor,
                                fontSize = 14.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 1
                            )
                        }
                    }
                }

                IconButton(
                    onClick = onToggleSearch,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (isSearchOpen) colors.surfaceElevated else Color.Transparent)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Pesquisar",
                        tint = if (isSearchOpen) colors.primaryBlue else colors.textPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(
                    onClick = { onSelectTab(GalleryTab.MENU) },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (currentTab == GalleryTab.MENU) colors.surfaceElevated else Color.Transparent)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Menu,
                        contentDescription = "Menu",
                        tint = if (currentTab == GalleryTab.MENU) colors.primaryBlue else colors.textPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SelectionMoreMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    sourceItems: List<MediaItem>,
    selectedIds: MutableList<Long>,
    onMoveToAlbum: () -> Unit,
    onCopyToAlbum: () -> Unit,
    onCreateAlbumWithSelected: () -> Unit,
    onPasteEdits: (List<MediaItem>) -> Unit = {},
    onShareClean: (List<MediaItem>) -> Unit = {},
    onPlaySlideshow: (List<MediaItem>) -> Unit
) {
    val colors = LocalOneUIColors.current
    val hasSelection = selectedIds.isNotEmpty()
    val hasCopiedRecipe = MediaRepository.copiedEditRecipe != null
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        modifier = Modifier
            .background(colors.popupMenu, OneUIShapeMenu)
            .clip(OneUIShapeMenu)
    ) {
        DropdownMenuItem(
            enabled = hasSelection,
            text = { Text("Mover para álbum...", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.AutoMirrored.Rounded.DriveFileMove, null, tint = colors.primaryBlue) },
            onClick = {
                onDismiss()
                onMoveToAlbum()
            }
        )
        DropdownMenuItem(
            enabled = hasSelection,
            text = { Text("Copiar para álbum...", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.Outlined.ContentCopy, null, tint = colors.textPrimary) },
            onClick = {
                onDismiss()
                onCopyToAlbum()
            }
        )
        DropdownMenuItem(
            enabled = hasSelection,
            text = { Text("Criar novo álbum com selecionadas", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.Rounded.CreateNewFolder, null, tint = colors.primaryBlue) },
            onClick = {
                onDismiss()
                onCreateAlbumWithSelected()
            }
        )
        DropdownMenuItem(
            enabled = hasSelection && hasCopiedRecipe,
            text = {
                Text(
                    "Colar edições em lote",
                    color = if (hasSelection && hasCopiedRecipe) colors.textPrimary else colors.textSecondary,
                    fontSize = 15.sp
                )
            },
            leadingIcon = {
                Icon(
                    Icons.Outlined.ContentPaste,
                    null,
                    tint = if (hasSelection && hasCopiedRecipe) colors.primaryBlue else colors.textSecondary
                )
            },
            onClick = {
                onDismiss()
                val targets = sourceItems.filter { selectedIds.contains(it.id) }
                onPasteEdits(targets)
            }
        )
        DropdownMenuItem(
            enabled = hasSelection,
            text = { Text("Enviar sem EXIF", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.Outlined.LocationOff, null, tint = colors.primaryBlue) },
            onClick = {
                onDismiss()
                val targets = sourceItems.filter { selectedIds.contains(it.id) }
                onShareClean(targets)
            }
        )
        DropdownMenuItem(
            enabled = hasSelection,
            text = { Text("Apresentação de slides", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.Rounded.Slideshow, null, tint = colors.textPrimary) },
            onClick = {
                onDismiss()
                val photos = sourceItems.filter { selectedIds.contains(it.id) && !it.isVideo }
                onPlaySlideshow(photos)
            }
        )
        DropdownMenuItem(
            enabled = sourceItems.isNotEmpty(),
            text = { Text("Inverter seleção", color = colors.textPrimary, fontSize = 15.sp) },
            leadingIcon = { Icon(Icons.Outlined.SelectAll, null, tint = colors.textPrimary) },
            onClick = {
                onDismiss()
                val currentSet = selectedIds.toSet()
                val inverted = sourceItems.map { it.id }.filterNot { it in currentSet }
                selectedIds.clear()
                selectedIds.addAll(inverted)
            }
        )
    }
}

@Composable
private fun SelectionBottomBar(
    selectedCount: Int,
    canCollage: Boolean,
    isPrivateRoute: Boolean = false,
    dropZoneBounds: MutableMap<String, Rect>? = null,
    hoveredDropZone: String? = null,
    onShare: () -> Unit,
    onMoveToAlbum: () -> Unit,
    onFavorite: () -> Unit,
    onCollage: () -> Unit,
    onPrivate: () -> Unit,
    onDelete: () -> Unit
) {
    val colors = LocalOneUIColors.current
    if (dropZoneBounds != null) {
        DisposableEffect(dropZoneBounds) {
            onDispose {
                dropZoneBounds.remove("move")
                dropZoneBounds.remove("favorite")
                dropZoneBounds.remove("private")
                dropZoneBounds.remove("delete")
            }
        }
    }

    fun dropZoneModifier(key: String): Modifier {
        return if (dropZoneBounds != null) {
            Modifier.onGloballyPositioned { coords ->
                if (coords.isAttached) {
                    dropZoneBounds[key] = Rect(coords.positionInRoot(), coords.size.toSize())
                }
            }
        } else Modifier
    }

    Surface(
        color = colors.bottomBar,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            HorizontalDivider(color = colors.divider, thickness = 0.5.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .height(64.dp)
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SelectionActionButton(
                    icon = Icons.Outlined.Share,
                    label = "Enviar",
                    enabled = selectedCount > 0,
                    tint = colors.textPrimary,
                    onClick = onShare,
                    modifier = Modifier.weight(1f)
                )
                SelectionActionButton(
                    icon = Icons.Outlined.Folder,
                    label = "Mover",
                    enabled = selectedCount > 0,
                    tint = colors.primaryBlue,
                    isDropHovered = hoveredDropZone == "move",
                    onClick = onMoveToAlbum,
                    modifier = Modifier.weight(1f).then(dropZoneModifier("move"))
                )
                SelectionActionButton(
                    icon = Icons.Outlined.FavoriteBorder,
                    label = "Favoritar",
                    enabled = selectedCount > 0,
                    tint = colors.galleryRose,
                    isDropHovered = hoveredDropZone == "favorite",
                    onClick = onFavorite,
                    modifier = Modifier.weight(1f).then(dropZoneModifier("favorite"))
                )
                SelectionActionButton(
                    icon = Icons.Rounded.Dashboard,
                    label = "Colagem",
                    enabled = canCollage,
                    tint = colors.primaryBlue,
                    onClick = onCollage,
                    modifier = Modifier.weight(1f)
                )
                SelectionActionButton(
                    icon = if (isPrivateRoute) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                    label = if (isPrivateRoute) "Abrir" else "Privado",
                    enabled = selectedCount > 0,
                    tint = colors.primaryBlue,
                    isDropHovered = hoveredDropZone == "private",
                    onClick = onPrivate,
                    modifier = Modifier.weight(1f).then(dropZoneModifier("private"))
                )
                SelectionActionButton(
                    icon = Icons.Outlined.Delete,
                    label = "Excluir",
                    enabled = selectedCount > 0,
                    tint = colors.galleryRose,
                    isDropHovered = hoveredDropZone == "delete",
                    onClick = onDelete,
                    modifier = Modifier.weight(1f).then(dropZoneModifier("delete"))
                )
            }
        }
    }
}

@Composable
private fun TrashSelectionBottomBar(
    selectedCount: Int,
    onRestore: () -> Unit,
    onDeleteForever: () -> Unit
) {
    val colors = LocalOneUIColors.current
    Surface(
        color = colors.bottomBar,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            HorizontalDivider(color = colors.divider, thickness = 0.5.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .height(64.dp)
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SelectionActionButton(
                    icon = Icons.Rounded.RestoreFromTrash,
                    label = "Restaurar",
                    enabled = selectedCount > 0,
                    tint = colors.primaryBlue,
                    onClick = onRestore,
                    modifier = Modifier.weight(1f)
                )
                SelectionActionButton(
                    icon = Icons.Outlined.DeleteForever,
                    label = "Excluir",
                    enabled = selectedCount > 0,
                    tint = colors.galleryRose,
                    onClick = onDeleteForever,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SelectionActionButton(
    icon: ImageVector,
    label: String,
    enabled: Boolean,
    tint: Color,
    isDropHovered: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalOneUIColors.current
    val hoverScale by animateFloatAsState(
        targetValue = if (isDropHovered) 1.14f else 1f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f),
        label = "drop_zone_scale"
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .graphicsLayer {
                scaleX = hoverScale
                scaleY = hoverScale
            }
            .clip(RoundedCornerShape(14.dp))
            .background(if (isDropHovered) tint.copy(alpha = 0.16f) else Color.Transparent)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (enabled) tint else colors.textSecondary.copy(alpha = 0.4f),
            modifier = Modifier.size(21.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            color = if (enabled) colors.textPrimary else colors.textSecondary.copy(alpha = 0.4f),
            fontSize = 10.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionLabel: String?,
    onAction: (() -> Unit)?
) {
    val colors = LocalOneUIColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        OneUISectionCard {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(28.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = colors.primaryBlue.copy(alpha = 0.14f),
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = colors.primaryBlue,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = title,
                    color = colors.textPrimary,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = subtitle,
                    color = colors.textSecondary,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
                if (actionLabel != null && onAction != null) {
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onAction,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.primaryBlue),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = actionLabel,
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PermissionOnboardingScreen(
    onRequest: () -> Unit
) {
    val colors = LocalOneUIColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        OneUISectionCard {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(28.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = colors.galleryRose,
                    modifier = Modifier.size(72.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Collections,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Galeria One UI",
                    color = colors.textPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Para exibir suas fotos, vídeos e álbuns no estilo Samsung One UI, permita o acesso à mídia do dispositivo.",
                    color = colors.textSecondary,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = onRequest,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.primaryBlue),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text(
                        text = "Permitir acesso às fotos",
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
