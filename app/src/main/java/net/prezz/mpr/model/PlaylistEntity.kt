package net.prezz.mpr.model

import java.io.Serializable

import net.prezz.mpr.model.UriEntity.UriType

// KOTLIN-REVIEW:
// The Builder below should then collapse into a data class with default (= null) constructor args;
// see the notes on Builder.clear() and its loop reuse before doing so.
data class PlaylistEntity private constructor(
    val id: Int?,
    val position: Int?,
    val priority: Int?,
    val artist: String?,
    val album: String?,
    val disc: Int?,
    val track: Int?,
    val title: String?,
    val time: Int?,
    val name: String?,
    val uri: String?
) : Serializable {

    val uriEntity: UriEntity
        get() = UriEntity(UriType.FILE, UriEntity.FileType.PLAYLIST, "", uri ?: "")

    override fun toString(): String {
        return "$id, $position, $priority, $artist, $album, $disc $track $title $time $name $uriEntity"
    }

    // KOTLIN-REVIEW: Hand-rolled Java Builder. Idiomatic Kotlin would drop this entirely in favour of
    // a data class with default constructor args + named-argument call sites (and move build()'s
    // UriEntity wrapping into an init block / factory).
    class Builder {
        private var id: Int? = null
        private var position: Int? = null
        private var priority: Int? = null
        private var artist: String? = null
        private var album: String? = null
        private var disc: Int? = null
        private var track: Int? = null
        private var title: String? = null
        private var time: Int? = null
        private var name: String? = null
        private var uri: String? = null

        fun clear(): Builder {
            id = null
            position = null
            priority = null
            artist = null
            album = null
            disc = null
            track = null
            title = null
            time = null
            name = null
            uri = null
            return this
        }

        fun setId(id: Int?): Builder {
            this.id = id
            return this
        }

        fun setPosition(position: Int?): Builder {
            this.position = position
            return this
        }

        fun setPriority(priority: Int?): Builder {
            this.priority = priority
            return this
        }

        fun setArtist(artist: String?): Builder {
            this.artist = artist
            return this
        }

        fun setAlbum(album: String?): Builder {
            this.album = album
            return this
        }

        fun setDisc(disc: Int?): Builder {
            this.disc = disc
            return this
        }

        fun setTrack(track: Int?): Builder {
            this.track = track
            return this
        }

        fun setTitle(title: String?): Builder {
            this.title = title
            return this
        }

        fun setTime(time: Int?): Builder {
            this.time = time
            return this
        }

        fun setName(name: String?): Builder {
            this.name = name
            return this
        }

        fun setUri(uri: String?): Builder {
            this.uri = uri
            return this
        }

        fun build(): PlaylistEntity {
            return PlaylistEntity(id, position, priority, artist, album, disc, track, title, time, name, uri)
        }
    }

    companion object {
        private const val serialVersionUID = 1363338950259562011L

        fun createBuilder(): Builder {
            return Builder()
        }
    }
}
