package model.db

import kotlin.time.Instant

data class SessionRow(
    override val id: Int,
    val startEpoch: Instant,
): Row<Int>
