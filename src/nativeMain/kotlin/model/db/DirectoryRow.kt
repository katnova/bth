package model.db

data class DirectoryRow(
    override val id: Int,
    val path: String,
): Row<Int>
