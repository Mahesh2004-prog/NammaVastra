package com.nammavasra.adapters

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.nammavasra.R
import com.nammavasra.databinding.ItemSareeBinding
import com.nammavasra.models.Saree

class SareeAdapter(
    private var sarees: MutableList<Saree>,
    private val onDeleteClick: (Saree, Int) -> Unit
) : RecyclerView.Adapter<SareeAdapter.SareeViewHolder>() {

    class SareeViewHolder(val binding: ItemSareeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SareeViewHolder {
        val binding = ItemSareeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SareeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SareeViewHolder, position: Int) {
        val saree = sarees[position]
        val context = holder.itemView.context
        
        holder.binding.apply {
            tvSareeName.text = saree.name
            tvSareePrice.text = context.getString(R.string.price_format, saree.price)
            tvWeaverName.text = saree.weaverName
            tvLocation.text = saree.location
            
            ivSareeImage.load(saree.imageUrl) {
                crossfade(true)
                placeholder(R.color.white)
                error(android.R.drawable.ic_menu_report_image)
            }

            ivWeaverAvatar.load("https://i.pravatar.cc/150?u=${saree.weaverName}") {
                transformations(CircleCropTransformation())
            }

            // Fix: Use the weaver's specific phone number
            btnInquire.setOnClickListener {
                val message = "Hi ${saree.weaverName}, I'm interested in the ${saree.name} saree priced at ₹${saree.price}."
                val url = "https://api.whatsapp.com/send?phone=${saree.weaverPhone}&text=${Uri.encode(message)}"
                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    context.startActivity(intent)
                } catch (e: Exception) {
                    Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
                }
            }

            ivDelete.setOnClickListener {
                onDeleteClick(saree, holder.adapterPosition)
            }

            ivLike.setOnClickListener {
                it.isSelected = !it.isSelected
                val icon = if (it.isSelected) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
                ivLike.setImageResource(icon)
            }

            ivShare.setOnClickListener {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Check out this beautiful ${saree.name} by ${saree.weaverName} on NammaVastra!")
                }
                context.startActivity(Intent.createChooser(shareIntent, "Share Saree"))
            }
            
            btnFollow.setOnClickListener {
                btnFollow.text = if (btnFollow.text == "Follow") "Following" else "Follow"
            }
        }
    }

    override fun getItemCount() = sarees.size

    fun updateList(newList: List<Saree>) {
        sarees = newList.toMutableList()
        notifyDataSetChanged()
    }
    
    fun removeItem(position: Int) {
        if (position >= 0 && position < sarees.size) {
            sarees.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}