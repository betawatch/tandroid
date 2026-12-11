// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class w39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c49 b;

    public /* synthetic */ w39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                c49Var.e0 = true;
                break;
            case 1:
                c49Var.v();
                break;
            default:
                if (!c49Var.k0) {
                    dz6 dz6Var = c49Var.J;
                    dz6Var.getClass();
                    dz6Var.f(c49Var);
                    break;
                }
                break;
        }
    }
}
