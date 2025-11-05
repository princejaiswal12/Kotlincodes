fun main(args: Array<String>) {
    printUserName1("john","Rahul");
    printUserName1("rohn"); //no need to pass default parameter
}
fun printUserName1(firstName : String,lastName : String = "Dew"){ //defaulyt arg
    println("The Name is : $firstName $lastName");
}