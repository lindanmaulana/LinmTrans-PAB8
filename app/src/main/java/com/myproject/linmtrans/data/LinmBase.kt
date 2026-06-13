package com.myproject.linmtrans.data

import org.osmdroid.util.GeoPoint

enum class LocationType {GARAGE, FACILITY, DESTINATION, DEPARTURE_PLACE}

data class DeparturePlace (
    val id: String,
    val name: String,
    val description: String,
    val position: GeoPoint,
    val type: LocationType = LocationType.DEPARTURE_PLACE
)

val indonesiaTerminalList = listOf(
    DeparturePlace(
        id = "term_pulo_gebang",
        name = "Terminal Terpadu Pulo Gebang",
        description = "Terminal bus tipe A terbesar di Asia Tenggara, melayani rute AKAP menuju Jawa dan Sumatra.",
        position = GeoPoint(-6.2114, 106.9532)
    ),
    DeparturePlace(
        id = "term_purabaya",
        name = "Terminal Purabaya (Bungurasih)",
        description = "Terminal bus tersibuk di Indonesia, melayani rute domestik Jawa Timur, Jawa Tengah, dan Bali.",
        position = GeoPoint(-7.3514, 112.7243)
    ),
    DeparturePlace(
        id = "term_tirtonadi",
        name = "Terminal Tirtonadi",
        description = "Terminal tipe A di Solo yang terintegrasi langsung dengan Stasiun Solobalapan via Skybridge.",
        position = GeoPoint(-7.5512, 110.8214)
    ),
    DeparturePlace(
        id = "term_leuwipanjang",
        name = "Terminal Leuwipanjang",
        description = "Terminal utama di Kota Bandung yang melayani rute bus arah barat seperti Jakarta, Merak, dan Sumatra.",
        position = GeoPoint(-6.9458, 107.5946)
    ),
    DeparturePlace(
        id = "term_alabar",
        name = "Terminal Alam Barajo",
        description = "Terminal Bus Tipe A utama di Kota Jambi, pusat keberangkatan bus lintas Sumatra dan Jawa.",
        position = GeoPoint(-1.6428, 103.5615)
    ),
    DeparturePlace(
        id = "term_mengwi",
        name = "Terminal Mengwi",
        description = "Terminal Bus Tipe A di Bali, melayani keberangkatan bus AKAP menuju pulau Jawa dan Lombok.",
        position = GeoPoint(-8.5444, 115.1694)
    ),
    DeparturePlace(
        id = "term_kertawangunan",
        name = "Terminal Tipe A Kertawangunan",
        description = "Terminal utama di Kabupaten Kuningan, Jawa Barat, melayani bus AKAP dan AKDP.",
        position = GeoPoint(-6.99342, 108.50341)
    )
)

val linmGarage = GeoPoint(-6.99342, 108.50341)