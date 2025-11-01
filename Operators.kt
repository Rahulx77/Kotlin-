fun main(args: Array<String>){
    //Arithmetic operators

    var num1: Double = 10.6
    var num2: Double = 5.0
    var result: Double = 0.0

    result = num1 + num2
    println("num1 + num2 is $result")

    result1 = num1 - num2
    println("num1 - num2 is $result1")

    result2 = num1 * num2
    println("num1 * num2 is $result2")

    result3 = num1 / num2
    println("num1 / num2 is $result3")

    //Assignment Operators

    var x : Int = 20
    var y : Int = 10
    var z : Int = 0

    z = x+y
    println("x+y = $z")

    z +=x
    println("z +=x = $z")

    z -=x
    println("z -=x = $z")

    z *=x
    println("z *=x = $z")

    z %=x
    println("z %=x = $z")


    //Unary Operator
    var number: Double = 7.6
    var isCheck: Boolean = true;
    println("+number = ${+number}");
    println("-number ${-number}");
    println("++number = ${++number}");
    println("--number ${--number}");
    println("!isCheck ${!isCheck}");
    println("--")

    var result: Double = 4.7
    println("result : $result")
    //when the result++ is executed, the original value is evaluated first
    //and value of result is increased only after that
    println("result++ :" + result++)
    

   // Equality and Relational Operators

   var a: Int = 5
   var b: Int = 5
   println("a == b : + (a == b))
   println("a != b : + (a != b))
   println("a < b : " + (a < b))
   println("a > b : " + (a > b))
   println("a >= b : " + (a >= b))
   println("a <= b : " + (a <= b))

   // Conditional Operators
   var number1: Int = 5
   var number2: Int = 8
   var number3: Int = 12
   var result: Boolean = false;
//conditional operator (&&)
   result = (number1 > number2) && (number3 > number2)
   println(result)
//conditional operator (11)
   result = (number1 > number2) || (number3 > number2)
   println(result)


}