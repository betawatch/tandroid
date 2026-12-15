// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a00 b;

    public /* synthetic */ v9a(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(((z8a) a00Var.g2).h);
                break;
            default:
                a00Var.requestFocus();
                break;
        }
    }
}
