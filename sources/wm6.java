// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym6 b;

    public /* synthetic */ wm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                ym6Var.u();
                e38.f(ym6Var.e).k(e38.H2, Long.valueOf(ym6Var.s.id));
                ym6Var.E(true);
                break;
            case 1:
                ym6Var.A();
                break;
            case 2:
                ym6Var.B();
                break;
            case 3:
                e38.f(ym6Var.e).k(e38.H2, Long.valueOf(ym6Var.j()));
                break;
            case 4:
            case 7:
                ym6Var.G();
                break;
            case 5:
                ym6Var.B();
                break;
            case 6:
                if (!ym6Var.w) {
                    ym6Var.x();
                    break;
                }
                break;
            case 8:
                ym6Var.A();
                break;
            default:
                ym6Var.f();
                break;
        }
    }
}
