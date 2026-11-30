// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ y44 c;

    public /* synthetic */ wa7(ef7 ef7Var, y44 y44Var, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = y44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y44 y44Var = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ik6 ik6Var = y44Var.c;
                int m = ik6Var.m();
                for (int i = 0; i < m; i++) {
                    ef7Var.getNotificationCenter().k(50, Long.valueOf(ik6Var.j(i)), ik6Var.n(i), Boolean.FALSE);
                }
                break;
            case 1:
                ik6 ik6Var2 = y44Var.c;
                int m2 = ik6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ef7Var.getNotificationCenter().k(50, Long.valueOf(ik6Var2.j(i2)), ik6Var2.n(i2), Boolean.FALSE);
                }
                break;
            default:
                ik6 ik6Var3 = y44Var.c;
                if (!ik6Var3.i()) {
                    int m3 = ik6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ef7Var.getNotificationCenter().k(1, Long.valueOf(ik6Var3.j(i3)), ik6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    break;
                }
                break;
        }
    }
}
