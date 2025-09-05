package LeapYear; 

public class Leap {
    // store the year
    int year;

    // initialize the year
    public Leap(int year) {
        this.year = year;
    }

    // check if the year is a leap year
    public boolean isLeapYear() {
        if (this.year % 400 == 0) {
            return true;                                                                    // divisible by 400 (leap year)
        } else if (this.year % 100 == 0) {
            return false;                                                                   // divisible by 100 but not 400 (not a leap year)
        } else if (this.year % 4 == 0) {
            return true;                                                                    // divisible by 4 but not 100 (leap year)
        } else {
            return false;                                                                   // not divisible by 4 (not a leap year)
        }
    }

    public static void main(String[] args) {
        
        System.out.println("Leap Year Checker");
        System.out.println("[Java] Exercise 2\n");
        
        // TC1 Year 2000 = leap year (true)
        Leap year1 = new Leap(2000);
        System.out.println(year1.year + " is leap year: " + year1.isLeapYear());

        // TC2 Year 1900 = not a leap year (false)
        Leap year2 = new Leap(1900);
        System.out.println(year2.year + " is leap year: " + year2.isLeapYear());

        // TC3 Year 2016 = leap year (true)
        Leap year3 = new Leap(2016);
        System.out.println(year3.year + " is leap year: " + year3.isLeapYear());

        // TC4 Year 2017 = not a leap year (false)
        Leap year4 = new Leap(2017);
        System.out.println(year4.year + " is leap year: " + year4.isLeapYear());
    }
}
