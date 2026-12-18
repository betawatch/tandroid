// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc9 b;

    public /* synthetic */ wb9(cc9 cc9Var, byte b) {
        this.a = b;
        this.b = cc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc9 cc9Var = this.b;
        switch (b) {
            case 0:
                cc9Var.h0 = true;
                break;
            case 1:
                cc9Var.r();
                break;
            default:
                if (!cc9Var.n0) {
                    w57 w57Var = cc9Var.M;
                    w57Var.getClass();
                    w57Var.V(cc9Var);
                    break;
                }
                break;
        }
    }
}
