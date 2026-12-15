// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ y72(v82 v82Var, int i, byte b) {
        this.a = b;
        this.b = v82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.w0(i, null);
                break;
            case 1:
                v82Var.s0(i);
                break;
            default:
                v82Var.w0(i, null);
                break;
        }
    }
}
