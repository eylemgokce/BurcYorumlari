package com.eylemgokce.burcyorumlari

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.eylemgokce.burcyorumlari.databinding.RecyclerSatirBinding


class burclarAdapter(val burclarListe : ArrayList<BurcAdi>) : RecyclerView.Adapter<burclarAdapter.burclarHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): burclarHolder {    //layout ile bağlama işlemi yapılır
        val binding = RecyclerSatirBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return burclarHolder(binding)
    }

    override fun onBindViewHolder(   //bağlandıktan sonra ne olacak
        holder: burclarHolder,
        position: Int
    ) {
        holder.binding.rvTextView.text = burclarListe.get(position).isim

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, Detaylar::class.java)
            intent.putExtra("burclar",burclarListe.get(position))
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {    //kaç tane oluşturulacak
        return burclarListe.size
    }

    class burclarHolder(val binding : RecyclerSatirBinding) : RecyclerView.ViewHolder(binding.root){

    }

}


