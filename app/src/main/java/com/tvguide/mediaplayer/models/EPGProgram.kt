package com.tvguide.mediaplayer.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.*

@Entity(
    tableName = "epg_programs",
    foreignKeys = [
        ForeignKey(
            entity = Channel::class,
            parentColumns = ["id"],
            childColumns = ["channelId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class EPGProgram(
    @PrimaryKey
    val id: String,
    val channelId: String,
    val title: String,
    val description: String?,
    val startTime: Date,
    val endTime: Date,
    val category: String?,
    val icon: String?,
    val year: Int? = null,
    val decade: String? = null
)

data class EPGDay(
    val date: Date,
    val programs: List<EPGProgram>
)

data class EPGArchiveYear(
    val year: Int,
    val programCount: Int,
    val programs: List<EPGProgram>
)

/**
 * EPG decade archive for historical browsing
 */
data class EPGDecadeArchive(
    val decade: String,
    val years: List<EPGArchiveYear>
)

fun Date?.getYear(): Int {
    return this?.let {
        Calendar.getInstance().apply { time = it }.get(Calendar.YEAR)
    } ?: Calendar.getInstance().get(Calendar.YEAR)
}

fun Date?.getDecade(): String {
    val year = this?.getYear() ?: return "Unknown"
    return when {
        year < 1990 -> "Before 1990"
        year in 1990..1999 -> "1990s"
        year in 2000..2009 -> "2000s"
        year in 2010..2019 -> "2010s"
        year in 2020..2029 -> "2020s"
        else -> "Future"
    }
}
