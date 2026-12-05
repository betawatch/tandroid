// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z3a extends qn3 {
    public final /* synthetic */ rl3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ yk3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3a(yk3 yk3Var, Activity activity, rl3 rl3Var, int i, int i2, yd3 yd3Var, boolean z, rl3 rl3Var2, Activity activity2) {
        super(activity, rl3Var, i, i2, yd3Var, z);
        this.L0 = yk3Var;
        this.J0 = rl3Var2;
        this.K0 = activity2;
    }

    @Override // yd9
    public final void f() {
        y2a y2aVar;
        int i = this.C0;
        super.f();
        yk3 yk3Var = this.L0;
        if (!yk3Var.L0 && (y2aVar = yk3Var.b0) != null) {
            y2aVar.z0(0);
            yk3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        yk3Var.c0.e(false, false);
    }
}
