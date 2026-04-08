package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "dosen")
data class Dosen(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",

    val nip: String = "",

    @ManyToOne
    @JoinColumn(name = "jurusan_id")
    val jurusan: Jurusan? = null
)