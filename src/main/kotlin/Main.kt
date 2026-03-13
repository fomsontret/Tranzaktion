package ru.netology

fun main() {

    val amount = 1000


    val commission = calculateCommission(amount)


    println("Transfer amount: $amount RUB")
    println("Commission: $commission RUB")
}

fun calculateCommission(amount: Int): Double {

    val commissionPercent = amount * 0.0075


    return if (commissionPercent < 35) 35.0 else commissionPercent
}