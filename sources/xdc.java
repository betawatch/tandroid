// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xdc extends l18 {
    public final sq5 c;

    public xdc(String str, yc9 yc9Var) {
        super(str, null, false, 1);
        this.c = sq5.q(yc9Var);
    }

    @Override // l18, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        sq5 sq5Var = this.c;
        if (sq5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + sq5Var;
    }
}
