// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj8 b;

    public /* synthetic */ zi8(jj8 jj8Var, byte b) {
        this.a = b;
        this.b = jj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj8 jj8Var = this.b;
        switch (b) {
            case 0:
                if (jj8Var.K) {
                    jj8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                jj8Var.h();
                break;
            default:
                int i = jj8.u0;
                jj8Var.h();
                break;
        }
    }
}
