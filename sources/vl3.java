// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm3 b;

    public /* synthetic */ vl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                for (ql3 ql3Var : cm3Var.S.f0) {
                    ((u86) ql3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                cm3Var.K();
                break;
        }
    }
}
