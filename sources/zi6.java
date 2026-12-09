// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ dj6 c;

    public /* synthetic */ zi6(ej6 ej6Var, dj6 dj6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = dj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dj6 dj6Var = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ej6Var.J;
                arrayList.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(dv7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = ej6Var.J;
                arrayList2.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList2.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(dv7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = ej6Var.J;
                arrayList3.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList3.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(dv7.I4, new Object[0]);
                break;
        }
    }
}
