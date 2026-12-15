// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class xy3 extends nsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ yz3 c;

    public xy3(yz3 yz3Var, boolean z, Context context) {
        this.c = yz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // nsc
    public final void b(View view, int i, int i2) {
        iz3 iz3Var = (iz3) view;
        if (this.a) {
            i = 1;
        }
        iz3Var.a(i);
    }

    @Override // nsc
    public final View d(int i) {
        Context context = this.b;
        yz3 yz3Var = this.c;
        return i == 1 ? new hz3(yz3Var, context) : new nz3(yz3Var, context);
    }

    @Override // nsc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // nsc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
