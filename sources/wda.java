// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wda extends ar3 {
    public final /* synthetic */ bp3 M0;
    public final /* synthetic */ Activity N0;
    public final /* synthetic */ io3 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wda(io3 io3Var, Activity activity, bp3 bp3Var, int i, int i2, pg3 pg3Var, boolean z, bp3 bp3Var2, Activity activity2) {
        super(activity, bp3Var, i, i2, pg3Var, z);
        this.O0 = io3Var;
        this.M0 = bp3Var2;
        this.N0 = activity2;
    }

    @Override // gn9
    public final void f() {
        mca mcaVar;
        int i = this.F0;
        super.f();
        io3 io3Var = this.O0;
        if (!io3Var.O0 && (mcaVar = io3Var.e0) != null) {
            mcaVar.B0(0);
            io3Var.O0 = true;
        }
        if (b() != 0 || i == 0 || this.H0 > 0) {
            return;
        }
        io3Var.f0.e(false, false);
    }
}
