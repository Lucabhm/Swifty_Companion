package de.lbohm.swifty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Int,
    val login: String,
    val email: String,
    val phone: String,
    val location: String?,
    val wallet: Int,
    @SerialName("correction_point") val evalPoints: Int,
    @SerialName("image") val profilePic: ProfilePic,
    @SerialName("cursus_users") val cursusUser: List<CursusUser>,
    @SerialName("projects_users") val projectUser: List<ProjectUser>
)