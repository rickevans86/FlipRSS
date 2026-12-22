package com.fliprss.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp

/** Wrap settings controls without relying on FlowRow's changing experimental ABI. */
@Composable
internal fun SettingsOptionsLayout(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val gap = 6.dp.roundToPx()
        val children = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }
        val positions = mutableListOf<Pair<Int, Int>>()
        var x = 0
        var y = 0
        var rowHeight = 0
        var contentWidth = 0
        children.forEachIndexed { index, child ->
            if (index > 0 && x > 0 && child.width > constraints.maxWidth - x) {
                x = 0
                y += rowHeight + gap
                rowHeight = 0
            }
            positions += x to y
            contentWidth = maxOf(contentWidth, x + child.width)
            x += child.width + gap
            rowHeight = maxOf(rowHeight, child.height)
        }
        layout(constraints.constrainWidth(contentWidth), constraints.constrainHeight(y + rowHeight)) {
            children.forEachIndexed { index, child ->
                val (left, top) = positions[index]
                child.placeRelative(left, top)
            }
        }
    }
}
