// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h76 b;
    public final /* synthetic */ String c;

    public /* synthetic */ z66(h76 h76Var, String str, byte b) {
        this.a = b;
        this.b = h76Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    h76Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    h76Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    h76Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    h76Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                h76Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    h76Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    h76Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    h76Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (h76Var.a()) {
                    h76Var.w(str);
                    break;
                }
                break;
        }
    }
}
