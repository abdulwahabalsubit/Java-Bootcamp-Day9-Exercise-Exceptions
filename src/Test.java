void main() {

    Scanner input = new Scanner(System.in);
    System.out.println("Input the number to check whether the given number is even or odd: ");
    try {
        int checkNumber = input.nextInt();
        if (checkNumber % 2 == 0)
            System.out.println("The number is Even : ");
        else
            System.out.println("The number is Odd : ");
    } catch (InputMismatchException ims) {
        System.err.println("please verify your entry");
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }
}

public void multiplication(int number) throws IllegalArgumentException {
    for (int i = 1; i <= 10; i++) {
        System.out.println(number + " * " + i + " = " + (number * i));
    }
    System.out.println();
}