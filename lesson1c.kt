fun main(){
    // operators 

    val num1=5       
    val num2=50     

    var principal=20000
    var rate=20
    var time=2
    var height=2000
    var weight=200
    
    
    var addition:Int=num1+num2     
    var subtraction:Int=num2-num1
    var division:Int=num1/num2 
    var multiply:Int=num1*num2 
    var modulus:Int=num1%num2   
    var simpleinterest:Int=(principal*rate*time)/100
    var bmi:Int=weight/(height*height)
    
   




    println("The sum is :$addition")
    println("The division is :$division")
    println( "the multiplication is: $multiply")
    println("The modulus is : $modulus")
    println("The subtraction is:$subtraction")
    println("The simple intesrest :$simpleinterest")
    println("The bmi :$bmi")


}