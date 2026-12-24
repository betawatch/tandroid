// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;

    public /* synthetic */ z82(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                ax3 ax3Var = bx3Var.d;
                ax3Var.requestFocus();
                bm.I3(ax3Var);
                break;
            default:
                bm.x1(bx3Var.d);
                break;
        }
    }
}
