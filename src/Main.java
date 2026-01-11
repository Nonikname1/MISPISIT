public class Main {
    public static void main(String[] args) {

        Department csDept = new Department("Информационные технологии", "ИТ");
        Department mathDept = new Department("Прикладная математика", "ПМ");

        Lecturer lecturer = new Lecturer();
        lecturer.setName("Доцент Иванов");
        lecturer.setDepartment(csDept);

        DepartmentHead head = new DepartmentHead();
        head.setName("Профессор Петрова");
        head.setHeadsDepartment(csDept);

        System.out.println("=== Университетская система ===");
        System.out.println("Преподаватель: " + lecturer.getName());
        System.out.println("Кафедра: " + csDept.getName());
        System.out.println("Зав. кафедрой: " + head.getName());

        if (lecturer.getDepartment() != null) {
            System.out.println("Преподаватель работает на кафедре: " +
                    lecturer.getDepartment().getName());
        }

        System.out.println("\n=== Дополнительная информация ===");

        if (head.getHeadsDepartment() != null) {
            System.out.println(head.getName() + " заведует кафедрой: " +
                    head.getHeadsDepartment().getName());
        }
    }
}