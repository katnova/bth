package view

import kotlinx.coroutines.flow.Flow

internal class BookmarkKPlane(
    ctx: PlaneContext,
    layout: PlaneLayout,
): KPlane<BookmarkKPlane.Model>(ctx, layout) {
    data class Model(
        val cursor: Int,
        val cursorMax: Int,
    )

    override val model: Flow<Model>
        get() = TODO("Not yet implemented")

    override fun draw(model: Model, geo: Geometry) {
        TODO("Not yet implemented")
    }
}