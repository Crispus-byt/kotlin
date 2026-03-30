fun main(){

    // inheritance---child class inherits from the parent class

    // child class---sub class
    // parent class---superclass

    

    val myobject=Dog()


     println("........................")
    myobject.eat()

     println("........................")
    myobject.bark()

     println("........................")


}


open class Animal{

    
    

    fun eat(){

        println("the animal can eat")
    }






}

class Dog:Animal(){


    fun bark(){

        println("The dog can bark ")
    }

}