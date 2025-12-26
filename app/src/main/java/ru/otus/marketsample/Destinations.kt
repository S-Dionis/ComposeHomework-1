package ru.otus.marketsample

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

@Serializable
object ProductList

@Serializable
data class Product(
    val id: String,
    val imageUrl: String,
)

@Serializable
object Promo


sealed class BottomNavItem(
    val name: String,
    @DrawableRes val iconRes: Int,
    val route: Any
) {
    object Products : BottomNavItem(
        name = "Products",
        iconRes = ru.otus.common.ui.R.drawable.ic_list,
        route = ProductList
    )

    object Promos : BottomNavItem(
        name = "Promos",
        iconRes = ru.otus.common.ui.R.drawable.ic_discount,
        route = Promo
    )
}