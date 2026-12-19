package io.github.moalqw.esep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import esep.shared.generated.resources.Res
import esep.shared.generated.resources.ic_cat_briefcase
import esep.shared.generated.resources.ic_cat_coffee

private val resIconCoffee = Res.drawable.ic_cat_coffee
private val colorIconCoffee = Color(0xFFC2410C)
private val backgroundIconColorCoffee = Color(0xFFFFEDD5)

private val resIconSalary = Res.drawable.ic_cat_briefcase
private val colorIconSalary = Color(0xFF15803D)
private val backgroundIconColorSalary = Color(0xFFDCFCE7)

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .background(Color(0xFFFFFFFF))
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TransactionRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                category = "Profit",
                title = "Salary",
                amount = "+450 000 ₸",
                isExpense = false,
                drawableIcon = resIconSalary,
                colorIcon = colorIconSalary,
                backgroundIconColor = backgroundIconColorSalary
            )
            TransactionRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                category = "Coffee",
                title = "Latte",
                amount = "\u22121 650 ₸",
                isExpense = true,
                drawableIcon = resIconCoffee,
                colorIcon = colorIconCoffee,
                backgroundIconColor = backgroundIconColorCoffee
            )
        }

    }
}
