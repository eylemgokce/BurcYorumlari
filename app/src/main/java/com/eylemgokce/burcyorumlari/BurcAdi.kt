package com.eylemgokce.burcyorumlari


import android.os.Parcelable
import java.io.Serializable


data class BurcAdi(val isim : String , val aciklama : String , val resim : Int) : Serializable{
}
