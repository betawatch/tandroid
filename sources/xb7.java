// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ t54 c;

    public /* synthetic */ xb7(fg7 fg7Var, t54 t54Var, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = t54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t54 t54Var = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = t54Var.c;
                int m = fl6Var.m();
                for (int i = 0; i < m; i++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(fl6Var.j(i)), fl6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                fl6 fl6Var2 = t54Var.c;
                int m2 = fl6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(fl6Var2.j(i2)), fl6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                fl6 fl6Var3 = t54Var.c;
                if (!fl6Var3.i()) {
                    int m3 = fl6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        fg7Var.getNotificationCenter().k(1, Long.valueOf(fl6Var3.j(i3)), fl6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
