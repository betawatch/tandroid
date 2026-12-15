// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z5a extends lo3 {
    public final /* synthetic */ nm3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ ul3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5a(ul3 ul3Var, Activity activity, nm3 nm3Var, int i, int i2, ve3 ve3Var, boolean z, nm3 nm3Var2, Activity activity2) {
        super(activity, nm3Var, i, i2, ve3Var, z);
        this.L0 = ul3Var;
        this.J0 = nm3Var2;
        this.K0 = activity2;
    }

    @Override // fg9
    public final void f() {
        tc9 tc9Var;
        int i = this.C0;
        super.f();
        ul3 ul3Var = this.L0;
        if (!ul3Var.L0 && (tc9Var = ul3Var.b0) != null) {
            tc9Var.A0(0);
            ul3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        ul3Var.c0.e(false, false);
    }
}
