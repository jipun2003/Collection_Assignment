import java.util.EnumSet;

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY,
    FRIDAY, SATURDAY, SUNDAY
}
class ENumSetDemo {
    public static void main(String[] args) {
        EnumSet<Day> days = EnumSet.allOf(Day.class);
        System.out.println("Days of the Week:");
        for (Day day : days) {
            System.out.println(day);
        }
    }
}