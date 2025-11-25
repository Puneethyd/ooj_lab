class WrongAgeException extends Exception {
    public WrongAgeException(String message) {
        super(message);
    }
}

class Father {
    int fatherAge;
    Father(int age) throws WrongAgeException {
        if (age < 0) {
            throw new WrongAgeException("Father's age cannot be negative!");
        }
        this.fatherAge = age;
    }
}

class Son extends Father {
    int sonAge;
    Son(int fatherAge, int sonAge) throws WrongAgeException {
        super(fatherAge); 
        if (sonAge >= fatherAge) {
            throw new WrongAgeException("Son's age cannot be greater than or equal to Father's age!");
        }
        this.sonAge = sonAge;
    }
}


public class exception {
    public static void main(String[] args) {
        try {
            Son s1 = new Son(45, 20);
            System.out.println("Father's Age: " + s1.fatherAge);
            System.out.println("Son's Age: " + s1.sonAge);
            Son s2 = new Son(-40, 15);

        } catch (WrongAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        try {
            
            Son s3 = new Son(40, 45);
        } catch (WrongAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}



