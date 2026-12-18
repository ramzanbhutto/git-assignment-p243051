public class GradeTracker {
    public static void main(String[] args) {
        Student[] s = {
            new Student("Ali", "001", new int[]{80, 90, 85}),
            new Student("Sara", "002", new int[]{70, 75, 65}),
            new Student("Umar", "003", new int[]{95, 92, 98})
        };
        for (Student st : s) {
            System.out.println(st.getName() + ": " + st.average());
        }
    }
}
