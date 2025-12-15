package com.example.spaceapps.data.repository

import com.example.spaceapps.data.local.RocketDao
import com.example.spaceapps.data.local.RocketEntity
import com.example.spaceapps.data.remote.RetrofitClient
import com.example.spaceapps.domain.model.Rocket

class RocketRepository(private val dao: RocketDao) {

    suspend fun getRockets(): Result<List<Rocket>> {
        return try {
            val apiData = RetrofitClient.api.getRockets()

            val entities = apiData.map {
                RocketEntity(
                    id = it.id,
                    name = it.name,
                    active = it.active,
                    description = it.description,
                    country = it.country,
                    firstFlight = it.first_flight,
                    successRate = it.success_rate_pct,
                    cost = it.cost_per_launch,
                    stages = it.stages,
                    image = it.flickr_images.firstOrNull(),
                    wikipedia = it.wikipedia
                )
            }

            dao.clear()
            dao.insertAll(entities)

            Result.success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            val cached = dao.getAll()
            if (cached.isNotEmpty()) {
                Result.success(cached.map { it.toDomain() })
            } else {
                Result.failure(e)
            }
        }
    }

    suspend fun getRocket(id: String): Rocket? =
        dao.getById(id)?.toDomain()
}

private fun RocketEntity.toDomain() = Rocket(
    id, name, active, description, country,
    firstFlight, successRate, cost, stages, image, wikipedia
)
