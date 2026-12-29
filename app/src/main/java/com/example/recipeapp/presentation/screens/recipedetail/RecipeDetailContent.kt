package com.example.recipeapp.presentation.screens.recipedetail

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.recipeapp.data.remote.dto.RecipeDto
import com.example.recipeapp.ui.theme.appOrange

@Composable
fun RecipeDetailContent(details: RecipeDto) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .background(color = appOrange.copy(alpha = 0.02f)),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AsyncImage(
            model = details.image,
            contentDescription = details.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )

        DetailSection(title = "Recipe Details", icon = Icons.Default.RemoveRedEye) {
            Text(
                text = details.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoChip(label = details.cuisine, icon = Icons.Default.Public)

                InfoChip(label = details.difficulty, icon = Icons.Default.Star)

                InfoChip(
                    label = details.mealType.firstOrNull() ?: "",
                    icon = Icons.Default.Bolt
                )
            }
        }

        DetailSection(title = "At a Glance", icon = Icons.Default.Timer) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatItem(
                    label = "Prep Time",
                    icon = Icons.Default.AccessTime,
                    value = "${details.prepTimeMinutes} min"
                )

                VerticalDivider(
                    modifier = Modifier
                        .height(36.dp),
                    thickness = 2.dp,
                    color = Color.Gray.copy(alpha = 0.5f)
                )

                StatItem(
                    label = "Cook Time",
                    icon = Icons.Default.Kitchen,
                    value = "${details.cookTimeMinutes} min"
                )

                VerticalDivider(
                    modifier = Modifier
                        .height(36.dp),
                    thickness = 2.dp,
                    color = Color.Gray.copy(alpha = 0.5f)
                )

                StatItem(
                    label = "Servings",
                    icon = Icons.Default.People,
                    value = "${details.servings}"
                )

                VerticalDivider(
                    modifier = Modifier
                        .height(36.dp),
                    thickness = 2.dp,
                    color = Color.Gray.copy(alpha = 0.5f)
                )

                StatItem(
                    label = "Calories",
                    icon = Icons.Default.LocalFireDepartment,
                    value = "${details.caloriesPerServing}"
                )
            }
        }

        DetailSection(title = "Ingredients", icon = Icons.Default.Restaurant) {
            details.ingredients.forEach { ingredient ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier.padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(appOrange)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = ingredient,
                        fontSize = 16.sp,
                        color = Color.DarkGray.copy(alpha = 0.85f)
                    )
                }
            }
        }

        DetailSection(title = "Instructions", icon = Icons.Default.Info) {
            details.instructions.forEachIndexed { index, instruction ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(appOrange),
                        contentAlignment = Alignment.Center
                    ){
                        Text(
                            text = "${index + 1}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = instruction,
                        color = Color.DarkGray.copy(alpha = 0.85f),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}