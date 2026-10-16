package com.example.lumiere.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lumiere.ui.components.EmpathicModalSheet
import com.example.lumiere.ui.theme.*

enum class ShowcaseTab(
    val title: String,
    val description: String,
    val icon: ImageVector
) {
    COMPANION(
        title = "Companion",
        description = "Empathic AI companion, radiant ambient orb, and live dialogue",
        icon = Icons.Default.Spa
    ),
    COMPONENTS(
        title = "Components",
        description = "Buttons, conversational bubbles, mood chips, cards & resonance waves",
        icon = Icons.Default.Widgets
    ),
    DESIGN_SYSTEM(
        title = "Design Tokens",
        description = "Seraphic Calm color palette, typography scale & spatial guidelines",
        icon = Icons.Default.Palette
    )
}

@Composable
fun MainShowcaseApp() {
    var currentTab by remember { mutableStateOf(ShowcaseTab.COMPANION) }
    var isMenuVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundCanvas)
    ) {
        // Main Screen Content (full screen without bottom bar)
        when (currentTab) {
            ShowcaseTab.COMPANION -> {
                LumiereCompanionScreen(
                    onOpenMenu = { isMenuVisible = true }
                )
            }
            ShowcaseTab.COMPONENTS -> {
                ComponentsShowcaseScreen(
                    onOpenMenu = { isMenuVisible = true }
                )
            }
            ShowcaseTab.DESIGN_SYSTEM -> {
                DesignSystemScreen(
                    onOpenMenu = { isMenuVisible = true }
                )
            }
        }

        // Level 3 Navigation Menu Modal Sheet
        EmpathicModalSheet(
            visible = isMenuVisible,
            onDismiss = { isMenuVisible = false },
            title = "Navigation Menu"
        ) {
            Text(
                text = "Select a space to explore:",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedTypography
            )

            // Navigation Menu Buttons (converted from the lowest bar)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ShowcaseTab.entries.forEach { tab ->
                    MenuNavigationButton(
                        tab = tab,
                        isSelected = currentTab == tab,
                        onClick = {
                            currentTab = tab
                            isMenuVisible = false
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Seraphic Calm aesthetic note
            Surface(
                color = SoftIrisSurface,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(SunrisePeach, CircleShape)
                    )
                    Text(
                        text = "Warm Seraphic Minimalism · DESIGN.md compliant",
                        style = MaterialTheme.typography.labelSmall,
                        color = OnSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * Tactile menu button for navigation options according to DESIGN.md
 */
@Composable
private fun MenuNavigationButton(
    tab: ShowcaseTab,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.98f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "menuBtnScale"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .shadow(
                elevation = if (isSelected) 4.dp else 1.dp,
                shape = RoundedCornerShape(20.dp),
                spotColor = if (isSelected) Color(0x1F4F46E5) else Color(0x0A191B23)
            )
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                        onClick()
                    }
                )
            },
        color = if (isSelected) SoftIrisSurface else SurfaceContainerLowest,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) PrimaryContainer else SubtleStroke
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Icon container
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(
                        if (isSelected) PrimaryContainer else SoftIrisSurface,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = tab.icon,
                    contentDescription = tab.title,
                    tint = if (isSelected) OnPrimary else PrimaryContainer,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Text Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tab.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = DeepSlate,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = tab.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedTypography
                )
            }

            // Active indicator
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(PrimaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Active",
                        tint = OnPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}
