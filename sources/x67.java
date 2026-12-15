// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g77 b;

    public /* synthetic */ x67(g77 g77Var, byte b) {
        this.a = b;
        this.b = g77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g77 g77Var = this.b;
        switch (b) {
            case 0:
                g77Var.e();
                break;
            case 1:
                g77.k(g77Var.q, true, true);
                break;
            default:
                g77Var.e();
                break;
        }
    }
}
