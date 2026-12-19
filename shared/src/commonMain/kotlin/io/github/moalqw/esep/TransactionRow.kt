package io.github.moalqw.esep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import esep.shared.generated.resources.Res
import esep.shared.generated.resources.ic_cat_briefcase
import esep.shared.generated.resources.ic_cat_coffee
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

private val colorGreen = Color(0xFF15803D)
private val colorBlack = Color(0xFF12151C)
private val colorGrey = Color(0xFF5B6270)

@Composable
fun TransactionRow(
    category: String,
    title: String,
    amount: String,
    isExpense: Boolean,
    drawableIcon: DrawableResource,
    colorIcon: Color,
    backgroundIconColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(vertical =  10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color = backgroundIconColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(20.dp),
                painter = painterResource(drawableIcon),
                contentDescription = null,
                tint = colorIcon
            )
        }
        Column(
            modifier = Modifier.weight(1F),
            verticalArrangement = Arrangement.spacedBy(space = 2.dp)
        ) {
            Text(
                text = title,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(
                    color = colorBlack,
                    fontWeight = FontWeight(500),
                    fontSize = 15.sp
                )
            )
            Text(
                text = category,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = TextStyle(
                    color = colorGrey,
                    fontWeight = FontWeight(400),
                    fontSize = 13.sp
                )
            )
        }
        Text(
            text = amount,
            style = TextStyle(
                color = if (isExpense) colorBlack else colorGreen,
                fontWeight = FontWeight(700),
                fontSize = 15.sp
            )
        )
    }
}

@Preview
@Composable
private fun ShowTransactionRowExpense() {
    TransactionRow(
        category = "Coffee",
        title = "Latte",
        amount = "\u22121 650 ₸",
        isExpense = true,
        drawableIcon = Res.drawable.ic_cat_coffee,
        colorIcon = Color(0xFFC2410C),
        backgroundIconColor = Color(0xFFFFEDD5)
    )
}

@Preview
@Composable
private fun ShowTransactionRowProfit() {
    TransactionRow(
        category = "Profit",
        title = "Salary",
        amount = "+450 000 ₸",
        isExpense = false,
        drawableIcon = Res.drawable.ic_cat_briefcase,
        colorIcon = Color(0xFF15803D),
        backgroundIconColor = Color(0xFFDCFCE7)
    )
}