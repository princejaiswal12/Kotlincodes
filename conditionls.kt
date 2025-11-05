fun main(args: Array<String>) {
    var discount = 0
    val price = 85
    if(price>50){
        discount = 10
    }
    else discount = 5
    println(discount)

    discount = if(price > 50) 10 else 5
    println(discount)
}