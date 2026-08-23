package net.prezz.mpr.model

import java.io.Serializable
import java.util.Collections
import java.util.SortedSet


// KOTLIN-REVIEW:
// The Builder below should then become a data class with default (= null) args - but see the Builder
// note: its setMeta* methods carry real truncation logic that must move into init/factory code.
data class LibraryEntity private constructor(
    val tag: Tag?,
    val artist: String?,
    val albumArtist: String?,
    val composer: String?,
    val album: String?,
    val title: String?,
    val genre: String?,
    val uriEntity: UriEntity?,
    val metaDisc: Int?,
    val metaTrack: Int?,
    val metaArtist: String?,
    val metaAlbumArtist: String?,
    val metaAlbum: String?,
    val metaGenre: String?,
    val metaCount: Int?,
    val metaYear: Int?,
    val metaLength: Int?,
    val metaCompilation: Boolean?,
    val lookupArtist: String?,
    val lookupAlbum: String?,
    val uriFilter: SortedSet<String>?,
    val playedDaysAgo: Int?,
    val playedCount: Int?
) : Serializable {

    //order is important as it impacts the priority used in sorting
    enum class Tag { ARTIST, ALBUM_ARTIST, COMPOSER, ALBUM, TITLE, GENRE }

    override fun toString(): String {
        return "$tag $artist, $album, $title, $genre, $metaDisc, $metaTrack"
    }

    // KOTLIN-REVIEW: Hand-rolled Java Builder -> replace with a data class using default (= null) args
    // + named-argument call sites. NOT a purely mechanical move: setMetaArtist/setMetaAlbumArtist/
    // setMetaAlbum/setMetaGenre truncate to MAX_META_SIZE (see below). That truncation must be
    // preserved - move it into an init block (or a factory/secondary constructor), do not drop it.
    class Builder {
        private var tag: Tag? = null
        private var artist: String? = null
        private var albumArtist: String? = null
        private var composer: String? = null
        private var album: String? = null
        private var title: String? = null
        private var genre: String? = null
        private var uriEntity: UriEntity? = null
        private var metaDisc: Int? = null
        private var metaTrack: Int? = null
        private var metaArtist: String? = null
        private var metaAlbumArtist: String? = null
        private var metaAlbum: String? = null
        private var metaGenre: String? = null
        private var metaCount: Int? = null
        private var metaYear: Int? = null
        private var metaLength: Int? = null
        private var metaCompilation: Boolean? = null
        private var lookupArtist: String? = null
        private var lookupAlbum: String? = null
        private var uriFilter: SortedSet<String>? = null
        private var playedDaysAgo: Int? = null
        private var playedCount: Int? = null

        fun clear(): Builder {
            tag = null
            artist = null
            albumArtist = null
            composer = null
            album = null
            title = null
            genre = null
            uriEntity = null
            metaDisc = null
            metaTrack = null
            metaArtist = null
            metaAlbumArtist = null
            metaAlbum = null
            metaGenre = null
            metaCount = null
            metaYear = null
            metaLength = null
            metaCompilation = null
            lookupArtist = null
            lookupAlbum = null
            uriFilter = null
            playedDaysAgo = null
            playedCount = null
            return this
        }

        fun setTag(tag: Tag?): Builder {
            this.tag = tag
            return this
        }

        fun setArtist(artist: String?): Builder {
            this.artist = artist
            return this
        }

        fun setAlbumArtist(albumArtist: String?): Builder {
            this.albumArtist = albumArtist
            return this
        }

        fun setComposer(composer: String?): Builder {
            this.composer = composer
            return this
        }

        fun setAlbum(album: String?): Builder {
            this.album = album
            return this
        }

        fun setTitle(title: String?): Builder {
            this.title = title
            return this
        }

        fun setGenre(genre: String?): Builder {
            this.genre = genre
            return this
        }

        fun setUriEntity(uriEntity: UriEntity?): Builder {
            this.uriEntity = uriEntity
            return this
        }

        fun setMetaDisc(metaDisc: Int?): Builder {
            this.metaDisc = metaDisc
            return this
        }

        fun setMetaTrack(metaTrack: Int?): Builder {
            this.metaTrack = metaTrack
            return this
        }

        fun setMetaArtist(metaArtist: String?): Builder {
            this.metaArtist = if (metaArtist != null && metaArtist.length > MAX_META_SIZE) metaArtist.substring(0, MAX_META_SIZE) else metaArtist
            return this
        }

        fun setMetaAlbumArtist(metaAlbumArtist: String?): Builder {
            this.metaAlbumArtist = if (metaAlbumArtist != null && metaAlbumArtist.length > MAX_META_SIZE) metaAlbumArtist.substring(0, MAX_META_SIZE) else metaAlbumArtist
            return this
        }

        fun setMetaAlbum(metaAlbum: String?): Builder {
            this.metaAlbum = if (metaAlbum != null && metaAlbum.length > MAX_META_SIZE) metaAlbum.substring(0, MAX_META_SIZE) else metaAlbum
            return this
        }

        fun setMetaGenre(metaGenre: String?): Builder {
            this.metaGenre = if (metaGenre != null && metaGenre.length > MAX_META_SIZE) metaGenre.substring(0, MAX_META_SIZE) else metaGenre
            return this
        }

        fun setMetaCount(metaCount: Int?): Builder {
            this.metaCount = metaCount
            return this
        }

        fun setMetaYear(metaYear: Int?): Builder {
            this.metaYear = metaYear
            return this
        }

        fun setMetaLength(metaLength: Int?): Builder {
            this.metaLength = metaLength
            return this
        }

        fun setMetaCompilation(metaCompilation: Boolean?): Builder {
            this.metaCompilation = metaCompilation
            return this
        }

        fun setLookupArtist(lookupArtist: String?): Builder {
            this.lookupArtist = lookupArtist
            return this
        }

        fun setLookupAlbum(lookupAlbum: String?): Builder {
            this.lookupAlbum = lookupAlbum
            return this
        }

        fun setUriFilter(uriFilter: SortedSet<String>?): Builder {

            this.uriFilter = uriFilter?.let { Collections.unmodifiableSortedSet(it) }
            return this
        }

        fun setPlayedDaysAgo(playedDaysAgo: Int?): Builder {
            this.playedDaysAgo = playedDaysAgo
            return this
        }

        fun setPlayedCount(playedCount: Int?): Builder {
            this.playedCount = playedCount
            return this
        }

        fun build(): LibraryEntity {
            return LibraryEntity(tag, artist, albumArtist, composer, album, title, genre, uriEntity, metaDisc, metaTrack,
                metaArtist, metaAlbumArtist, metaAlbum, metaGenre, metaCount, metaYear, metaLength, metaCompilation,
                lookupArtist, lookupAlbum, uriFilter, playedDaysAgo, playedCount)
        }

        companion object {
            private const val MAX_META_SIZE = 200
        }
    }

    companion object {
        private const val serialVersionUID = -3383200228964358924L

        fun createBuilder(): Builder {
            return Builder()
        }
    }
}
