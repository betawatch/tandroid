// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class zp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq5 b;

    public /* synthetic */ zp5(cq5 cq5Var, byte b) {
        this.a = b;
        this.b = cq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cq5 cq5Var = this.b;
        switch (b) {
            case 0:
                hq5 hq5Var = cq5Var.h;
                ThreadLocal threadLocal = hq5.I;
                hq5Var.Q(true);
                break;
            case 1:
                cq5Var.h.u.remove(cq5Var.a.e);
                gl.d3(new zp5(cq5Var, (byte) 3));
                break;
            case 2:
                hq5 hq5Var2 = cq5Var.h;
                ThreadLocal threadLocal2 = hq5.I;
                hq5Var2.Q(true);
                break;
            default:
                vp5 vp5Var = cq5Var.a;
                or7.f(vp5Var.o).k(or7.Z1, vp5Var.e, 1);
                break;
        }
    }
}
