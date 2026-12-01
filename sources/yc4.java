// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;
    public final /* synthetic */ ed4 c;

    public /* synthetic */ yc4(fd4 fd4Var, ed4 ed4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = ed4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.c;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                fd4Var.k(ed4Var, null);
                ed4Var.f.freeResources();
                break;
            default:
                ed4Var.l = null;
                fd4Var.H0.remove(ed4Var);
                ed4Var.k = true;
                break;
        }
    }
}
