fun main() {
    val numberToGuess = (1..10).random()
    var guess = 0

    println("I have picked a number between 1 and 10. Try to guess it!")

    while (guess != numberToGuess) {
        print("Enter your guess: ")
        // Read input safely
        val input = readLine()

        if (input != null && input.toIntOrNull() != null) {
            guess = input.toInt()

            if (guess < numberToGuess) {
                println("Too low!")
            } else if (guess > numberToGuess) {
                println("Too high!")
            } else {
                println("You got it! The number was $numberToGuess")
            }
        } else {
            println("Please enter a valid number.")
        }
    }
}

