fun main(args: Array<String>) {
    val rating = 0 
    val result = when(rating){
        5 -> "High"
        3,4 -> "good"
        1,2 -> "poor"
        else -> {
            println("No rating")
            "zero"
        }
    }
    println(result)
}