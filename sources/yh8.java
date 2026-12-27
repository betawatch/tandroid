// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class yh8 extends TwoStepVerificationActivity {
    public final /* synthetic */ x94 g0;

    public yh8(x94 x94Var) {
        this.g0 = x94Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        x94 x94Var = this.g0;
        if ((((lb5) x94Var.d) != null || ((ud5) x94Var.e) != null) && !x94Var.c) {
            x94Var.f();
        }
        super.onFragmentDestroy();
    }
}
