package com.fadhil_068.pmobfinal

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fadhil_068.pmobfinal.databinding.ActivityDetailPenginapanBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class DetailPenginapanActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityDetailPenginapanBinding
    private var penginapan: Penginapan? = null
    private var googleMap: GoogleMap? = null  // Simpan reference map

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailPenginapanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data penginapan
        penginapan = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("penginapan", Penginapan::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("penginapan")
        }

        if (penginapan == null) {
            finish()
            return
        }

        bindData()
        setupMap()

        // Tombol Navigasi ke Google Maps
        binding.btnNavigasi.setOnClickListener {
            penginapan?.let { hotel ->
                val gmmIntentUri = Uri.parse("google.navigation:q=${hotel.latitude},${hotel.longitude}&mode=d")
                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                if (mapIntent.resolveActivity(packageManager) != null) {
                    startActivity(mapIntent)
                } else {
                    // Fallback jika Google Maps tidak terinstall
                    val webUri = Uri.parse("https://www.google.com/maps/dir/?api=1&destination=${hotel.latitude},${hotel.longitude}")
                    startActivity(Intent(Intent.ACTION_VIEW, webUri))
                }
            }
        }
    }

    private fun bindData() {
        penginapan?.let { hotel ->
            binding.tvNama.text = hotel.nama
            binding.tvAlamat.text = hotel.alamat
            binding.tvDeskripsi.text = hotel.deskripsi

            val hargaLong = hotel.harga.replace("[^\\d]".toRegex(), "").toLongOrNull() ?: 0L
            binding.tvHarga.text = "Rp ${String.format("%,d", hargaLong)}/malam"

            // Foto dari drawable
            binding.ivFotoUtama.setImageResource(hotel.fotoDrawable)
        }
    }

    private fun setupMap() {
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map_view) as? SupportMapFragment
        if (mapFragment != null) {
            mapFragment.getMapAsync(this)
        } else {
            // Jika fragment tidak ditemukan, log error
            Toast.makeText(this, "Map tidak dapat dimuat", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        penginapan?.let { hotel ->
            val location = LatLng(hotel.latitude, hotel.longitude)

            map.addMarker(
                MarkerOptions()
                    .position(location)
                    .title(hotel.nama)
                    .snippet(hotel.alamat)
            )

            map.animateCamera(CameraUpdateFactory.newLatLngZoom(location, 16f))

            // Aktifkan kontrol zoom
            map.uiSettings.isZoomControlsEnabled = true
            map.uiSettings.isZoomGesturesEnabled = true
            map.uiSettings.isScrollGesturesEnabled = true
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        googleMap = null
    }
}