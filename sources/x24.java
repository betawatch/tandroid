// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class x24 extends xoe {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ y34 c;

    public x24(y34 y34Var, boolean z, Context context) {
        this.c = y34Var;
        this.a = z;
        this.b = context;
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        i34 i34Var = (i34) view;
        if (this.a) {
            i = 1;
        }
        i34Var.a(i);
    }

    @Override // xoe
    public final View d(int i) {
        Context context = this.b;
        y34 y34Var = this.c;
        return i == 1 ? new h34(y34Var, context) : new n34(y34Var, context);
    }

    @Override // xoe
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // xoe
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
