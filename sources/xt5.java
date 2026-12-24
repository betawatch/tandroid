// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au5 b;

    public /* synthetic */ xt5(au5 au5Var, byte b) {
        this.a = b;
        this.b = au5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        au5 au5Var = this.b;
        switch (b) {
            case 0:
                fu5 fu5Var = au5Var.h;
                ThreadLocal threadLocal = fu5.I;
                fu5Var.R(true);
                break;
            case 1:
                au5Var.h.u.remove(au5Var.a.e);
                bm.g3(new xt5(au5Var, (byte) 3));
                break;
            case 2:
                fu5 fu5Var2 = au5Var.h;
                ThreadLocal threadLocal2 = fu5.I;
                fu5Var2.R(true);
                break;
            default:
                tt5 tt5Var = au5Var.a;
                xw7.f(tt5Var.o).k(xw7.b2, tt5Var.e, 1);
                break;
        }
    }
}
