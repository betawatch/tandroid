// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ ib4 c;

    public /* synthetic */ yl7(kq7 kq7Var, ib4 ib4Var, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = ib4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ib4 ib4Var = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                fv6 fv6Var = ib4Var.c;
                int m = fv6Var.m();
                for (int i = 0; i < m; i++) {
                    kq7Var.getNotificationCenter().k(52, Long.valueOf(fv6Var.j(i)), fv6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                fv6 fv6Var2 = ib4Var.c;
                int m2 = fv6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    kq7Var.getNotificationCenter().k(52, Long.valueOf(fv6Var2.j(i2)), fv6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                fv6 fv6Var3 = ib4Var.c;
                if (!fv6Var3.i()) {
                    int m3 = fv6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        kq7Var.getNotificationCenter().k(1, Long.valueOf(fv6Var3.j(i3)), fv6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
