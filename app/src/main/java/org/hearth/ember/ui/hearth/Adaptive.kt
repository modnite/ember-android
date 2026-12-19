package org.hearth.ember.ui.hearth

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * How much room the window has, decided the way WhatsApp and Signal decide it:
 * a phone shows one screen at a time in portrait and in landscape; panes sit side by side only
 * from tablet width (840 dp: tablets, unfolded foldables, DeX windows), and a third pane for
 * group details joins from 1200 dp.
 */
enum class Fit {
    /** Phone held upright, or any narrow window. Tall sky headers, tabs at the bottom. */
    Phone,
    /** Phone on its side (short window). One pane, one-row headers, tabs in the header. */
    PhoneLandscape,
    /** List and chat side by side. */
    TwoPane,
    /** List, chat and details. */
    ThreePane,
}

fun fitFor(width: Dp, height: Dp): Fit = when {
    width >= 1200.dp && height >= 480.dp -> Fit.ThreePane
    width >= 840.dp && height >= 480.dp -> Fit.TwoPane
    height < 480.dp && width > height -> Fit.PhoneLandscape
    else -> Fit.Phone
}

/**
 * The space that content must keep clear of at the window's edges: the camera cutout and the
 * system bars. Backgrounds (the sky, the blue bars, the chat wall) are drawn right through it,
 * so the cutout strip in landscape is never an empty band; only words and buttons step aside.
 * Tests set it by hand to show a punch-hole on the left.
 */
val LocalSafeEdges = compositionLocalOf<PaddingValues?> { null }

@Composable
fun safeEdges(): PaddingValues = LocalSafeEdges.current
    ?: WindowInsets.displayCutout.union(WindowInsets.systemBars).only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top).asPaddingValues()

/** Extra room at the start and end for the cutout and side bars (zero on a phone held upright). */
@Composable
fun sideEdges(): Pair<Dp, Dp> {
    val e = safeEdges()
    val dir = androidx.compose.ui.platform.LocalLayoutDirection.current
    return e.calculateStartPadding(dir) to e.calculateEndPadding(dir)
}
