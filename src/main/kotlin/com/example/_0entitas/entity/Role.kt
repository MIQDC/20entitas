package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "role")
data class Role(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nama: String = ""
)