fun main(){


    var planets=arrayOf("Mercury","venus","earth","mars","jupiter","uranus","neptune")

    for (planet in planets){
        println(planet)
    }

     println("...................................................")

    var cars=arrayOf("Mercedes","Lexus","BMW","Maybach","RollsRoyce","Lamborgini","Ferrari")


    for (p in cars){
        println(p)
    }


     println("...................................................")


    cars[1]="Porche"  
    for (car in cars){

        println(car)          
    }

}