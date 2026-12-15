// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df4 b;

    public /* synthetic */ ye4(df4 df4Var, byte b) {
        this.a = b;
        this.b = df4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = df4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = df4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
