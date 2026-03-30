
fun main(){

    // when statements---(else if)

    val marks=101

    when (marks){

        in 0..100->println("Below average")
        in 30..50->println("average")
        in 51..70->println("Above average")
        in 71..100->println("passed")

        else->println("Invalid credentials")
    }

    val day=5

    when (day){
        
        1->println("Sunday")
        2->println("Monday")
        3->println("Tuesday")
        4->println("wednesday")
        5->println("thursday")
        6->println("Friday")
        7->println("Saturday")
    }

}