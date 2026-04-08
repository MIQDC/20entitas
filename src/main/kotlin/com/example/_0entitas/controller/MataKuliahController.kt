package com.example._0entitas.controller

import com.example._0entitas.entity.MataKuliah
import com.example._0entitas.repository.MataKuliahRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/matakuliah")
class MataKuliahController(val repo: MataKuliahRepository) {

    // ✅ GET ALL
    @GetMapping
    fun getAll(): List<MataKuliah> = repo.findAll()

    // ✅ GET BY ID
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<MataKuliah> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ POST
    @PostMapping
    fun add(@RequestBody m: MataKuliah): MataKuliah = repo.save(m)

    // ✅ UPDATE
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody m: MataKuliah): ResponseEntity<MataKuliah> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = MataKuliah(
                id = existing.get().id,
                nama = m.nama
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