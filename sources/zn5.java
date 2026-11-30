// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class zn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co5 b;

    public /* synthetic */ zn5(co5 co5Var, byte b) {
        this.a = b;
        this.b = co5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        co5 co5Var = this.b;
        switch (b) {
            case 0:
                ho5 ho5Var = co5Var.h;
                ThreadLocal threadLocal = ho5.I;
                ho5Var.Q(true);
                break;
            case 1:
                co5Var.h.u.remove(co5Var.a.e);
                gl.d3(new zn5(co5Var, (byte) 3));
                break;
            case 2:
                ho5 ho5Var2 = co5Var.h;
                ThreadLocal threadLocal2 = ho5.I;
                ho5Var2.Q(true);
                break;
            default:
                vn5 vn5Var = co5Var.a;
                ep7.f(vn5Var.o).k(ep7.Z1, vn5Var.e, 1);
                break;
        }
    }
}
