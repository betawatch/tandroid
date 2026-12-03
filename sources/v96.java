// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ v96(da6 da6Var, String str, byte b) {
        this.a = b;
        this.b = da6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    da6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    da6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    da6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    da6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                da6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    da6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    da6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    da6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (da6Var.a()) {
                    da6Var.w(str);
                    break;
                }
                break;
        }
    }
}
