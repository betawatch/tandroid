// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vg7(fw2 fw2Var, int i, byte b) {
        this.a = b;
        this.b = fw2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.accept(Integer.valueOf(i));
                break;
            default:
                fw2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
