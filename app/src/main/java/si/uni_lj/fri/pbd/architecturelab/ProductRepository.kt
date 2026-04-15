package si.uni_lj.fri.pbd.architecturelab

import androidx.lifecycle.LiveData


class ProductRepository(private val productDao: ProductDao) {
    val allProducts: LiveData<List<Product>> = productDao.getAllProducts()

    // TODO: Add a static reference to the database

    suspend fun insertProduct(newproduct: Product) {
        // TODO: run query to insert a product on the executor

    }

    suspend fun deleteProduct(name: String) {
        // TODO: run query to delete a product on the executor

    }

    suspend fun findProduct(name: String): List<Product> {
        // TODO: run query on the executor, postValue to searchResults

    }

    // TODO: add a companion object

}