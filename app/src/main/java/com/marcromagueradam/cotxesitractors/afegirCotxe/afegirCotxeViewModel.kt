package com.marcromagueradam.cotxesitractors.afegirCotxe

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.marcromagueradam.cotxesitractors.Repositori
import com.marcromagueradam.cotxesitractors.data.Cotxe

class afegirCotxeViewModel:ViewModel() {

    //funció cridar repositori fegir cotxes
    fun nouCotxe(context: Context, any:Int, combustible:String, marca:String, cavalls:Int) {

        var cotxeVM=Cotxe(any,combustible,marca,cavalls)
        Repositori.inserirCotxe(context,cotxeVM)
    }
}