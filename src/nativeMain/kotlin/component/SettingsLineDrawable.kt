package component

import model.DrawableLineBuilder
import model.StyledString

class SettingsLineDrawable<T>(
    val name: String,
    val help: String,
    val value: T?
): Drawable<T> {
    override fun rasterize(
        yIndex: Int,
        xIndex: Int,
        maxXIndex: Int,
        data: T
    ): DrawableLineBuilder {
        val dlb = DrawableLineBuilder(
            yIndex = yIndex,
            startingXIndex = xIndex,
            maxXIndex = maxXIndex,
            separation = 1,
        )

        dlb.add(StyledString(
            str = name,
        ))

        dlb.add(StyledString(str = value.toString()))

        return dlb
    }
}