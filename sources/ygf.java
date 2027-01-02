// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ygf extends u18 {
    public final xp5 c;

    public ygf(String str, da9 da9Var) {
        super(str, null, false, 1);
        this.c = xp5.q(da9Var);
    }

    @Override // u18, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        xp5 xp5Var = this.c;
        if (xp5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + xp5Var;
    }
}
