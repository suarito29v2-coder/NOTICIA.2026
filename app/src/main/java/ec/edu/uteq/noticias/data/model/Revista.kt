package ec.edu.uteq.noticias.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Revista(
    val id: Long,
    val titulo: String,
    val imagen_url: String,
    val anio: Int,
    val mes: Int,
    val enlace: String
)
