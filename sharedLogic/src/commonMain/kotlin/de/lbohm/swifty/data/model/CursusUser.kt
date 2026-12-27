package de.lbohm.swifty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CursusUser(
    @SerialName("begin_at") val beginAt: String,
    @SerialName("end_at") val endAt: String?,
    val grade: String,
    val level: Double,
    val skills: List<Skill>,
    @SerialName("cursus_id") val cursusID: Int
)

@Serializable
data class Skill(
    val id: Int,
    val name: String,
    val level: Double
)
