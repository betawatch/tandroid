// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed4 b;
    public final /* synthetic */ dd4 c;

    public /* synthetic */ xc4(ed4 ed4Var, dd4 dd4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = dd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd4 dd4Var = this.c;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                ed4Var.k(dd4Var, null);
                dd4Var.f.freeResources();
                break;
            default:
                dd4Var.l = null;
                ed4Var.H0.remove(dd4Var);
                dd4Var.k = true;
                break;
        }
    }
}
