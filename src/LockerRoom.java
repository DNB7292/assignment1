public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least 1");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public String addLocker(int size) {
        if (count >= lockers.length) {
            return "Error: locker room is full";
        }
        if (size < 1 || size > 100) {
            return "Error: a locker size must be 1-100";
        }
        int lockerNumber = count + 1;
        lockers[count] = new Locker(lockerNumber, size);
        count++;
        return "Locker " + lockerNumber + " added";
    }

    private int findOwnerLocker(String studentName) {
        if (studentName == null) {
            return -1;
        }
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree() && current.getOwner().getName().equals(studentName)) {
                return i;
            }
        }
        return -1;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: student is null";
        }
        if (findOwnerLocker(student.getName()) != -1) {
            return "Error: " + student.getName() + " already has a locker";
        }

        int chosenIndex = -1;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree()) {
                continue;
            }
            if (current.getSize() < student.getBagSize()) {
                continue;
            }

            if (chosenIndex == -1) {
                chosenIndex = i;
            } else {
                Locker best = lockers[chosenIndex];
                if (current.getSize() < best.getSize()) {
                    chosenIndex = i;
                } else if (current.getSize() == best.getSize() && current.getNumber() < best.getNumber()) {
                    chosenIndex = i;
                }
            }
        }

        if (chosenIndex == -1) {
            return "Error: no free locker for " + student.getName();
        }

        lockers[chosenIndex].put(student);
        return student.getName() + " -> locker " + lockers[chosenIndex].getNumber()
                + " (" + lockers[chosenIndex].getSize() + " l)";
    }

    public String take(String name) {
        int index = findOwnerLocker(name);
        if (index == -1) {
            return "Error: " + name + " has no locker";
        }
        Locker target = lockers[index];
        target.take();
        return name + " took the bag from locker " + target.getNumber();
    }

    public String where(String name) {
        int index = findOwnerLocker(name);
        if (index == -1) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + lockers[index].getNumber();
    }

    public String getStatus() {
        String result = "";
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            String line;
            if (current.isFree()) {
                line = "Locker " + current.getNumber() + " (" + current.getSize() + " l): free";
            } else {
                Student owner = current.getOwner();
                line = "Locker " + current.getNumber() + " (" + current.getSize() + " l): "
                        + owner.getName() + ", bag " + owner.getBagSize() + " l";
            }
            if (i == 0) {
                result = line;
            } else {
                result = result + "\n" + line;
            }
        }
        return result;
    }

    public String getReport() {
        String result = "";
        int occupiedLockers = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptySpaceSum = 0;

        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            String line;
            if (current.isFree()) {
                freeVolume = freeVolume + current.getSize();
                line = "Locker " + current.getNumber() + " (" + current.getSize() + " l): free";
            } else {
                Student owner = current.getOwner();
                int empty = current.getEmptySpace();
                occupiedLockers++;
                occupiedVolume = occupiedVolume + current.getSize();
                bagsVolume = bagsVolume + owner.getBagSize();
                emptySpaceSum = emptySpaceSum + empty;
                line = "Locker " + current.getNumber() + " (" + current.getSize() + " l): "
                        + owner.getName() + ", bag " + owner.getBagSize() + " l, empty " + empty + " l";
            }
            result = result + line + "\n";
        }

        result = result + "Occupied lockers: " + occupiedLockers + " of " + count + "\n";
        result = result + "Free volume: " + freeVolume + " l\n";
        result = result + "Occupied volume: " + occupiedVolume
                + " l (bags " + bagsVolume + " l, empty " + emptySpaceSum + " l)";
        return result;
    }
}