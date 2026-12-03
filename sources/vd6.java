// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class vd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;

    public /* synthetic */ vd6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.u();
                es7.f(xd6Var.e).k(es7.F2, Long.valueOf(xd6Var.s.id));
                xd6Var.E(true);
                break;
            case 1:
                xd6Var.A();
                break;
            case 2:
                xd6Var.B();
                break;
            case 3:
                es7.f(xd6Var.e).k(es7.F2, Long.valueOf(xd6Var.j()));
                break;
            case 4:
            case 7:
                xd6Var.G();
                break;
            case 5:
                xd6Var.B();
                break;
            case 6:
                if (!xd6Var.w) {
                    xd6Var.x();
                    break;
                }
                break;
            case 8:
                xd6Var.A();
                break;
            default:
                xd6Var.f();
                break;
        }
    }
}
