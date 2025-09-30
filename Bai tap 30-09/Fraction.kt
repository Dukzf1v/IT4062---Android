class Fraction {
    var numerator: Int = 1
    var denominator: Int = 1

    constructor() : this(1,1)

    constructor(numerator: Int, denominator: Int) {
        this.numerator = if (numerator != 0) numerator else 1
        this.denominator = if (denominator != 0) denominator else 1
        simplify()
    }

    // Nhap phan so tu ban phim
    fun inputFraction() {
        while (true) {
            print("Enter numerator: ")
            this.numerator = readln().toInt()

            if (this.numerator == 0) {
                println("Invalid numerator")
                continue
            }

            print("Enter denominator: ")
            this.denominator = readln().toInt()

            if (this.denominator == 0) {
                println("Invalid denominator")
                continue
            }
            break
        }
    }
    // in ra phan so
    fun outputFraction() {
        println("Fraction: $numerator / $denominator")
    }

    private fun calGCD (a: Int, b: Int): Int {
        var num1 = Math.abs(a)
        var num2 = Math.abs(b)

        while (num2 != 0) {
            val temp = num2
            num2 = num1 % num2
            num1 = temp
        }
        return num1
    }
    // toi gian
    fun simplify(): Fraction {
        val GCD = calGCD(numerator, denominator)
        numerator /= GCD
        denominator /= GCD
        if (denominator < 0) {
            numerator *= -1
            denominator *= -1
        }
        return this
    }
    // so sanh 2 phan so
    fun compare(other: Fraction): Int {
        val a = this.numerator * other.denominator
        val b = this.denominator * other.numerator

        return when {
            a < b -> -1
            a > b -> 1
            else -> 0
        }
    }
    // cong 2 phan so
    fun add(other: Fraction): Fraction {
        val commonDenominator = this.denominator * other.denominator
        val newNumerator = (this.numerator * other.denominator) + (other.numerator * this.denominator)
        val result = Fraction(newNumerator, commonDenominator)
        result.simplify()
        return result
    }
}

fun main() {
    println("Nhap mang phan so tu ban phim")

    println("Nhap so luong phan so")
    val n = readln().toInt()

    val fractions = Array(n) {Fraction()}

    for (i in 0 until n){
        fractions[i].inputFraction()
    }

    println("Hien thi mang phan so")

    for (i in 0 until n){
        fractions[i].outputFraction()
    }

    println("Toi gian cac phan tu cua mang va in ra ket qua")

    for (i in 0 until n) {
        fractions[i].simplify()
        fractions[i].outputFraction()
    }

    println("Tinh tong cac phan so va in ra ket qua")
    var sum = fractions[0]
    for (i in 1 until n) {
        sum = sum.add(fractions[i])
    }
    sum.outputFraction()

    println("Tim phan so co gia tri lon nhat va in ra ket qua")
    var max = fractions[0]
    for (i in 1 until n) {
        var temp = max.compare(fractions[i])
        if (temp == -1){
            max = fractions[i]
        }
    }
    max.outputFraction()

    println("Sap xep mang theo thu tu giam dan va in ra ket qua")
    for (i in 0 until n-1) {
        for (j in i+1 until n) {
            if (fractions[i].compare(fractions[j]) == -1) {
                val temp = fractions[i]
                fractions[i] = fractions[j]
                fractions[j] = temp
            }
        }
    }
    for (i in 0 until n) {
        fractions[i].outputFraction()
    }
}