fun main(args : Array<String>){
    //If else
    print("Please enter a number: ")
    var number : Any = readln()!!.toInt()

    if(number.toString().toInt()% 2 ==0){
        println("$number is even")

    }else{
        print("$number is odd")
    }

    //if else ladder
    print("Please enter your age : ")
    var yourAge: Int = readln()!!.toInt()
    
    if(yourAge < 13){
        print("you are a child")

    }else if (yourAge <19){
        print("You are a teenager")
    }else{
        if(yourAge <50){
            print("you are an adult")
        }else{
            print("You are senior")
        }
    }

    //Nested If statement
    println("Please enter 3 numbers: ")
    var number1: Int = readln()!!.toInt()
    var number2: Int = readln()!!.toInt()
    var number3: Int = readln()!!.toInt()
    var largestNumber: Int
    if (number1 >= number2) {
       if (number1 >= number3) {
       largest Number = number1
       } else {
       largest Number = number3
       } 
    } else {
       if (number2 >= number3) {
       largest Number = number2
       } else {
       largest Number = number3
       }
    }
    println("The largest number is $largestNumber")
    
    //When Statement
    print("Please enter a day number of week: ") -
     var dayNumber: Int = readln()!!.toInt()
     var day: String
     when (dayNumber)
     {
       1 -> day = "Sunday"
       2 -> day = "Monday"
       3 -> day = "Tuesday"
       4 -> day = "Wednesday"
       5 -> day = "Thursday"
       6 -> day = "Friday"
       7 -> day = "Saturday"
       else -> day = "Invalid day choice"
     }
     println(day)



}