package com.medizinertechnology.mediziner.auth

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun Stepper(
    currentStep: Int,
    totalSteps: Int = 4
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..totalSteps) {
            StepCircle(
                stepNumber = i,
                isActive = i <= currentStep
            )
            if (i < totalSteps) {
                val animatedStepperColor by animateColorAsState(
                    targetValue = if (i < currentStep) Color.Blue else Color.LightGray,
                    animationSpec = TweenSpec(500, 0),
                    label = "stepperColor"
                )
                Spacer(
                    modifier = Modifier
                        .weight(1f)
                        .height(2.dp)
                        .background(animatedStepperColor)
                )
//                AnimatedSpacer(
//                    isActive = i < currentStep // Highlight if the previous step is complete
//                )
            }
        }
    }
}

@Composable
fun AnimatedSpacer(isActive: Boolean) {
    // Animate the color transition
    val lineColor by animateColorAsState(
        targetValue = if (isActive) Color.Blue else Color.LightGray,
        animationSpec = tween(durationMillis = 500) // Animation duration
    )

    // Animate the width to create a filling effect
    val lineWidth by animateDpAsState(
        targetValue = if (isActive) 100.dp else 0.dp, // Adjust this based on your layout
        animationSpec = tween(durationMillis = 500) // Animation duration
    )

    Spacer(
        modifier = Modifier
            .width(lineWidth)
            .height(2.dp)
            .background(lineColor)
    )
}

@Composable
fun StepCircle(
    stepNumber: Int,
    isActive: Boolean
) {
    val animatedStepperColor by animateColorAsState(
        targetValue = if (isActive) Color.Blue else Color.LightGray,
        animationSpec = tween(500),
        label = "stepperColor"
    )
    val animatedStepTextColor by animateColorAsState(
        targetValue = if (isActive) Color.White else Color.Black,
        label = "stepperTextColor"
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(40.dp)
            .background(
                color = animatedStepperColor,
                shape = CircleShape
            )
    ) {
        Text(
            text = stepNumber.toString(),
            color = animatedStepTextColor,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
fun StepperPreview() {
    MaterialTheme {
        Stepper(currentStep = 1) // Preview with the first step active
    }
}

@Composable
fun StepperWithControls() {
    val currentStep = remember { mutableStateOf(1) }
    val totalSteps = 4

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        // Display the Stepper
        Stepper(currentStep = currentStep.value, totalSteps = totalSteps)

        Spacer(modifier = Modifier.height(16.dp))

        // Control Buttons to change the step
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = { if (currentStep.value > 1) currentStep.value-- },
                enabled = currentStep.value > 1
            ) {
                Text("Previous")
            }

            Button(
                onClick = { if (currentStep.value < totalSteps) currentStep.value++ },
                enabled = currentStep.value < totalSteps
            ) {
                Text("Next")
            }
        }
    }
}

@Preview
@Composable
fun StepperWithControlsPreview() {
    MaterialTheme {
        StepperWithControls()
    }
}