// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b23 b;
    public final /* synthetic */ g13 c;

    public /* synthetic */ x13(b23 b23Var, g13 g13Var, byte b) {
        this.a = b;
        this.b = b23Var;
        this.c = g13Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        b23 b23Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = b23Var.f;
                if (s23Var != null) {
                    s23Var.a(obj);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = b23Var.f;
                if (s23Var2 == null) {
                    xt5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new f13("No provider data returned", (byte) 2);
                }
                s23Var2.a(obj);
                return;
        }
    }
}
