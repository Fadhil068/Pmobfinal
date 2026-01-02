package com.fadhil_068.pmobfinal.penginapan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.fadhil_068.pmobfinal.Penginapan
import com.fadhil_068.pmobfinal.R
import com.fadhil_068.pmobfinal.databinding.PencarianPenginapanBinding

class PenginapanPencarian : Fragment() {

    private var _binding: PencarianPenginapanBinding? = null
    private val binding get() = _binding!!

    // Daftar penginapan disini lebih banyak karena yang di home hanya menampilkan beberapa penginapan yg terkenal di jogja
    private val allPenginapanList = listOf(
        Penginapan(
            id = "1",
            nama = "The Phoenix Hotel Yogyakarta - MGallery",
            alamat = "Jl. Jend. Sudirman No.9, Cokrodiningratan, Kec. Jetis, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55233",
            latitude = -7.782335689575738, longitude = 110.3685870662661,
            harga = "1500000",
            jenis = "Hotel Bintang 5",
            fasilitas = listOf("Kolam Renang", "Spa", "Restoran", "WiFi Gratis", "Gym", "Bar"),
            deskripsi = "Hotel heritage bergaya kolonial Belanda yang dibangun tahun 1918. Lokasi sangat strategis di pusat kota, dekat Malioboro dan Keraton Yogyakarta. Suasana klasik yang elegan dengan pelayanan berkelas internasional.",
            fotoDrawable = R.drawable.hotel_phoenix,
            rating = 4.7f,
            kontak = "+62 274 566617"
        ),
        Penginapan(
            id = "2",
            nama = "Hyatt Regency Yogyakarta",
            alamat = "Jl. Palagan Tentara Pelajar, Panggung Sari, Sariharjo, Kec. Ngaglik, Kabupaten Sleman, Daerah Istimewa Yogyakarta 55581",
            latitude = -7.740243878378337, longitude = 110.37360860859513,
            harga = "1400000",
            jenis = "Resort Bintang 5",
            fasilitas = listOf("Lapangan Golf", "Kolam Renang", "Spa", "Restoran", "Kids Club", "WiFi Gratis"),
            deskripsi = "Resort mewah dengan lapangan golf 18 hole dan pemandangan Gunung Merapi. Cocok untuk liburan keluarga atau golf enthusiast.",
            fotoDrawable = R.drawable.hyatt,
            rating = 4.6f,
            kontak = "+62 274 869123"
        ),
        Penginapan(
            id = "3",
            nama = "Yogyakarta Marriott Hotel",
            alamat = "Jl. Ring Road Utara, Kaliwaru, Condongcatur, Kec. Depok, Yogyakarta, Daerah Istimewa Yogyakarta 55283",
            latitude = -7.761341675217546, longitude = 110.39848196435305,
            harga = "1600000",
            jenis = "Hotel Bintang 5",
            fasilitas = listOf("Kolam Renang", "Executive Lounge", "Gym", "Restoran", "WiFi Gratis", "Ballroom"),
            deskripsi = "Hotel modern bintang 5 dengan standar internasional Marriott.",
            fotoDrawable = R.drawable.marriot,
            rating = 4.8f,
            kontak = "+62 274 600888"
        ),
        Penginapan(
            id = "4",
            nama = "Hotel Tentrem Yogyakarta",
            alamat = "Jl. P. Mangkubumi No.72A, Cokrodiningratan, Kec. Jetis, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55233",
            latitude = -7.773634585961368, longitude = 110.36855796626612,
            harga = "1300000",
            jenis = "Hotel Bintang 5",
            fasilitas = listOf("Spa", "Kolam Renang", "Restoran Fine Dining", "WiFi Gratis", "Gym"),
            deskripsi = "Hotel mewah dengan sentuhan budaya Jawa modern.",
            fotoDrawable = R.drawable.tentrem,
            rating = 4.7f,
            kontak = "+62 274 6419999"
        ),
        Penginapan(
            id = "5",
            nama = "Royal Ambarrukmo Yogyakarta",
            alamat = "Jl. Laksda Adisucipto No.81, Ambarukmo, Caturtunggal, Kec. Depok, Kabupaten Sleman, Daerah Istimewa Yogyakarta 55281",
            latitude = -7.782030159555882, longitude = 110.40324718160804,
            harga = "1400000",
            jenis = "Hotel Bintang 5",
            fasilitas = listOf("Kolam Renang", "Museum Mini", "Restoran", "WiFi Gratis", "Taman Luas"),
            deskripsi = "Hotel bersejarah yang berdiri di kompleks Keraton Ambarrukmo.",
            fotoDrawable = R.drawable.royal,
            rating = 4.7f,
            kontak = "+62 274 488488"
        ),
        Penginapan(
            id = "6",
            nama = "Greenhost Boutique Hotel Prawirotaman",
            alamat = "Jl. Gerilya No.629, Brontokusuman, Kec. Mergangsan, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55153",
            latitude = -7.818863385386137, longitude = 110.37028856515627,
            harga = "800000",
            jenis = "Boutique Hotel",
            fasilitas = listOf("Kolam Renang Rooftop", "Restoran Organik", "WiFi Gratis", "Art Gallery", "Hydroponic Farm"),
            deskripsi = "Boutique hotel ramah lingkungan dengan konsep artsy di kawasan Prawirotaman.",
            fotoDrawable = R.drawable.greenhost,
            rating = 4.6f,
            kontak = "+62 274 2820288"
        ),
        Penginapan(
            id = "7",
            nama = "Gallery Prawirotaman Hotel",
            alamat = "Jl. Prawirotaman 2 No.839 B, Brontokusuman, Kec. Mergangsan, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55153",
            latitude = -7.820201064176727, longitude = 110.37131766441776,
            harga = "750000",
            jenis = "Boutique Hotel",
            fasilitas = listOf("Kolam Renang Outdoor", "Restoran", "WiFi Gratis", "Bike Rental", "Art Space"),
            deskripsi = "Hotel nyaman di jantung kawasan seni Prawirotaman.",
            fotoDrawable = R.drawable.prawiro,
            rating = 4.5f,
            kontak = "+62 274 4580008"
        ),
        Penginapan(
            id = "8",
            nama = "Eastparc Hotel Yogyakarta",
            alamat = "Jalan Laksda Adisucipto KM. 6.5 No.1, Jl. Kledokan Babarsari, Ngentak, Caturtunggal, Kec. Depok, Kabupaten Sleman, Daerah Istimewa Yogyakarta 55281",
            latitude = -7.781364149370551, longitude = 110.40873596441777,
            harga = "900000",
            jenis = "Hotel Keluarga",
            fasilitas = listOf("Kids Playground", "Kolam Renang Anak", "Restoran", "WiFi Gratis", "Game Room"),
            deskripsi = "Hotel keluarga dengan fasilitas lengkap untuk anak-anak.",
            fotoDrawable = R.drawable.eastparc,
            rating = 4.6f,
            kontak = "+62 274 4932000"
        ),
        Penginapan(
            id = "9",
            nama = "Villa Rosseno",
            alamat = "Jalan Sewon Indah, Tarudan, Panggungharjo, Kec. Sewon, Kabupaten Bantul, Daerah Istimewa Yogyakarta 55188",
            latitude = -7.863966213346521, 110.36001987116461,
            harga = "2800000",
            jenis = "Private Villa",
            fasilitas = listOf("Private Pool", "Garden View", "Kitchen", "WiFi Gratis", "BBQ Facilities", "Rice Field View"),
            deskripsi = "Villa pribadi mewah yang sangat populer dengan private pool dan pemandangan sawah hijau. Sering direkomendasikan di Tripadvisor & Booking.com untuk privasi total dan staycation keluarga/grup.",
            fotoDrawable = R.drawable.villa_rosseno,
            rating = 4.8f,
            kontak = "+62 813-2860-8888"
        ),
        Penginapan(
            id = "10",
            nama = "The Kharma Villas",
            alamat = "Jl. Padma No.23, Panggung Sari, Sariharjo, Kec. Ngaglik, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55581",
            latitude = -7.739616862208692, 110.36910295472822,
            harga = "3200000",
            jenis = "Luxury Villa",
            fasilitas = listOf("Private Dipping Pool", "Luxury Tent", "Outdoor Living", "AC", "Rain Shower", "Spa"),
            deskripsi = "Villa glamping mewah dengan private pool dan konsep alam terbuka. Salah satu villa paling populer di Jogja untuk honeymoon atau retreat romantis, sering masuk top list 2025.",
            fotoDrawable = R.drawable.kharma_villas,
            rating = 4.9f,
            kontak = "+62 274 889999"
        ),
        Penginapan(
            id = "11",
            nama = "Yabbiekayu Eco-Bungalows",
            alamat = "Jl. Parangtritis No.KM 8,5, RT.005/RW.004, Tembi, Timbulharjo, Kec. Sewon, Kabupaten Bantul, Daerah Istimewa Yogyakarta 55186",
            latitude = -7.870833039107508, 110.35490821534158,
            harga = "1300000",
            jenis = "Eco Bungalow",
            fasilitas = listOf("Garden", "Organic Breakfast", "WiFi Gratis", "Bicycle Rental", "Natural Materials", "Sustainable Design"),
            deskripsi = "Bungalow eco-friendly terkenal dari material daur ulang di tengah sawah. Ramah lingkungan dan sering jadi pilihan top untuk traveler sustainable di Yogyakarta.",
            fotoDrawable = R.drawable.yabbiekayu,
            rating = 4.8f,
            kontak = "+62 274 646789"
        ),
        Penginapan(
            id = "12",
            nama = "SAFa Homestay",
            alamat = "Jl. Palagan Tentara Pelajar No.km11, Bantaran, Donoharjo, Kec. Ngaglik, Kabupaten Sleman, Daerah Istimewa Yogyakarta 55581",
            latitude = -7.702256447582089, 110.38125141718933,
            harga = "400000",
            jenis = "Homestay Budget",
            fasilitas = listOf("WiFi Gratis", "AC", "Parkir Gratis", "Sarapan", "Garden View"),
            deskripsi = "Homestay budget populer dekat bandara dan universitas. Nyaman, bersih, dan sering direkomendasikan untuk backpacker atau traveler hemat dengan vibe ramah lokal.",
            fotoDrawable = R.drawable.safa_homestay,
            rating = 4.5f,
            kontak = "+62 274 623456"
        )
        )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = PencarianPenginapanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSearch.setOnClickListener { performSearch() }

        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                performSearch()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean = false
        })
    }

    private fun performSearch() {
        val query = binding.searchView.query.toString().trim().lowercase()

        val minPriceText = binding.edtMinPrice.text.toString().trim()
        val maxPriceText = binding.edtMaxPrice.text.toString().trim()

        val minPrice = if (minPriceText.isNotEmpty()) minPriceText.toLongOrNull() ?: 0L else 0L
        val maxPrice = if (maxPriceText.isNotEmpty()) maxPriceText.toLongOrNull() ?: Long.MAX_VALUE else Long.MAX_VALUE

        val jenisPenginapan = when (binding.rgJenis.checkedRadioButtonId) {
            binding.rbHotel.id -> "Hotel"
            binding.rbHomestay.id -> "Homestay"
            binding.rbVilla.id -> "Villa"
            else -> null
        }

        // Filter daftar penginapan
        val hasil = allPenginapanList.filter { penginapan ->
            val hargaLong = penginapan.harga.toLongOrNull() ?: 0L

            val matchKataKunci = query.isEmpty() ||
                    penginapan.nama.lowercase().contains(query) ||
                    penginapan.alamat.lowercase().contains(query) ||
                    penginapan.jenis.lowercase().contains(query)

            val matchHarga = hargaLong >= minPrice && hargaLong <= maxPrice

            val matchJenis = jenisPenginapan == null ||
                    penginapan.jenis.contains(jenisPenginapan, ignoreCase = true)

            matchKataKunci && matchHarga && matchJenis
        }

        // Navigasi ke fragment hasil
        val bundle = Bundle().apply {
            putParcelableArrayList("hasil_pencarian", ArrayList(hasil))
        }

        findNavController().navigate(
            R.id.action_penginapanPencarian_to_penginapanHasilFragment,
            bundle
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}