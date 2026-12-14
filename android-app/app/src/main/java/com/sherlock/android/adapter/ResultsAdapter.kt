package com.sherlock.android.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.sherlock.android.R
import com.sherlock.android.model.CheckResult
import com.sherlock.android.model.ResultStatus

class ResultsAdapter : RecyclerView.Adapter<ResultsAdapter.ResultViewHolder>() {

    private val all = mutableListOf<CheckResult>()
    private val visible = mutableListOf<CheckResult>()
    private var foundOnly = false

    fun addResult(result: CheckResult) {
        all.add(result)
        if (!foundOnly || result.status == ResultStatus.FOUND) {
            visible.add(result)
            notifyDataSetChanged()
        }
    }

    fun setFoundOnly(enabled: Boolean) {
        foundOnly = enabled
        visible.clear()
        visible.addAll(if (enabled) all.filter { it.status == ResultStatus.FOUND } else all)
        notifyDataSetChanged()
    }

    fun clear() {
        all.clear()
        visible.clear()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_result, parent, false)
        return ResultViewHolder(view)
    }

    override fun onBindViewHolder(holder: ResultViewHolder, position: Int) {
        holder.bind(visible[position])
    }

    override fun getItemCount() = visible.size

    class ResultViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val card: CardView = itemView.findViewById(R.id.cardResult)
        private val tvSiteName: TextView = itemView.findViewById(R.id.tvSiteName)
        private val tvUrl: TextView = itemView.findViewById(R.id.tvUrl)
        private val chipStatus: Chip = itemView.findViewById(R.id.chipStatus)
        private val chipDanish: Chip = itemView.findViewById(R.id.chipDanish)

        fun bind(result: CheckResult) {
            tvSiteName.text = result.siteName
            tvUrl.text = result.url

            when (result.status) {
                ResultStatus.FOUND -> {
                    chipStatus.text = "FOUND"
                    chipStatus.setChipBackgroundColorResource(com.google.android.material.R.color.design_default_color_secondary)
                    card.setCardBackgroundColor(itemView.context.getColor(R.color.found_background))
                    card.setOnClickListener {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(result.url))
                        try { itemView.context.startActivity(intent) }
                        catch (_: android.content.ActivityNotFoundException) {
                            android.widget.Toast.makeText(itemView.context, "Ingen browser tilgængelig", android.widget.Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                ResultStatus.NOT_FOUND -> {
                    chipStatus.text = "NOT FOUND"
                    chipStatus.chipBackgroundColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.LTGRAY)
                    card.setCardBackgroundColor(itemView.context.getColor(android.R.color.white))
                    card.setOnClickListener(null)
                }
                ResultStatus.ERROR -> {
                    chipStatus.text = "ERROR"
                    chipStatus.setChipBackgroundColorResource(com.google.android.material.R.color.design_default_color_error)
                    card.setCardBackgroundColor(itemView.context.getColor(android.R.color.white))
                    card.setOnClickListener(null)
                }
            }

            chipDanish.visibility = if (result.isDanishDating) View.VISIBLE else View.GONE
        }
    }
}
