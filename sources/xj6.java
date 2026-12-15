// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xj6(bk6 bk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = bk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ak6 ak6Var = (ak6) arrayList2.get(i);
                    bk6Var.a.k(ak6Var.a, ak6Var);
                }
                bm.f3(new xj6(bk6Var, arrayList, (byte) 1));
                break;
            default:
                bk6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ak6 ak6Var2 = (ak6) arrayList.get(i2);
                    bk6Var.K.k(ak6Var2.a, ak6Var2);
                }
                bk6.q();
                rv7.e().k(rv7.I4, new Object[0]);
                break;
        }
    }
}
