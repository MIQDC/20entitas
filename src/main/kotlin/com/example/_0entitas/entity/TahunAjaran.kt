package com.example._0entitas.entity

import jakarta.persistence.*

@Entity
@Table(name = "tahun_ajaran")
data class TahunAjaran(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val tahun: String = ""
)