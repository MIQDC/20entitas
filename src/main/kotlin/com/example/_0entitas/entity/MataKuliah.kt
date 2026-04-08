package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "matakuliah")
data class MataKuliah(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = ""
)