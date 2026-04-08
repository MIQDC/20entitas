package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "presensi")
data class Presensi(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val tanggal: String = "",
    val status: String = "",

    @ManyToOne
    @JoinColumn(name = "mahasiswa_id")
    val mahasiswa: Mahasiswa? = null
)