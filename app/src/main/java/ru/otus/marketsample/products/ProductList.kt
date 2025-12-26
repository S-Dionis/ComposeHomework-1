package ru.otus.marketsample.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import ru.otus.marketsample.MarketSampleApp
import ru.otus.marketsample.products.feature.ProductListViewModel
import ru.otus.marketsample.products.feature.ProductState
import ru.otus.marketsample.products.feature.ProductsScreenState

@Composable
fun ProductList(
    navHostController: NavHostController,
    factory: ViewModelProvider.Factory,
    modifier: Modifier = Modifier,
) {
    val viewModel: ProductListViewModel = viewModel(factory = factory)
    val data: ProductsScreenState by viewModel.state.collectAsState()

    ProductListContent(
        state = data,
        onRefresh = { viewModel.refresh() },
        onProductClick = { item ->
            navHostController.navigate(item.navigationDestination)
        },
        modifier = modifier
    )
}

@Composable
fun ProductListContent(
    state: ProductsScreenState,
    onRefresh: () -> Unit,
    onProductClick: (ProductState) -> Unit,
    modifier: Modifier = Modifier,
) {
    val swipeRefreshState = rememberSwipeRefreshState(state.isLoading)

    SwipeRefresh(
        modifier = modifier,
        state = swipeRefreshState,
        onRefresh = onRefresh
    ) {
        LazyColumn(
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = state.productListState) { item ->
                ProductContent(
                    item = item,
                    onClick = { onProductClick(item) }
                )
            }
        }
    }
}

@Composable
fun ProductContent(
    modifier: Modifier = Modifier,
    item: ProductState,
    onClick: () -> Unit,
) {
    val colorPurple500 = colorResource(ru.otus.common.ui.R.color.purple_500)
    val context = LocalContext.current

    val image = remember(item.image) {
        ImageRequest.Builder(context)
            .data(item.image)
            .placeholder(ru.otus.marketsample.R.drawable.cat)
            .crossfade(true)
            .build()
    }

    Card(
        modifier = modifier
            .clickable(onClick = onClick)
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = image,
                modifier = Modifier
                    .size(100.dp),
                contentDescription = "${item.name} Image",
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    modifier = Modifier
                        .padding(bottom = 8.dp),
                    text = item.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    modifier = Modifier
                        .padding(bottom = 8.dp),
                    text = stringResource(ru.otus.marketsample.R.string.price_with_arg, item.price),
                    style = MaterialTheme.typography.titleMedium,
                    color = colorPurple500
                )
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductListPreview() {
    val mockProducts = listOf(
        ProductState(
            id = "1",
            name = "Крутой товар",
            image = "",
            price = "1000",
            hasDiscount = false,
            discount = "",
            navigationDestination = ""
        ),
        ProductState(
            id = "2",
            name = "Еще более крутой товар",
            image = "",
            price = "2500",
            hasDiscount = true,
            discount = "10%",
            navigationDestination = ""
        )
    )
    val state = ProductsScreenState(
        isLoading = false,
        productListState = mockProducts
    )

    ProductListContent(
        state = state,
        onRefresh = {},
        onProductClick = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun ProductContentPreview() {
    ProductContent(
        item = ProductState(
            id = "1",
            name = "Пример товара",
            image = "",
            price = "500",
            hasDiscount = false,
            discount = "",
            navigationDestination = ""
        ),
        onClick = {}
    )
}
