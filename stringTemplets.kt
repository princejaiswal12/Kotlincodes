fun main(args: Array<String>) {
    //String Templet
    val flatNumber : Int = 25;
    val address : String = "Tower 2,Flat No" + flatNumber
    println(address)

    val address1 : String ="Tower 2,Flat No $flatNumber "
    println(address1)

    val name : String = "john Dow"
    println("name is ${name.length} charactor long") 
}