package com.marcromagueradam.cotxesitractors.afegirCotxe

import android.content.Context
import androidx.lifecycle.ViewModel
import com.marcromagueradam.cotxesitractors.Repositori
import com.marcromagueradam.cotxesitractors.data.Cotxe
import com.marcromagueradam.cotxesitractors.data.Tractor

class afegirCotxeViewModel : ViewModel() {

    // Si esTractor és true s'insereix a la taula Tractor, sinó a la taula Car
    fun nouVehicle(
        context: Context,
        any: Int,
        combustible: String,
        marca: String,
        cavalls: Int,
        esTractor: Boolean
    ) {
        if (esTractor) {
            Repositori.inserirTractor(context, Tractor(any, combustible, marca, cavalls))
        } else {
            Repositori.inserirCotxe(context, Cotxe(any, combustible, marca, cavalls))
        }
    }
}