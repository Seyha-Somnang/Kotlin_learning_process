package homework

typealias name = String
typealias age = Short
typealias dob = Int


fun main() {
    var firstName: String = "Seyha"
    var lastName: String = "Somnang"
    var age: Byte = 19
    val gender: Char = 'M'
    val bod: Short = 2006
    val grade: Int = 2
    val million: Long = 1_000_000L
    val pi: Double = 3.14
    val eFloat: Float = 2.718234f

//        =============== 1/ solve Data Type and Method
    println("FirstName : ${firstName.lowercase()}.")
    println("LastName : have ${lastName.length} letters.")
    println(gender == 'M')

    val ageLong: Long = age.toLong()
    println(ageLong)

    val bodDouble: Double = bod.toDouble() + pi
    println(bodDouble)

    val eFloatInt: Int = eFloat.toInt()
    println(eFloatInt)

    println("Is it Contain letter 'e' : ${firstName.contains("e")}")
    println(million > bod.toLong())

    println(pi::class.simpleName)

//    ========= Immutable Array and method
    val messyData = arrayOf("100", "25.5", "50", "3.14")
    println(messyData.size)

    val combine = messyData[0].toInt() + 50
    println(combine)

    println(messyData.joinToString(", "))

    val doubleCheck = messyData[1].toDouble()
    println(doubleCheck)

    val firstVale  = messyData.first()
    println(firstVale)

    //    ========= mutable Array and method

    val fruits = mutableListOf<String>("Banana", "Apple", "Peach", "Logan", "Coconut")
    println(fruits.joinToString())

    fruits.add("Mango")
    println(fruits.joinToString())

    fruits.add(0,"Durain")
    println(fruits.joinToString())

    fruits[fruits.indexOf("Logan")] = "Longan"

    fruits.remove("Peach")
    println(fruits.joinToString())

    fruits.removeAt(3)
    println(fruits.joinToString())
    println("Size : ${fruits.size}, Last Item : ${fruits.last()}, All list : ${fruits.joinToString(", ")}.")

    userInfo("John", 20, 12, 8, 2006)
}

fun userInfo(
    username: name,
    age: age,
    dataOfBrith: dob,
    monthOfBirth: dob,
    yearOfBirth: dob
) {
    var monthInText: String? = null
    val month = monthOfBirth - 1
    val months = arrayOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )

    for (i in 0 until 12) {
        if (month == i) {
            monthInText = months[i]
        }
    }


    println("===============> Please check your info : ")
    println("Your name is $username.")
    println("This year you are : $age years old.")
    println("Your born at : $dataOfBrith $monthInText, $yearOfBirth.")
}

