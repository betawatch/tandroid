// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vi6(cj6 cj6Var, String str, byte b) {
        this.a = b;
        this.b = cj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    cj6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    cj6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    cj6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    cj6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    cj6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    cj6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    cj6Var.y("emailRow");
                    break;
                }
                break;
            case 2:
                cj6Var.x(str);
                break;
            default:
                if (cj6Var.a()) {
                    cj6Var.x(str);
                    break;
                }
                break;
        }
    }
}
