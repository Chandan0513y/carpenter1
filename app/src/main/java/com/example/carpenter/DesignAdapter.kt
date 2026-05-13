package com.example.carpenter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class DesignAdapter(
    private val context: Context,
    private val list: List<DesignItem>
) : RecyclerView.Adapter<DesignAdapter.ViewHolder>() {

    private val favoriteManager = FavoriteManager(context)

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.itemImage)
        val name: TextView = view.findViewById(R.id.itemName)
        val price: TextView = view.findViewById(R.id.itemPrice)
        val wood: TextView = view.findViewById(R.id.itemWoodReq)
        val card: CardView = view.findViewById(R.id.itemCard)
        val favoriteBtn: ImageView = view.findViewById(R.id.favoriteBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_design, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        // Load the saved favorite state using the item's name
        item.isFavorite = favoriteManager.isFavorite(item.name)

        holder.image.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = item.price
        holder.wood.text = "Needs: ${item.woodNeeded}"

        // Set initial icon state
        updateFavoriteIcon(holder.favoriteBtn, item.isFavorite)

        holder.favoriteBtn.setOnClickListener {
            // Toggle state in persistent storage
            val newState = favoriteManager.toggleFavorite(item.name)
            item.isFavorite = newState
            updateFavoriteIcon(holder.favoriteBtn, newState)
            
            val msg = if (newState) "${item.name} added to favorites" else "Removed from favorites"
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }

        holder.card.setOnClickListener {
            val intent = Intent(context, EstimatorActivity::class.java)
            intent.putExtra("image", item.image)
            intent.putExtra("name", item.name)
            intent.putExtra("woodNeeded", item.woodNeeded)
            context.startActivity(intent)
        }
    }

    private fun updateFavoriteIcon(imageView: ImageView, isFavorite: Boolean) {
        if (isFavorite) {
            imageView.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            imageView.setImageResource(android.R.drawable.btn_star_big_off)
        }
    }

    override fun getItemCount(): Int = list.size
}