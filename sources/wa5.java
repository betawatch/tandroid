// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ya5 c;
    public final /* synthetic */ dr7 d;

    public /* synthetic */ wa5(boolean[] zArr, ya5 ya5Var, dr7 dr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ya5Var;
        this.d = dr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dr7 dr7Var = this.d;
        ya5 ya5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!ya5Var.m) {
                        dr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!ya5Var.m) {
                        dr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
