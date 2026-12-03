package component

import model.DrawableLineBuilder

//todo: I don't really like this, but it works for now.
interface Drawable<T> {
    fun rasterize(
        yIndex: Int,
        xIndex: Int,
        maxXIndex: Int,
        data: T
    ): DrawableLineBuilder
}