// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ w56 d;

    public /* synthetic */ xh6(hi6 hi6Var, String str, w56 w56Var, byte b) {
        this.a = b;
        this.b = hi6Var;
        this.c = str;
        this.d = w56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        w56 w56Var = this.d;
        String str = this.c;
        hi6 hi6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new xh6(hi6Var, str, w56Var, b2));
                break;
            default:
                lj7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                w56Var.run();
                hi6Var.Q = false;
                break;
        }
    }
}
