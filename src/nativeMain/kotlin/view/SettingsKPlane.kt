package view

import component.SettingsLineDrawable
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import model.ActivePlane
import model.DrawableLineBuilder
import model.StyledString
import model.state.InputEvent
import notcurses.ncplane_putstr_yx
import notcurses.va_list
import setting.Settings
import setting.Settings.read

@OptIn(ExperimentalForeignApi::class)
internal class SettingsKPlane(
    ctx: PlaneContext,
    layout: PlaneLayout,
) : KPlane<Int>(ctx, layout, ActivePlane.SETTINGS_PLANE) {

    private val selected = MutableStateFlow(0)
    override val model: Flow<Int> = selected

    override fun draw(model: Int, geo: Geometry) {
        var offset = 0
        for ((key, value) in Settings.settings) {
            DrawableLineBuilder(offset, 1, geo.rows.toInt())
                .add(StyledString(str = key.name))
                .add(StyledString(str = value.toString()))
                .draw(plane)
            offset++
        }
    }

    override fun onAction(action: InputEvent): Boolean {
        when (action) {
            InputEvent.UpArrow   -> selected.update { (it - 1).coerceAtLeast(0) }
            InputEvent.DownArrow -> selected.update { it + 1 }
            else -> return false
        }
        return true
    }
}