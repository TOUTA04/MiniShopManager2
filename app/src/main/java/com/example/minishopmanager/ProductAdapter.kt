package com.example.minishopmanager

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

/** Adaptateur personnalisé : image + nom + prix pour chaque produit. */
class ProductAdapter(
    private val context: Context,
    private var items: List<Product>
) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = position.toLong()

    fun update(newItems: List<Product>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_product, parent, false)

        val product = items[position]
        view.findViewById<ImageView>(R.id.imgProduct).setImageResource(product.imageRes)
        view.findViewById<TextView>(R.id.tvProductName).text = product.nom
        view.findViewById<TextView>(R.id.tvProductPrice).text =
            context.getString(R.string.prix, product.prix)
        return view
    }
}
