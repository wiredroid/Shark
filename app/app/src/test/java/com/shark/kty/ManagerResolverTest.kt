package com.shark.kty

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ManagerResolverTest {
    private val nextCert = ManagerResolver.KERNELSU_NEXT_CERT_SHA256
    private val otherCert = "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"

    private fun cand(
        pkg: String,
        certs: Set<String>,
        hasKsud: Boolean = true,
    ) = ManagerCandidate(
        packageName = pkg,
        apkPath = "/data/app/$pkg/base.apk",
        nativeLibraryDir = if (hasKsud) "/data/app/$pkg/lib/arm64" else null,
        certSha256s = certs,
        hasKsud = hasKsud,
    )

    @Test
    fun resolvesSpoofedNextByCertAndKsud() {
        val candidates = listOf(
            cand("com.unrelated.app", setOf(otherCert), hasKsud = false),
            cand("inlghz.pqjugd.cdamhy", setOf(nextCert), hasKsud = true),
        )
        assertEquals(
            "inlghz.pqjugd.cdamhy",
            ManagerResolver.resolvePackage("com.rifsxd.ksunext", "next", null, candidates),
        )
    }

    @Test
    fun ignoresWrongCertOrMissingKsud() {
        val candidates = listOf(
            cand("com.spoof.wrongcert", setOf(otherCert), hasKsud = true),
            cand("com.spoof.noksd", setOf(nextCert), hasKsud = false),
        )
        assertNull(ManagerResolver.resolvePackage("com.rifsxd.ksunext", "next", null, candidates))
    }

    @Test
    fun explicitSelectorOverridesAndFallsBackWhenUninstalled() {
        val candidates = listOf(
            cand("com.rifsxd.ksunext", setOf(nextCert), hasKsud = true),
            cand("inlghz.pqjugd.cdamhy", setOf(nextCert), hasKsud = true),
            cand("com.custom.spoof", setOf(otherCert), hasKsud = true),
        )
        assertEquals(
            "com.custom.spoof",
            ManagerResolver.resolvePackage("com.rifsxd.ksunext", "next", "com.custom.spoof", candidates),
        )
        assertEquals(
            "com.rifsxd.ksunext",
            ManagerResolver.resolvePackage("com.rifsxd.ksunext", "next", "com.removed.pkg", candidates),
        )
    }

    @Test
    fun prefersCanonicalNextWhenPresentAndNoOverride() {
        val candidates = listOf(
            cand("aaa.spoof.next", setOf(nextCert), hasKsud = true),
            cand("com.rifsxd.ksunext", setOf(nextCert), hasKsud = true),
        )
        assertEquals(
            "com.rifsxd.ksunext",
            ManagerResolver.resolvePackage("com.rifsxd.ksunext", "next", "", candidates),
        )
    }

    @Test
    fun nonNextManagersDoNotAutoMatchNextCert() {
        val candidates = listOf(cand("inlghz.pqjugd.cdamhy", setOf(nextCert), hasKsud = true))
        assertNull(ManagerResolver.resolvePackage("me.weishu.kernelsu", "kernelsu", null, candidates))
    }

    @Test
    fun selectorCandidatesOrderCanonicalThenCertMatchedThenOtherKsud() {
        val candidates = listOf(
            cand("zz.other.ksud", setOf(otherCert), hasKsud = true),
            cand("inlghz.pqjugd.cdamhy", setOf(nextCert), hasKsud = true),
            cand("com.rifsxd.ksunext", setOf(nextCert), hasKsud = true),
            cand("no.ksud.app", setOf(nextCert), hasKsud = false),
        )
        assertEquals(
            listOf("com.rifsxd.ksunext", "inlghz.pqjugd.cdamhy", "zz.other.ksud"),
            ManagerResolver.nextSelectorCandidates(candidates),
        )
    }

    @Test
    fun validatesPackageNamesStrictly() {
        assertTrue(ManagerResolver.isValidPackageName("inlghz.pqjugd.cdamhy"))
        assertTrue(ManagerResolver.isValidPackageName("com.rifsxd.ksunext"))
        assertFalse(ManagerResolver.isValidPackageName(""))
        assertFalse(ManagerResolver.isValidPackageName("com.bad';id#.pkg"))
        assertFalse(ManagerResolver.isValidPackageName("singleword"))
    }
}
