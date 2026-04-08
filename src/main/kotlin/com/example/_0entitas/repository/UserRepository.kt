package com.example._0entitas.repository

import com.example._0entitas.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long>