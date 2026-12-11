// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v4a extends yn3 {
    public final /* synthetic */ am3 J0;
    public final /* synthetic */ Activity K0;
    public final /* synthetic */ hl3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4a(hl3 hl3Var, Activity activity, am3 am3Var, int i, int i2, he3 he3Var, boolean z, am3 am3Var2, Activity activity2) {
        super(activity, am3Var, i, i2, he3Var, z);
        this.L0 = hl3Var;
        this.J0 = am3Var2;
        this.K0 = activity2;
    }

    @Override // df9
    public final void f() {
        k3a k3aVar;
        int i = this.C0;
        super.f();
        hl3 hl3Var = this.L0;
        if (!hl3Var.L0 && (k3aVar = hl3Var.b0) != null) {
            k3aVar.z0(0);
            hl3Var.L0 = true;
        }
        if (b() != 0 || i == 0 || this.E0 > 0) {
            return;
        }
        hl3Var.c0.e(false, false);
    }
}
