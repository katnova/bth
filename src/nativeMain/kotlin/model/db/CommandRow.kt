package model.db

data class CommandRow(
    override val id: Int,
    val command: String,
): Row<Int>
