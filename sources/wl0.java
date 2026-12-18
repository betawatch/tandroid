// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wl0 implements oyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl0 b;

    public /* synthetic */ wl0(yl0 yl0Var, byte b) {
        this.a = b;
        this.b = yl0Var;
    }

    @Override // oyc
    public final void run() {
        byte b = this.a;
        yl0 yl0Var = this.b;
        switch (b) {
            case 0:
                if (!yl0Var.d.isEmpty()) {
                    yl0Var.s = true;
                    break;
                } else {
                    lh3 lh3Var = yl0Var.h;
                    lh3Var.getClass();
                    lh3Var.b();
                    nd3.c();
                    break;
                }
            case 1:
                yl0Var.r++;
                yl0Var.u();
                break;
            default:
                l85 l85Var = yl0Var.n;
                if (l85Var != null) {
                    l85Var.a();
                }
                yl0Var.d.clear();
                break;
        }
    }
}
