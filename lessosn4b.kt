fun main(){

    println(".................................")
    numbers()
    println(".................................")
    subtraction()
    println("...................")
    mult()
    println("...................")
    modulus()
    println("...................")
    divide()

}

fun numbers(){

    var num1=20
    var num2=30

    var add=num1+num2
     println("the sum is:$add")
    

}

fun subtraction(){

    var num1=20
    var num2=40

    var sub=num2-num1

    println("the subtraction is:$sub")
}

fun mult(){

    var num1=30
    var num2=5

    var multiplication=num1*num2
    println("The multiplication is :$multiplication")

}

fun modulus(){

    var num1 =30
    var num2=8

    var modulus=num1%num2

    println("The modulus is:$modulus")
}

fun divide(){

    var num1=3000
    var num2=70

    var division =num1/num2
    println("The division is:$division")
}