// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw4 b;

    public /* synthetic */ zv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                if (aw4Var.d.K == aw4Var) {
                    aw4Var.d.a0 = false;
                    aw4Var.d.b0 = null;
                    aw4Var.d.h();
                    break;
                }
                break;
            default:
                if (aw4Var.d.K == aw4Var && !aw4Var.b) {
                    aw4Var.d.a0 = true;
                    Runnable runnable = aw4Var.d.b0;
                    aw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
