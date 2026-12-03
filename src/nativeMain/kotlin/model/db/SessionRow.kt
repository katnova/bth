package model.db

import kotlin.time.Instant

data class SessionRow(
    val id: Int,
    val startEpoch: Instant,
)
