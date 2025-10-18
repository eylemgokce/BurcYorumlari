package com.eylemgokce.burcyorumlari

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.eylemgokce.burcyorumlari.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var burclar: ArrayList<BurcAdi>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        burclar = ArrayList<BurcAdi>()

        val akrep = BurcAdi("AKREP"," (24 Ekim -22 Kasım)\n" +
                "\n" +
                "Yönetici Gezegeni: Mars ve Pluto\n" +
                "Grup: Sabit\n" +
                "Elementi: Su\n" +
                "Renk: Koyu kırmızı, bordo\n" +
                "Pozitif kaliteleri: Kendini dönüştürebileme gücü, derin kavrayış, sezgi gücü, dayanıklı ve kararlı, başkalarını etkileme gücü.\n" +
                "Olumsuz ve zayıf yanları: Kıskançlık, sahiplenicilik, kincilik, kuşkuculuk, güce düşkünlük.\n" +
                "Enerji Merkezi: 7. çakra Sahasrara " , R.drawable.akrep)
        val aslan = BurcAdi("ASLAN","(24 Temmuz - 23 Ağustos)\n" +
                "\n" +
                "Yönetici Gezegeni: Güneş\n" +
                "Grup: Sabit\n" +
                "Elementi: ateş\n" +
                "Renk: Altın sarısı\n" +
                "Pozitif kaliteleri: Yüce gönüllü, geniş düşünceli, cömert, kendine güvenen, ilham veren, artistik.\n" +
                "Olumsuz ve zayıf yanları: Egoist, hoşgörüsüz, kibirli,\n" +
                "Enerji Merkezi: 6. çakra Agnya",R.drawable.aslan)
        val balik = BurcAdi("BALIK","(19 Şubat - 20 Mart)\n" +
                "\n" +
                "Yönetici Gezegeni: Jüpiter ve Neptün\n" +
                "Grup: Değişken\n" +
                "Elementi: Su\n" +
                "Renk: Deniz yeşili\n" +
                "Pozitif kaliteleri: Duyarlı, merhametli, hayal gücü kuvvetli, sanatsal ilham ve yaratıcılık sahibi,iyi kalpli, güçlü inanç sahibi.\n" +
                "Olumsuz ve zayıf yanları: İradesiz, kararsız, özgüveni düşük. Aşırı hayalperest, gerçeklerden kaçan ve kendine acıyan.\n" +
                "Enerji Merkezi: 3. çakra Nabhi ve 6.çakra Agnya",R.drawable.balik)
        val basak = BurcAdi("BASAK","(24 Ağustos – 24 Eylül)\n" +
                "\n" +
                "Yönetici Gezegeni: Merkür\n" +
                "Grup: Değişken\n" +
                "Elementi: Toprak\n" +
                "Renk: Mavi, Yeşil tonları\n" +
                "Pozitif kaliteleri: Cesur, samimi, enerjik, özgürlüğüne çok düşkün, spontane, maceracı ve girişken, başkalarına heves veren kişilik, çocuksu heyecan\n" +
                "Olumsuz ve zayıf yanları: acelecilik, egoizm, her şeyi hemen anında istemek ve hemen tepki vermek.\n" +
                "Enerji Merkezi: 2. çakra Svadistan.",R.drawable.basak)
        val boga = BurcAdi("BOGA","(20 Nisan - 20 Mayıs)\n" +
                "\n" +
                "Yönetici Gezegeni: Venüs\n" +
                "Grup: Sabit\n" +
                "Elementi: Toprak\n" +
                "Renk: Yeşil, Toprak renkleri\n" +
                "Pozitif kaliteleri: Arkadaş canlısı, dayanma gücü yüksek, iradeli, estetik zevkleri gelişmiş, sezgileri güçlü, sabırlı.\n" +
                "Olumsuz ve zayıf yanları: İnatçı, zevk düşkünü, tembel, açgözlülük, esneklikten yoksunluk, aşırı sahiplenicilik.\n" +
                "Enerji Merkezi: Kalp çakra", R.drawable.boga)
        val ikizler = BurcAdi("İKİZLER","(21 Mayıs - 21 Haziran)\n" +
                "\n" +
                "Yönetici Gezegeni: Merkür\n" +
                "Grubu: Değişken\n" +
                "Elementi: Hava\n" +
                "Rengi: Sarı\n" +
                "Enerji Merkezi: 2. çakra Svadistan\n" +
                "Pozitif kaliteleri: Entellektüel, mantıklı, çabuk kavrayan, yazı yazmaya ve iletişime yetenekli, konuşkan , eğlenceli, bilgi dolu.\n" +
                "Olumsuz ve zayıf yanları: Değişken, kararsız, ikiyüzlü, yüzeysel, maymun iştahlı, duygusal olarak yetersiz, dedikodu, eleştirici.", R.drawable.ikizler)
        val koc = BurcAdi("KOÇ","(21 Mart – 19 Nisan)\n" +
                "\n" +
                "Yönetici Gezegeni: Mars\n" +
                "Grup: Öncü\n" +
                "Elementi: ateş\n" +
                "Renk: Kırmızı\n" +
                "Pozitif kaliteleri: Cesur, samimi, enerjik, özgürlüğüne çok düşkün, spontane, maceracı ve girişken, başkalarına heves veren kişilik, çocuksu heyecan\n" +
                "Olumsuz ve zayıf yanları: acelecilik, egoizm, her şeyi hemen anında istemek ve hemen tepki vermek.\n" +
                "Enerji Merkezi: Kök Çakra, Muladhara", R.drawable.koc)
        val kova = BurcAdi("KOVA","(21 Ocak - 19 Şubat)\n" +
                "\n" +
                "Yönetici Gezegeni: Satürn ve Uranüs\n" +
                "Grup: Sabit\n" +
                "Elementi: Hava\n" +
                "Renk: Turkuaz\n" +
                "Pozitif kaliteleri: Hümanist, ileri görüşlü, yenilikçi, objektif, akılcı ve bilimsel, sosyalleşmelte yetenekli.\n" +
                "Olumsuz ve zayıf yanları: Geleneklere karşı gelen, farklı olmaya çalışan, huzursuz ve asi.\n" +
                "Enerji Merkezi: 5. Çakra Vişhuddi", R.drawable.kova)
        val oglak = BurcAdi("OĞLAK","(22 Aralık – 22 Ocak)\n" +
                "\n" +
                "Yönetici Gezegeni: Satürn\n" +
                "Grup: Öncü\n" +
                "Elementi: Toprak\n" +
                "Renk: Kahverengi, koyu gri\n" +
                "Pozitif kaliteleri: Zorluklara dayanan, güvenilir, sabırlı, kararlı, düzenli\n" +
                "Olumsuz ve zayıf yanları: İnatçılık, kötümser, cimri, materyalist, mevki düşkünü.\n" +
                "Enerji Merkezi: 5. çakra Vişhudi\n" +
                "\n" , R.drawable.oglak)
        val terazi = BurcAdi("TERAZİ","(24 Eylül - 23 Ekim)\n" +
                "\n" +
                "Yönetici Gezegeni: Venüs\n" +
                "Grup: Öncü\n" +
                "Elementi: Hava\n" +
                "Renk: Pastel renkler\n" +
                "Pozitif kaliteleri: Cesur, samimi, enerjik, özgürlüğüne çok düşkün, spontane, maceracı ve girişken, başkalarına heves veren kişilik, çocuksu heyecan\n" +
                "Olumsuz ve zayıf yanları: Acelecilik, egoizm, her şeyi hemen anında istemek ve hemen tepki vermek.\n" +
                "Enerji Merkezi: Kalp çakra.", R.drawable.terazi)
        val yay = BurcAdi("YAY","(23 Kasım - 21 Aralık)\n" +
                "\n" +
                "Yönetici Gezegeni: Jüpiter\n" +
                "Grup: Değişken\n" +
                "Elementi: ateş\n" +
                "Renk: Turkuaz, mor\n" +
                "Pozitif kaliteleri: Yeniliğe açık, hoşgörülü, cömert, felsefi, iyimser, inançlı, özgürlüğe düşkün ve coşkulu.\n" +
                "Olumsuz ve zayıf yanları: Dogmatik, fanatik, patavatsız ve abartıya açık.\n" +
                "Enerji Merkezi: 3. çakra Nabhi", R.drawable.yay)
        val yengec = BurcAdi("YENGEÇ","(22 Haziran - 22 Temmuz)\n" +
                "\n" +
                "Yönetici Gezegeni: Ay\n" +
                "Grup: Öncü\n" +
                "Elementi: Su\n" +
                "Renk: Gümüş rengi, gri\n" +
                "Pozitif kaliteleri: Empatik, gelişmiş annelik duygusu, koruyucu, fedakar ve başkalarının ihtiyaçlarına duyarlı, güçlü sezgi yeteneği\n" +
                "Olumsuz ve zayıf yanları: Aşırı duygusallık, alıngan, değişken ve endişelenen, huzursuz.", R.drawable.yengec)


        burclar.add(akrep)
        burclar.add(aslan)
        burclar.add(balik)
        burclar.add(basak)
        burclar.add(boga)
        burclar.add(ikizler)
        burclar.add(koc)
        burclar.add(kova)
        burclar.add(oglak)
        burclar.add(terazi)
        burclar.add(yay)
        burclar.add(yengec)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        val burcAdapter = burclarAdapter(burclar)
        binding.recyclerView.adapter = burcAdapter



    }
}