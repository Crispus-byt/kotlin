fun main(){

    numbers(20,30)
    println("...................")
    subtraction(30,40)
     println("...................")

     multiplication(20,50)

     println("...................")

     Divide(2,30)

     println("...................")

     Modulus(20,3)
     
     
    


}

fun numbers(num1:Int,num2:Int){

   

    var addition=num1+num2

    println("The sum is:$addition")

}

fun subtraction(num1:Int,num2:Int){

    var subtraction=num1-num2

    println("The subtraction is:$subtraction")

}

fun multiplication(num1:Int,num2:Int){

    var multiplication=num1 *num2

    println("The multiplication is:$multiplication")
}

fun Divide(num1:Int,num2:Int){

    var division=num1/num2

    println("The division is:$division")
}

fun Modulus(num1:Int,num2:Int){

    var modulus=num1%num2

    println("The modulus is :$modulus")
}