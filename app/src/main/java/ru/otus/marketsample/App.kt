package ru.otus.marketsample

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import ru.otus.marketsample.details.DetailItem
import ru.otus.marketsample.products.ProductList
import ru.otus.marketsample.products.feature.ProductListViewModelFactory
import ru.otus.marketsample.products.feature.di.DaggerProductListComponent
import ru.otus.marketsample.products.feature.di.ProductListComponent
import ru.otus.marketsample.promo.PromoList
import ru.otus.marketsample.promo.feature.PromoListViewModelFactory

@Composable
fun App(
    productListViewModelFactory: ProductListViewModelFactory,
    promoListViewModelFactory: PromoListViewModelFactory,
    modifier: Modifier = Modifier,
) {

    MaterialTheme {
        Surface {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = ProductList,
            ) {
                composable<ProductList> {
                    Scaffold(
                        modifier = modifier,
                        bottomBar = {
                            BottomBar(navController, modifier)
                        },
                        content = { innerPadding ->
                            ProductList(
                                navController,
                                factory = productListViewModelFactory,
                                modifier = Modifier.padding(innerPadding)
                            )
                        })
                }
                composable<Product> { entry: NavBackStackEntry ->
                    val product: Product = entry.toRoute()
                    DetailItem(
                        product = product,
                    )
                }
                composable<Promo> {
                    Scaffold(
                        modifier = modifier,
                        bottomBar = {
                            BottomBar(navController, modifier)
                        },
                        content = { innerPadding ->
                            PromoList(
                                promoListViewModelFactory = promoListViewModelFactory,
                                modifier = Modifier.padding(innerPadding)
                            )
                        })
                }
            }
        }
    }
}

@Composable
fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val items = listOf(
        BottomNavItem.Products,
        BottomNavItem.Promos
    )
    BottomAppBar(modifier) {
        items.forEach { item ->
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            val selected = currentDestination?.hierarchy?.any {
                it.hasRoute(item.route::class)
            } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(id = item.iconRes),
                        contentDescription = item.name
                    )
                },
                label = { Text(item.name) }
            )
        }
    }
}