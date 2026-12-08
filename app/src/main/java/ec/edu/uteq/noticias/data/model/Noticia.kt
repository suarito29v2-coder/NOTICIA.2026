package ec.edu.uteq.noticias.data.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long,
    val categoria: String,
    val titular: String,
    val imagen_url: String,
    val fecha_publicacion: LocalDate,
    val enlace: String
)
