package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "pembayaran")
data class Pembayaran(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val tanggal: String = "",
    val jumlah: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "tagihan_id")
    val tagihan: Tagihan? = null
)