// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;

    public /* synthetic */ vi6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                m31.u(cj6Var.getParentActivity(), xo6.M0(2131745715, null));
                break;
            case 1:
                cj6Var.r.d.requestFocus();
                cn.I3(cj6Var.r.d);
                break;
            default:
                cj6Var.r.d.clearFocus();
                cn.x1(cj6Var.r.d);
                break;
        }
    }
}
