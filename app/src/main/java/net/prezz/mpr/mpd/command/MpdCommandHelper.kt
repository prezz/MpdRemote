package net.prezz.mpr.mpd.command

import net.prezz.mpr.model.LibraryEntity
import net.prezz.mpr.model.UriEntity
import net.prezz.mpr.mpd.connection.MpdConnection

object MpdCommandHelper {

    private val URI_COMPARATOR = UriComparator()

    // KOTLIN-REVIEW: Integer.decode (used here and at other MPD-parsing sites across mpd/command,
    // mpd/database) was intentionally NOT converted to Kotlin's String.toInt(). They differ:
    // Integer.decode also parses 0x/# hex and leading-zero OCTAL (e.g. decode("010") == 8), whereas
    // toInt() is strictly base-10 and would throw / parse differently. Only switch to .toInt() after
    // confirming MPD always sends plain decimal here (it does for Disc/Track/Id/Pos/counts); then
    // `value.substring(...).toInt()` is the idiomatic replacement.
    fun getDecimalNumber(value: String): Int? {
        if (value.isNotEmpty()) {
            try {
                val idx = value.indexOf('/')
                return if (idx != -1) Integer.decode(value.substring(0, idx)) else Integer.decode(value)
            } catch (ex: NumberFormatException) {
            }
        }

        return null
    }

    fun createQuery(prefix: String, entity: LibraryEntity): List<String> {

        if (entity.uriEntity != null) {
            val uriEntity = entity.uriEntity!!
            return listOf(createQuery(prefix, uriEntity.getFullUriPath(false), entity))
        }

        val uriFilter = entity.uriFilter
        if (uriFilter != null && uriFilter.size > 0) {

            val result = ArrayList<String>()
            for (filter in uriFilter) {
                var uri: String? = filter
                if (!uri.isNullOrEmpty() && uri!!.endsWith(UriEntity.DIR_SEPERATOR)) {
                    uri = uri.substring(0, uri.length - 1)
                }
                result.add(createQuery(prefix, uri, entity))
            }
            return result.toList()
        }

        return listOf(createQuery(prefix, null, entity))
    }

    fun createQuery(prefix: String, uriPath: String?, entity: LibraryEntity): String {
        val stringBuilder = StringBuilder()

        stringBuilder.append(prefix)

        if (uriPath != null) {
            stringBuilder.append(" base \"")
            stringBuilder.append(escape(uriPath))
            stringBuilder.append("\"")
        }

        if (entity.artist != null) {
            stringBuilder.append(" Artist \"")
            stringBuilder.append(escape(entity.artist!!))
            stringBuilder.append("\"")
        }

        if (entity.albumArtist != null) {
            stringBuilder.append(" AlbumArtist \"")
            stringBuilder.append(escape(entity.albumArtist!!))
            stringBuilder.append("\"")
        }

        if (entity.composer != null) {
            stringBuilder.append(" Composer \"")
            stringBuilder.append(escape(entity.composer!!))
            stringBuilder.append("\"")
        }

        if (entity.album != null) {
            stringBuilder.append(" Album \"")
            stringBuilder.append(escape(entity.album!!))
            stringBuilder.append("\"")
        }

        if (entity.genre != null) {
            stringBuilder.append(" Genre \"")
            stringBuilder.append(escape(entity.genre!!))
            stringBuilder.append("\"")
        }

        if (entity.title != null) {
            stringBuilder.append(" Title \"")
            stringBuilder.append(escape(entity.title!!))
            stringBuilder.append("\"")
        }

        stringBuilder.append("\n")

        return stringBuilder.toString()
    }

    fun escape(input: String?): String {
        return MpdConnection.escape(input.orEmpty())
    }

    fun getUriComparator(): Comparator<UriEntity> {
        return URI_COMPARATOR
    }

    private class UriComparator : Comparator<UriEntity> {

        override fun compare(lhs: UriEntity, rhs: UriEntity): Int {
            if (lhs.uriType == UriEntity.UriType.DIRECTORY && rhs.uriType != UriEntity.UriType.DIRECTORY) {
                return -1
            }
            if (lhs.uriType != UriEntity.UriType.DIRECTORY && rhs.uriType == UriEntity.UriType.DIRECTORY) {
                return 1
            }

            return lhs.uriPath.compareTo(rhs.uriPath, ignoreCase = true)
        }
    }
}
