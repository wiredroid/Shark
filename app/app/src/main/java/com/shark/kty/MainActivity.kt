package com.shark.kty

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Copyright
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RemoveModerator
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.core.content.FileProvider
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.withContext
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.entity.Library
import rikka.shizuku.Shizuku
import roro.stellar.Stellar
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Notes
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.itos.coui.dialog.CouiDialogAction
import com.itos.coui.dialog.CouiDialogActionStyle
import com.itos.coui.dialog.CouiDialogDefaults
import com.itos.coui.dialog.Dialog
import com.itos.coui.effect.CouiFloatingRenderer
import com.itos.coui.effect.couiButtonFeedback
import com.itos.coui.effect.couiNavigationFeedback
import com.itos.coui.icons.CouiIcons
import com.itos.coui.layout.CouiPageDefaults
import com.itos.coui.layout.Divider
import com.itos.coui.layout.Group
import com.itos.coui.layout.Item
import com.itos.coui.layout.Scaffold
import com.itos.coui.menu.CouiMenuItem
import com.itos.coui.menu.Menu
import com.itos.coui.menu.couiMenuAnchor
import com.itos.coui.menu.rememberCouiMenuAnchor
import com.itos.coui.navigation.CouiNavigationItem
import com.itos.coui.navigation.NavigationBar
import com.itos.coui.shape.CouiShape
import com.itos.coui.switch.Switch
import com.itos.coui.text.CouiTextKind
import com.itos.coui.text.Text
import com.itos.coui.text.rememberCouiTextStyle
import com.itos.coui.theme.CouiTheme
import com.itos.coui.theme.LocalCouiContentColor
import com.itos.coui.topappbar.TopAppBar
import com.itos.coui.topappbar.TopAppBarButton

private const val PROJECT_URL = "https://github.com/wiredroid/Shark"

private data class LicenseText(
    val name: String,
    val url: String?,
    val content: String? = null,
    val asset: String? = null,
)

private data class LicenseItem(
    val name: String,
    val version: String? = null,
    val author: String? = null,
    val website: String? = null,
    val licenses: List<LicenseText> = emptyList(),
)

private data class LocalLicense(
    val title: String,
    val summary: String,
    val licenseName: String,
    val asset: String,
    val url: String?,
)

private val localLicenses = listOf(
    LocalLicense(
        "Shark (this project)",
        "Project original code",
        "GPL-3.0",
        "licenses/GPL-3.0.txt",
        "https://www.gnu.org/licenses/gpl-3.0.html"
    ),
    LocalLicense(
        "NOTICE",
        "Third-party sources, credits and notices",
        "NOTICE",
        "licenses/NOTICE.txt",
        null
    ),
    LocalLicense(
        "SUSFS guard / Hybrid Mount",
        "Kernel modules distributed with the app",
        "GPL-2.0",
        "licenses/GPL-2.0.txt",
        "https://www.gnu.org/licenses/old-licenses/gpl-2.0.html"
    ),
    LocalLicense(
        "AzirX1337 CVE-2026-98260",
        "MIT-licensed reference implementation",
        "MIT",
        "licenses/MIT.txt",
        "https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak"
    )
)

private fun Library.toLicenseItem(): LicenseItem = LicenseItem(
    name = name,
    version = artifactVersion,
    author = developers.joinToString(", ") { it.name.orEmpty() }
        .ifBlank { organization?.name.orEmpty() },
    website = website,
    licenses = licenses.map { LicenseText(it.name, it.url, it.licenseContent) },
)

private enum class AboutPage { HOME, LICENSES }

class MainActivity : ComponentActivity() {
    private val logs = mutableStateListOf<String>()
    private val timeFmt = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.US)
    private var busy by mutableStateOf(false)
    private var authorized by mutableStateOf(false)
    private var binderReady by mutableStateOf(false)
    private var ksuActive by mutableStateOf(false)
    private var exploit by mutableStateOf(ExploitKind.UNSUPPORTED)
    private var manager by mutableStateOf(ManagerKind.KERNELSU)
    private var explicitNextPkg by mutableStateOf("")
    private var autoResolvedNextPkg by mutableStateOf<String?>(null)
    private var nextCandidatePkgs by mutableStateOf<List<String>>(emptyList())
    private var kernelVersion by mutableStateOf("Unknown")
    private var deviceModel by mutableStateOf("Unknown")
    private var selinuxText by mutableStateOf("Unknown")
    private var antiRootGuard by mutableStateOf(true)
    private var softRebootAfter by mutableStateOf(false)
    private var restoreRootAfterBoot by mutableStateOf(false)
    private var secondSoftReboot by mutableStateOf(false)
    private var softRebootDelayMin by mutableStateOf(0)
    private val softRebootDelays = listOf(0, 1, 2, 3)
    private var unloadGuard by mutableStateOf(true)
    private var susfsSupport by mutableStateOf(false)
    private var vfsSupport by mutableStateOf(false)
    private var dynamicSwitching by mutableStateOf(false)
    private var universalLoaded by mutableStateOf(false)
    private var hotManager by mutableStateOf(ManagerKind.KERNELSU)
    private var hotSwitchBusy by mutableStateOf(false)
    private var hotSwitchError by mutableStateOf<String?>(null)
    private var tab by mutableStateOf(AppTab.HOME)
    private var showManual by mutableStateOf(false)
    private var showExtras by mutableStateOf(false)
    private var historyEntries by mutableStateOf(listOf<HistoryEntry>())
    private var historyDetail by mutableStateOf<HistoryEntry?>(null)
    private var historyDetailText by mutableStateOf("")
    private var pendingUpdate by mutableStateOf<UpdateInfo?>(null)
    private var updateDialogVisible by mutableStateOf(false)
    private var updateDownloading by mutableStateOf(false)
    private var updateProgress by mutableStateOf(0f)
    private var updateError by mutableStateOf<String?>(null)
    private var pendingApk by mutableStateOf<File?>(null)
    private var droidspacesDialogVisible by mutableStateOf(false)
    private var droidspacesLoading by mutableStateOf(false)
    private var droidspacesRelease by mutableStateOf<DroidspacesRelease?>(null)
    private var droidspacesDownloading by mutableStateOf(false)
    private var droidspacesProgress by mutableStateOf(0f)
    private var droidspacesError by mutableStateOf<String?>(null)
    private var droidspacesSavedPath by mutableStateOf<String?>(null)

    /* UI-only state hoisted for the COUI top bar / dialogs. */
    private var aboutPage by mutableStateOf(AboutPage.HOME)
    private var aboutLicense by mutableStateOf<LicenseItem?>(null)
    private var showDonate by mutableStateOf(false)

    private val permissionListener = Shizuku.OnRequestPermissionResultListener { code, result ->
        if (code == REQ_SHIZUKU) onPermissionResult(result == PackageManager.PERMISSION_GRANTED)
    }
    private val stellarPermissionListener = Stellar.OnRequestPermissionResultListener { code, allowed, _ ->
        if (code == REQ_SHIZUKU) onPermissionResult(allowed)
    }
    private val binderListener = Shizuku.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
    }
    private val stellarBinderListener = Stellar.OnBinderReceivedListener {
        binderReady = PrivService.pick() != null
        refreshAuth()
        refreshKsuAsync()
    }

    private fun onPermissionResult(ok: Boolean) {
        authorized = ok
        addLog(if (ok) "${PrivService.pick()?.label ?: "Backend"} authorized" else "permission denied")
        if (ok) refreshKsuAsync()
    }

    private fun checkForUpdatesManually() {
        if (updateDownloading) return
        Toast.makeText(this, "Checking for updates...", Toast.LENGTH_SHORT).show()
        lifecycleScope.launch {
            when (val result = runCatching {
                UpdateChecker.check(applicationContext)
            }.getOrNull()) {
                is UpdateCheckResult.Available -> {
                    pendingUpdate = result.info
                    pendingApk = null
                    updateError = null
                    updateDialogVisible = true
                }
                UpdateCheckResult.NoPublishedRelease -> {
                    Toast.makeText(this@MainActivity, "No installable releases are published in wiredroid/Shark yet", Toast.LENGTH_LONG).show()
                }
                UpdateCheckResult.UpToDate -> {
                    Toast.makeText(this@MainActivity, "Already up to date", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this@MainActivity, "Update check failed, please try again later", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun openDroidspacesDialog() {
        if (droidspacesDownloading) return
        droidspacesDialogVisible = true
        droidspacesRelease = null
        droidspacesSavedPath = null
        droidspacesError = null
        loadDroidspacesRelease()
    }

    private fun loadDroidspacesRelease() {
        droidspacesLoading = true
        droidspacesError = null
        lifecycleScope.launch {
            runCatching { DroidspacesModule.latest() }
                .onSuccess { droidspacesRelease = it }
                .onFailure {
                    droidspacesError = it.message ?: "Failed to fetch latest release"
                }
            droidspacesLoading = false
        }
    }

    private fun downloadDroidspacesModule() {
        val release = droidspacesRelease ?: return
        if (droidspacesDownloading) return
        droidspacesDownloading = true
        droidspacesProgress = 0f
        droidspacesError = null
        lifecycleScope.launch {
            runCatching {
                DroidspacesModule.download(applicationContext, release) { progress ->
                    droidspacesProgress = progress
                }
            }.onSuccess {
                droidspacesSavedPath = it
            }.onFailure {
                droidspacesError = it.message ?: "Download failed"
            }
            droidspacesDownloading = false
        }
    }

    private fun formatSize(bytes: Long): String = when {
        bytes <= 0 -> "Unknown size"
        bytes >= 1024 * 1024 -> "%.2f MB".format(bytes / 1024.0 / 1024.0)
        else -> "%.0f KB".format(bytes / 1024.0)
    }

    override fun onStop() {
        super.onStop()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        window.isNavigationBarContrastEnforced = false
        super.onCreate(savedInstanceState)
        BootAutomation.receipt(this).apply { if (!exists()) createNewFile() }
        File(filesDir, "restart-controller-status.txt").apply { if (!exists()) createNewFile() }
        restoreRootAfterBoot = BootAutomation.enabled(this)
        Shizuku.addRequestPermissionResultListener(permissionListener)
        Shizuku.addBinderReceivedListenerSticky(binderListener)
        Stellar.addRequestPermissionResultListener(stellarPermissionListener)
        Stellar.addBinderReceivedListenerSticky(stellarBinderListener)
        binderReady = PrivService.pick() != null
        refreshAuth()
        antiRootGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("antiroot_guard", true)
        softRebootAfter = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("soft_reboot_after", false)
        secondSoftReboot = getSharedPreferences("pyb110", MODE_PRIVATE)
            .getBoolean("second_soft_reboot", false)
        softRebootDelayMin = getSharedPreferences("pyb110", MODE_PRIVATE)
            .getInt("soft_reboot_delay_min", 0)
        unloadGuard = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("unload_guard", true)
        susfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("susfs_support", false)
        vfsSupport = getSharedPreferences("pyb110", MODE_PRIVATE).getBoolean("vfs_support", false)
        val savedManager = getSharedPreferences("pyb110", MODE_PRIVATE).getString("manager", null)
        manager = runCatching { ManagerKind.valueOf(savedManager ?: "") }.getOrDefault(ManagerKind.KERNELSU)
        explicitNextPkg = getSharedPreferences("pyb110", MODE_PRIVATE)
            .getString("next_manager_pkg", "")
            ?.trim()
            .orEmpty()
        kernelVersion = runCatching { android.system.Os.uname().release }.getOrDefault("Unknown")
        exploit = PROFILE_BY_RELEASE[kernelVersion] ?: ExploitKind.UNSUPPORTED
        if (manager == ManagerKind.DYNAMIC && !supportsUniversal()) {
            manager = ManagerKind.KERNELSU
        }
        dynamicSwitching = manager == ManagerKind.DYNAMIC
        hotManager = if (dynamicSwitching) ManagerKind.KERNELSU else manager
        deviceModel = resolveDeviceName()
        refreshStaticStateAsync()
        refreshKsuAsync()
        refreshNextManagerCandidatesAsync()
        setContent {
            CouiTheme(darkTheme = isSystemInDarkTheme()) {
                AppRoot()
            }
        }
        BootAutomation.schedule(this)
        continueAutomaticBoot(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        continueAutomaticBoot(intent)
    }

    private fun continueAutomaticBoot(request: Intent) {
        if (request.action != BootAutomation.ACTION) return
        lifecycleScope.launch(Dispatchers.IO) {
            val boot = runCatching { BootAutomation.physicalBoot() }.getOrNull() ?: return@launch
            withContext(Dispatchers.Main) {
                if (!busy && BootAutomation.claim(this@MainActivity, request, boot)) runFlow(automatic = true)
            }
        }
    }

    private fun updateAutomaticBoot(value: Boolean) {
        lifecycleScope.launch(Dispatchers.IO) {
            val saved = runCatching { BootAutomation.setEnabled(this@MainActivity, value) }.getOrDefault(false)
            withContext(Dispatchers.Main) {
                restoreRootAfterBoot = BootAutomation.enabled(this@MainActivity)
                Toast.makeText(this@MainActivity, if (saved) BootAutomation.message(this@MainActivity)
                    else "Start and authorize Shevery, Shizuku or Stellar first", Toast.LENGTH_LONG).show()
            }
        }
    }

    /* ===== Root chrome ===== */

    @Composable
    private fun AppRoot() {
        val dark = CouiTheme.isDark
        val overlayVisible = showManual || showExtras
        BackHandler(
            enabled = aboutLicense != null || showManual || showExtras ||
                (tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES)
        ) {
            when {
                aboutLicense != null -> aboutLicense = null
                showManual -> showManual = false
                showExtras -> showExtras = false
                tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES -> aboutPage = AboutPage.HOME
            }
        }
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                when {
                    showExtras -> AppTopBar("Extra Features", onBack = { showExtras = false })
                    showManual -> AppTopBar("User Manual", onBack = { showManual = false })
                    tab == AppTab.ABOUT && aboutPage == AboutPage.LICENSES ->
                        AppTopBar("Open Source Licenses", onBack = { aboutPage = AboutPage.HOME })
                    else -> AppTopBar(if (tab == AppTab.HOME) "Shark" else tab.label)
                }
            },
            bottomBar = {
                if (!overlayVisible) {
                    AppBottomBar(selected = tab, onSelect = { tab = it })
                }
            }
        ) { inner ->
            Box(modifier = Modifier.fillMaxSize()) {
                AnimatedContent(
                    targetState = tab,
                    transitionSpec = {
                        val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                        (slideInHorizontally(tween(240)) { it / 4 * dir } + fadeIn(tween(240))) togetherWith
                            (slideOutHorizontally(tween(240)) { -it / 4 * dir } + fadeOut(tween(240)))
                    },
                    label = "tab",
                    modifier = Modifier.fillMaxSize()
                ) { current ->
                    when (current) {
                        AppTab.HOME -> HomeScreen(inner)
                        AppTab.LOGS -> LogScreen(inner)
                        AppTab.HISTORY -> HistoryScreen(inner)
                        AppTab.ABOUT -> AboutScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showManual,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ManualScreen(inner)
                    }
                }
                AnimatedVisibility(
                    visible = showExtras,
                    enter = slideInHorizontally(tween(240)) { it } + fadeIn(tween(240)),
                    exit = slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CouiTheme.colorScheme.background)
                            .pointerInput(Unit) { detectTapGestures { } }
                    ) {
                        ExtrasScreen(inner)
                    }
                }
            }
        }
        UpdateDialog()
        DroidspacesDialog()
        LicenseDetailDialog()
        DonateDialog()
    }

    @Composable
    private fun AppTopBar(title: String, onBack: (() -> Unit)? = null) {
        TopAppBar(
            title = {
                Text(
                    text = title,
                    kind = CouiTextKind.Toolbar,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Start
                )
            },
            navigationIcon = { if (onBack != null) CouiBackButton(onBack) }
        )
    }

    @Composable
    private fun CouiBackButton(onBack: () -> Unit) {
        if (Build.VERSION.SDK_INT >= 34) {
            TopAppBarButton(onClick = onBack) {
                AppIcon(CouiIcons.Back, "Back", Modifier.size(24.dp))
            }
        } else {
            val dark = CouiTheme.isDark
            val source = remember { MutableInteractionSource() }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CouiShape(24.dp, 2f))
                    .couiButtonFeedback(dark, source, true)
                    .clickable(source, indication = null, role = Role.Button, onClick = onBack)
                    .semantics { contentDescription = "Back" },
                contentAlignment = Alignment.Center
            ) {
                AppIcon(CouiIcons.Back, null, Modifier.size(24.dp))
            }
        }
    }

    @Composable
    private fun AppBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val renderer = remember {
            if (Build.VERSION.SDK_INT >= 34) {
                runCatching { CouiFloatingRenderer() }.getOrNull()
            } else {
                null
            }
        }
        if (Build.VERSION.SDK_INT >= 34 && renderer != null) {
            NavigationBar(
                modifier = Modifier.fillMaxWidth(),
                renderer = renderer,
                items = AppTab.entries.map { CouiNavigationItem(it.label, it.icon, it.icon) },
                selectedIndex = selected.ordinal,
                dark = CouiTheme.isDark,
                onSelection = { onSelect(AppTab.entries[it]) }
            )
        } else {
            PlainBottomBar(selected = selected, onSelect = onSelect)
        }
    }

    /* On API 33 bottom bar floating material unavailable; use flat COUI-colored bar. */
    @Composable
    private fun PlainBottomBar(selected: AppTab, onSelect: (AppTab) -> Unit) {
        val dark = CouiTheme.isDark
        val scheme = CouiTheme.colorScheme
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(scheme.surface)
                .windowInsetsPadding(WindowInsets.navigationBars.only(WindowInsetsSides.Bottom))
                .height(64.dp)
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppTab.entries.forEach { entry ->
                val source = remember { MutableInteractionSource() }
                val tint = if (entry == selected) scheme.accent else scheme.onSurfaceVariant
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(percent = 50))
                        .couiNavigationFeedback(dark, source)
                        .selectable(
                            selected = entry == selected,
                            interactionSource = source,
                            indication = null,
                            enabled = true,
                            role = Role.Tab
                        ) { onSelect(entry) }
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppIcon(entry.icon, null, Modifier.size(24.dp), tint = tint)
                    Text(text = entry.label, kind = CouiTextKind.Category, color = tint)
                }
            }
        }
    }

    /* ===== Shared pieces ===== */

    @Composable
    private fun AppIcon(
        icon: ImageVector,
        contentDescription: String?,
        modifier: Modifier = Modifier,
        tint: Color = Color.Unspecified
    ) {
        val color = tint.takeOrElse {
            LocalCouiContentColor.current.takeOrElse { CouiTheme.colorScheme.onSurface }
        }
        Image(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = modifier,
            colorFilter = ColorFilter.tint(color)
        )
    }

    private fun itemDividerIndent(): Dp =
        CouiPageDefaults.rowPadding + CouiPageDefaults.iconSize + CouiPageDefaults.iconSpacing

    @Composable
    private fun Chevron() {
        val colors = CouiPageDefaults.themeColors()
        AppIcon(CouiIcons.Next, null, Modifier.padding(start = 4.dp).size(18.dp), tint = colors.summary)
    }

    /**
     * Unified setting row: icon + title + optional summary + trailing content.
     * Rows with null onClick are read-only; interaction handled by trailing controls.
     */
    @Composable
    private fun SettingItem(
        icon: ImageVector,
        title: String,
        summary: String? = null,
        enabled: Boolean = true,
        dark: Boolean = CouiTheme.isDark,
        modifier: Modifier = Modifier,
        onClick: (() -> Unit)? = null,
        trailing: @Composable () -> Unit = {}
    ) {
        val colors = CouiPageDefaults.themeColors()
        Item(
            modifier = modifier,
            icon = {
                AppIcon(
                    icon,
                    null,
                    Modifier.size(CouiPageDefaults.iconSize),
                    tint = if (enabled) colors.title else colors.disabled
                )
            },
            summary = if (summary == null) null else {
                {
                    Text(
                        text = summary,
                        kind = CouiTextKind.PreferenceSummary,
                        color = colors.summary,
                        textAlign = TextAlign.Start
                    )
                }
            },
            trailing = trailing,
            onClick = onClick,
            enabled = enabled,
            dark = dark
        ) {
            Text(
                text = title,
                kind = CouiTextKind.PreferenceTitle,
                color = if (enabled) colors.title else colors.disabled,
                textAlign = TextAlign.Start
            )
        }
    }

    @Composable
    private fun SettingSwitchItem(
        icon: ImageVector,
        title: String,
        checked: Boolean,
        onCheckedChange: (Boolean) -> Unit
    ) {
        SettingItem(
            icon = icon,
            title = title,
            onClick = { onCheckedChange(!checked) },
            trailing = {
                Switch(
                    checked = checked,
                    onCheckedChange = null,
                    onDragCheckedChange = null
                )
            }
        )
    }

    @Composable
    private fun CouiProgressBar(progress: Float) {
        val scheme = CouiTheme.colorScheme
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(scheme.onSurface.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .background(scheme.accent)
            )
        }
    }

    @Composable
    private fun DialogBody(text: String, monospace: Boolean = false) {
        val scheme = CouiTheme.colorScheme
        val style = rememberCouiTextStyle(CouiTextKind.Body).let {
            if (monospace) it.copy(fontFamily = FontFamily.Monospace, fontSize = 12.sp) else it
        }
        SelectionContainer {
            Box(modifier = Modifier.heightIn(max = 260.dp).verticalScroll(rememberScrollState())) {
                BasicText(
                    text = text,
                    style = style.copy(color = scheme.onSurface)
                )
            }
        }
    }

    @Composable
    private fun DialogLink(text: String, onClick: () -> Unit) {
        Text(
            text = text,
            kind = CouiTextKind.PreferenceTitle,
            color = CouiTheme.colorScheme.accent,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(vertical = 12.dp)
        )
    }

    /* ===== Dialogs ===== */

    @Composable
    private fun DroidspacesDialog() {
        val release = droidspacesRelease
        val savedPath = droidspacesSavedPath
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        val confirm = when {
            droidspacesDownloading -> CouiDialogAction(
                text = "Downloading ${(droidspacesProgress * 100).toInt()}%",
                onClick = {},
                enabled = false
            )
            droidspacesLoading -> CouiDialogAction(
                text = "Close",
                onClick = { droidspacesDialogVisible = false }
            )
            release == null -> CouiDialogAction(
                text = "Retry",
                onClick = { loadDroidspacesRelease() },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
            savedPath != null -> CouiDialogAction(
                text = "Open KernelSU",
                onClick = {
                    droidspacesDialogVisible = false
                    launchManager()
                },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
            else -> CouiDialogAction(
                text = "Download",
                onClick = { downloadDroidspacesModule() },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            )
        }
        val dismiss = if (droidspacesDownloading || droidspacesLoading) null else {
            CouiDialogAction(text = "Close", onClick = { droidspacesDialogVisible = false })
        }
        Dialog(
            onDismissRequest = { if (!droidspacesDownloading) droidspacesDialogVisible = false },
            title = "Droidspaces Module",
            confirmAction = confirm,
            dismissAction = dismiss,
            visible = droidspacesDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                when {
                    droidspacesLoading -> Text(
                        text = "Fetching latest releaseâ€¦",
                        kind = CouiTextKind.Body,
                        color = scheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    release == null -> Text(
                        text = droidspacesError ?: "Failed to fetch latest release",
                        kind = CouiTextKind.Body,
                        color = scheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    else -> {
                        Text(
                            text = "Latest version ${release.version}",
                            kind = CouiTextKind.PreferenceTitle,
                            color = scheme.onSurface,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "${release.assetName} Â· ${formatSize(release.assetSize)}",
                            kind = CouiTextKind.PreferenceSummary,
                            color = scheme.onSurfaceVariant,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(12.dp))
                        if (savedPath == null) {
                            DialogBody(release.changelog.ifBlank { "No changelog" })
                        } else {
                            Text(
                                text = "Saved to:",
                                kind = CouiTextKind.PreferenceSummary,
                                color = scheme.onSurfaceVariant,
                                textAlign = TextAlign.Start
                            )
                            Spacer(Modifier.height(4.dp))
                            SelectionContainer {
                                BasicText(
                                    text = savedPath,
                                    style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 12.sp,
                                        color = scheme.onSurface
                                    )
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Go to KernelSU Manager â†’ Modules â†’ Install and select this file.",
                                kind = CouiTextKind.Body,
                                color = scheme.onSurface,
                                textAlign = TextAlign.Start
                            )
                        }
                        droidspacesError?.let {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = it,
                                kind = CouiTextKind.Description,
                                color = Color(0xFFD32F2F),
                                textAlign = TextAlign.Start
                            )
                        }
                        if (droidspacesDownloading) {
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = "Downloading ${(droidspacesProgress * 100).toInt()}%",
                                kind = CouiTextKind.Body,
                                color = scheme.onSurface,
                                textAlign = TextAlign.Start
                            )
                            Spacer(Modifier.height(6.dp))
                            CouiProgressBar(droidspacesProgress)
                        }
                    }
                }
            }
        }
    }

    private fun installApk(file: File): Boolean {
        if (!packageManager.canRequestPackageInstalls()) {
            Toast.makeText(this, "Allow install from unknown sources, then tap install again", Toast.LENGTH_LONG).show()
            runCatching {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:$packageName")
                    )
                )
            }
            return false
        }
        return runCatching {
            val uri = FileProvider.getUriForFile(this, "$packageName.fileprovider", file)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            startActivity(intent)
            true
        }.getOrElse {
            updateError = "Failed to start installer: ${it.message}"
            false
        }
    }

    @Composable
    private fun UpdateDialog() {
        val info = pendingUpdate ?: return
        val scope = rememberCoroutineScope()
        val context = LocalContext.current
        val uriHandler = LocalUriHandler.current
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        Dialog(
            onDismissRequest = { if (!updateDownloading) updateDialogVisible = false },
            title = "New version available ${info.version}",
            confirmAction = CouiDialogAction(
                text = when {
                    updateDownloading -> "Downloading ${(updateProgress * 100).toInt()}%"
                    pendingApk != null -> "Install"
                    else -> "Update Now"
                },
                onClick = {
                    val ready = pendingApk
                    if (ready != null) {
                        if (installApk(ready)) updateDialogVisible = false
                    } else {
                        updateDownloading = true
                        updateError = null
                        updateProgress = 0f
                        scope.launch {
                            val result = runCatching {
                                UpdateChecker.download(context, info) { p -> updateProgress = p }
                            }
                            updateDownloading = false
                            result.onSuccess { file ->
                                if (!UpdateChecker.verifySignature(context, file)) {
                                    file.delete()
                                    updateError = "APK signature mismatch"
                                } else {
                                    pendingApk = file
                                    if (installApk(file)) updateDialogVisible = false
                                }
                            }.onFailure {
                                updateError = it.message ?: "Download failed"
                            }
                        }
                    }
                },
                enabled = !updateDownloading,
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            ),
            dismissAction = CouiDialogAction(
                text = "Later",
                onClick = { updateDialogVisible = false },
                enabled = !updateDownloading
            ),
            visible = updateDialogVisible
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                Text(
                    text = "Current ${BuildConfig.VERSION_NAME} | Source ${info.source}",
                    kind = CouiTextKind.PreferenceSummary,
                    color = scheme.onSurfaceVariant,
                    textAlign = TextAlign.Start
                )
                if (updateDownloading) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Downloading ${(updateProgress * 100).toInt()}%",
                        kind = CouiTextKind.Body,
                        color = scheme.onSurface,
                        textAlign = TextAlign.Start
                    )
                    Spacer(Modifier.height(6.dp))
                    CouiProgressBar(updateProgress)
                } else {
                    Spacer(Modifier.height(12.dp))
                    DialogBody(info.changelog.ifBlank { "No release notes were provided." })
                    DialogLink("View release on GitHub") { uriHandler.openUri(info.pageUrl) }
                    updateError?.let {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = it,
                            kind = CouiTextKind.Description,
                            color = Color(0xFFD32F2F),
                            textAlign = TextAlign.Start
                        )
                        DialogLink("Open in browser to download") { uriHandler.openUri(info.pageUrl) }
                    }
                }
            }
        }
    }

    @Composable
    private fun DonateDialog() {
        if (!showDonate) return
        val accent = CouiTheme.colorScheme.accent
        val uriHandler = LocalUriHandler.current
        val paypalUrl = "https://www.paypal.com/pools/c/9ukypdlZXf"
        Dialog(
            onDismissRequest = { showDonate = false },
            title = "Support Developer",
            confirmAction = CouiDialogAction(
                text = "Close",
                onClick = { showDonate = false },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            ),
            visible = true
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                DonateQr(
                    label = "PayPal Donate",
                    assetPath = "donate/paypal.png"
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Open PayPal donation page",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable { uriHandler.openUri(paypalUrl) },
                    kind = CouiTextKind.PreferenceSummary,
                    color = accent
                )
            }
        }
    }

    @Composable
    private fun DonateQr(label: String, assetPath: String, modifier: Modifier = Modifier) {
        val context = LocalContext.current
        val bitmap = remember(assetPath) {
            runCatching {
                context.assets.open(assetPath).use { BitmapFactory.decodeStream(it) }?.asImageBitmap()
            }.getOrNull()
        }
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = label,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                )
            }
            Text(
                text = label,
                kind = CouiTextKind.PreferenceSummary,
                color = CouiTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    @Composable
    private fun LicenseDetailDialog() {
        val item = aboutLicense ?: return
        val context = LocalContext.current
        val uriHandler = LocalUriHandler.current
        val scheme = CouiTheme.colorScheme
        val accent = scheme.accent
        val contents = remember(item) {
            item.licenses.map { license ->
                val body = license.content?.takeIf { it.isNotBlank() }
                    ?: license.asset?.let { asset ->
                        runCatching {
                            context.assets.open(asset).bufferedReader().use { it.readText() }
                        }.getOrNull()
                    }
                license to body
            }
        }
        Dialog(
            onDismissRequest = { aboutLicense = null },
            title = item.name,
            confirmAction = CouiDialogAction(
                text = "Close",
                onClick = { aboutLicense = null },
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(accent)
            ),
            visible = true
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                if (item.licenses.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        item.licenses.forEach { LicenseChip(it.name) }
                    }
                    Spacer(Modifier.height(12.dp))
                }
                SelectionContainer {
                    Box(modifier = Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState())) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            if (contents.isEmpty()) {
                                Text(
                                    text = "No license text declared",
                                    kind = CouiTextKind.Body,
                                    color = scheme.onSurface,
                                    textAlign = TextAlign.Start
                                )
                            }
                            contents.forEach { (license, body) ->
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = license.name,
                                        kind = CouiTextKind.PreferenceTitle,
                                        color = accent,
                                        textAlign = TextAlign.Start
                                    )
                                    BasicText(
                                        text = body ?: "License text not bundled",
                                        style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                            fontFamily = FontFamily.Monospace,
                                            fontSize = 12.sp,
                                            color = scheme.onSurface
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
                item.website?.let { url ->
                    DialogLink("Visit Homepage") { uriHandler.openUri(url) }
                }
            }
        }
    }

    /* ===== Home ===== */

    @Composable
    private fun HomeScreen(inner: PaddingValues) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 8.dp
            )
        ) {
            item {
                StatusCard(granted = binderReady && authorized)
            }
            item {
                PrimaryActionCard()
            }
            item {
                HomeEntriesCard()
            }
            item {
                InfoCard(
                    kernelVersion = kernelVersion,
                    exploitLabel = exploit.fullLabel,
                    deviceModel = deviceModel,
                    fingerprint = Build.FINGERPRINT,
                    selinux = selinuxText
                )
            }
        }
    }

    @Composable
    private fun StatusCard(granted: Boolean) {
        val dark = CouiTheme.isDark
        val colors = CouiPageDefaults.themeColors(dark)
        val backendName = PrivService.pick()?.label ?: "Stellar"
        val green = if (dark) Color(0xFF1A3825) else Color(0xFFDFFAE4)
        val greenTint = Color(0xFF36D167)
        Group(colors = colors.copy(card = if (granted) green else colors.card)) {
            Box(modifier = Modifier.fillMaxWidth().height(140.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 14.dp),
                    contentAlignment = Alignment.TopStart
                ) {
                    Column {
                        Text(
                            text = if (granted) "$backendName authorized" else "$backendName not authorized",
                            kind = CouiTextKind.PageTitle,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (granted) "Connected to $backendName, ready to jailbreak"
                            else "Not connected to $backendName, please grant permission",
                            kind = CouiTextKind.Body,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                    }
                }
                Box(
                    modifier = Modifier.fillMaxSize().padding(end = 20.dp, bottom = 12.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {
                    AppIcon(
                        Icons.Rounded.CheckCircleOutline,
                        null,
                        Modifier.size(100.dp),
                        tint = if (granted) greenTint else Color(0xFF9AA0A6)
                    )
                }
            }
        }
    }

    @Composable
    private fun PrimaryActionCard() {
        val colors = CouiPageDefaults.themeColors()
        val label = when {
            busy -> "Runningâ€¦"
            !binderReady -> "Stellar not running (tap to open)"
            !authorized -> "Authorize Shizuku"
            ksuActive -> "Verify / Jailbreak Again"
            else -> "One-Tap Jailbreak"
        }
        Group {
            Item(
                onClick = {
                    if (!busy) {
                        when {
                            !binderReady -> {
                                addLog("Start Stellar or Shizuku first")
                                PrivService.openManager(applicationContext)
                            }
                            !authorized -> PrivService.request(REQ_SHIZUKU)
                            else -> runFlow()
                        }
                    }
                },
                enabled = !busy,
                trailing = { Chevron() }
            ) {
                Text(
                    text = label,
                    kind = CouiTextKind.SectionTitle,
                    color = if (busy) colors.disabled else colors.accent,
                    textAlign = TextAlign.Start
                )
            }
        }
    }

    @Composable
    private fun HomeEntriesCard() {
        Group {
            DropdownItem(
                icon = Icons.Filled.Tag,
                title = "ROOT Manager",
                values = managerChoices(),
                selected = manager,
                label = { it.fullLabel }
            ) { selectManager(it) }
            if (manager == ManagerKind.NEXT) {
                Divider(startIndent = itemDividerIndent())
                DropdownItem(
                    icon = Icons.Filled.Extension,
                    title = "KernelSU Next Package",
                    values = (listOf("") + nextCandidatePkgs + listOfNotNull(explicitNextPkg.takeIf { it.isNotBlank() })).distinct(),
                    selected = explicitNextPkg,
                    label = { pkg ->
                        if (pkg.isBlank()) "Auto (${autoResolvedNextPkg ?: "not found"})"
                        else pkg
                    }
                ) { selectNextManagerPackage(it) }
            }
            Divider(startIndent = itemDividerIndent())
            SettingItem(
                icon = Icons.Filled.Tune,
                title = "Extra Features",
                onClick = { showExtras = true },
                trailing = { Chevron() }
            )
            Divider(startIndent = itemDividerIndent())
            SettingItem(
                icon = Icons.Filled.MenuBook,
                title = "User Manual",
                summary = "First use, features, and troubleshooting",
                onClick = { showManual = true },
                trailing = { Chevron() }
            )
        }
    }

    @Composable
    private fun <T> DropdownItem(
        icon: ImageVector,
        title: String,
        values: List<T>,
        selected: T,
        label: (T) -> String,
        onSelect: (T) -> Unit
    ) {
        var expanded by remember { mutableStateOf(false) }
        val anchor = rememberCouiMenuAnchor()
        val colors = CouiPageDefaults.themeColors()
        Box {
            SettingItem(
                icon = icon,
                title = title,
                modifier = Modifier.couiMenuAnchor(anchor),
                trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = label(selected),
                            kind = CouiTextKind.PreferenceValue,
                            color = colors.summary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Chevron()
                    }
                },
                onClick = { anchor.open { expanded = true } }
            )
            Menu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                items = values.map { CouiMenuItem(value = it, text = label(it), selected = it == selected) },
                onItemClick = { item ->
                    onSelect(item.value)
                    expanded = false
                },
                anchor = anchor
            )
        }
    }

    @Composable
    private fun InfoCard(
        kernelVersion: String,
        exploitLabel: String,
        deviceModel: String,
        fingerprint: String,
        selinux: String
    ) {
        val colors = CouiPageDefaults.themeColors()
        Group {
            SettingItem(Icons.Filled.DeveloperBoard, "Kernel Version", summary = kernelVersion)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.BugReport, "Exploit Method", summary = exploitLabel)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Smartphone, "Device Model", summary = deviceModel)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Fingerprint, "System Fingerprint", summary = fingerprint)
            Divider(startIndent = itemDividerIndent(), color = colors.divider)
            SettingItem(Icons.Filled.Security, "SELinux Status", summary = selinux)
        }
    }

    /* ===== Extras ===== */

    @Composable
    private fun ExtrasScreen(inner: PaddingValues) {
        val colors = CouiPageDefaults.themeColors()
        LaunchedEffect(exploit) {
            if (!supportsUniversal()) {
                universalLoaded = false
                return@LaunchedEffect
            }
            val (rc, text) = withContext(Dispatchers.IO) {
                runRootCommand("cat /proc/kernelsu_manager", 20)
            }
            universalLoaded = rc == 0 && text.isNotEmpty()
            if (!universalLoaded) {
                addLog("Universal KO check failed: rc=$rc ${text.take(80)}")
            }
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 16.dp
            )
        ) {
            item {
                Group {
                    if (!isVivoV2505a() && exploit != ExploitKind.UNSUPPORTED) {
                        SettingSwitchItem(
                            icon = Icons.Filled.NotificationsOff,
                            title = "Disable security popups after jailbreak",
                            checked = antiRootGuard,
                            onCheckedChange = { updateAntiRootGuard(it) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.RestartAlt,
                            title = "Restore root after full restart",
                            checked = restoreRootAfterBoot,
                            onCheckedChange = { updateAutomaticBoot(it) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Info,
                            title = "Automatic startup status",
                            summary = "Waits for unlock and your authorized helper",
                            onClick = { Toast.makeText(this@MainActivity, BootAutomation.message(this@MainActivity), Toast.LENGTH_LONG).show() },
                            trailing = { Chevron() }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.RestartAlt,
                            title = "Soft reboot after jailbreak",
                            checked = softRebootAfter,
                            onCheckedChange = { updateSoftRebootAfter(it) }
                        )
                        if (softRebootAfter) {
                            Divider(startIndent = itemDividerIndent(), color = colors.divider)
                            SettingSwitchItem(
                                icon = Icons.Filled.RestartAlt,
                                title = "Second soft reboot (for Zygisk/modules)",
                                checked = secondSoftReboot,
                                onCheckedChange = { updateSecondSoftReboot(it) }
                            )
                            Divider(startIndent = itemDividerIndent(), color = colors.divider)
                            DropdownItem(
                                icon = Icons.Filled.Schedule,
                                title = "Second soft reboot delay",
                                values = softRebootDelays,
                                selected = softRebootDelayMin,
                                label = { softRebootDelayLabel(it) },
                                onSelect = { updateSoftRebootDelay(it) }
                            )
                        }
                        SettingItem(
                            icon = Icons.Filled.RestartAlt,
                            title = "Restart status",
                            summary = "Disabled modules stay disabled. Unlock after each restart.",
                            onClick = { showRestartStatus() },
                            trailing = { Chevron() }
                        )
                        SettingItem(
                            icon = Icons.Filled.RestartAlt,
                            title = "Acknowledge restart safety hold",
                            onClick = { confirmRestartReset() },
                            trailing = { Chevron() }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.RemoveModerator,
                            title = "Unload kernel security guard after jailbreak",
                            checked = unloadGuard,
                            onCheckedChange = { updateUnloadGuard(it) }
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    }
                    if (supportsSusfs()) {
                        SettingSwitchItem(
                            icon = Icons.Filled.Extension,
                            title = "SUSFS Support",
                            checked = susfsSupport,
                            onCheckedChange = { updateSusfsSupport(it) }
                        )
                    }
                    if (exploit == ExploitKind.CVE61821) {
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingSwitchItem(
                            icon = Icons.Filled.AccountTree,
                            title = "VFS Support",
                            checked = vfsSupport,
                            onCheckedChange = { updateVfsSupport(it) }
                        )
                    }
                    if (supportsUniversal() && universalLoaded) {
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        DropdownItem(
                            icon = Icons.Filled.SwapHoriz,
                            title = "Manager Hot Switch",
                            values = hotManagerChoices(),
                            selected = hotManager,
                            label = { it.fullLabel }
                        ) { target ->
                            hotManager = target
                            switchHotManager(target)
                        }
                    }
                }
            }
            item {
                hotSwitchError?.let {
                    Text(
                        text = it,
                        kind = CouiTextKind.Description,
                        color = Color(0xFFD32F2F),
                        textAlign = TextAlign.Start,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 6.dp)
                    )
                }
            }
            if (exploit == ExploitKind.CVE61821) {
                item {
                    Group {
                        SettingItem(
                            icon = Icons.Filled.Extension,
                            title = "Droidspaces Support",
                            summary = "Download latest droidspaces_lkm module to Download/Shark, then flash in KernelSU Manager."
                        )
                        Divider(startIndent = itemDividerIndent(), color = colors.divider)
                        SettingItem(
                            icon = Icons.Filled.Download,
                            title = "Download Module",
                            onClick = { openDroidspacesDialog() },
                            trailing = { Chevron() }
                        )
                    }
                }
            }
        }
    }

    /* ===== Manual ===== */

    @Composable
    private fun ManualScreen(inner: PaddingValues) {
        val context = LocalContext.current
        val markdown = remember {
            runCatching {
                context.assets.open("manual.md").bufferedReader().use { it.readText() }
            }.getOrElse { "# User Manual\n\nFailed to load manual content." }
        }
        val blocks = remember(markdown) { parseManualMarkdown(markdown) }
        val codeBackground = CouiTheme.colorScheme.onSurface.copy(alpha = 0.08f)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 16.dp,
                start = 20.dp,
                end = 20.dp,
                bottom = inner.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(blocks) { _, block ->
                MdBlockView(block, codeBackground)
            }
        }
    }

    /* ===== Logs ===== */

    @Composable
    private fun LogScreen(inner: PaddingValues) {
        val scheme = CouiTheme.colorScheme
        val state = logs.toList()
        if (state.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No logs yet",
                    kind = CouiTextKind.Body,
                    color = scheme.onSurfaceVariant
                )
            }
            return
        }
        val listState = rememberLazyListState()
        LaunchedEffect(state.size) {
            listState.scrollToItem(state.lastIndex)
        }
        val logStyle = rememberCouiTextStyle(CouiTextKind.Description).copy(
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            color = scheme.onSurface
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 8.dp,
                bottom = inner.calculateBottomPadding() + 12.dp,
                start = 16.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            items(state) { line -> BasicText(text = line, style = logStyle) }
        }
    }

    /* ===== History ===== */

    @Composable
    private fun HistoryScreen(inner: PaddingValues) {
        LaunchedEffect(Unit) { refreshHistory() }
        val entries = historyEntries
        val scheme = CouiTheme.colorScheme
        if (entries.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No history yet",
                    kind = CouiTextKind.Body,
                    color = scheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    top = inner.calculateTopPadding() + 4.dp,
                    bottom = inner.calculateBottomPadding() + 12.dp
                )
            ) {
                items(entries) { e ->
                    HistoryEntryCard(
                        entry = e,
                        onClick = {
                            val name = e.fileName
                            lifecycleScope.launch(Dispatchers.IO) {
                                val text = HistoryStore.read(applicationContext, name)
                                withContext(Dispatchers.Main) {
                                    historyDetailText = text
                                    historyDetail = e
                                }
                            }
                        },
                        onExport = { shareHistory(e) }
                    )
                }
            }
        }
        HistoryDetailDialog(
            entry = historyDetail,
            text = historyDetailText,
            onDismiss = { historyDetail = null },
            onDelete = {
                val name = historyDetail?.fileName
                if (name != null) {
                    lifecycleScope.launch(Dispatchers.IO) {
                        HistoryStore.delete(applicationContext, name)
                        withContext(Dispatchers.Main) {
                            historyDetail = null
                            refreshHistory()
                        }
                    }
                }
            }
        )
    }

    /* Swipe right to reveal export; card uses COUI styling and press feedback. */
    @Composable
    private fun HistoryEntryCard(entry: HistoryEntry, onClick: () -> Unit, onExport: () -> Unit) {
        val scheme = CouiTheme.colorScheme
        val colors = CouiPageDefaults.themeColors()
        val dark = CouiTheme.isDark
        val scope = rememberCoroutineScope()
        val offset = remember { Animatable(0f) }
        val density = LocalDensity.current
        val actionWidth = with(density) { 88.dp.toPx() }
        val source = remember { MutableInteractionSource() }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 12.dp)
        ) {
            val reveal = (-offset.value).coerceIn(0f, actionWidth)
            Box(
                modifier = Modifier.matchParentSize(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Box(
                    modifier = Modifier
                        .width(with(density) { reveal.toDp() })
                        .fillMaxHeight()
                        .clipToBounds()
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .width(88.dp)
                            .fillMaxHeight()
                            .clip(CouiPageDefaults.shape)
                            .background(scheme.accent)
                            .clickable {
                                scope.launch { offset.animateTo(0f, tween(200)) }
                                onExport()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Export", kind = CouiTextKind.PreferenceTitle, color = scheme.onAccent)
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer { translationX = offset.value }
                    .clip(CouiPageDefaults.shape)
                    .background(colors.card)
                    .couiButtonFeedback(dark, source, list = true)
                    .clickable {
                        if (offset.value < -1f) {
                            scope.launch { offset.animateTo(0f, tween(200)) }
                        } else {
                            onClick()
                        }
                    }
                    .pointerInput(entry.fileName) {
                        detectHorizontalDragGestures(
                            onDragEnd = {
                                val target = if (offset.value < -actionWidth / 2f) -actionWidth else 0f
                                scope.launch { offset.animateTo(target, tween(200)) }
                            },
                            onDragCancel = {
                                scope.launch { offset.animateTo(0f, tween(200)) }
                            },
                            onHorizontalDrag = { _, delta ->
                                scope.launch {
                                    offset.snapTo((offset.value + delta).coerceIn(-actionWidth, 0f))
                                }
                            }
                        )
                    }
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = entry.manager,
                            kind = CouiTextKind.PreferenceTitle,
                            color = colors.title,
                            maxLines = 1,
                            overflow = TextOverflow.Clip,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.basicMarquee()
                        )
                        Text(
                            text = entry.exploit,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = entry.startTime,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 1,
                            overflow = TextOverflow.Clip,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.basicMarquee()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            val tagColors = listOf(
                                scheme.accent to scheme.onAccent,
                                scheme.accent.copy(alpha = 0.14f) to scheme.accent,
                                scheme.onSurface.copy(alpha = 0.08f) to scheme.onSurfaceVariant
                            )
                            historyTags(entry).forEachIndexed { index, tag ->
                                val (bg, fg) = tagColors.getOrElse(index) { tagColors.last() }
                                CouiStatusTag(label = tag, backgroundColor = bg, contentColor = fg)
                            }
                        }
                    }
                    Text(
                        text = historyValue(entry),
                        kind = CouiTextKind.PreferenceSummary,
                        color = colors.summary,
                        maxLines = 1,
                        overflow = TextOverflow.Clip,
                        textAlign = TextAlign.End,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                    AppIcon(
                        CouiIcons.Next,
                        null,
                        Modifier.padding(start = 4.dp).size(18.dp),
                        tint = colors.summary
                    )
                }
            }
        }
    }

    @Composable
    private fun CouiStatusTag(label: String, backgroundColor: Color, contentColor: Color) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(backgroundColor)
                .padding(horizontal = 4.dp, vertical = 2.dp)
        ) {
            Text(
                text = label,
                kind = CouiTextKind.Category,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Clip
            )
        }
    }

    @Composable
    private fun HistoryDetailDialog(
        entry: HistoryEntry?,
        text: String,
        onDismiss: () -> Unit,
        onDelete: () -> Unit
    ) {
        var lastEntry by remember { mutableStateOf(entry) }
        if (entry != null) lastEntry = entry
        val displayEntry = lastEntry ?: return
        val scheme = CouiTheme.colorScheme
        Dialog(
            onDismissRequest = onDismiss,
            title = "${displayEntry.startTime}  ${displayEntry.manager}",
            confirmAction = CouiDialogAction(
                text = "Confirm",
                onClick = onDismiss,
                style = CouiDialogActionStyle.Primary,
                colors = CouiDialogDefaults.primaryActionColors(scheme.accent)
            ),
            dismissAction = CouiDialogAction(text = "Delete", onClick = onDelete),
            visible = entry != null
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = CouiDialogDefaults.contentPadding)
            ) {
                SelectionContainer {
                    Box(modifier = Modifier.heightIn(max = 320.dp).verticalScroll(rememberScrollState())) {
                        BasicText(
                            text = text.ifEmpty { "No logs yet" },
                            style = rememberCouiTextStyle(CouiTextKind.Body).copy(
                                fontFamily = FontFamily.Monospace,
                                fontSize = 13.sp,
                                color = scheme.onSurface
                            )
                        )
                    }
                }
            }
        }
    }

    private fun historyTags(e: HistoryEntry): List<String> = listOfNotNull(
        e.model.takeIf { it.isNotBlank() },
        e.kernel.takeIf { it.isNotBlank() }?.substringBefore('-')
    )

    /* Right-swipe export: copy the run log to cache/export and open the
     * system share sheet through FileProvider. */
    private fun shareHistory(entry: HistoryEntry) {
        lifecycleScope.launch(Dispatchers.IO) {
            val text = HistoryStore.read(applicationContext, entry.fileName)
            val dir = File(cacheDir, "export").apply { mkdirs() }
            val out = File(dir, entry.fileName)
            out.writeText(text)
            val uri = runCatching {
                FileProvider.getUriForFile(
                    applicationContext,
                    "$packageName.fileprovider",
                    out
                )
            }.getOrNull()
            withContext(Dispatchers.Main) {
                if (uri == null) {
                    addLog("Failed to prepare log for sharing")
                    return@withContext
                }
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_SUBJECT, "Shark log ${entry.startTime}")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                runCatching {
                    startActivity(Intent.createChooser(send, "Export Log"))
                }.onFailure { addLog("Failed to open share sheet: $it") }
            }
        }
    }

    private fun historyValue(e: HistoryEntry): String {
        val dur = e.durationMs?.let { String.format(java.util.Locale.US, "%.1fs", it / 1000.0) }
        return when {
            e.result == "SUCCESS" && dur != null -> "Success $dur"
            e.result == "SUCCESS" -> "Success"
            e.result == "FAIL" && dur != null -> "Failed $dur"
            e.result == "FAIL" -> "Failed"
            else -> "In progress"
        }
    }

    /* ===== About ===== */

    @Composable
    private fun AboutScreen(inner: PaddingValues) {
        AnimatedContent(
            targetState = aboutPage,
            transitionSpec = {
                if (targetState == AboutPage.LICENSES) {
                    (slideInHorizontally(tween(240)) { it } + fadeIn(tween(240))) togetherWith
                        (slideOutHorizontally(tween(240)) { -it / 4 } + fadeOut(tween(240)))
                } else {
                    (slideInHorizontally(tween(240)) { -it / 4 } + fadeIn(tween(240))) togetherWith
                        (slideOutHorizontally(tween(240)) { it } + fadeOut(tween(240)))
                }
            },
            label = "aboutPage"
        ) { current ->
            if (current == AboutPage.HOME) {
                AboutHomeScreen(inner)
            } else {
                LicenseListScreen(inner)
            }
        }
    }

    @Composable
    private fun AboutHomeScreen(inner: PaddingValues) {
        val uriHandler = LocalUriHandler.current
        val colors = CouiPageDefaults.themeColors()
        val scheme = CouiTheme.colorScheme
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 12.dp
            )
        ) {
            item {
                Group {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.mipmap.ic_launcher_foreground),
                                contentDescription = "Shark",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(6.dp)
                            )
                        }
                        Text(
                            text = "Shark",
                            kind = CouiTextKind.SectionTitle,
                            color = colors.title
                        )
                        Text(
                            text = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary
                        )
                    }
                }
            }
            item {
                Group {
                    Item(
                        icon = {
                            AppIcon(Icons.Filled.Info, null, Modifier.size(20.dp), tint = scheme.accent)
                        },
                        onClick = { aboutPage = AboutPage.LICENSES }
                    ) {
                        Text(
                            text = "App icon drawn by this project; third-party components copyright to their authors. Full licenses in Open Source Licenses.",
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.title,
                            textAlign = TextAlign.Start
                        )
                    }
                }
            }
            item {
                Group {
                    SettingItem(
                        icon = Icons.Filled.Code,
                        title = "View Source Code",
                        summary = "View source code on GitHub",
                        onClick = { uriHandler.openUri(PROJECT_URL) },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Refresh,
                        title = "Check for Updates",
                        summary = "Current v${BuildConfig.VERSION_NAME}",
                        onClick = { checkForUpdatesManually() },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Favorite,
                        title = "Support Developer",
                        summary = "PayPal donation QR code and link",
                        onClick = { showDonate = true },
                        trailing = { Chevron() }
                    )
                    Divider(startIndent = itemDividerIndent(), color = colors.divider)
                    SettingItem(
                        icon = Icons.Filled.Copyright,
                        title = "Open Source Licenses",
                        summary = "View third-party open source libraries and licenses used by this app",
                        onClick = { aboutPage = AboutPage.LICENSES },
                        trailing = { Chevron() }
                    )
                }
            }
        }
    }

    @Composable
    private fun LicenseListScreen(inner: PaddingValues) {
        val context = LocalContext.current
        val libs by produceState(initialValue = Libs(emptyList(), emptySet()), context) {
            value = withContext(Dispatchers.IO) {
                runCatching {
                    val json = context.resources
                        .openRawResource(R.raw.aboutlibraries)
                        .bufferedReader()
                        .use { it.readText() }
                    Libs.Builder().withJson(json).build()
                }.getOrElse { Libs(emptyList(), emptySet()) }
            }
        }
        val localItems = remember {
            localLicenses.map { entry ->
                LicenseItem(
                    name = entry.title,
                    author = entry.summary,
                    website = entry.url,
                    licenses = listOf(
                        LicenseText(entry.licenseName, entry.url, asset = entry.asset)
                    )
                )
            }
        }
        val libraryItems = remember(libs) { libs.libraries.map { it.toLicenseItem() } }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = inner.calculateTopPadding() + 4.dp,
                bottom = inner.calculateBottomPadding() + 12.dp
            )
        ) {
            item { SectionLabel("This Project & Components") }
            items(localItems) { item ->
                LicenseCard(item) { aboutLicense = item }
            }
            item {
                SectionLabel(
                    if (libraryItems.isEmpty()) "Third-party Dependencies"
                    else "Third-party Dependencies (${libraryItems.size})"
                )
            }
            items(libraryItems) { item ->
                LicenseCard(item) { aboutLicense = item }
            }
        }
    }

    @Composable
    private fun SectionLabel(text: String) {
        val colors = CouiPageDefaults.themeColors()
        Text(
            text = text,
            kind = CouiTextKind.GroupTitle,
            color = colors.summary,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 12.dp, bottom = 4.dp)
        )
    }

    @Composable
    private fun LicenseChip(text: String) {
        val scheme = CouiTheme.colorScheme
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(scheme.accent.copy(alpha = 0.12f))
                .padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(text = text, kind = CouiTextKind.Category, color = scheme.accent)
        }
    }

    @Composable
    private fun LicenseCard(item: LicenseItem, onClick: () -> Unit) {
        val colors = CouiPageDefaults.themeColors()
        val hasSummary = !item.author.isNullOrBlank() || item.licenses.isNotEmpty()
        Group {
            Item(
                onClick = onClick,
                summary = if (!hasSummary) null else {
                    {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            item.author?.takeIf { it.isNotBlank() }?.let { author ->
                                Text(
                                    text = author,
                                    kind = CouiTextKind.PreferenceSummary,
                                    color = colors.summary,
                                    textAlign = TextAlign.Start
                                )
                            }
                            if (item.licenses.isNotEmpty()) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    item.licenses.take(3).forEach { LicenseChip(it.name) }
                                }
                            }
                        }
                    }
                },
                trailing = {
                    item.version?.takeIf { it.isNotBlank() }?.let { version ->
                        Text(
                            text = version,
                            kind = CouiTextKind.PreferenceSummary,
                            color = colors.summary,
                            maxLines = 1
                        )
                    }
                }
            ) {
                Text(
                    text = item.name,
                    kind = CouiTextKind.PreferenceTitle,
                    color = colors.title,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
    private fun addLog(line: String) {
        Log.i("PYB110", line)
        val stamped = "${timeFmt.format(java.util.Date())}  $line"
        HistoryStore.append(stamped)
        runOnUiThread {
            logs.add(stamped)
            if (logs.size > 4000) logs.removeRange(0, logs.size - 4000)
        }
    }

    private fun refreshHistory() {
        lifecycleScope.launch(Dispatchers.IO) {
            val entries = HistoryStore.list(applicationContext)
            withContext(Dispatchers.Main) { historyEntries = entries }
        }
    }

    private fun refreshAuth() {
        authorized = PrivService.granted()
    }

    private fun refreshKsuAsync() {
        if (PrivService.pick() == null) return
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val (active, se) = readDeviceState()
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
                }
            } catch (t: Throwable) {
                // Silent when binder not ready
            }
        }
    }

    private fun readDeviceState(): Pair<Boolean, String> {
        val p = PrivService.newProcess(
            arrayOf("sh", "-c", "if grep -q '^kernelsu .* Live ' /proc/modules; then echo YES; elif timeout 3 su -c id 2>/dev/null | grep -q uid=0; then echo YES; else echo NO; fi; getenforce"),
            shizukuEnv(), "/"
        )
        val lines = p.getInputStream()
            .bufferedReader().readLines()
        p.waitFor()
        val active = lines.getOrNull(0)?.trim() == "YES"
        val se = mapSelinux(lines.getOrNull(1)?.trim().orEmpty())
        return active to se
    }

    private fun updateAntiRootGuard(value: Boolean) {
        antiRootGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("antiroot_guard", value).apply()
        addLog("Anti-root guard: ${if (value) "on (stop riskdetect HAL; restored on reboot)" else "off"}")
    }

    private fun updateSoftRebootAfter(value: Boolean) {
        if (!value) lifecycleScope.launch(Dispatchers.IO) {
            restartHandoff("cancel")
            val (rc, output) = restartController("cancel")
            addLog("Cancel pending restarts ($rc): $output")
        }
        softRebootAfter = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("soft_reboot_after", value).apply()
        addLog("Soft reboot after jailbreak: ${if (value) "on" else "off"}")
    }

    private fun updateSecondSoftReboot(value: Boolean) {
        if (!value) lifecycleScope.launch(Dispatchers.IO) {
            restartHandoff("cancel")
            val (rc, output) = restartController("cancel")
            addLog("Cancel pending restarts ($rc): $output")
        }
        secondSoftReboot = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putBoolean("second_soft_reboot", value)
            .apply()
        addLog("Second soft reboot: ${if (value) "on" else "off"}")
    }

    private fun updateSoftRebootDelay(minutes: Int) {
        softRebootDelayMin = minutes
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putInt("soft_reboot_delay_min", minutes)
            .apply()
        addLog("Soft reboot time: ${softRebootDelayLabel(minutes)}")
    }

    private fun softRebootDelayLabel(minutes: Int): String = when (minutes) {
        0 -> "Immediately"
        1 -> "In 1 min"
        2 -> "In 2 mins"
        3 -> "In 3 mins"
        else -> "In $minutes mins"
    }

    private fun updateUnloadGuard(value: Boolean) {
        unloadGuard = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("unload_guard", value).apply()
        addLog("Unload kernel security guard after jailbreak: ${if (value) "on" else "off"}")
    }

    private fun updateSusfsSupport(value: Boolean) {
        susfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("susfs_support", value).apply()
        addLog("SUSFS support: ${if (value) "on (load ko after jailbreak)" else "off"}")
    }

    private fun updateVfsSupport(value: Boolean) {
        vfsSupport = value
        getSharedPreferences("pyb110", MODE_PRIVATE).edit().putBoolean("vfs_support", value).apply()
        addLog("VFS support: ${if (value) "on (load hybridmount ko after jailbreak)" else "off"}")
    }

    private fun selectManager(kind: ManagerKind) {
        manager = kind
        dynamicSwitching = kind == ManagerKind.DYNAMIC
        if (dynamicSwitching) {
            hotManager = ManagerKind.KERNELSU
        }
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putString("manager", kind.name)
            .putBoolean("dynamic_switching", dynamicSwitching)
            .apply()
        addLog(
            if (dynamicSwitching) "ROOT manager selected: Dynamic Switching (universal LKM, initial KernelSU)"
            else "ROOT manager selected: ${kind.fullLabel}"
        )
        if (kind == ManagerKind.NEXT) {
            refreshNextManagerCandidatesAsync()
        }
    }

    private fun selectNextManagerPackage(pkg: String) {
        val cleaned = pkg.trim()
        explicitNextPkg = cleaned
        getSharedPreferences("pyb110", MODE_PRIVATE).edit()
            .putString("next_manager_pkg", cleaned)
            .apply()
        addLog(
            if (cleaned.isEmpty()) "KernelSU Next package: Auto"
            else "KernelSU Next package override: $cleaned"
        )
        refreshNextManagerCandidatesAsync()
    }

    private fun refreshNextManagerCandidatesAsync() {
        lifecycleScope.launch(Dispatchers.IO) {
            val installed = ManagerResolver.discoverInstalled(packageManager)
            val autoPkg = ManagerResolver.resolvePackage(
                defaultPkg = ManagerKind.NEXT.pkg,
                managerKey = ManagerKind.NEXT.manager,
                explicitOverride = null,
                candidates = installed,
            )
            val options = ManagerResolver.nextSelectorCandidates(installed)
            withContext(Dispatchers.Main) {
                autoResolvedNextPkg = autoPkg
                nextCandidatePkgs = options
            }
        }
    }

    private fun resolveActiveManagerPkg(kind: ManagerKind): String? {
        val installed = ManagerResolver.discoverInstalled(packageManager)
        return ManagerResolver.resolvePackage(
            defaultPkg = kind.pkg,
            managerKey = kind.manager,
            explicitOverride = if (kind == ManagerKind.NEXT) explicitNextPkg else null,
            candidates = installed,
        )
    }

    /**
     * Prefer the App's own KernelSU grant; fall back to Shizuku/Stellar.
     * The hot-switch card must not disappear just because the privileged
     * backend is not running while the App itself already has root.
     */
    private fun runRootCommand(script: String, timeoutSeconds: Long = 8): Pair<Int, String> {
        var directFailure: Pair<Int, String>? = null
        runCatching {
            val p = ProcessBuilder("/system/bin/su", "-c", script).redirectErrorStream(true).start()
            if (p.waitFor(timeoutSeconds, TimeUnit.SECONDS)) {
                val out = p.inputStream.bufferedReader().readText().trim()
                val result = p.exitValue() to out
                if (result.first == 0) return result
                directFailure = result
            } else {
                p.destroyForcibly()
                directFailure = -2 to "su timeout"
            }
        }
        val fallback = runCatching {
            val p = PrivService.newProcess(arrayOf("su", "-c", script), shizukuEnv(), "/")
            val out = p.getInputStream().bufferedReader().readText().trim()
            p.waitFor() to out
        }.getOrElse { -1 to (it.message ?: "root command failed") }
        return if (fallback.first == 0) fallback else (directFailure ?: fallback)
    }

    private fun switchHotManager(kind: ManagerKind) {
        if (hotSwitchBusy || kind == ManagerKind.DYNAMIC) return
        hotSwitchBusy = true
        lifecycleScope.launch(Dispatchers.IO) {
            val pkg = resolveActiveManagerPkg(kind) ?: kind.pkg
            val appInfo = runCatching {
                packageManager.getPackageInfo(pkg, 0).applicationInfo
            }.getOrNull()
            if (appInfo == null) {
                withContext(Dispatchers.Main) {
                    hotSwitchBusy = false
                    addLog("Hot switch -> ${kind.fullLabel} failed: package not installed")
                }
                return@launch
            }
            val apk = appInfo.sourceDir
            val uid = appInfo.uid
            val script = "printf '%s %u %s' '$pkg' $uid '$apk' > /proc/kernelsu_manager"
            val (rc, out) = runRootCommand(script, 20)
            if (rc == 0) {
                runRootCommand("am force-stop '$pkg'", 10)
            }
            withContext(Dispatchers.Main) {
                hotSwitchBusy = false
                if (rc == 0) {
                    hotSwitchError = null
                    addLog("Hot switch -> ${kind.fullLabel} (rc=0)")
                    val intent = packageManager.getLaunchIntentForPackage(pkg)
                    if (intent != null) {
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
                        runCatching { startActivity(intent) }
                            .onFailure { addLog("Failed to open ${kind.fullLabel}: $it") }
                    } else {
                        addLog("Manager launch entry not found: $pkg")
                    }
                } else {
                    hotSwitchError = "Switch failed: rc=$rc ${out.take(120)}"
                    addLog("Hot switch -> ${kind.fullLabel} failed rc=$rc ${out.take(120)}")
                }
            }
        }
    }

    private fun resolveDeviceName(): String {
        val marketName = when (Build.MANUFACTURER.orEmpty().lowercase()) {
            "xiaomi" -> getSystemProperty("ro.product.marketname")
            "oppo", "oneplus", "realme", "oplus" -> getSystemProperty("ro.vendor.oplus.market.name")
            "vivo" -> getSystemProperty("ro.vivo.market.name")
            "honor", "huawei" -> getSystemProperty("ro.config.marketing_name")
            "zte", "nubia" -> getSystemProperty("ro.vendor.product.ztename")
            else -> ""
        }.trim().takeIf {
            it.isNotEmpty() && !it.equals(Build.UNKNOWN, ignoreCase = true) && !it.equals("null", ignoreCase = true)
        }
        if (marketName != null) return marketName
        return buildString {
            append(Build.MANUFACTURER)
            if (!Build.BRAND.equals(Build.MANUFACTURER, ignoreCase = true)) append(" ").append(Build.BRAND)
            append(" ").append(Build.MODEL)
        }
    }

    private fun getSystemProperty(key: String): String = try {
        val props = Class.forName("android.os.SystemProperties")
        props.getMethod("get", String::class.java).invoke(null, key) as? String ?: ""
    } catch (t: Throwable) {
        ""
    }

    private fun refreshStaticStateAsync() {
        lifecycleScope.launch(Dispatchers.IO) {
            val raw = getSELinuxStatusRaw()
            withContext(Dispatchers.Main) { selinuxText = mapSelinux(raw) }
        }
    }

    private fun getSELinuxStatusRaw(): String = try {
        val process = ProcessBuilder("getenforce").start()
        val stdout = process.inputStream.bufferedReader().readText().trim()
        val stderr = process.errorStream.bufferedReader().readText().trim()
        val ok = process.waitFor() == 0
        if (ok) {
            when (stdout) {
                "Enforcing", "Permissive", "Disabled" -> stdout
                else -> "Unknown"
            }
        } else if (stderr.endsWith("Permission denied")) {
            "Enforcing"
        } else {
            "Unknown"
        }
    } catch (t: Throwable) {
        "Unknown"
    }

    private fun mapSelinux(raw: String): String = when (raw) {
        "Enforcing" -> "Enforcing"
        "Permissive" -> "Permissive"
        "Disabled" -> "Disabled"
        else -> "Unknown"
    }

    private fun shizukuEnv(): Array<String> = arrayOf(
        "PATH=/system/bin:/system/xbin:/data/adb/ksu/bin",
        "HOME=/"
    )

    private fun launchManager(overridePkg: String? = null) {
        val pkg = overridePkg?.takeIf { it.isNotBlank() }
            ?: resolveActiveManagerPkg(manager)
            ?: manager.pkg
        val intent = packageManager.getLaunchIntentForPackage(pkg)
        if (intent == null) {
            addLog("Manager launch entry not found: $pkg")
            return
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
        runCatching { startActivity(intent) }
            .onFailure { addLog("Failed to open manager: $it") }
    }


    private fun shellQuote(value: String) = "'" + value.replace("'", "'\"'\"'") + "'"

    /** Shell-owned observer survives the framework restart that kills this Activity. */
    private fun restartHandoff(action: String, arm: Boolean = false): Pair<Int, String> {
        val base = "/data/local/tmp/shark-restart-handoff-${android.os.Process.myUid()}"
        val install = if (arm) {
            val controller = assets.open("restart_guard.sh").bufferedReader().use { it.readText() }
            val observer = assets.open("restart_handoff.sh").bufferedReader().use { it.readText() }
            """
                umask 077
                mkdir -p '$base' || exit 70
                chmod 700 '$base' || exit 70
                printf '%s' ${shellQuote(controller)} > '$base/controller.sh.new' || exit 70
                mv '$base/controller.sh.new' '$base/controller.sh' || exit 70
                printf '%s' ${shellQuote(observer)} > '$base/handoff.sh.new' || exit 70
                mv '$base/handoff.sh.new' '$base/handoff.sh' || exit 70
            """.trimIndent()
        } else ""
        val token = java.util.UUID.randomUUID().toString()
        val args = if (arm) {
            "${if (secondSoftReboot) 1 else 0} ${softRebootDelayMin.coerceIn(0, 3)} $token"
        } else action.substringAfter(' ', "")
        val verb = action.substringBefore(' ')
        val command = "$install\n[ -f '$base/handoff.sh' ] || exit 0\n" +
            "/system/bin/timeout 10 sh '$base/handoff.sh' $verb '$base' $args"
        return runCatching {
            val p = PrivService.newProcess(arrayOf("sh", "-c", command), shizukuEnv(), "/")
            // Output is small, and both streams must be drained before waitFor.
            val error = StringBuilder()
            val reader = Thread {
                runCatching { error.append(p.getErrorStream().bufferedReader().readText()) }
            }.apply { isDaemon = true; start() }
            val output = p.getInputStream().bufferedReader().readText()
            val rc = p.waitFor()
            reader.join(1000)
            if (arm && rc == 0) {
                val boot = output.lineSequence().firstOrNull { it.startsWith("BOOT_ID=") }?.substringAfter('=')
                    ?: return -1 to "Restart observer did not return its boot ID; manual root remains available."
                if (!getSharedPreferences("restart_handoff", MODE_PRIVATE).edit()
                    .putString("token", token).putString("boot", boot).putBoolean("claimed", false)
                    .putBoolean("second", secondSoftReboot).putInt("delay", softRebootDelayMin).commit()) {
                    return -1 to "Could not save restart continuation; manual root remains available."
                }
            }
            rc to (output + error).trim()
        }.getOrElse { -1 to (it.message ?: "Restart handoff unavailable") }
    }

    @Synchronized
    private fun restartController(action: String): Pair<Int, String> {
        val script = assets.open("restart_guard.sh").bufferedReader().use { it.readText() }
        val quoted = "'" + script.replace("'", "'\"'\"'") + "'"
        return runRootCommand("""
            umask 077
            mkdir -p /data/adb/shark-restart-guard || exit 70
            printf '%s' $quoted > /data/adb/shark-restart-guard/controller.sh.new || exit 70
            chmod 700 /data/adb/shark-restart-guard/controller.sh.new || exit 70
            mv /data/adb/shark-restart-guard/controller.sh.new /data/adb/shark-restart-guard/controller.sh || exit 70
            sh /data/adb/shark-restart-guard/controller.sh $action
        """.trimIndent(), 10)
    }

    private fun showRestartStatus() {
        lifecycleScope.launch(Dispatchers.IO) {
            val (rc, controllerOutput) = restartController("status")
            val (_, handoffOutput) = restartHandoff("status")
            val appOutput = runCatching { File(filesDir, "restart-handoff-result.txt").readText() }.getOrDefault("")
            val savedStage = runCatching { File(filesDir, "restart-controller-status.txt").readText() }.getOrDefault("")
            val output = listOf(handoffOutput, appOutput, savedStage, controllerOutput).filter { it.isNotBlank() }.joinToString("\n\n")
            addLog("Restart status ($rc): $output")
            withContext(Dispatchers.Main) {
                android.app.AlertDialog.Builder(this@MainActivity)
                    .setTitle("Restart status")
                    .setMessage(output.ifBlank { "Status unavailable (code $rc)." })
                    .setPositiveButton("Close", null).show()
            }
        }
    }

    private fun confirmRestartReset() {
        android.app.AlertDialog.Builder(this)
            .setTitle("Acknowledge restart safety hold?")
            .setMessage("First review faulty modules in your Manager. This only allows a new restart attempt; it does not enable modules, obtain root, or restart the phone. An active attempt cannot be reset.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Acknowledge") { _, _ ->
                lifecycleScope.launch(Dispatchers.IO) {
                    val (handoffRc, handoffOutput) = restartHandoff("reset")
                    val (rc, output) = if (handoffRc == 0) restartController("reset") else handoffRc to handoffOutput
                    addLog("Restart safety hold ($rc): $output")
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@MainActivity, output.ifBlank { "Result: $rc" }, Toast.LENGTH_LONG).show()
                    }
                }
            }.show()
    }

    private fun runFlow(automatic: Boolean = false) {
        if (busy) return
        busy = true
        val softReboot = softRebootAfter
        val startedAt = System.currentTimeMillis()
        HistoryStore.start(applicationContext, manager.fullLabel, exploit.fullLabel, kernelVersion, deviceModel)
        lifecycleScope.launch(Dispatchers.IO) {
            var success = false
            var exit = -1
            try {
                if (exploit == ExploitKind.UNSUPPORTED) {
                    withContext(Dispatchers.Main) {
                        android.widget.Toast.makeText(
                            applicationContext,
                            "Current device/kernel not supported: $kernelVersion",
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }
                if (PrivService.pick() == null) {
                    addLog("No privileged backend (Stellar/Shizuku) running")
                    return@launch
                }
                val (alreadyActive, _) = readDeviceState()
                if (automatic && alreadyActive) {
                    addLog("Automatic startup found existing root; skipping the native root command.")
                    if (softReboot) {
                        val (armRc, armOutput) = restartHandoff("arm", arm = true)
                        addLog("Existing-root restart handoff ($armRc): $armOutput")
                        if (armRc == 0) restartHandoff("result 0")
                    } else BootAutomation.physicalBoot()?.let { BootAutomation.receipt(this@MainActivity).writeText(it) }
                    success = true
                    exit = 0
                    return@launch
                }
                val initialManager = if (manager == ManagerKind.DYNAMIC) ManagerKind.KERNELSU else manager
                var resolvedPkg = resolveActiveManagerPkg(initialManager)
                val nativeDir = applicationInfo.nativeLibraryDir
                if (exploit == ExploitKind.CVE61821) {
                    val probeProc = PrivService.newProcess(
                        arrayOf("$nativeDir/libk61821.so", "ksud"),
                        buildRunnerEnv(nativeDir, resolvedPkg),
                        nativeDir
                    )
                    val probeLines = java.util.Collections.synchronizedList(mutableListOf<String>())
                    val errThread = Thread {
                        runCatching {
                            probeProc.getErrorStream().bufferedReader().forEachLine {
                                probeLines.add(it)
                                addLog(it)
                            }
                        }
                    }.apply { isDaemon = true; start() }
                    runCatching {
                        probeProc.getInputStream().bufferedReader().forEachLine {
                            probeLines.add(it)
                            addLog(it)
                        }
                    }
                    val probeRc = probeProc.waitFor()
                    errThread.join(1000)
                    if (probeRc != 0) {
                        addLog("Manager not installed or ksud unavailable for ${resolvedPkg ?: initialManager.pkg}. Install the manager APK first; ksud is executed from its APK, no bundled copy.")
                        return@launch
                    }
                    if (resolvedPkg.isNullOrBlank()) {
                        resolvedPkg = probeLines
                            .firstOrNull { it.startsWith("MANAGER_PKG=") }
                            ?.substringAfter('=')
                            ?.trim()
                            ?.takeIf { ManagerResolver.isValidPackageName(it) }
                    }
                } else {
                    val checkPkg = resolvedPkg ?: initialManager.pkg
                    val ksudPreflight = PrivService.newProcess(
                        arrayOf("sh", "-c",
                            "[ -n \"$(pm path '$checkPkg' 2>/dev/null)\" ] || [ -x /data/adb/ksu/bin/ksud ] || [ -x /data/adb/ksud ]"),
                        shizukuEnv(), "/"
                    ).waitFor()
                    if (ksudPreflight != 0) {
                        addLog("Manager not installed: $checkPkg. Install the manager APK first; ksud is executed from its APK, no bundled copy.")
                        return@launch
                    }
                }
                addLog("Starting ${exploit.fullLabel}")
                val cmd = when (exploit) {
                    ExploitKind.CVE61821 -> arrayOf("$nativeDir/libk61821.so", "run")
                    ExploitKind.CVE61269 -> arrayOf("$nativeDir/libk61269.so", "run")
                    ExploitKind.CVE61238 -> arrayOf("$nativeDir/libk61238.so", "run")
                    ExploitKind.CVE61258 -> arrayOf("$nativeDir/libk61258.so", "run")
                    ExploitKind.CVE61223 -> arrayOf("$nativeDir/libk61223.so", "run")
                    ExploitKind.CVE66118 -> arrayOf("$nativeDir/libk66118.so", "run")
                    ExploitKind.CVE66127 -> arrayOf("$nativeDir/libk66127.so", "run")
                    ExploitKind.UNSUPPORTED -> null
                } ?: run {
                    withContext(Dispatchers.Main) {
                        android.widget.Toast.makeText(
                            applicationContext,
                            "Current device/kernel not supported: $kernelVersion",
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }
                var handoffArmed = false
                if (softReboot) {
                    val (armRc, armOutput) = runCatching { restartHandoff("arm", arm = true) }
                        .getOrElse { -1 to (it.message ?: "Restart observer unavailable") }
                    handoffArmed = armRc == 0
                    addLog("Restart handoff ($armRc): $armOutput")
                    if (armRc != 0) {
                        addLog("Automatic restarts unavailable: $armOutput. Continuing the original manual root command.")
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@MainActivity, "Restart automation unavailable. Continuing root; see Restart status.", Toast.LENGTH_LONG).show()
                        }
                    }
                }
                val rc = runStreaming(cmd, nativeDir, resolvedPkg)
                if (handoffArmed) {
                    val (handoffRc, output) = restartHandoff("result $rc")
                    addLog("Root process result handed to restart observer ($handoffRc): $output")
                }
                exit = rc
                addLog("exploit exit=$rc")
                val (active, se) = readDeviceState()
                success = rc == 0 && active
                if (automatic && success && !softReboot) BootAutomation.physicalBoot()?.let {
                    BootAutomation.receipt(this@MainActivity).writeText(it)
                }
                withContext(Dispatchers.Main) {
                    ksuActive = active
                    selinuxText = se
                }
                addLog(if (active) "KernelSU module loaded" else "KernelSU module not loaded")
                if (active && !softReboot) {
                    withContext(Dispatchers.Main) { launchManager(resolvedPkg) }
                }
                if (handoffArmed && rc == 0 && active) {
                    addLog("Root is active; the independent restart observer owns the remaining sequence. Check Restart status for completion.")
                }
            } catch (t: Throwable) {
                addLog("ERROR: $t")
            } finally {
                HistoryStore.finish(success, exit, System.currentTimeMillis() - startedAt)
                withContext(Dispatchers.Main) { busy = false }
            }
        }
    }

    private fun buildRunnerEnv(dir: String, resolvedPkg: String?): Array<String> {
        val susfsKo = if (exploit == ExploitKind.CVE61821) {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm.so"
        } else {
            "${applicationInfo.nativeLibraryDir}/libsusfs_guard_lkm_612.so"
        }
        val susfsActive = susfsSupport && supportsSusfs()
        val universal = dynamicSwitching && supportsUniversal()
        val initialManager = if (manager == ManagerKind.DYNAMIC) ManagerKind.KERNELSU else manager
        val base = shizukuEnv() + "PYB110_DIR=$dir" + "PYB110_MANAGER=${initialManager.manager}" +
            "PYB110_LATE_LOAD=1" +
            "PYB110_UNLOAD_GUARD=${if (unloadGuard) "1" else "0"}" +
            "PYB110_GATE=${if (isGateKernel()) "1" else "0"}" +
            "PYB110_DISABLE_ANTIROOT=${if (antiRootGuard) "1" else "0"}" +
            "PYB110_SUSFS=${if (susfsActive) "1" else "0"}" +
            "PYB110_VFS=${if (vfsSupport) "1" else "0"}" +
            "PYB110_UNIVERSAL=${if (universal) "1" else "0"}" +
            "PYB110_UNIVERSAL_KSUD=${applicationInfo.nativeLibraryDir}/libksud_universal.so" +
            "PYB110_FILES_DIR=${filesDir.absolutePath}" +
            "PYB110_SUSFS_KO=$susfsKo" +
            "PYB110_VFS_KO=${applicationInfo.nativeLibraryDir}/libhybridmount.so"
        return if (!resolvedPkg.isNullOrBlank() && ManagerResolver.isValidPackageName(resolvedPkg)) {
            base + "PYB110_MANAGER_PKG=$resolvedPkg"
        } else {
            base
        }
    }

    private fun runStreaming(cmd: Array<String>, dir: String, resolvedPkg: String?): Int {
        val env = buildRunnerEnv(dir, resolvedPkg)
        val p = PrivService.newProcess(cmd, env, dir)
        val out = p.getInputStream()
        val err = p.getErrorStream()
        val t1 = Thread {
            try {
                out.bufferedReader().forEachLine { addLog(it) }
            } catch (t: Throwable) {
                // stream closed by waitFor() cleanup
            }
        }.apply { isDaemon = true; start() }
        val t2 = Thread {
            try {
                err.bufferedReader().forEachLine { addLog(it) }
            } catch (t: Throwable) {
                // stream closed by waitFor() cleanup
            }
        }.apply { isDaemon = true; start() }
        val rc = p.waitFor()
        runCatching { out.close() }
        runCatching { err.close() }
        t1.join(2000)
        t2.join(2000)
        return rc
    }

    override fun onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener)
        Shizuku.removeBinderReceivedListener(binderListener)
        Stellar.removeRequestPermissionResultListener(stellarPermissionListener)
        Stellar.removeBinderReceivedListener(stellarBinderListener)
        super.onDestroy()
    }

    private enum class AppTab(val label: String, val icon: ImageVector) {
        HOME("Home", Icons.Filled.Home),
        LOGS("Logs", Icons.Filled.Notes),
        HISTORY("History", Icons.Filled.History),
        ABOUT("About", Icons.Filled.Info)
    }

    private enum class ExploitKind(val fullLabel: String) {
        CVE61821("CVE-2026-98260-6.18"),
        CVE61269("CVE-2026-98260-6.12.69"),
        CVE61238("CVE-2026-98260-6.12.38"),
        CVE61258("CVE-2026-98260-6.12.58"),
        CVE61223("CVE-2026-98260-vivo-6.12.23"),
        CVE66118("CVE-2026-98260-6.6.118"),
        CVE66127("CVE-2026-98260-vivo-6.6.127"),
        UNSUPPORTED("Device not supported")
    }

    private enum class ManagerKind(val fullLabel: String, val pkg: String, val manager: String) {
        KERNELSU("KernelSU", "me.weishu.kernelsu", "kernelsu"),
        FINASU("FinaSU", "me.yuki.fina", "finasu"),
        NEXT("KernelSU Next", "com.rifsxd.ksunext", "next"),
        BAKASU("BakaSU", "com.resukisu.resukisu", "bakasu"),
        SUKISU("SukiSU Ultra", "com.sukisu.ultra", "sukisu"),
        DYNAMIC("Dynamic Switching", "me.weishu.kernelsu", "kernelsu")
    }

    private fun isVivoV2505a(): Boolean =
        (exploit == ExploitKind.CVE61223 || exploit == ExploitKind.CVE61258) &&
            kernelVersion.contains("abogki")

    private fun isGateKernel(): Boolean =
        exploit == ExploitKind.CVE66127 ||
            (exploit == ExploitKind.CVE61258 &&
                (kernelVersion.contains("gdd6fd5c98918") ||
                    kernelVersion.contains("g690108013dcc")))

    private fun supportsUniversal(): Boolean =
        exploit == ExploitKind.CVE61821 ||
            exploit == ExploitKind.CVE61269 ||
            exploit == ExploitKind.CVE61238 ||
            exploit == ExploitKind.CVE61258 ||
            exploit == ExploitKind.CVE61223

    private fun supportsSusfs(): Boolean =
        !isGateKernel() && exploit != ExploitKind.CVE66118 &&
            exploit != ExploitKind.UNSUPPORTED

    private fun managerChoices(): List<ManagerKind> =
        if (supportsUniversal()) ManagerKind.entries
        else ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }

    private fun hotManagerChoices(): List<ManagerKind> =
        ManagerKind.entries.filter { it != ManagerKind.DYNAMIC }

    companion object {
        private const val REQ_SHIZUKU = 1001
        private val PROFILE_BY_RELEASE: Map<String, ExploitKind> = mapOf(
            "6.18.21-android17-5-gf957accaf563-ab15926176-4k" to ExploitKind.CVE61821,
            "6.18.21-android17-5-g7fcbffcad3e1-ab16353812-4k" to ExploitKind.CVE61821,
            "6.12.69-android16-6-g242e1a07f878-ab15865446-4k" to ExploitKind.CVE61269,
            "6.12.69-android16-6-g5fd39602326e-ab16372235-4k" to ExploitKind.CVE61269,
            "6.12.38-android16-5-g844001fb8721-ab14552068-4k" to ExploitKind.CVE61238,
            "6.12.58-android16-6-g7704a1ae279b-ab15213644-4k" to ExploitKind.CVE61258,
            "6.12.58-android16-6-g0a092cc0037a-abogki521987229-4k" to ExploitKind.CVE61258,
            "6.12.58-android16-6-gdd6fd5c98918-abogki543627742-4k" to ExploitKind.CVE61258,
            "6.12.23-android16-5-g41f4cb1fa7c7-abogki465038634-4k" to ExploitKind.CVE61223,
            "6.6.118-android15-8-g9bc34d5b0c79-abogki537459655-4k" to ExploitKind.CVE66118,
            "6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k" to ExploitKind.CVE66118,
            "6.6.127-android15-8-gd489d4ad2a70-abogki567717946-4k" to ExploitKind.CVE66127,
            "6.12.58-android16-6-g690108013dcc-abogki576129896-4k" to ExploitKind.CVE61258,
        )
    }
}

