// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;
    public final /* synthetic */ cj6 c;

    public /* synthetic */ yi6(dj6 dj6Var, cj6 cj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = cj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj6 cj6Var = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dj6Var.J;
                arrayList.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(ru7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = dj6Var.J;
                arrayList2.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList2.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(ru7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = dj6Var.J;
                arrayList3.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList3.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(ru7.I4, new Object[0]);
                break;
        }
    }
}
