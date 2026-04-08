package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "pengumuman")
data class Pengumuman(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val judul: String = "",
    val isi: String = ""
)