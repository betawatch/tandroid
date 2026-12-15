// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ yj6(ck6 ck6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ck6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    bk6 bk6Var = (bk6) arrayList2.get(i);
                    ck6Var.a.k(bk6Var.a, bk6Var);
                }
                bm.f3(new yj6(ck6Var, arrayList, (byte) 1));
                break;
            default:
                ck6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bk6 bk6Var2 = (bk6) arrayList.get(i2);
                    ck6Var.K.k(bk6Var2.a, bk6Var2);
                }
                ck6.q();
                sv7.e().k(sv7.I4, new Object[0]);
                break;
        }
    }
}
