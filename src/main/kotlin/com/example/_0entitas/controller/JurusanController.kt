package com.example._0entitas.controller

import com.example._0entitas.entity.Jurusan
import com.example._0entitas.repository.JurusanRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/jurusan")
class JurusanController(val repo: JurusanRepository) {

    // ✅ GET ALL
    @GetMapping
    fun getAll(): List<Jurusan> = repo.findAll()

    // ✅ POST
    @PostMapping
    fun add(@RequestBody j: Jurusan): Jurusan = repo.save(j)

    // ✅ GET BY ID (tambahkan ini juga biar lengkap)
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Jurusan> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody j: Jurusan): ResponseEntity<Jurusan> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Jurusan(
                id = existing.get().id,
                nama = j.nama
            )
            ResponseEntity.ok(repo.save(updated))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (repo.existsById(id)) {
            repo.deleteById(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}