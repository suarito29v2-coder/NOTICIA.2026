package ec.edu.uteq.noticias.data.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Video(
    val id: Long,
    val titulo: String,
    val imagen_url: String,
    val fecha_publicacion: LocalDate,
    val enlace: String
)
