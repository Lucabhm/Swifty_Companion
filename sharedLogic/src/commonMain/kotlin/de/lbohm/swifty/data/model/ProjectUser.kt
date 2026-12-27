package de.lbohm.swifty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProjectUser(
    val occurrence: Int,
    @SerialName("final_mark") val finalMark: Int?,
    val status: String,
    @SerialName("validated?") val validated: Boolean?,
    val project: Project,
    @SerialName("cursus_ids") val cursusIDs: List<Int>,
    @SerialName("marked_at") val markedAt: String?,
    @SerialName("created_at") val createdAt: String
)

@Serializable
data class Project(
    val id: Int,
    val name: String,
    @SerialName("parent_id") val parentID: Int?
)
