package com.example.uthtodo.ui.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.FormatListBulleted
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

enum class MainTab(val label: String, val icon: ImageVector, val route: Route) {
    HOME("Trang chủ", Icons.Outlined.Home, Route.Home),
    LIST("Danh sách", Icons.AutoMirrored.Outlined.FormatListBulleted, Route.TaskList()),
    NOTIFICATIONS("Thông báo", Icons.Outlined.Notifications, Route.Notifications),
    SETTINGS("Cài đặt", Icons.Outlined.Tune, Route.Settings),
}

/** Thanh điều hướng dưới app: 4 tab chính cùng nút thêm việc nhanh ở giữa. */
@Composable
fun UthBottomBar(
    selected: MainTab?,
    onSelect: (MainTab) -> Unit,
    onAdd: () -> Unit,
    unreadCount: Int = 0,
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp
    ) {
        Column(modifier = Modifier.navigationBarsPadding()) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TabItem(tab = MainTab.HOME, selected = selected, onSelect = onSelect)
                TabItem(tab = MainTab.LIST, selected = selected, onSelect = onSelect)
                AddFabButton(onClick = onAdd)
                TabItem(
                    tab = MainTab.NOTIFICATIONS,
                    selected = selected,
                    onSelect = onSelect,
                    badge = unreadCount > 0
                )
                TabItem(tab = MainTab.SETTINGS, selected = selected, onSelect = onSelect)
            }
        }
    }
}

@Composable
private fun RowScope.AddFabButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier.weight(1f),
        contentAlignment = Alignment.Center
    ) {
        FloatingActionButton(
            onClick = onClick,
            shape = CircleShape,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            elevation = FloatingActionButtonDefaults.elevation(4.dp),
            modifier = Modifier
                .size(52.dp)
                .offset(y = (-10).dp)
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Thêm việc")
        }
    }
}

@Composable
private fun RowScope.TabItem(
    tab: MainTab,
    selected: MainTab?,
    onSelect: (MainTab) -> Unit,
    badge: Boolean = false,
) {
    val isSelected = tab == selected
    val activeColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = Modifier
            .weight(1f)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = { onSelect(tab) }
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Icon(
                imageVector = tab.icon,
                contentDescription = tab.label,
                tint = activeColor,
                modifier = Modifier.size(24.dp)
            )
            if (badge) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .size(8.dp)
                        .align(Alignment.TopEnd)
                ) {}
            }
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = tab.label,
            style = MaterialTheme.typography.labelSmall,
            color = activeColor
        )
    }
}
