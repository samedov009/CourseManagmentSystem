import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseManagmentSystem {

    private static List<Course> courseList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            while (true) {

                showMenu();
                int choise = Integer.parseInt(scanner.nextLine());
                switch (choise) {
                    case 1:
                        System.out.println("Kursun adini daxil edin : ");
                        String name = scanner.nextLine();
                        System.out.println("Instructorun adini daxil edin : ");
                        String instructor = scanner.nextLine();
                        addCourse(new Course(name, instructor));
                        break;
                    case 2:
                        System.out.println("Silinecek kursun id'sini yazin");
                        int deletId = Integer.parseInt(scanner.nextLine());
                        deleteCourse(deletId);
                        break;
                    case 3:
                        System.out.println("Yenilenecek Kursun id'sini daxil edin ");
                        int updateId = Integer.parseInt(scanner.nextLine());
                        System.out.println("Yeni kursun adini daxil edin : ");
                        String newName = scanner.nextLine();
                        System.out.println("Yeni muellimin adini daxil edin : ");
                        String newInstructor = scanner.nextLine();
                        updateCourse(updateId, newName, newInstructor);
                        break;
                    case 4:
                        System.out.println("Axtarilacaq kursun ID'sini daxil edin.");
                        int findID = Integer.parseInt(scanner.nextLine());
                        try {
                            Course foundcourse = getCourseById(findID);
                            System.out.println("Kurs tapildi " + foundcourse.toString());
                        } catch (CourseNotFoundException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    case 6:
                        System.out.println("Proqramdan cixilir...");
                        scanner.close();
                        return;
                    case 5:
                        showCourse();
                        break;
                    default:
                        System.out.println("Xeta ! Zehmet olmasa 1-6 araliqinda qiymet secin.");
                        break;

                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Xeta ! Zehmet olmasa regem daxil edin");
        }
    }

    private static void showMenu() {

        System.out.println("--- Kurs İdarəetmə Sistemi ---");
        System.out.println("1. Kurs Əlavə Et");
        System.out.println("2. Kurs Sil");
        System.out.println("3. Kurs Yenilə");
        System.out.println("4. Kurs Tap");
        System.out.println("5. Bütün Kurslari Göstər");
        System.out.println("6. Çıxış");
        System.out.print("Seçiminizi daxil edin: ");
    }

    public static void addCourse(Course course) {

        courseList.add(course);
        System.out.println("Ugurla elave edildi " + course.toString());

    }

    static void showCourse() {

        if (courseList.isEmpty()) {
            System.out.println("Sistemde hec bir kurs yoxdur");
        } else {
            System.out.println("---- Sistemdekiler ----");
            for (Course course : courseList) {
                System.out.println(course);
            }
            System.out.println("-----------------");
        }


    }

    public static void deleteCourse(int id) {

        try {
            Course course = getCourseById(id);
            courseList.remove(course);
            System.out.println("Sistemden " + id + " id silindi");
        } catch (CourseNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }

    public static void updateCourse(int id, String name, String instructor) {

        try {
            Course course = getCourseById(id);
            course.setName(name);
            course.setInstructor(instructor);
            System.out.println("Sistem " + id + " yenilendi");
        } catch (CourseNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    public static Course getCourseById(int id) {
        for (Course course : courseList) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new CourseNotFoundException("Xeta ! Sistemde bele bir id " + id + " tapilmadi");

    }
}