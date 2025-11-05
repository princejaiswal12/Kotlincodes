fun main(args: Array<String>) {
    val name: Any = "john"
    if(name is String){
        println(name.length)
    }
}