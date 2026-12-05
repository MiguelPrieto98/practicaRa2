package es.etg.pmdm.map.ud2

object Mythology {
    val myths = mutableListOf(
        Myth(1,"La santa campaña","Galicia,España","Floclore y tradicíon oral","Inspirada en hechos reales",true),
        Myth(2,"El minotauro de Creta","Cnosos,Crecia","Mitología antigua","Ficción/Mitologia",true),
        Myth(id=3,"La chica de la curva","Carreteras de España","Leyenda urabana","sin explicación/Documentacion",false)

    )
    private var lastId = myths.size;
    fun add(name: String,place:String, tipology:String,truthfulness:String, investigated: Boolean){
        lastId++
        myths.add(Myth(lastId,name,place,tipology,truthfulness,investigated))
    }
    fun search(id:Int): Myth?=myths.find{
        it.id==id
    }
    fun delete(id:Int){
        myths.removeAll(){it.id ==id}

    }
    fun deleteAll(){
        myths.clear()
    }

}