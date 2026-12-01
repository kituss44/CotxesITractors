package com.marcromagueradam.cotxesitractors

import android.content.Context
import androidx.lifecycle.LiveData
import com.marcromagueradam.cotxesitractors.data.Cotxe
import com.marcromagueradam.cotxesitractors.data.Tractor
import com.marcromagueradam.cotxesitractors.data.dataBase
import kotlin.concurrent.thread

object Repositori {

    // Room no deixa inserir al fil principal, per això usem un fil apart
    fun inserirCotxe(context: Context, cotxe: Cotxe) {
        thread {
            dataBase.getDatabase(context).cotxeDao().afegirCotxe(cotxe)
        }
    }

    fun inserirTractor(context: Context, tractor: Tractor) {
        thread {
            dataBase.getDatabase(context).tractorDao().afegirTractor(tractor)
        }
    }

    // El LiveData ja s'executa en segon pla, no cal fil
    fun obtenirCotxes(context: Context): LiveData<List<Cotxe>> {
        return dataBase.getDatabase(context).cotxeDao().obtenirCotxes()
    }

    fun obtenirTractors(context: Context): LiveData<List<Tractor>> {
        return dataBase.getDatabase(context).tractorDao().obtenirTractors()
    }
}