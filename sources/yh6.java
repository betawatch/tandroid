// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ x56 d;

    public /* synthetic */ yh6(ii6 ii6Var, String str, x56 x56Var, byte b) {
        this.a = b;
        this.b = ii6Var;
        this.c = str;
        this.d = x56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        x56 x56Var = this.d;
        String str = this.c;
        ii6 ii6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new yh6(ii6Var, str, x56Var, b2));
                break;
            default:
                mj7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                x56Var.run();
                ii6Var.Q = false;
                break;
        }
    }
}
