package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "fakultas")
data class Fakultas(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = ""
)