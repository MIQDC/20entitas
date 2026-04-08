package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "kegiatan")
data class Kegiatan(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",
    val tanggal: String = ""
)