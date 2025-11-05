fun main(){
    //not null assertion operator
    printNameLength("john","doe")
}

fun printNameLength(firstName : String? ,lastName : String?){
    if(firstName != null){
        // not null assertion operator !!.
        println("name: ${firstName.length} ${lastName!!.length}")
    }
}