package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "nilai")
data class Nilai(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val nilai: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "krs_id")
    val krs: Krs? = null
)