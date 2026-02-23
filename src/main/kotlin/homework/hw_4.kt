package homework

fun main() {
    val transactionList = listOf(
        TransactionModel(1, 45.50, "Food", "2024-02-01"),
        TransactionModel(2, 120.00, "Tech", "2024-02-01"),
        TransactionModel(3, 15.99, "Food", "2024-02-02"),
        TransactionModel(4, 1000.00, "Rent", "2024-02-01"),
        TransactionModel(5, 5.50, "Food", "2024-02-03"),
        TransactionModel(6, 89.00, "Tech", "2024-02-02"),
        TransactionModel(7, 25.00, "Transport", "2024-02-03"),
        TransactionModel(8, 12.00, "Food", "2024-02-03")
    )
//    ==========> Search by ID
    val search = searchById(transactionList, 5)
    if(search != null){
        println(" ==========> Traction Found...")
        println("Transaction Details : ID = ${search.id}, Amount = ${search.amount}, Category = ${search.category}, Date = ${search.date}")
    } else {
        println("Traction Not Found...")
    }

//    =========> Filter By Date
    val filter = filterByDate(transactionList, "2024-02-03")
    filter.forEach { obo -> println("Transaction Details :Date = ${obo.date}, ID = ${obo.id}, Amount = ${obo.amount}, Category = ${obo.category}.") }

//    ==========> Fee Check
    categoryFee(transactionList, 8,fee = {it})
}

//========> Model
data class TransactionModel(val id: Int, val amount: Double, val category: String, val date: String)

//============> Search By ID
fun searchById(list: List<TransactionModel>, targetId: Int): TransactionModel? {
   return list.find { it.id == targetId }
}

//===========> Filter Date
fun filterByDate(list: List<TransactionModel>, dateFilter: String): List<TransactionModel> {
    return list.filter { it.date == dateFilter }
}
//==========>Lamda Funtion
fun categoryFee(list: List<TransactionModel>, targetID: Int, fee: (charge: Double) -> Double ) {
   for (transac in list) {
       if (transac.id == targetID) {
           val rate = when(transac.category) {
               "Rent"      -> 0.0
               "Transport" -> 0.015
               "Food"      -> 0.03
               else        -> 0.05
           }

           val actualFee = fee(rate)
           val total = transac.amount + (actualFee * transac.amount)

           println("Your ID is : $targetID that stay in ${transac.category} type need to Charge ${actualFee * 100}% which is cost : $total")

       }
   }
}
