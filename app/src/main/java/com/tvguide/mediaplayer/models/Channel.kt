package com.tvguide.mediaplayer.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "channels")
data class Channel(
    @PrimaryKey
    val id: String,
    val name: String,
    val logo: String?,
    val url: String,
    val group: String?,
    val tvgId: String?,
    val tvgName: String?,
    val isFavorite: Boolean = false,
    val foundedYear: Int? = null,
    val decade: String? = null
)

data class ChannelWithEPG(
    val channel: Channel,
    val epgPrograms: List<EPGProgram> = emptyList()
)

/**
 * Decade filter for channel browsing
 */
enum class DecadeFilter(val display: String, val startYear: Int, val endYear: Int) {
    NINETIES("1990s", 1990, 1999),
    TWO_THOUSANDS("2000s", 2000, 2009),
    TWENTY_TENS("2010s", 2010, 2019),
    TWENTY_TWENTIES("2020s", 2020, 2029),
    ALL_TIME("All Time", 1900, 2099)
}

fun Int?.getDecade(): String? {
    return this?.let {
        when {
            it < 1990 -> "Before 1990"
            it in 1990..1999 -> "1990s"
            it in 2000..2009 -> "2000s"
            it in 2010..2019 -> "2010s"
            it in 2020..2029 -> "2020s"
            else -> "Future"
        }
    }
}
