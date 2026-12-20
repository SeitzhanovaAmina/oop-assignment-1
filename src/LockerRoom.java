public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException(
                    "capacity must be positive");
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException(
                    "the locker room is full");
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (!locker.isFree() &&
                    locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }

        return null;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: a student is required";
        }

        String name = student.getName();

        if (find(name) != null) {
            return "Error: " + name + " already has a locker";
        }

        Locker best = null;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            if (locker.isFree() &&
                    locker.getSize() >= student.getBagSize()) {

                if (best == null ||
                        locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + name;
        }

        best.put(student);

        return name + " -> locker " + best.getNumber()
                + " (" + best.getSize() + " l)";
    }

    public String take(String name) {
        Locker locker = find(name);

        if (locker == null) {
            return "Error: " + name + " has no locker";
        }

        locker.take();

        return name + " took the bag from locker "
                + locker.getNumber();
    }

    public String status() {
        String text = "";

        for (int i = 0; i < count; i++) {
            text += lockers[i].description() + "\n";
        }

        return text;
    }

    public String where(String name) {
        Locker locker = find(name);

        if (locker == null) {
            return "Error: " + name + " has no locker";
        }

        return name + ": locker " + locker.getNumber();
    }

    public String report() {
        String text = "";

        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int empty = 0;

        for (int i = 0; i < count; i++) {

            Locker locker = lockers[i];

            text += locker.description();

            if (locker.isFree()) {

                freeVolume += locker.getSize();

            } else {

                occupied++;

                occupiedVolume += locker.getSize();

                empty += locker.getEmptySpace();

                text += ", empty "
                        + locker.getEmptySpace() + " l";
            }

            text += "\n";
        }

        int bags = occupiedVolume - empty;

        text += "Occupied lockers: "
                + occupied + " of " + count + "\n";

        text += "Free volume: "
                + freeVolume + " l\n";

        text += "Occupied volume: "
                + occupiedVolume + " l (bags "
                + bags + " l, empty "
                + empty + " l)";

        return text;
    }
}