@file:OptIn(ExperimentalComposeUiApi::class)

package com.medizinertechnology.mediziner

import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.LocalWindowInfo

@Composable
actual fun getContainerSize() = LocalWindowInfo.current.containerSize.width