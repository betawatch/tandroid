// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xc6(dd6 dd6Var, String str, byte b) {
        this.a = b;
        this.b = dd6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    dd6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    dd6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    dd6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    dd6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    dd6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    dd6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    dd6Var.y("emailRow");
                    break;
                }
                break;
            case 2:
                dd6Var.x(str);
                break;
            default:
                if (dd6Var.a()) {
                    dd6Var.x(str);
                    break;
                }
                break;
        }
    }
}
