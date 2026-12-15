// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class x98 extends TwoStepVerificationActivity {
    public final /* synthetic */ c64 d0;

    public x98(c64 c64Var) {
        this.d0 = c64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        c64 c64Var = this.d0;
        if ((((kl4) c64Var.c) != null || ((b85) c64Var.d) != null) && !c64Var.b) {
            c64Var.f();
        }
        super.onFragmentDestroy();
    }
}
