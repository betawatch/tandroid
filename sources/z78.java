// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k88 b;

    public /* synthetic */ z78(k88 k88Var, byte b) {
        this.a = b;
        this.b = k88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k88 k88Var = this.b;
        switch (b) {
            case 0:
                if (k88Var.H) {
                    k88Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                k88Var.h();
                break;
            default:
                int i = k88.r0;
                k88Var.h();
                break;
        }
    }
}
