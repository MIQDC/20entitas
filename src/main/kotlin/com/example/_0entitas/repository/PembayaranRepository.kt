package com.example._0entitas.repository

import com.example._0entitas.entity.Pembayaran
import org.springframework.data.jpa.repository.JpaRepository

interface PembayaranRepository : JpaRepository<Pembayaran, Long>