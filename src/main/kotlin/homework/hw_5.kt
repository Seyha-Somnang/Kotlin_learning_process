package homework

fun main() {

    //  -> 3/
    val loans = listOf(
        Loan(id = 1, borrowAmount = 250000, loanType = "Mortgage", interestRate = 6.5, durationMonths = 360),
        Loan(id = 2, borrowAmount = 15000, loanType = "Personal", interestRate = 10.2, durationMonths = 36),
        Loan(id = 3, borrowAmount = 35000, loanType = "Auto", interestRate = 4.9, durationMonths = 60),
        Loan(id = 4, borrowAmount = 5000, loanType = "Payday", interestRate = 15.0, durationMonths = 12),
        Loan(id = 5, borrowAmount = 500000, loanType = "Commercial", interestRate = 7.8, durationMonths = 120),
        Loan(id = 6, borrowAmount = 12000, loanType = "Student", interestRate = 4.5, durationMonths = 120),
        Loan(id = 7, borrowAmount = 2500, loanType = "Personal", interestRate = 12.5, durationMonths = 24),
        Loan(id = 8, borrowAmount = 45000, loanType = "Auto", interestRate = 5.5, durationMonths = 72),
        Loan(id = 9, borrowAmount = 100000, loanType = "Home Equity", interestRate = 8.0, durationMonths = 180),
        Loan(id = 10, borrowAmount = 20000, loanType = "Small Business", interestRate = 9.5, durationMonths = 48)
    )

    println(searchLoan(loans, 10))

    val myLoan = Loan(1, 250000, "Mortgage", 6.5, 360)

    measureLoanAction(
        actionName = "Processing Loan #${myLoan.id}",
        logger = { message -> println("LOG: $message") }
    ) {
        Thread.sleep(150)
        println("Loan type: ${myLoan.loanType} is approved.")
    }
}

//  -> 1/
data class Loan (
    val id: Int,
    val borrowAmount: Int,
    val loanType: String,
    val interestRate: Double,
    val durationMonths: Int)

//  -> 2/
fun searchLoan(loans: List<Loan>, id: Int): Loan? {
    loans.forEach { loan ->
        if (loan.id == id) return loan
    }
    return null
}

//  -> 4/
inline fun measureLoanAction(
    actionName: String,
    //  -> 5/
    noinline logger: (String) -> Unit,
    crossinline block: () -> Unit
) {
    val startTime = System.currentTimeMillis()

    block()

    val endTime = System.currentTimeMillis()
    val totalTime = endTime - startTime

    logger("$actionName took $totalTime ms")
}