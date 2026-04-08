package com.example._0entitas.repository

import com.example._0entitas.entity.Kegiatan
import org.springframework.data.jpa.repository.JpaRepository

interface KegiatanRepository : JpaRepository<Kegiatan, Long>