// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class y43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b53 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ y43(b53 b53Var, Throwable th, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(new y33(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 != null) {
                    n43Var2.D(new a33(th.getMessage(), (byte) 2));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
        }
    }
}
