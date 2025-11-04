import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //task 1
        int age = 17;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");

        }
        //task2
        int airTemperature = 2;
        if (airTemperature < 5) {
            System.out.println("На улице холодно, нужно надеть шапку");
            System.out.println("На улице " + airTemperature + " градусов, надеть шапку.");
        } else {
            System.out.println("Сегодня тепло, можно идти без шапки");
            System.out.println("На улице " + airTemperature + " градусов, можно идти без шапки.");
        }
        //task3
        int carSpeed = 60;
        if (carSpeed < 60) {
            System.out.println("Превышения скорости нет.");
            System.out.println("Если скорость " + carSpeed + ", то можно ездить спокойно».");
        } else {
            System.out.println("Скорость превышена!!!");
            System.out.println("Если скорость " + carSpeed + ", то  придется заплатить штраф.");

        }//task4 System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить");
        int humanAge = 25;
        if (humanAge >= 2 && humanAge <= 6) {
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить в детский сад.");
        } else if (humanAge >= 7 && humanAge <= 17) {
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить в школу.");

        } else if (humanAge >= 18 && humanAge <= 24) {
            System.out.println("Если возраст человека равен " + humanAge + " лет, то его место в университете.");
        } else {
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему пора ходить на работу.");
        }

        //task5 System.out.println("Если возраст ребенка равен " + childАge+ ", то ему … (в зависимости от возраста дописать нужное: нельзя кататься на аттракционе, можно кататься на аттракционе в сопровождении / без сопровождения взрослого)");
        int childАge = 2;
        boolean parent = !true;
        if (childАge < 5) {
            System.out.println("Если возраст ребенка равен " + childАge + " лет, то ему нельзя кататься на аттракционе.");
        } else if (childАge > 5 && childАge <= 14) {
            if (parent) {
                System.out.println("Если возраст ребенка равен " + childАge + " лет, то ему можно кататься на аттракционе в сопровождении взрослого.");
            } else {
                System.out.println("Если возраст ребенка равен " + childАge + " лет, то ему нельзя кататься на аттракционе без сопровождения взрослого.");
            }
        } else {
            System.out.println("Если возраст ребенка равен " + childАge + " лет, то ему можно кататься на аттракционе без сопровождения взрослого.");
        }
        //task6
        int stanPosition = 42;
        int sitPosition = 60;
        int stanTicket = 42;
        int sitTicket = 10;
        //boolean freeSitPosition = sitingPosition != sitingSpaceIsOccupied;
        //boolean freeStanPosition = standingPosition != standingSpaceIsOccupied;
        int DifStan = stanPosition - stanTicket;
        int DifSit = sitPosition - sitTicket;
        if (sitPosition > sitTicket && stanPosition > stanTicket) {
            System.out.println("В вагоне есть свободные места: " + DifStan + " стоячих и " + DifSit + " сидячих места.");
        } else if (sitPosition == sitTicket && stanPosition > stanTicket) {
            System.out.println("В вагоне есть свободные места: " + DifStan + " стоячих места, свободных сидячих мест нет.");
        } else if (sitPosition > sitTicket && stanPosition == stanPosition) {
            System.out.println("В вагоне есть свободные места: " + DifSit + " сидячих места места, свободных стоячих мест нет.");
        } else {
            System.out.println("Вагон полностью забит");
        }
        //task7
        int one = 12;
        int two = 24;
        int three = 34;
        if (one > two && one > three) {
            System.out.println("Самое большое число - " + one);
        } else if (two > one && two > three) {
            System.out.println("Самое большое число - " + two);
        } else {
            System.out.println("Самое большое число - " + three);
        }
    }
}