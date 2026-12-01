package com.marcromagueradam.cotxesitractors.llistatCotxes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.marcromagueradam.cotxesitractors.R
import com.marcromagueradam.cotxesitractors.data.VehicleItem

class CotxesAdapter(private val mList: List<VehicleItem>) :
    RecyclerView.Adapter<CotxesAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cardview_cotxe, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val vehicle = mList[position]
        holder.textViewMarca.text = vehicle.marca
        holder.textViewCombustible.text = vehicle.combustible
        holder.textViewAny.text = vehicle.any.toString()
        holder.textViewCavalls.text = vehicle.cavalls.toString()
    }

    override fun getItemCount(): Int = mList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewMarca: TextView = itemView.findViewById(R.id.textViewMarca)
        val textViewCavalls: TextView = itemView.findViewById(R.id.textViewCavalls)
        val textViewAny: TextView = itemView.findViewById(R.id.textViewAny)
        val textViewCombustible: TextView = itemView.findViewById(R.id.textViewCombustible)
    }
}