fun main(args: Array<String>) {
    // val name: Any = "john" // it can store any data type
    // val name1: String = name as String // name converted to string casting
    // println(name1)

    val x: Int = 7
    // val y: Long =  x as Long //give error

    val z: Long? = x as? Long //safe cast
    println(z)
}