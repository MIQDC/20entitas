package com.example._0entitas.controller

import com.example._0entitas.entity.Mahasiswa
import com.example._0entitas.repository.MahasiswaRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/mahasiswa")
@CrossOrigin(origins = ["*"])
class MahasiswaController(val repo: MahasiswaRepository) {

    // ✅ GET ALL
    @GetMapping
    fun getAll(): List<Mahasiswa> = repo.findAll()

    // ✅ GET BY ID
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Mahasiswa> {
        val data = repo.findById(id)
        return if (data.isPresent) {
            ResponseEntity.ok(data.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ POST
    @PostMapping
    fun add(@RequestBody m: Mahasiswa): Mahasiswa = repo.save(m)

    // ✅ UPDATE (pakai ini saja!)
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody m: Mahasiswa): ResponseEntity<Mahasiswa> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Mahasiswa(
                id = existing.get().id,
                nama = m.nama,
                nim = m.nim,
                jurusan = m.jurusan
            )
            ResponseEntity.ok(repo.save(updated))
        } else {
            ResponseEntity.notFound().build()
        }
    }

    // ✅ DELETE (pakai ini saja!)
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