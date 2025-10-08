package com.medizinertechnology.mediziner.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun PricingCard(
    title: String,
    price: String,
    isRecommended: Boolean = false,
    features: List<String>
) {
    Box(
        modifier = Modifier.width(500.dp)
            .padding(16.dp)
            .border(
                width = if (isRecommended) 4.dp else 0.dp,
                color = if (isRecommended) Color(0xFFB3E59F) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // "Recommended" label if applicable
            if (isRecommended) {
                Box(
                    modifier = Modifier
                        .align(Alignment.End)
                        .background(
                            color = Color(0xFFB3E59F),
                            shape = RoundedCornerShape(
                                topStart = 0.dp,
                                topEnd = 12.dp,
                                bottomStart = 12.dp,
                                bottomEnd = 0.dp
                            )
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Recommended",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Title and Price Section
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4A4FE8)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = price,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "/month",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Features List
            features.forEach { feature ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color(0xFF4A4FE8),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = feature,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Subscribe Button
            Button(
                onClick = { /* Handle button click */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB3E59F)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Subscribe Now",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview()
@Composable
fun PricingCardPreview() {
    MaterialTheme {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 200.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PricingCard(
                title = "Standard",
                price = "INR 1,200",
                isRecommended = true,
                features = listOf(
                    "Custom Website Design & Development",
                    "Blog & Case Studies Implementation",
                    "Whatsapp/Chat Integration",
                    "Data Analytics Setup & Reporting",
                    "Heatmap & User Behaviour Analysis",
                    "Detailed Theme Customisation",
                    "CRM Integration*",
                    "Advanced WP Functionalities*"
                )
            )
            PricingCard(
                title = "Premium",
                price = "INR 1,200",
                isRecommended = false,
                features = listOf(
                    "Custom Website Design & Development",
                    "Blog & Case Studies Implementation",
                    "Whatsapp/Chat Integration",
                    "Data Analytics Setup & Reporting",
                    "Heatmap & User Behaviour Analysis",
                    "Detailed Theme Customisation",
                    "CRM Integration*",
                    "Advanced WP Functionalities*"
                )
            )
        }
    }
}
