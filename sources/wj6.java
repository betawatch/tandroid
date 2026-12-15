// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;
    public final /* synthetic */ ak6 c;

    public /* synthetic */ wj6(bk6 bk6Var, ak6 ak6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = ak6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak6 ak6Var = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bk6Var.J;
                arrayList.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(rv7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = bk6Var.J;
                arrayList2.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList2.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(rv7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = bk6Var.J;
                arrayList3.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList3.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(rv7.I4, new Object[0]);
                break;
        }
    }
}
