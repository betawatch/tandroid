// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
