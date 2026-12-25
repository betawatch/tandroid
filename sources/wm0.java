// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wm0 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym0 b;

    public /* synthetic */ wm0(ym0 ym0Var, byte b) {
        this.a = b;
        this.b = ym0Var;
    }

    @Override // nzc
    public final void run() {
        byte b = this.a;
        ym0 ym0Var = this.b;
        switch (b) {
            case 0:
                if (!ym0Var.d.isEmpty()) {
                    ym0Var.s = true;
                    break;
                } else {
                    oi3 oi3Var = ym0Var.h;
                    oi3Var.getClass();
                    oi3Var.b();
                    pe3.c();
                    break;
                }
            case 1:
                ym0Var.r++;
                ym0Var.u();
                break;
            default:
                s95 s95Var = ym0Var.n;
                if (s95Var != null) {
                    s95Var.a();
                }
                ym0Var.d.clear();
                break;
        }
    }
}
