package com.example._0entitas.repository

import com.example._0entitas.entity.Role
import org.springframework.data.jpa.repository.JpaRepository

interface RoleRepository : JpaRepository<Role, Long>