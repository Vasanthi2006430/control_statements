class Counting {
    public static void main(String[] args) {
        int count = 0;
        for (int n = 1; n <= 10; n++) {
            if (n % 2 != 0) {
                System.out.println(n);
                count += 1;
            }
        }
        System.out.println("total count: "+count);
    }
}