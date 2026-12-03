package es.etg.pmdm.map.ud2

data class Myth(
    val id : Int,
    val name:String,
    val location: String,
    val typology:String,
    val truthfulness:String,
    val investigated: Boolean
)
