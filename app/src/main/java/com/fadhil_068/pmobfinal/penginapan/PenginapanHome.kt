package com.fadhil_068.pmobfinal.penginapan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.fadhil_068.pmobfinal.DetailPenginapanActivity
import com.fadhil_068.pmobfinal.Penginapan
import com.fadhil_068.pmobfinal.PenginapanAdapter
import com.fadhil_068.pmobfinal.R
import com.fadhil_068.pmobfinal.databinding.PenginapanHomeBinding

class PenginapanHome : Fragment() {

    private var _binding: PenginapanHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = PenginapanHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvPenginapan.layoutManager = GridLayoutManager(requireContext(), 2)

        val famousPenginapanList = listOf(
            Penginapan(
                id = "1",
                nama = "The Phoenix Hotel Yogyakarta - MGallery",
                alamat = "Jl. Jenderal Sudirman No.9, Gowongan, Yogyakarta",
                latitude = -7.782335689575738, 110.3685870662661,
                harga = "1500000",
                jenis = "Hotel Bintang 5",
                fasilitas = listOf(
                    "Kolam Renang",
                    "Spa", "Restoran",
                    "WiFi Gratis",
                    "Gym",
                    "Bar"),
                deskripsi = "Hotel heritage bergaya kolonial Belanda yang dibangun tahun 1918. Lokasi sangat strategis di pusat kota, dekat Malioboro dan Keraton Yogyakarta. Suasana klasik yang elegan dengan pelayanan berkelas internasional.",
                fotoDrawable = R.drawable.hotel_phoenix,
                rating = 4.7f,
                kontak = "+62 274 566617"
            ),
            Penginapan(
                id = "2",
                nama = "Hyatt Regency Yogyakarta",
                alamat = "Jl. Palagan Tentara Pelajar, Sariharjo, Ngaglik, Sleman",
                latitude = -7.740243878378337, 110.37360860859513,
                harga = "1400000",
                jenis = "Resort Bintang 5",
                fasilitas = listOf(
                    "Lapangan Golf",
                    "Kolam Renang",
                    "Spa",
                    "Restoran",
                    "Kids Club",
                    "WiFi Gratis"
                ),
                deskripsi = "Resort mewah dengan lapangan golf 18 hole dan pemandangan Gunung Merapi. Cocok untuk liburan keluarga atau golf enthusiast. Lokasi tenang namun masih mudah ke pusat kota.",
                fotoDrawable = R.drawable.hyatt,
                rating = 4.6f,
                kontak = "+62 274 869123"
            ),
            Penginapan(
                id = "3",
                nama = "Yogyakarta Marriott Hotel",
                alamat = "Jl. Ring Road Utara, Condongcatur, Depok, Sleman",
                latitude = -7.761341675217546, 110.39848196435305,
                harga = "1600000",
                jenis = "Hotel Bintang 5",
                fasilitas = listOf(
                    "Kolam Renang",
                    "Executive Lounge",
                    "Gym",
                    "Restoran",
                    "WiFi Gratis",
                    "Ballroom"
                ),
                deskripsi = "Hotel modern bintang 5 dengan standar internasional Marriott. Lokasi strategis dekat bandara dan universitas. Fasilitas lengkap untuk bisnis maupun liburan.",
                fotoDrawable = R.drawable.marriot,
                rating = 4.8f,
                kontak = "+62 274 600888"
            ),
            Penginapan(
                id = "4",
                nama = "Hotel Tentrem Yogyakarta",
                alamat = "Jl. P. Mangkubumi No.72A, Gowongan, Yogyakarta",
                latitude = -7.773634585961368, 110.36855796626612,
                harga = "1300000",
                jenis = "Hotel Bintang 5",
                fasilitas = listOf(
                    "Spa",
                    "Kolam Renang",
                    "Restoran Fine Dining",
                    "WiFi Gratis",
                    "Gym"
                ),
                deskripsi = "Hotel mewah dengan sentuhan budaya Jawa modern. Terkenal dengan spa berkualitas tinggi dan restoran yang menyajikan masakan Indonesia premium.",
                fotoDrawable = R.drawable.tentrem,
                rating = 4.7f,
                kontak = "+62 274 6419999"
            ),
            Penginapan(
                id = "5",
                nama = "Royal Ambarrukmo Yogyakarta",
                alamat = "Jl. Laksda Adisucipto No.81, Caturtunggal, Depok, Sleman",
                latitude = -7.782030159555882, 110.40324718160804,
                harga = "1400000",
                jenis = "Hotel Bintang 5",
                fasilitas = listOf(
                    "Kolam Renang",
                    "Museum Mini",
                    "Restoran",
                    "WiFi Gratis",
                    "Taman Luas"
                ),
                deskripsi = "Hotel bersejarah yang berdiri di kompleks Keraton Ambarrukmo. Memadukan kemewahan modern dengan nilai budaya keraton Yogyakarta.",
                fotoDrawable = R.drawable.royal,
                rating = 4.7f,
                kontak = "+62 274 488488"
            ),
            Penginapan(
                id = "6",
                nama = "Greenhost Boutique Hotel Prawirotaman",
                alamat = "Jl. Prawirotaman MG III/604, Brontokusuman, Mergangsan",
                latitude = -7.818863385386137, 110.37028856515627,
                harga = "800000",
                jenis = "Boutique Hotel",
                fasilitas = listOf(
                    "Kolam Renang Rooftop",
                    "Restoran Organik",
                    "WiFi Gratis",
                    "Art Gallery",
                    "Hydroponic Farm"
                ),
                deskripsi = "Boutique hotel ramah lingkungan dengan konsep artsy di kawasan Prawirotaman. Memiliki rooftop pool dan restoran yang menyajikan makanan organik dari kebun sendiri.",
                fotoDrawable = R.drawable.greenhost,
                rating = 4.6f,
                kontak = "+62 274 2820288"
            ),
            Penginapan(
                id = "7",
                nama = "Gallery Prawirotaman Hotel",
                alamat = "Jl. Prawirotaman 2 No.839, Brontokusuman, Mergangsan",
                latitude = -7.820201064176727, 110.37131766441776,
                harga = "750000",
                jenis = "Boutique Hotel",
                fasilitas = listOf(
                    "Kolam Renang Outdoor",
                    "Restoran",
                    "WiFi Gratis",
                    "Bike Rental",
                    "Art Space"
                ),
                deskripsi = "Hotel nyaman di jantung kawasan seni Prawirotaman. Dikelilingi kafe, galeri seni, dan street art. Cocok untuk traveler muda dan pecinta budaya.",
                fotoDrawable = R.drawable.prawiro,
                rating = 4.5f,
                kontak = "+62 274 4580008"
            ),
            Penginapan(
                id = "8",
                nama = "Eastparc Hotel Yogyakarta",
                alamat = "Jl. Laksda Adisucipto KM 6.5, Caturtunggal, Depok, Sleman",
                latitude = -7.781364149370551, 110.40873596441777,
                harga = "900000",
                jenis = "Hotel Keluarga",
                fasilitas = listOf(
                    "Kids Playground",
                    "Kolam Renang Anak",
                    "Restoran",
                    "WiFi Gratis",
                    "Game Room"
                ),
                deskripsi = "Hotel keluarga dengan fasilitas lengkap untuk anak-anak. Ada playground, kolam renang anak, dan aktivitas harian yang menyenangkan.",
                fotoDrawable = R.drawable.eastparc,
                rating = 4.6f,
                kontak = "+62 274 4932000"
            )
        )

        binding.rvPenginapan.adapter = PenginapanAdapter(famousPenginapanList) { penginapan ->
            val intent = Intent(requireContext(), DetailPenginapanActivity::class.java)
            intent.putExtra("penginapan", penginapan)
            startActivity(intent)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
