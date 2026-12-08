package ec.edu.uteq.noticias.data

import ec.edu.uteq.noticias.data.model.Noticia
import ec.edu.uteq.noticias.data.model.Revista
import ec.edu.uteq.noticias.data.model.Video
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.postgrest.result.PostgrestResult
import kotlinx.serialization.SerializationException

class PublicacionesRepository(private val client: SupabaseClient) {

    suspend fun ultimasNoticias(): List<Noticia> = client.from("noticias")
        .select {
            order("fecha_publicacion", Order.DESCENDING)
            order("id", Order.DESCENDING)
            limit(10)
        }.decodePublicaciones<Noticia>()

    suspend fun ultimosVideos(): List<Video> = client.from("videos_youtube")
        .select {
            order("fecha_publicacion", Order.DESCENDING)
            order("id", Order.DESCENDING)
            limit(10)
        }.decodePublicaciones<Video>()

    suspend fun ultimasRevistas(): List<Revista> = client.from("revistas")
        .select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            order("id", Order.DESCENDING)
            limit(10)
        }.decodePublicaciones<Revista>()

    private inline fun <reified T> PostgrestResult.decodePublicaciones(): List<T> =
        try {
            decodeList<T>()
        } catch (error: SerializationException) {
            throw error
        } catch (error: IllegalArgumentException) {
            throw SerializationException("Formato de publicación no válido.", error)
        }
}
