package ru.otus.marketsample

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import ru.otus.marketsample.products.feature.ProductListViewModelFactory
import ru.otus.marketsample.products.feature.di.DaggerProductListComponent
import ru.otus.marketsample.promo.feature.PromoListViewModelFactory
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var productListViewModelFactory: ProductListViewModelFactory

    @Inject
    lateinit var promoListViewModelFactory: PromoListViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {

        val appComponent = (applicationContext as MarketSampleApp).appComponent

        DaggerProductListComponent.factory()
            .create(appComponent)
            .inject(this)

        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(productListViewModelFactory, promoListViewModelFactory)
        }
    }
}