package com.nammavasra.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.nammavasra.R
import com.nammavasra.databinding.ItemTrendBinding
import com.nammavasra.models.Trend

class TrendAdapter(private val trends: List<Trend>) : RecyclerView.Adapter<TrendAdapter.TrendViewHolder>() {

    class TrendViewHolder(val binding: ItemTrendBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrendViewHolder {
        val binding = ItemTrendBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TrendViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TrendViewHolder, position: Int) {
        val trend = trends[position]
        holder.binding.apply {
            tvTrendTitle.text = trend.title
            tvTrendDescription.text = trend.description
            
            ivTrendImage.load(trend.imageUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background)
                error(android.R.drawable.ic_menu_report_image)
            }

            layoutPalette.removeAllViews()
            trend.colorPalette.forEach { hexColor ->
                val colorView = View(root.context).apply {
                    layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
                    setBackgroundColor(Color.parseColor(hexColor))
                }
                layoutPalette.addView(colorView)
            }
        }
    }

    override fun getItemCount() = trends.size
}