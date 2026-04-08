package com.example._0entitas.controller

import com.example._0entitas.entity.Role
import com.example._0entitas.repository.RoleRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/role")
class RoleController(val repo: RoleRepository) {

    @GetMapping
    fun getAll(): List<Role> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Role> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun add(@RequestBody data: Role): Role = repo.save(data)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody data: Role): ResponseEntity<Role> {
        return if (repo.existsById(id)) {
            ResponseEntity.ok(repo.save(data.copy(id = id)))
        } else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (repo.existsById(id)) {
            repo.deleteById(id)
            ResponseEntity.noContent().build()
        } else ResponseEntity.notFound().build()
    }
}