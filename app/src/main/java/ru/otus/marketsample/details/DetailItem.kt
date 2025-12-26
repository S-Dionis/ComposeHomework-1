package ru.otus.marketsample.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import ru.otus.common.di.findDependencies
import ru.otus.marketsample.MarketSampleApp
import ru.otus.marketsample.Product
import ru.otus.marketsample.R
import ru.otus.marketsample.details.feature.DetailsScreenState
import ru.otus.marketsample.details.feature.DetailsState
import ru.otus.marketsample.details.feature.DetailsViewModel
import ru.otus.marketsample.details.feature.di.DaggerDetailsComponent
import ru.otus.marketsample.details.feature.di.DetailsComponentDependencies
import ru.otus.marketsample.products.feature.ProductListViewModel
import ru.otus.marketsample.products.feature.ProductsScreenState

@Composable
fun DetailItem(
    product: Product
) {

    val context = LocalContext.current

    val factory = remember(product.id) {
        val dependencies = (context.applicationContext as? DetailsComponentDependencies)
            ?: (context.applicationContext as MarketSampleApp).appComponent as DetailsComponentDependencies

        DaggerDetailsComponent.factory()
            .create(
                dependencies = dependencies,
                productId = product.id
            )
            .getViewModelFactory()
    }

    val viewModel: DetailsViewModel = viewModel(factory = factory)

    val state by viewModel.state.collectAsState()

    DetailItemContent(
        state = state.detailsState,
        onClick = { }
    )
}

@Composable
fun DetailItemContent(
    state: DetailsState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val colorPurple200 = colorResource(ru.otus.common.ui.R.color.purple_200)
    val colorPurple500 = colorResource(ru.otus.common.ui.R.color.purple_500)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(state.image)
                    .placeholder(R.drawable.cat)
                    .crossfade(true)
                    .build(),
                modifier = Modifier
                    .height(300.dp)
                    .fillMaxWidth(),
                contentDescription = "${state.name} Image",
                contentScale = ContentScale.Crop
            )
            Text(
                modifier = Modifier.padding(14.dp),
                text = state.name,
                style = MaterialTheme.typography.titleMedium
            )
            if (state.hasDiscount) {
            DiscountText(
                text = state.discount,
                gradientColors = listOf(colorPurple200, colorPurple500),
                modifier = Modifier
                    .padding(14.dp)
                    .align(Alignment.End)
            )
                }
            Text(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(14.dp),
                text = stringResource(R.string.price_with_arg, state.price),
                style = MaterialTheme.typography.titleMedium,
                color = colorPurple500
            )
            Button(
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(14.dp),
                onClick = onClick,
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors().copy(
                    containerColor = colorPurple500
                )
            ) {
                Text(
                    text = stringResource(R.string.add_to_cart),
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}


@Composable
fun DiscountText(
    text: String,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(
                brush = Brush.linearGradient(
                    colors = gradientColors,
                    start = Offset.Zero,
                    end = Offset.Infinite
                ),
                shape = RoundedCornerShape(
                    topStart = 40.dp,
                    topEnd = 20.dp,
                    bottomStart = 40.dp,
                    bottomEnd = 40.dp
                )
            )
            .border(
                width = 2.dp,
                color = Color.White,
                shape = RoundedCornerShape(
                    topStart = 40.dp,
                    topEnd = 20.dp,
                    bottomStart = 40.dp,
                    bottomEnd = 40.dp
                )
            )
    ) {
        Text(
            text = text,
            color = Color.White,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .padding(6.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetailItemPreview() {
    MaterialTheme {
        val sampleState = DetailsState(
            id = "1",
            name = "Sample Product",
            image = "",
            price = "100.00",
            hasDiscount = true,
            discount = "80.00"
        )
        DetailItemContent(
            state = sampleState,
            onClick = { },
            modifier = Modifier.padding(10.dp)
        )
    }
}
