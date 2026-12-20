public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException(
                    "Invalid locker number");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "a locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public boolean isFree() {
        return owner == null;
    }
    public Student getOwner() {
        return owner;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException(
                    "Student is required");
        }

        if (!isFree()) {
            throw new IllegalArgumentException(
                    "Locker is occupied");
        }

        if (student.getBagSize() > size) {
            throw new IllegalArgumentException(
                    "Bag is too big");
        }

        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException(
                    "Locker is empty");
        }

        owner = null;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }
    public String description() {
        String text = "Locker " + number
                + " (" + size + " l): ";

        if (isFree()) {
            return text + "free";
        }

        return text + owner.getName()
                + ", bag " + owner.getBagSize() + " l";
    }
}