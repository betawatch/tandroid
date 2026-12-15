// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm9 b;

    public /* synthetic */ zl9(dm9 dm9Var, byte b) {
        this.a = b;
        this.b = dm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm9 dm9Var = this.b;
        switch (b) {
            case 0:
                dm9Var.T0();
                break;
            default:
                dm9Var.d2.O(true);
                bm.g3(new zl9(dm9Var, (byte) 0), 150L);
                break;
        }
    }
}
