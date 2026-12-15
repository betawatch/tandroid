// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs7 b;

    public /* synthetic */ vr7(bs7 bs7Var, byte b) {
        this.a = b;
        this.b = bs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(bs7Var.h1);
                break;
            default:
                bm.H3(bs7Var.i1.getEditText());
                break;
        }
    }
}
