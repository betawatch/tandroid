// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class z33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a43 b;
    public final /* synthetic */ z13 c;

    public /* synthetic */ z33(a43 a43Var, z13 z13Var, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = z13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z13 z13Var = this.c;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(z13Var);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            case 1:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(z13Var);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var3 = a43Var.f;
                if (l33Var3 != null) {
                    l33Var3.a(z13Var);
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
        }
    }
}
