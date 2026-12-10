class GFG {
    public static void main(String[] args) {
        DivideByZero obj = new DivideByZero();
        obj.division(15);
    }
}

class DivideByZero {
    void division(int n) {
        try {
            int q = (n / 0);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}
