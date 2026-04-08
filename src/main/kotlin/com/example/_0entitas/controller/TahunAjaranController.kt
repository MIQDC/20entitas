package com.example._0entitas.controller

import com.example._0entitas.entity.TahunAjaran
import com.example._0entitas.repository.TahunAjaranRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tahunajaran")
class TahunAjaranController(val repo: TahunAjaranRepository) {

    @GetMapping
    fun getAll(): List<TahunAjaran> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<TahunAjaran> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun add(@RequestBody data: TahunAjaran): TahunAjaran = repo.save(data)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody data: TahunAjaran): ResponseEntity<TahunAjaran> {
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