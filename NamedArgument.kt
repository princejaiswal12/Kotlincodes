fun main(args: Array<String>) {
    println(volume("Record box" ,1, height = 10,weight = 5)) // if we pass name to parameter then @order is not matter
}
fun volume(boxSize : String, length:Int, weight:Int, height:Int) : Int{
    println(boxSize)
    return length*weight*height
}