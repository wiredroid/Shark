package com.shark.kty

import android.content.pm.PackageManager
import java.io.File
import java.security.MessageDigest

internal data class ManagerCandidate(
    val packageName: String,
    val apkPath: String,
    val nativeLibraryDir: String?,
    val certSha256s: Set<String>,
    val hasKsud: Boolean,
)

internal object ManagerResolver {
    const val KERNELSU_NEXT_DEFAULT_PKG = "com.rifsxd.ksunext"
    const val KERNELSU_NEXT_CERT_SHA256 =
        "79e590113c4c4c0c222978e413a5faa801666957b1212a328e46c00c69821bf7"

    private val PACKAGE_NAME_REGEX =
        Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+$")

    fun isValidPackageName(pkg: String): Boolean =
        PACKAGE_NAME_REGEX.matches(pkg)

    fun resolvePackage(
        defaultPkg: String,
        managerKey: String,
        explicitOverride: String?,
        candidates: List<ManagerCandidate>,
    ): String? {
        val overridePkg = explicitOverride?.trim().orEmpty()
        if (overridePkg.isNotEmpty() && isValidPackageName(overridePkg)) {
            if (candidates.any { it.packageName == overridePkg }) {
                return overridePkg
            }
        }
        if (candidates.any { it.packageName == defaultPkg }) {
            return defaultPkg
        }
        if (managerKey == "next") {
            return candidates
                .asSequence()
                .filter { it.hasKsud && it.matchesNextCert() }
                .map { it.packageName }
                .sorted()
                .firstOrNull()
        }
        return null
    }

    fun nextSelectorCandidates(candidates: List<ManagerCandidate>): List<String> {
        val certMatched = candidates
            .asSequence()
            .filter { it.hasKsud && it.matchesNextCert() }
            .map { it.packageName }
            .sorted()
            .toList()
        val defaultEntry = candidates
            .asSequence()
            .filter { it.packageName == KERNELSU_NEXT_DEFAULT_PKG }
            .map { it.packageName }
            .toList()
        val otherWithKsud = candidates
            .asSequence()
            .filter { it.hasKsud && !it.matchesNextCert() && it.packageName != KERNELSU_NEXT_DEFAULT_PKG }
            .map { it.packageName }
            .sorted()
            .toList()
        return (defaultEntry + certMatched + otherWithKsud).distinct()
    }

    private fun ManagerCandidate.matchesNextCert(): Boolean =
        certSha256s.any { it.equals(KERNELSU_NEXT_CERT_SHA256, ignoreCase = true) }

    fun discoverInstalled(pm: PackageManager): List<ManagerCandidate> {
        val packages = runCatching {
            pm.getInstalledPackages(PackageManager.GET_SIGNING_CERTIFICATES)
        }.getOrDefault(emptyList())
        return packages.mapNotNull { info ->
            val app = info.applicationInfo ?: return@mapNotNull null
            val apkPath = app.sourceDir ?: return@mapNotNull null
            val nativeLibDir = app.nativeLibraryDir
            val hasKsud = !nativeLibDir.isNullOrBlank() &&
                File(nativeLibDir, "libksud.so").isFile
            val signingInfo = info.signingInfo
            val certs = buildSet {
                signingInfo?.apkContentsSigners?.forEach { sig ->
                    add(sha256Hex(sig.toByteArray()))
                }
                signingInfo?.signingCertificateHistory?.forEach { sig ->
                    add(sha256Hex(sig.toByteArray()))
                }
            }
            ManagerCandidate(
                packageName = info.packageName,
                apkPath = apkPath,
                nativeLibraryDir = nativeLibDir,
                certSha256s = certs,
                hasKsud = hasKsud,
            )
        }
    }

    private fun sha256Hex(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256")
            .digest(bytes)
            .joinToString("") { "%02x".format(it) }
}
