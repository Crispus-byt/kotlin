fun main(){

    // arrays--a collection of items arranged in acertain order

    var numbers=arrayOf(1,2,3,4,5)


    println(numbers[0])

    println(numbers.indexOf(2))

    println(numbers[4])

    println(numbers.joinToString() )

    for (number in numbers){

        println(number)
        
    }

}