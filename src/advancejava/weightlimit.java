package advancejava;

class WeightException extends Exception {
    public WeightException(String message) {
        super(message);
    }
}

public class weightlimit {
    void checkWeight(int weight) throws WeightException {
        if (weight > 15) {
            throw new WeightException("Weight is too much");
        } else {
            System.out.println("ready to fly");
        }
    }

    public static void main(String[] args) {
        weightlimit l1 = new weightlimit();
        try {
            l1.checkWeight(17);
        } catch (WeightException e) {
            System.out.println(e.getMessage());
        }
    }
}
