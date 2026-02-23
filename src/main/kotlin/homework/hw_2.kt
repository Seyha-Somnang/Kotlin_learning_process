package homework

typealias text = String

fun main() {
    val day: text = dayCode("7")
    val typePredict: text = typeCheck(128)

    println(day)
    println(typePredict)
    println(typeCheck(Boolean))
    println(typeCheck(0))
}


fun dayCode(
    dayCode: text
): String {
    if(dayCode == "01" || dayCode == "1") return "Today is Monday."
    else if(dayCode == "02" || dayCode == "2") return "Today is Tuesday."
    else if(dayCode == "03" || dayCode == "3") return "Today is Wednesday."
    else if(dayCode == "04" || dayCode == "4") return "Today is Thursday."
    else if(dayCode == "05" || dayCode == "5") return "Today is Friday."
    else if(dayCode == "06" || dayCode == "6") return "Today is Saturday."
    else if(dayCode == "07" || dayCode == "7") return "Today is Sunday."
    else return "Your Day Code that you pass in is not in our range."
}

fun typeCheck(input: Any) : String {
    return  when(input) {
        is String -> "Word length is : ${input.length}"
        is Double -> "Decimal Number with Fraction :  $input."
        is Int -> when {
             input > 0 -> "Posiive Integer : $input."
             input < 0 -> "Negative Integer : $input."
            else -> "Zero : $input"
        }
        else -> "Unknown Datatype"
    }
}