public static double calculateBonus(Employee e)
public static double calculateBonus(Employee e, double percent)

Run-time polymorphism: the overridden calculatePay() and getRole() methods. Java chooses the version while the program runs, based on the object's actual class.

Why the roles are correct: Employee[] is only the reference type, and each element is still an Intern, HourlyEmployee and so on. When toString() calls getRole(), Java runs that object's own version. This is called dynamic method dispatch