package de.lbohm.swifty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfilePic(
    val link: String?,
    val versions: Versions
)

@Serializable
data class Versions(
    val large: String?,
    val medium: String?,
    val small: String?,
    val micro: String?
)
