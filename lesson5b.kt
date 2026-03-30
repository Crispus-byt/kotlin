fun main(){

    var myobject=Square()


     println("........................") 

    myobject.areaofsquare()
     println("........................")

     myobject.perimeterofsquare()

     println("........................")

     



}


class Square{

    var side=20
    
    
    
    fun areaofsquare(){

        var area=side*side

        println("The area of the square is $area")

    }

    fun perimeterofsquare(){

        var perimeter=side*4

        println("The perimeter of the square is $perimeter")
    }
    



}