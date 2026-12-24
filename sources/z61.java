// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g71 b;

    public /* synthetic */ z61(g71 g71Var, byte b) {
        this.a = b;
        this.b = g71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g71 g71Var = this.b;
        switch (b) {
            case 0:
                g71Var.q0();
                break;
            case 1:
                g71Var.u0();
                break;
            default:
                z61 z61Var = g71Var.e;
                cn.r(z61Var);
                cn.h3(z61Var, 5000L);
                break;
        }
    }
}
