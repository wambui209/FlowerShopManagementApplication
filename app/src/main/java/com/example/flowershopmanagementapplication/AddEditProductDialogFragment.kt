package com.example.flowershopmanagementapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.google.android.material.textfield.TextInputEditText

class AddEditProductDialogFragment(
    private val viewModel: ProductViewModel,
    private val productToEdit: Product? = null
) : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_add_edit_product, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title: TextView = view.findViewById(R.id.dialog_title)
        val etName: TextInputEditText = view.findViewById(R.id.et_name)
        val etDescription: TextInputEditText = view.findViewById(R.id.et_description)
        val etPrice: TextInputEditText = view.findViewById(R.id.et_price)
        val etQuantity: TextInputEditText = view.findViewById(R.id.et_quantity)
        val btnSave: Button = view.findViewById(R.id.btn_save_product)

        // Check if we are editing an existing product
        if (productToEdit != null) {
            title.text = "Edit Product"
            etName.setText(productToEdit.name)
            etDescription.setText(productToEdit.description)
            etPrice.setText(productToEdit.price.toString())
            etQuantity.setText(productToEdit.quantity)
            btnSave.text = "Update Product"
        } else {
            title.text = "Add New Product"
            btnSave.text = "Save Product"
        }

        btnSave.setOnClickListener {
            saveProduct(etName, etDescription, etPrice, etQuantity)
        }
    }

    private fun saveProduct(
        etName: TextInputEditText,
        etDescription: TextInputEditText,
        etPrice: TextInputEditText,
        etQuantity: TextInputEditText
    ) {
        val name = etName.text.toString().trim()
        val description = etDescription.text.toString().trim()
        val priceText = etPrice.text.toString().trim()
        val quantity = etQuantity.text.toString().trim()

        if (name.isBlank() || priceText.isBlank() || quantity.isBlank()) {
            // Handle error (e.g., show a Toast or set error on TextInputLayout)
            return
        }

        val price = priceText.toDoubleOrNull()
        if (price == null || price <= 0) {
            // Handle invalid price error
            return
        }

        if (productToEdit == null) {
            // Add New Product
            viewModel.addProduct(name, description, quantity, price)
        } else {
            // Update Existing Product
            val updatedProduct = productToEdit.copy(
                name = name,
                description = description,
                price = price,
                quantity = quantity,
                // Image field is kept simple for now
            )
            viewModel.updateProduct(updatedProduct)
        }

        dismiss() // Close the dialog
    }
}