// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zfc extends g38 {
    public final js5 c;

    public zfc(String str, te9 te9Var) {
        super(str, null, false, 1);
        this.c = js5.q(te9Var);
    }

    @Override // g38, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        js5 js5Var = this.c;
        if (js5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + js5Var;
    }
}
