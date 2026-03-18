public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
    }

    private static void task1() {
        double dog = 8.0;
        double cat = 3.6;
        int paper = 763789;
        System.out.println("Значение переменной dog: " + dog);
        System.out.println("Значение переменной cat: " + cat);
        System.out.println("Значение переменной paper: " + paper);
    }

    private static void task2() {
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        dog += 4;
        cat += 4;
        paper += 4;
        System.out.println("Обновленное значение переменной dog: " + dog);
        System.out.println("Обновленное значение переменной cat: " + cat);
        System.out.println("Обновленное значение переменной paper: " + paper);
    }

    private static void task3() {
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        dog -= 3.5;
        cat -= 1.6;
        paper -= 7639;
        System.out.println("Обновлённое значение переменной dog: " + dog);
        System.out.println("Обновлённое значение переменной cat: " + cat);
        System.out.println("Обновлённое значение переменной paper: " + paper);
    }

    private static void task4() {
        var friend = 19;
        System.out.println("Первоначальное значение friend: " + friend);
        friend += 2;
        System.out.println("После прибавления 2: " + friend);
        friend /= 7;
        System.out.println("После деления на 7: " + friend);
    }

    private static void task5() {
        var frog = 3.5;
        System.out.println("Первоначальное значение frog: " + frog);
        frog *= 10;
        System.out.println("После умножения на 10: " + frog);
        frog /= 3.5;
        System.out.println("После деления на 3.5: " + frog);
        frog += 4;
        System.out.println("После прибавления 4: " + frog);
    }

    private static void task6() {
        double weightBoxer1 = 78.2;
        double weightBoxer2 = 82.7;
        double totalWeight = weightBoxer1 + weightBoxer2;
        double difference = Math.abs(weightBoxer1 - weightBoxer2);
        System.out.println("Общая масса двух боксёров: " + totalWeight + " кг");
        System.out.println("Разница между массами боксёров: " + difference + " кг");
    }

    private static void task7() {
        double weightBoxer1 = 78.2;
        double weightBoxer2 = 82.7;
        int wholePart1 = (int) weightBoxer1;
        int wholePart2 = (int) weightBoxer2;
        int remainder = wholePart1 % wholePart2;
        System.out.println("Остаток от деления первой массы на вторую: " + remainder);
    }

    private static void task8() {
        int totalHours = 640;
        int hoursPerEmployee = 8;
        int employeeCount = totalHours / hoursPerEmployee;
        System.out.println("Всего работников в компании — " + employeeCount + " человек.");
        int additionalEmployees = 94;
        int newEmployeeCount = employeeCount + additionalEmployees;
        int requiredHoursForAll = newEmployeeCount * hoursPerEmployee;
        System.out.println("Если в компании работает " + newEmployeeCount +
                " человек, то всего " + requiredHoursForAll +
                " часов работы может быть поделено между сотрудниками.");
    }
}