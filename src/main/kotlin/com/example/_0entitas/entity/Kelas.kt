package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "kelas")
data class Kelas(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",

    @ManyToOne
    @JoinColumn(name = "jurusan_id")
    val jurusan: Jurusan? = null
)