class Counting3 {
    public static void main(String[] args) {
        int count = 0;
        for (int n = 1; n <= 100; n++) {
            if (n % 3== 0 && n%5==0) {
                count += 1;
            }
        }
        System.out.println("total count: "+count);
    }
}
