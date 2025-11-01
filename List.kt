fun main(args: Array<String>){
    val numbers = listOf("one", "two", "three", "four")

    println("Number of elements: ${numbers.size}")
    println("Third element: ${numbers.get(2)}")
    println("Fourth element: ${numbers[3]}")
    println("Index of element \"two\" ${numbers.indexOf("two")}")

    //Immutable list
    val lst = listOf("one", "two", "three")
    println("Mutable list")
    for(i in lst.indicas){
        println(lst[i])
    }
    println()


    //Mutable list
    val mutableLst = mutableListOf("one","two","three")
    mutableLst.add("Four")
    println("Immutable list")
    for (i in mutableLst.indices){
        println(mutableLst[i])
    }
}