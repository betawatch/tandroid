// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ws6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ws6(ys6 ys6Var, int i, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ys6Var.b.q(i);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ys6Var.b.q(i);
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ys6Var.b.q(i);
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            default:
                try {
                    ys6Var.b.q(i);
                    break;
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
        }
    }
}
