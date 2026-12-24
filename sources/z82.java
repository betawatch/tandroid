// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
