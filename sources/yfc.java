// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yfc extends f38 {
    public final is5 c;

    public yfc(String str, se9 se9Var) {
        super(str, null, false, 1);
        this.c = is5.q(se9Var);
    }

    @Override // f38, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        is5 is5Var = this.c;
        if (is5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + is5Var;
    }
}
