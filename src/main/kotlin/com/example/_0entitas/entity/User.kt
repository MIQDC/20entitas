package com.example._0entitas.entity

import jakarta.persistence.*
@Entity
@Table(name = "user")
data class User(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val username: String = "",
    val password: String = "",

    @ManyToOne
    @JoinColumn(name = "role_id")
    val role: Role? = null
)