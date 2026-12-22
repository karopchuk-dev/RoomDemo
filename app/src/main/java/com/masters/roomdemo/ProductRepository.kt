package com.masters.roomdemo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductRepository(
    private val productDao: ProductDao,
    private val coroutineScope: CoroutineScope
) {

    val allProducts: LiveData<List<Product>> =
        productDao.getAllProducts()

    private val _searchResults =
        MutableLiveData<List<Product>>(emptyList())

    val searchResults: LiveData<List<Product>> =
        _searchResults

    fun insertProduct(product: Product) {
        coroutineScope.launch(Dispatchers.IO) {
            productDao.insertProduct(product)
        }
    }

    fun deleteProduct(name: String) {
        coroutineScope.launch(Dispatchers.IO) {
            productDao.deleteProduct(name)
        }
    }

    fun findProduct(name: String) {
        coroutineScope.launch(Dispatchers.Main) {
            _searchResults.value = withContext(Dispatchers.IO) {
                productDao.findProduct(name)
            }
        }
    }
}