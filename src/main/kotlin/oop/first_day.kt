package oop

class Person() {

    var name: String = ""
    var gender: String = ""
    var bod: String = ""
    lateinit var pob: String
}

fun main() {
    val person1 = Person()
    person1.name = "Somnang Seyha"
    person1.gender = "M"
    person1.bod = "20-10-1980"
    person1.pob = "Siem Reap"

    println("Name : ${person1.name}")
    println("Gender : ${person1.gender}")
    println("Birth of Date : ${person1.bod}")
    println("Place of Birth : ${person1.pob}")

    val person2 = Person()
    person2.name = "Bob"
    person2.gender = "F"
    person2.bod = "20-10-1990"
    person2.pob = "Phom Penh"

    println("Name : ${person2.name}")
    println("Gender : ${person2.gender}")
    println("Birth of Date : ${person2.bod}")
    println("Place of Birth : ${person2.pob}")

    val person3 = Person()
    person3.name = "Alice"
    person3.gender = "F"
    person3.bod = "20-10-100"
    person3.pob = "UK"

    println("Name : ${person3.name}")
    println("Gender : ${person3.gender}")
    println("Birth of Date : ${person3.bod}")
    println("Place of Birth : ${person3.pob}")
}