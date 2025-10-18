package com.eylemgokce.burcyorumlari

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.eylemgokce.burcyorumlari.databinding.ActivityDetaylarBinding
import com.eylemgokce.burcyorumlari.databinding.ActivityMainBinding

class Detaylar : AppCompatActivity() {

    private lateinit var binding: ActivityDetaylarBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetaylarBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intent = intent

        val secilenBurc = intent.getSerializableExtra("burclar") as BurcAdi

        binding.textBurcAdi.text = secilenBurc.isim
        binding.textBurcAciklama.text = secilenBurc.aciklama
        binding.imageView.setImageResource(secilenBurc.resim)




    }
}