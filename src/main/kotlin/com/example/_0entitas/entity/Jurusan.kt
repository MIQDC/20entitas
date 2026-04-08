package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "jurusan")
data class Jurusan(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",

    @ManyToOne
    @JoinColumn(name = "fakultas_id")
    val fakultas: Fakultas? = null
)