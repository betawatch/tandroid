// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ya6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab6 b;

    public /* synthetic */ ya6(ab6 ab6Var, byte b) {
        this.a = b;
        this.b = ab6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab6 ab6Var = this.b;
        switch (b) {
            case 0:
                ab6Var.u();
                ep7.f(ab6Var.e).k(ep7.G2, Long.valueOf(ab6Var.s.id));
                ab6Var.E(true);
                break;
            case 1:
                ab6Var.A();
                break;
            case 2:
                ab6Var.B();
                break;
            case 3:
                ep7.f(ab6Var.e).k(ep7.G2, Long.valueOf(ab6Var.j()));
                break;
            case 4:
            case 7:
                ab6Var.G();
                break;
            case 5:
                ab6Var.B();
                break;
            case 6:
                if (!ab6Var.w) {
                    ab6Var.x();
                    break;
                }
                break;
            case 8:
                ab6Var.A();
                break;
            default:
                ab6Var.f();
                break;
        }
    }
}
