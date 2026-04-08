package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "ruangan")
data class Ruangan(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "",

    val kapasitas: Int = 0
)