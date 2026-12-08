void main() {
    int[] sizes = {1000, 10000, 100000};
    int runs = 10;
    int k = 10000;

    Random random = new Random();

    IO.println("LAB 12: TREE MAP");

    for (int n : sizes) {
        double totalBST = 0;
        double totalMap = 0;

        for (int run = 0; run < runs; run++) {
            BST bst = new BST();
            TreeMap<Integer, Integer> map = new TreeMap<>();
            ArrayList<Integer> numbers = new ArrayList<>();

            // Generate random numbers
            for (int i = 0; i < n; i++) {
                numbers.add(random.nextInt(k) + 1);
            }

            // Insert into BST and TreeMap
            for (int value : numbers) {
                bst.Insert(value);
                map.put(value, value);
            }

            // Search BST
            long startBST = System.nanoTime();

            for (int value : numbers) {
                bst.Find(value);
            }

            long endBST = System.nanoTime();

            // Search TreeMap
            long startMap = System.nanoTime();

            for (int value : numbers) {
                map.get(value);
            }

            long endMap = System.nanoTime();

            totalBST += (endBST - startBST) / 1000000.0;
            totalMap += (endMap - startMap) / 1000000.0;
        }

        IO.println("\nNumber of values: " + n);
        IO.println("BST Average: " + totalBST / runs + " ms");
        IO.println("TreeMap Average: " + totalMap / runs + " ms");
    }
}
