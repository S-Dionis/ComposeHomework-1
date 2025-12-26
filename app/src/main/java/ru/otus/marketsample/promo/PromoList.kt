package ru.otus.marketsample.promo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.otus.marketsample.promo.feature.PromoListViewModel
import ru.otus.marketsample.promo.feature.PromoListViewModelFactory
import ru.otus.marketsample.promo.feature.PromoScreenState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import coil.request.ImageRequest
import ru.otus.marketsample.promo.feature.PromoState


@Composable
fun PromoList(
    modifier: Modifier = Modifier,
    promoListViewModelFactory: PromoListViewModelFactory,
) {
    val viewModel: PromoListViewModel = viewModel(factory = promoListViewModelFactory)
    val promoState: PromoScreenState by viewModel.state.collectAsState()

    PromoListContent(promoState, modifier)
}

@Composable
fun PromoListContent(
    promoState: PromoScreenState,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = promoState.promoListState) { promo: PromoState ->
            PromoContent(promo)
        }
    }
}

@Composable
fun PromoContent(
    promo: PromoState,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    val image = remember(promo.image) {
        ImageRequest.Builder(context)
            .data(promo.image)
            .placeholder(ru.otus.marketsample.R.drawable.cat)
            .crossfade(true)
            .build()
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            AsyncImage(
                model = image,
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth(),
                contentDescription = "${promo.name} Image",
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .padding(12.dp)
            ) {
                Text(
                    modifier = Modifier
                        .padding(bottom = 8.dp),
                    text = promo.name,
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    modifier = Modifier
                        .padding(bottom = 8.dp),
                    text = promo.description,
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall
                )
            }

        }
    }
}

@Preview(showBackground = true, name = "Promo List Content")
@Composable
private fun PromoListContentPreview() {
    val mockPromos = listOf(
        PromoState(
            id = "1",
            name = "Скидка на корм для котиков",
            image = "",
            description = "Супер корм, который не только придаст сил вашему котенку, но также научит его основам пилотирования спейс шатлов и игрушечных экскаваторов"
        ),
        PromoState(
            id = "2",
            name = "Акция: 2+1 на игрушки",
            image = "",
            description = "Купи 2 игрушки по цене трех и получи еще одну в подарок"
        ),
        PromoState(
            id = "3",
            name = "Распродажа лежанок",
            image = "",
            description = "Лежать или не лежать, вот в чем вопрос? Где если не у нас купить лежанку для высокоинтеллектуального лежания?"
        )
    )

    val previewState = PromoScreenState(
        isLoading = false,
        promoListState = mockPromos,
        hasError = false
    )

    PromoListContent(
        promoState = previewState
    )

}

@Preview(showBackground = true, name = "Single Promo Item")
@Composable
private fun PromoContentPreview() {
    val singlePromo = PromoState(
        id = "1",
        name = "Супер Акция!",
        image = "",
        description = "Плати деньги и не получай ничего взамен! Выгодно? Не то слово!"
    )

    PromoContent(
        promo = singlePromo,
        modifier = Modifier.padding(8.dp)
    )

}