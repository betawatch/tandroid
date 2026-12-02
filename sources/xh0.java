// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh0 b;

    public /* synthetic */ xh0(zh0 zh0Var, byte b) {
        this.a = b;
        this.b = zh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh0 zh0Var = this.b;
        switch (b) {
            case 0:
                zh0Var.a(null, false);
                break;
            default:
                zh0Var.b(true);
                break;
        }
    }
}
