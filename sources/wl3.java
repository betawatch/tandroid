// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm3 b;

    public /* synthetic */ wl3(dm3 dm3Var, byte b) {
        this.a = b;
        this.b = dm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm3 dm3Var = this.b;
        switch (b) {
            case 0:
                for (rl3 rl3Var : dm3Var.S.f0) {
                    ((w86) rl3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                dm3Var.K();
                break;
        }
    }
}
