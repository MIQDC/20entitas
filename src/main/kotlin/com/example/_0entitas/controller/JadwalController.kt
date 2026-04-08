package com.example._0entitas.controller

import com.example._0entitas.entity.Jadwal
import com.example._0entitas.repository.JadwalRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/jadwal")
class JadwalController(val repo: JadwalRepository) {

    @GetMapping
    fun getAll(): List<Jadwal> = repo.findAll()

    @PostMapping
    fun add(@RequestBody j: Jadwal): Jadwal = repo.save(j)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody j: Jadwal): ResponseEntity<Jadwal> {
        val existing = repo.findById(id)

        return if (existing.isPresent) {
            val updated = Jadwal(
                id = existing.get().id,
                hari = j.hari,
                jam = j.jam,
                matakuliah = j.matakuliah,
                dosen = j.dosen,
                ruangan = j.ruangan,
                semester = j.semester
            )
            ResponseEntity.ok(repo.save(updated))
        } else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) = repo.deleteById(id)
}