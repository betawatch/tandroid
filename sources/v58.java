// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ v58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.c = null;
                fv8 fv8Var = y58Var.a;
                if (fv8Var != null) {
                    fv8Var.o2();
                    break;
                }
                break;
            default:
                y58Var.b();
                break;
        }
    }
}
