package model.state

import component.HistoryLineDrawable

data class HistoryState(
    val rows: List<HistoryLineDrawable> = emptyList(),
    val cursor: Int = 0,
    val cursorMax: Int = 0,
    val offset: Int = 0,
) {
    val selected: HistoryLineDrawable? get() = rows.getOrNull(cursor)
}