fun main(){
    val countriesCapitals = mapOf(
        "Nepal" to "Kathmandu",
        "China" to "Beijing",
        "India" to "New Delhi"   
     )

     println("All keys : ${countriesCapitals.keys}")
     println("All values : ${countriesCapitals.values}")

     println("Capital of Nepal is : ${countriesCapitals["Nepal"]}")

     // Immutable Map
     val studentMarks =mapOf(
        "ram" to 45,
        "shyam" to 47,
        "hari" to 44,
        "sita" to 45
     )

    println("Enter Student name: ")
    val input : String = readln().lowercase()
    println(studentMarks[input])


    //mutable Map
    val studentMarks = mutableMapof(
      "ram" to 45,
      "shyam" to 47,
      "hari" to 44,
      "sita" to 45
    )

    studentMarks["ram"] = 60
    studentMarks.put("sabin", 80)
    println("Enter student name: ")
    val input : String = readln().lowercase()
    println(studentMarks[input])
}