
package com.example.flowershopmanagementapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.RecyclerView
import com.example.flowershopmanagementapplication.adapter.ProductAdapter // Import the new adapter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProductManagementActivity : AppCompatActivity() {

    // Initialize the ViewModel using the Factory pattern
    private val productViewModel: ProductViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = ProductRepository(database.productDao())
        ProductViewModelFactory(repository)
    }

    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_management)

        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view_products)
        val btnAddProduct = findViewById<Button>(R.id.btn_add_product)

        // 1. Initialize Adapter with click handlers for Edit and Delete
        productAdapter = ProductAdapter(
            onEditClick = { product -> showAddEditDialog(product) },
            onDeleteClick = { product -> confirmAndDeleteProduct(product) }
        )

        recyclerView.adapter = productAdapter
        // Add a line separator for better visibility
        recyclerView.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))

        // 2. Button to add a new product (opens the dialog in ADD mode)
        btnAddProduct.setOnClickListener {
            // Passing null indicates that a new product should be created
            showAddEditDialog(null)
        }

        // 3. Observe the list of products (Flow<List<Product>>)
        lifecycleScope.launch {
            productViewModel.allProducts.collectLatest { products ->
                // This line updates the RecyclerView with the latest data from the Room database
                productAdapter.submitList(products)
            }
        }

        // 4. Observe the status of add/update/delete operations
        lifecycleScope.launch {
            productViewModel.operationStatus.collectLatest { status ->
                status?.let {
                    Toast.makeText(this@ProductManagementActivity, it, Toast.LENGTH_LONG).show()
                    // Clear the status after showing the message to prevent re-display
                    productViewModel.clearStatus()
                }
            }
        }
    }

    /**
     * Shows the AddEditProductDialogFragment.
     * @param product The product to edit, or null to create a new product.
     */
    private fun showAddEditDialog(product: Product?) {
        AddEditProductDialogFragment(productViewModel, product)
            .show(supportFragmentManager, "AddEditProductDialog")
    }

    /**
     * Handles the deletion confirmation and operation.
     */
    private fun confirmAndDeleteProduct(product: Product) {
        // In a production app, you would show a confirmation dialog here
        // (e.g., "Are you sure you want to delete X?").

        // For now, we perform the deletion immediately:
        productViewModel.deleteProduct(product.productId)
    }
}