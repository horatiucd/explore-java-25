static final String EXIT = "exit";

String prompt(String exit) {
    return "Enter a string (or '" + exit  + "' to quit): ";
}

void main() {
    while (true) {
        String input = IO.readln(prompt(EXIT));
        if (EXIT.equalsIgnoreCase(input)) {
            IO.println("Goodbye!");
            break;
        }
        IO.println("Length: " + input.length());
    }
}
