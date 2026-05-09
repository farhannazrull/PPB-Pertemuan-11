package com.farhan.marketku

import android.app.Application
import com.farhan.marketku.data.MarketDatabase
import com.farhan.marketku.data.ProductRepository

class MarketKuApplication : Application() {

    val database by lazy { MarketDatabase.getDatabase(this) }
    val repository by lazy { ProductRepository(database.productDao()) }
}
