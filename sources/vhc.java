// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vhc extends u48 {
    public final ys5 c;

    public vhc(String str, ig9 ig9Var) {
        super(str, null, false, 1);
        this.c = ys5.q(ig9Var);
    }

    @Override // u48, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        ys5 ys5Var = this.c;
        if (ys5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + ys5Var;
    }
}
