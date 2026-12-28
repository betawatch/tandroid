// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;
    public final /* synthetic */ dk6 c;

    public /* synthetic */ zj6(ek6 ek6Var, dk6 dk6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = dk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dk6 dk6Var = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ek6Var.M;
                arrayList.remove(dk6Var);
                ek6Var.N.l(dk6Var.a);
                if (arrayList.isEmpty()) {
                    ek6.s();
                }
                yv7.e().k(yv7.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = ek6Var.M;
                arrayList2.remove(dk6Var);
                ek6Var.N.l(dk6Var.a);
                if (arrayList2.isEmpty()) {
                    ek6.s();
                }
                yv7.e().k(yv7.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ek6Var.M;
                arrayList3.remove(dk6Var);
                ek6Var.N.l(dk6Var.a);
                if (arrayList3.isEmpty()) {
                    ek6.s();
                }
                yv7.e().k(yv7.M4, new Object[0]);
                break;
        }
    }
}
