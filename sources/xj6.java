// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;
    public final /* synthetic */ bk6 c;

    public /* synthetic */ xj6(ck6 ck6Var, bk6 bk6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = bk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bk6 bk6Var = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ck6Var.J;
                arrayList.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(sv7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = ck6Var.J;
                arrayList2.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList2.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(sv7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ck6Var.J;
                arrayList3.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList3.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(sv7.I4, new Object[0]);
                break;
        }
    }
}
