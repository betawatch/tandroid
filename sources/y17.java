// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t64 b;
    public final /* synthetic */ f17 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ a27 e;

    public /* synthetic */ y17(a27 a27Var, t64 t64Var, f17 f17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = a27Var;
        this.b = t64Var;
        this.c = f17Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        f17 f17Var = this.c;
        a27 a27Var = this.e;
        t64 t64Var = this.b;
        switch (b) {
            case 0:
                t64Var.n0(a27Var, f17Var, arrayList);
                break;
            default:
                t64Var.n0(a27Var, f17Var, arrayList);
                break;
        }
    }
}
