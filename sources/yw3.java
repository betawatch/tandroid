// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax3 b;
    public final /* synthetic */ bx3 c;

    public /* synthetic */ yw3(ax3 ax3Var, bx3 bx3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
        this.c = bx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.c;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                bx3Var.J(ax3Var.a, ax3Var.b);
                break;
            default:
                bx3Var.z(ax3Var.a, ax3Var.b);
                break;
        }
    }
}
