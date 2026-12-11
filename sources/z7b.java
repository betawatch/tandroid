// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z7b extends h8b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ k8b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7b(k8b k8bVar, Context context, ewb ewbVar, boolean z, int i) {
        super(context, ewbVar);
        this.p0 = k8bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // h8b
    public final void e(int i) {
        long j = i;
        k8b k8bVar = this.p0;
        k8bVar.D0(j);
        l61 l61Var = k8bVar.s1;
        if (l61Var != null) {
            l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131744623, jh6.E(j, ',')), k8bVar.I1), true, true);
        }
        if (this.n0) {
            hf6 hf6Var = k8bVar.w1;
            hf6Var.g = j;
            k8bVar.x1.set(hf6Var);
            int i2 = this.o0;
            f(ql5.b(i2, i, 3), ql5.b(i2, i, 4), true);
        }
    }

    @Override // h8b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(ql5.b(i2, i, 3), ql5.b(i2, i, 4), true);
        }
    }
}
