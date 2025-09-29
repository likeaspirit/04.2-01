fun main() {
    println("Введите слова через пробел:")
    val words = readLine()!!.split(" ").filter { it.isNotBlank() }

    for (i in words.indices) {
        for (j in words.indices) {
            if (i != j) {
                val combined = words[i] + words[j]
                if (combined == combined.reversed()) {
                    println("${words[i]} + ${words[j]} = $combined")
                }
            }
        }
    }
}