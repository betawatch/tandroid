// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm0 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm0 b;

    public /* synthetic */ xm0(zm0 zm0Var, byte b) {
        this.a = b;
        this.b = zm0Var;
    }

    @Override // z0d
    public final void run() {
        byte b = this.a;
        zm0 zm0Var = this.b;
        switch (b) {
            case 0:
                if (!zm0Var.d.isEmpty()) {
                    zm0Var.s = true;
                    break;
                } else {
                    qi3 qi3Var = zm0Var.h;
                    qi3Var.getClass();
                    qi3Var.b();
                    re3.c();
                    break;
                }
            case 1:
                zm0Var.r++;
                zm0Var.u();
                break;
            default:
                u95 u95Var = zm0Var.n;
                if (u95Var != null) {
                    u95Var.a();
                }
                zm0Var.d.clear();
                break;
        }
    }
}
