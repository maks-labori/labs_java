public class Result {
    public final boolean success;
    public final String message;
    public final Good good;

    private Result(boolean success, String message, Good good) {
        this.success = success;
        this.message = message;
        this.good = good;
    }

    public static Result ok(String message, Good good) {
        return new Result(true, message, good);
    }

    public static Result fail(String message) {
        return new Result(false, message, null);
    }
}

