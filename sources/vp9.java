// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vp9(gr9 gr9Var, int i, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.l4(i);
                break;
            case 1:
                gr9Var.k4(i);
                break;
            case 2:
                gr9Var.m4(i);
                break;
            default:
                gr9Var.scrollBy(0, i);
                break;
        }
    }
}
