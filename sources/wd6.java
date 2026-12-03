// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd6 b;

    public /* synthetic */ wd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                yd6Var.u();
                es7.f(yd6Var.e).k(es7.F2, Long.valueOf(yd6Var.s.id));
                yd6Var.E(true);
                break;
            case 1:
                yd6Var.A();
                break;
            case 2:
                yd6Var.B();
                break;
            case 3:
                es7.f(yd6Var.e).k(es7.F2, Long.valueOf(yd6Var.j()));
                break;
            case 4:
            case 7:
                yd6Var.G();
                break;
            case 5:
                yd6Var.B();
                break;
            case 6:
                if (!yd6Var.w) {
                    yd6Var.x();
                    break;
                }
                break;
            case 8:
                yd6Var.A();
                break;
            default:
                yd6Var.f();
                break;
        }
    }
}
