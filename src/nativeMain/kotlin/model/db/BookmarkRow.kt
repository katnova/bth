package model.db

data class BookmarkRow(
    override val id: Int,
    val cmdId: Int,
    val groupId: Int?,
): Row<Int> {
    override fun toString(): String {
        return "id=$id, cmdId=$cmdId, groupId=$groupId"
    }
}