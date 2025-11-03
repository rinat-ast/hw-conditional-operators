//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            //task 1
        int age = 17;
        if (age >= 18) {
        System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }else{
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");

        }
        //task2
        int airTemperature = 7;
        if (airTemperature <5) {
            System.out.println("На улице холодно, нужно надеть шапку");
            System.out.println("На улице " + airTemperature + " градусов, надеть шапку." );
        }if (airTemperature > 5){
            System.out.println("Сегодня тепло, можно идти без шапки");
            System.out.println("На улице " + airTemperature + " градусов, можно идти без шапки.");
        }
        //task3
        int carSpeed = 60;
        if (carSpeed < 60) {
            System.out.println("Превышения скорости нет.");
            System.out.println("Если скорость " + carSpeed + ", то можно ездить спокойно».");
        }else {
            System.out.println("Скорость превышена!!!");
            System.out.println("Если скорость " + carSpeed + ", то  придется заплатить штраф.");

    }   //task4 System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить");
        int humanAge = 25;
        if (humanAge >= 2 && humanAge <= 6){
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить в детский сад.");
        }else if (humanAge >= 7 && humanAge <= 17 ) {
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему нужно ходить в школу.");

        }else if (humanAge >= 18 && humanAge <= 24){
            System.out.println("Если возраст человека равен " + humanAge + " лет, то его место в университете.");
        }else{
            System.out.println("Если возраст человека равен " + humanAge + " лет, то ему пора ходить на работу.");
        }

        //task5 System.out.println("Если возраст ребенка равен " + childАge+ ", то ему … (в зависимости от возраста дописать нужное: нельзя кататься на аттракционе, можно кататься на аттракционе в сопровождении / без сопровождения взрослого)");
        int childАge= 2;
        boolean parent = !true;
        if (childАge <5){
            System.out.println("Если возраст ребенка равен " + childАge+ " лет, то ему нельзя кататься на аттракционе.");
        }else if (childАge >5 && childАge <=14){
            if (parent){
                System.out.println("Если возраст ребенка равен " + childАge+ " лет, то ему можно кататься на аттракционе в сопровождении взрослого.");
            }else {
                System.out.println("Если возраст ребенка равен " + childАge+ " лет, то ему нельзя кататься на аттракционе без сопровождения взрослого.");
            }
        }else{
            System.out.println("Если возраст ребенка равен " + childАge+ " лет, то ему можно кататься на аттракционе без сопровождения взрослого.");
        }
        //task6
        int standingPosition = 42;
        int sitingPosition = 60;
        int standingSpaceIsOccupied = 42;
        int sitingSpaceIsOccupied = 10;
        boolean freeSitPosition = sitingPosition != sitingSpaceIsOccupied;
        boolean freeStanPosition = standingPosition != standingSpaceIsOccupied;
        int theDifferenceInStandingPlaces = standingPosition - standingSpaceIsOccupied;
        int theDifferenceInSitingPlaces = sitingPosition - sitingSpaceIsOccupied;
        if (freeSitPosition && freeStanPosition){
            System.out.println("В вагоне есть свободные места: "+ theDifferenceInStandingPlaces + " стоячих и " + theDifferenceInSitingPlaces + " сидячих места.");
        }else if (freeStanPosition && !freeSitPosition){
            System.out.println("В вагоне есть свободные места: "+ theDifferenceInStandingPlaces + " стоячих места, свободных сидячих мест нет.");
        }else if (!freeStanPosition && freeSitPosition){
            System.out.println("В вагоне есть свободные места: " + theDifferenceInSitingPlaces + " сидячих места, свободных стоячих мест нет.");
        }else{
            System.out.println("Вагон уже полностью забит!");
        }
        //task7
        int one = 122;
        int two = 333;
        int three = 1232;
        if (one > two){
            if (one > three){
                System.out.println("Самое большое число - " + one);
            }else{
                System.out.println("Самое большое число - " + three);
            }
        }else if (two > three){
            System.out.println("Самое большое число - " + two);

        }else{
            System.out.println("Самое большое число - " + three);
        }





    }

}