package homework

fun main() {
    val transactionList = listOf(
        Transaction(101, 50.0, "COMPLETED"),
        Transaction(102, 0.0, "PENDING"),    // Use this to test 'continue'
        Transaction(103, 120.5, "COMPLETED"), // Use this to test 'break'
        Transaction(104, 300.0, "COMPLETED"),
        Transaction(999, 10.0, "FAILED")
    )

    for (allModel in transactionList) {
        if(allModel.status == "PENDING") {
            println("Skipping pending transaction...")
            continue
        }

        println("Checking ID : ${allModel.id}")

        if (allModel.id == 104) {
            println("Target transaction found!")
            break
        }
    }

    println(findTransactionByID(transactionList, 102))
}

data class Transaction(val id: Int, val amount: Double,val status: String)

fun findTransactionByID(list: List<Transaction>, targetID: Int): Transaction? {
    for (searchID in list) {
        if (searchID.id == targetID) {
            return searchID
        }
    }
    return null
}