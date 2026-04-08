package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "tagihan")
data class Tagihan(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val jumlah: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "mahasiswa_id")
    val mahasiswa: Mahasiswa? = null
)