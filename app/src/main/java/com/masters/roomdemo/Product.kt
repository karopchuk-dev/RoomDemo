package com.masters.roomdemo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "products")
class Product {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "productId")
    var id: Int = 0

    @ColumnInfo(name = "productName")
    var productName: String = ""

    var quantity: Int = 0

    constructor()

    @Ignore
    constructor(productName: String, quantity: Int) {
        this.productName = productName
        this.quantity = quantity
    }
}