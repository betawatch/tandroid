// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ej6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ej6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ej6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ej6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    ej6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ej6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ej6Var.y("emailRow");
                    break;
                }
                break;
            case 2:
                ej6Var.x(str);
                break;
            default:
                if (ej6Var.a()) {
                    ej6Var.x(str);
                    break;
                }
                break;
        }
    }
}
