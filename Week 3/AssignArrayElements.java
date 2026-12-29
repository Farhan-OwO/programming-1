class AssignArrayElements {
    public static void main(String[] args) {
        System.out.println();
        int[] integers = new int[3];
        String[] names = new String[3];

        //integers = new int[]{123, 546, 789};
        //names = new String[]{"Jhon","Jane","Jim"};

        integers[0] = 123;
        integers[1] = 546;
        integers[2] = 789;

        names[0] = "Jhon";
        names[1] = "Jane";
        names[2] = "Jim";

        System.out.println("integers[0]: " + integers[0]);
        System.out.println("integers[1]: " + integers[1]);
        System.out.println("integers[2]: " + integers[2]);
        System.out.println("names[0]: " + names[0]);
        System.out.println("names[1]: " + names[1]);
        System.out.println("names[2]: " + names[2]);
        System.out.println();
    }
}