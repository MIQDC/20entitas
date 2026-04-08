package com.example._0entitas.controller

import com.example._0entitas.entity.Pembayaran
import com.example._0entitas.repository.PembayaranRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pembayaran")
class PembayaranController(val repo: PembayaranRepository) {

    @GetMapping
    fun getAll(): List<Pembayaran> = repo.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Pembayaran> =
        repo.findById(id).map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())

    @PostMapping
    fun add(@RequestBody data: Pembayaran): Pembayaran = repo.save(data)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody data: Pembayaran): ResponseEntity<Pembayaran> {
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