fun main(args: Array<String>) {
    val number = arrayOf(1,2,3,4)
    println("The number at second position : ${number.get(1)}")
    println("The number at Third position : ${number[2]}")
    number.set(3,5) //number.set(index,value) //update 4 pos
    number[1] = 22 //update second pos
    println(number.joinToString(","))

    val numberZero = Array(4){0}
    println(numberZero.joinToString(","))
}