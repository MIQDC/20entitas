package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "semester")
data class Semester(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = "" // contoh: "Ganjil 2025"
)