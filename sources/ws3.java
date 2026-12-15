// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ws3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct3 b;

    public /* synthetic */ ws3(ct3 ct3Var, byte b) {
        this.a = b;
        this.b = ct3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                ct3Var.b();
                break;
            case 1:
                ct3Var.e = false;
                zs3 zs3Var = ct3Var.s;
                if (zs3Var != null) {
                    zs3Var.a(true);
                    ct3Var.s = null;
                }
                bt3 bt3Var = ct3Var.n;
                if (bt3Var != null) {
                    bt3Var.a();
                }
                ct3Var.c = false;
                ct3Var.d();
                break;
            default:
                if (ct3Var.c && ct3Var.r != null) {
                    ct3Var.n.b(R.raw.error, 3500, fi6.N0("VideoConvertFail"));
                    ct3Var.c = false;
                    ct3Var.d();
                    break;
                }
                break;
        }
    }
}
