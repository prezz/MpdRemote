package net.prezz.mpr.ui.adapter

import net.prezz.mpr.model.PlaylistEntity

class PlaylistAdapterEntity(private val entity: PlaylistEntity, private val showPriority: Boolean) : AdapterEntity {

    fun getEntity(): PlaylistEntity {
        return entity
    }

    override fun getSectionIndexText(): String {
        return getText()
    }

    override fun getText(): String {
        val sb = StringBuilder()

        val track = entity.track
        if (track != null) {
            sb.append(String.format("%02d - ", track))
        }

        val title = entity.title
        if (title != null) {
            sb.append(title)
        } else {
            sb.append(entity.uriEntity.getUriFilname())
        }

        return sb.toString()
    }

    fun getSubText(): String {
        val sb = StringBuilder()

        val artist = entity.artist
        if (artist != null) {
            sb.append(artist)
        }

        val album = entity.album
        if (album != null) {
            sb.append(" - ")
            sb.append(album)
        }

        if (sb.isEmpty()) {
            val name = entity.name
            if (name != null) {
                sb.append(name)
            } else {
                sb.append(entity.uriEntity.getUriFilname())
            }
        }

        return sb.toString()
    }

    fun getTime(): String {
        val time = entity.time
        return if (time != null) String.format("%d:%02d", time / 60, time % 60) else ""
    }

    fun getPriority(): String? {
        val priority = entity.priority
        return if (showPriority && priority != null) priority.toString() else null
    }

    fun prioritized(): Boolean {
        val priority = entity.priority
        return priority != null && priority > 0
    }

    companion object {
        private const val serialVersionUID = -1787348995732040871L
    }
}
