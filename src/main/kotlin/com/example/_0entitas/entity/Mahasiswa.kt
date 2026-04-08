package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "mahasiswa")
data class Mahasiswa(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",

    val nim: String = "",

    @ManyToOne
    @JoinColumn(name = "jurusan_id")
    val jurusan: Jurusan? = null
)
