fun main(){

    // (OOP)-Object Oriented Programming

     // (OOP)-it is a programming paradigm based on the concept of "objects" and contains     "attributes" and code (methods).
    
     val myobject=person()

     myobject.speak()
     myobject.yawn()
     myobject.eat()
     
}



class person{
    // state of class person

    var name="Crispus"
    var age:Int=20

    // methods (functions) to class

    fun speak(){

        println("The person $name can speak. ")


    }

    fun eat(){
        println("The person $name can eat and is $age years old. ")
    }

    fun yawn(){
        println("Th person $name can yawn.")
    }


}