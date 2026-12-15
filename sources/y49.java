// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class y49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e59 b;

    public /* synthetic */ y49(e59 e59Var, byte b) {
        this.a = b;
        this.b = e59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e59 e59Var = this.b;
        switch (b) {
            case 0:
                e59Var.e0 = true;
                break;
            case 1:
                e59Var.x();
                break;
            default:
                if (!e59Var.k0) {
                    yz6 yz6Var = e59Var.J;
                    yz6Var.getClass();
                    yz6Var.c(e59Var);
                    break;
                }
                break;
        }
    }
}
