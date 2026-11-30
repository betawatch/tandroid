// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z0a extends fm3 {
    public final /* synthetic */ gk3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ mj3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0a(mj3 mj3Var, Activity activity, gk3 gk3Var, int i, int i2, lc3 lc3Var, boolean z, gk3 gk3Var2, Activity activity2) {
        super(activity, gk3Var, i, i2, lc3Var, z);
        this.L0 = mj3Var;
        this.J0 = gk3Var2;
        this.K0 = activity2;
    }

    @Override // xa9
    public final void f() {
        yz9 yz9Var;
        int i = this.C0;
        super.f();
        mj3 mj3Var = this.L0;
        if (!mj3Var.L0 && (yz9Var = mj3Var.b0) != null) {
            yz9Var.y0(0);
            mj3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        mj3Var.c0.e(false, false);
    }
}
