// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;

    public /* synthetic */ z51(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.q0();
                break;
            case 1:
                g61Var.u0();
                break;
            default:
                z51 z51Var = g61Var.e;
                cm.r(z51Var);
                cm.g3(z51Var, 5000L);
                break;
        }
    }
}
