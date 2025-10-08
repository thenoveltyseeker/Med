package com.medizinertechnology.mediziner

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.medizinertechnology.mediziner.auth.dpToPx

@Composable
actual fun getContainerSize() = LocalConfiguration.current.screenWidthDp.dp.dpToPx().toInt()