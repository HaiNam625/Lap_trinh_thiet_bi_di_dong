package com.example.uthtodo.ui.components

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uthtodo.domain.model.Category
import com.example.uthtodo.ui.theme.LifeColor
import com.example.uthtodo.ui.theme.LifeSoft
import com.example.uthtodo.ui.theme.StudyColor
import com.example.uthtodo.ui.theme.StudySoft
import com.example.uthtodo.ui.theme.softBackground

/** BIỂU TƯỢNG UTH TODO LOGO: Vẽ bằng Canvas đồ họa gồm đường cong tick và biểu tượng làm xong. */
@Composable
fun UthLogo(
    size: Dp = 56.dp,
    background: Color = MaterialTheme.colorScheme.primary,
    foreground: Color = Color.White,
) {
    val cornerRadius = size * 0.28f
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(background)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = this.size.width
            val checkRadius = width * 0.085f
            val topCenter = Offset(width * 0.32f, width * 0.40f)
            val bottomCenter = Offset(width * 0.32f, width * 0.62f)

            // Vẽ hình tròn chính
            drawCircle(color = foreground, radius = checkRadius, center = topCenter)

            // Đường nét đánh dấu hoàn thành (Checkmark Path)
            val checkmarkPath = Path().apply {
                moveTo(topCenter.x - checkRadius * 0.45f, topCenter.y)
                lineTo(topCenter.x - checkRadius * 0.1f, topCenter.y + checkRadius * 0.38f)
                lineTo(topCenter.x + checkRadius * 0.5f, topCenter.y - checkRadius * 0.35f)
            }
            drawPath(
                path = checkmarkPath,
                color = background,
                style = Stroke(width = checkRadius * 0.32f, cap = StrokeCap.Round)
            )

            // Ô công việc thứ nhất
            drawRoundRect(
                color = foreground,
                topLeft = Offset(width * 0.48f, topCenter.y - checkRadius * 0.4f),
                size = Size(width * 0.26f, checkRadius * 0.8f),
                cornerRadius = CornerRadius(checkRadius)
            )

            // Ô công việc thứ hai (chưa xong - độ mờ 60%)
            drawCircle(
                color = foreground.copy(alpha = 0.6f),
                radius = checkRadius * 0.85f,
                center = bottomCenter,
                style = Stroke(width = checkRadius * 0.3f)
            )
            drawRoundRect(
                color = foreground.copy(alpha = 0.6f),
                topLeft = Offset(width * 0.48f, bottomCenter.y - checkRadius * 0.4f),
                size = Size(width * 0.19f, checkRadius * 0.8f),
                cornerRadius = CornerRadius(checkRadius)
            )
        }
    }
}

/** Tên ứng dụng "UTH Todo" với định dạng phông chữ kết hợp. */
@Composable
fun UthWordmark(
    fontSize: TextUnit = 18.sp,
    uthColor: Color = MaterialTheme.colorScheme.onSurface,
    todoColor: Color = MaterialTheme.colorScheme.primary,
) {
    val annotatedTitle = buildAnnotatedString {
        withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = uthColor)) {
            append("UTH ")
        }
        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = todoColor)) {
            append("Todo")
        }
    }
    Text(text = annotatedTitle, fontSize = fontSize)
}

/** Nút hành động chính của ứng dụng (Primary Action Button). */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    containerColor: Color = MaterialTheme.colorScheme.primary,
) {
    Button(
        onClick = onClick,
        enabled = enabled && !loading,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = Color.White,
                strokeWidth = 2.dp
            )
        } else {
            Text(text = text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

/** Nhãn hiển thị phân loại danh mục "Học tập" hoặc "Cuộc sống". */
@Composable
fun CategoryTag(category: Category, modifier: Modifier = Modifier) {
    val (foregroundColor, backgroundColor) = categoryColors(category)
    Text(
        text = category.label,
        color = foregroundColor,
        style = MaterialTheme.typography.labelSmall,
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(softBackground(foregroundColor, backgroundColor))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}

fun categoryColors(category: Category): Pair<Color, Color> = when (category) {
    Category.STUDY -> StudyColor to StudySoft
    Category.LIFE -> LifeColor to LifeSoft
}

/** Nhãn thông tin nhỏ dạng viên thuốc (Urgent Pill / Badge). */
@Composable
fun Pill(text: String, fg: Color, bg: Color, modifier: Modifier = Modifier) {
    Text(
        text = text,
        color = fg,
        style = MaterialTheme.typography.labelSmall,
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(softBackground(fg, bg))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}

/** Tiêu đề nhóm nội dung (Header Section Label). */
@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(vertical = 8.dp)
    )
}

/** Đại diện viết tắt người dùng khi không có ảnh profile. */
@Composable
fun InitialsAvatar(initials: String, size: Dp = 40.dp, modifier: Modifier = Modifier) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = modifier.size(size)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = initials,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = (size.value * 0.36f).sp
            )
        }
    }
}

/** Thanh chỉ số điểm vị trí trang Onboarding. */
@Composable
fun PageDots(count: Int, current: Int, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        repeat(count) { index ->
            val isCurrentPage = index == current
            val dotWidth = if (isCurrentPage) 20.dp else 6.dp
            val dotColor = if (isCurrentPage) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(dotWidth)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        }
    }
}

/** Màn hình trống thông tin khi không có dữ liệu (Empty State Screen). */
@Composable
fun EmptyState(
    icon: @Composable () -> Unit,
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    actions: @Composable () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        icon()
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        actions()
    }
}
