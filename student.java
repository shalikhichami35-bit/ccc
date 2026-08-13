import java.util.Scanner;

class student {
    int rollNo;
    String name;
    double percentage;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Percentage: ");
        percentage = sc.nextDouble();
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + percentage);
        System.out.println();
    }

    public static void main(String[] args) {
        student[] s = new student[5];

        for (int i = 0; i < 5; i++) {
            s[i] = new student();
            System.out.println("Enter details of Student " + (i + 1));
            s[i].accept();
        }

        System.out.println("\nstudent Records:");
        for (int i = 0; i < 5; i++) {
            s[i].display();
        }
    }
}
