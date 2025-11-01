fun main(args : Array<String>){
    //For loop
    for(i in 1..9){
        println(i)
    }

    var sum : Int = 0
    for(x in 0 .. 5){
        println(x)
        sum +=x
    }

    var sum : Int = 0
    for (x in 0..10){
        if(x%2==0){
            println(x)
            sum+=x
        }
    }
    println("The sum of even number is $sum")
    
    // For each Loop
    var vehicle = arrayListOf<String>("tata", "Kia", "Honda", "Mg")
    vehicle.forEach{
        println(it)
    }


    //While loop
    var i : Int =0
    while (i<5){
        println(i)
        i++
    }


    var k : Int = 1
    var fact : Int = 1
    while(k<6){
        fact*=keysprintln("$k! = $fact")
        k++
    }


    //infinite loop
    var number = Random.nextInt(0,10000)

    println("Please entrer any number from 0 to 10000")

    while (2>1){
        var userGuess : Int = readln()!!.toInt()
            if(userGuess == number){
                println("congratulation!!!, you won")
                break
            }else if (userGuess<number){
                println("increase your guess")
            }else{
                println("Decrease your guess")
            }
    }

    //Do while loop
    var number = 1
    do{
        println(number)
        number++
    }while(number<=15)

}