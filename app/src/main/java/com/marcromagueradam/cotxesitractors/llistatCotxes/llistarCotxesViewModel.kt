package com.marcromagueradam.cotxesitractors.llistatCotxes

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import com.marcromagueradam.cotxesitractors.Repositori
import com.marcromagueradam.cotxesitractors.data.VehicleItem

class llistarCotxesViewModel : ViewModel() {

    // Recorda què havia triat l'usuari (cotxes o tractors)
    var mostraTractors: Boolean = false

    private val _llistat = MediatorLiveData<List<VehicleItem>>()
    val llistat: LiveData<List<VehicleItem>>
        get() = _llistat

    private var fontActual: LiveData<List<VehicleItem>>? = null

    // funció obtenir cotxes o tractors segons l'opció triada
    fun llistar(context: Context, tractors: Boolean) {
        mostraTractors = tractors

        // traiem la font anterior per no barrejar cotxes i tractors
        fontActual?.let { _llistat.removeSource(it) }

        val font: LiveData<List<VehicleItem>> = if (tractors) {
            Repositori.obtenirTractors(context).map { llista ->
                llista.map { VehicleItem(it.marca, it.combustible, it.any, it.cavalls) }
            }
        } else {
            Repositori.obtenirCotxes(context).map { llista ->
                llista.map { VehicleItem(it.marca, it.combustible, it.any, it.cavalls) }
            }
        }

        fontActual = font
        _llistat.addSource(font) { _llistat.value = it }
    }
}