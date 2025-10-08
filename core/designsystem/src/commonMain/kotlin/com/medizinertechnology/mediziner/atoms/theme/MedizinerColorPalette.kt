package com.medizinertechnology.mediziner.atoms.theme

import androidx.compose.ui.graphics.Color

// Color
private val fluorescentGreen = Color(0xFFDAFB59)
private val darkGrey = Color(0xFF313131)
private val grey = Color(0xFF585858)
private val lightGrey = Color(0xFF999696)
private val primaryBlue = Color(0xFF5972F9)
private val darkBlack = Color(0xFF222222)
private val blue = Color(0xFF336CFC)

/** <------------------ Component Color -------------------------> */

/**
 *  ---------------- Button -------------------
 *
 *  1. surface/button/primary/color_default
 */
internal val buttonPrimaryDefault = fluorescentGreen

/**
 *  ---------------- Text -------------------
 *
 *  1. Header
 *  2. text/button/primary/color_default
 *  3. text/secondary_color
 *  4.text/color_link
 */
val headerColor = darkGrey
val textButtonPrimaryDefault = darkBlack
val textSecondary = grey
val textLinkColor = blue

/**
 *  ---------------- Text Input -------------------
 *
 *  1. text/input/label/color_default
 *  2. border/input/color_active
 */
val textInputLabelDefault = lightGrey
val borderInputColorActive = primaryBlue
