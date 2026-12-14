package com.sherlock.android

import org.junit.Assert.*
import org.junit.Test
import java.net.URI

class PublicSourcesTest {
    @Test fun registryUsesOfficialHttpsHost() {
        val uri = URI(PublicSources.CVR)
        assertEquals("https", uri.scheme)
        assertEquals("datacvr.virk.dk", uri.host)
        assertNull(uri.userInfo)
    }
    @Test fun registryLinksAreUniqueAndSecure() {
        val sources = PublicSources.REGISTRIES
        assertEquals(8, sources.size)
        assertEquals(sources.size, sources.map { it.second }.distinct().size)
        sources.forEach {
            val uri = URI(it.second)
            assertEquals("https", uri.scheme)
            assertNotNull(uri.host)
            assertNull(uri.userInfo)
        }
    }
    @Test fun datingSelfCheckLinksAreHttps() {
        assertEquals(10, PublicSources.DATING_SELF_CHECK.size)
        PublicSources.DATING_SELF_CHECK.forEach {
            val uri = URI(it.second)
            assertEquals("https", uri.scheme)
            assertNotNull(uri.host)
            assertNull(uri.userInfo)
            assertNull(uri.query)
        }
    }
    @Test fun socialSelfCheckLinksAreHttps() {
        assertEquals(36, PublicSources.SOCIAL_SELF_CHECK.size)
        assertEquals(36, PublicSources.SOCIAL_SELF_CHECK.map { it.second }.distinct().size)
        PublicSources.SOCIAL_SELF_CHECK.forEach {
            val uri = URI(it.second)
            assertEquals("https", uri.scheme)
            assertNotNull(uri.host)
            assertNull(uri.userInfo)
            assertNull(uri.query)
        }
    }
    @Test fun guidanceDistinguishesMatchFromIdentity() {
        assertTrue(PublicSources.GUIDANCE.contains("ikke bevis for identitet"))
    }
}
