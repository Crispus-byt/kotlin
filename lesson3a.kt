fun main(){

    // iterative statements

    // for loop--it    excecutes after it  iterates in a specified  condition in  a given number of times i.e a range / list 

    for (number in 1..10){
        println(number)
    }
    //  

    for (counter in 20..30){
        println("The counter is :$counter")
    }

    println("............................................")

    for (number in 1..10 step 2){
        println("the steps are :$number")
    }

    println("............................................")

    for (digit in 50..100 step 5) {

        print("the digits are:$digit")
    }

    println("............................................")

    for (i in 10 downTo(1)){
        println("The i is:${i}")
    }


}