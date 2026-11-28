package com.rivune.music

import android.net.Uri
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rivune.music.playback.LinkRequest
import com.rivune.music.playback.MusicLink
import com.rivune.music.playback.RivuneShareLinks
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RivuneShareLinkTest {
    @Test
    fun songShareOpensTheSameTrack() {
        val link = requireNotNull(RivuneShareLinks.song("dQw4w9WgXcQ"))
        assertEquals(LinkRequest.Track("dQw4w9WgXcQ"), MusicLink.parse(Uri.parse(link)))
    }

    @Test
    fun duplicatesAndInvalidSongIdsAreRejected() {
        assertNull(MusicLink.parse(Uri.parse("https://example.com/open?song=short")))
        assertNull(MusicLink.parse(Uri.parse("https://example.com/open?song=dQw4w9WgXcQ&song=abcdefghijk")))
        assertNull(RivuneShareLinks.song("local:audio:123"))
        assertNull(MusicLink.parse(Uri.parse("https://example.com/open?song=dQw4w9WgXcQ")))
        @Test
        fun playlistShareOpensTheSamePlaylist() {
            val link = requireNotNull(RivuneShareLinks.playlist("VLRD12345_67890"))
            val parsed = MusicLink.parse(Uri.parse(link))
            assertTrue(parsed is LinkRequest.Page)
            assertEquals("VLRD12345_67890", (parsed as LinkRequest.Page).browseId)
        }

        @Test
        fun duplicatesAndInvalidPlaylistIdsAreRejected() {
            assertNull(MusicLink.parse(Uri.parse("https://example.com/open?playlist=123&playlist=456")))
            assertNull(MusicLink.parse(Uri.parse("https://example.com/open?playlist=invalid*chars")))
        }
    }
}
