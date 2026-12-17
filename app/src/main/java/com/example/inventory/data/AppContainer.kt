package com.example.inventory.data

import ItemsRepository
import OfflineItemsRepository
import android.content.Context

interface AppContainer {
    val itemsRepository: ItemsRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(InventoryDatabase.getDataBase(context).itemDao())
    }
}
