// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z44 extends ncb {
    public final /* synthetic */ byte I3;
    public final /* synthetic */ a54 J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z44(a54 a54Var, Context context, int i, rxb rxbVar, int i2) {
        super(i, rxbVar, context);
        this.J3 = a54Var;
        this.I3 = i2;
    }

    @Override // ncb
    public final boolean I1() {
        return we6.e(8200);
    }

    @Override // ncb
    public final void O1(int i) {
        z24 z24Var;
        r34 r34Var;
        super.O1(i);
        a54 a54Var = this.J3;
        m54 m54Var = a54Var.H;
        z44 z44Var = a54Var.r;
        boolean z = z44Var.getSelectedCategory() == null;
        int i2 = m54.U2;
        m54Var.M(z);
        byte b = this.I3;
        if (b == 1 && (r34Var = m54Var.J) != null) {
            r34Var.n(z44Var.getSelectedCategory() == null);
        } else if (b == 0 && (z24Var = m54Var.C0) != null) {
            z24Var.p0 = z44Var.getSelectedCategory() == null;
            z24Var.invalidate();
        }
        a54Var.g(false);
    }
}
