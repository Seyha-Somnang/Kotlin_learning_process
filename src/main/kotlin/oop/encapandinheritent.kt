package oop



open class Loan () {
    lateinit var id: String
    lateinit var holderUser: String
    protected var interestRate: Double = 0.1
}

class CarLoan: Loan() {
    var borrowAmount: Double = 0.0

    fun details() {
        println("Your ID is  : $id, Name : $holderUser you borrow $borrowAmount with $interestRate of interestRate." )
    }
}

fun main() {
    val loan1 = CarLoan()
    loan1.id = "001"
    loan1.holderUser = "Seyha"
    loan1.borrowAmount= 1200.0

    loan1.details()
}