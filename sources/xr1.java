// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xr1 extends we2 {
    public final /* synthetic */ ov1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr1(ov1 ov1Var, Context context) {
        super(context);
        this.f = ov1Var;
    }

    @Override // we2
    public final void a(boolean z) {
        ov1 ov1Var = this.f;
        ov1Var.F5();
        ov1Var.D5();
        ov1Var.G5();
        ov1Var.H5();
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            ov1Var.N7();
        } else {
            ov1Var.ca = true;
            ov1Var.Qc();
        }
    }
}
