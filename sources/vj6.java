// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ vj6(zj6 zj6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = zj6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yj6 yj6Var = (yj6) arrayList2.get(i);
                    zj6Var.a.k(yj6Var.a, yj6Var);
                }
                bm.f3(new vj6(zj6Var, arrayList, (byte) 1));
                break;
            default:
                zj6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yj6 yj6Var2 = (yj6) arrayList.get(i2);
                    zj6Var.K.k(yj6Var2.a, yj6Var2);
                }
                zj6.q();
                ov7.e().k(ov7.I4, new Object[0]);
                break;
        }
    }
}
