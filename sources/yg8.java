// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yg8 extends TwoStepVerificationActivity {
    public final /* synthetic */ w94 g0;

    public yg8(w94 w94Var) {
        this.g0 = w94Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        w94 w94Var = this.g0;
        if ((((kb5) w94Var.d) != null || ((td5) w94Var.e) != null) && !w94Var.c) {
            w94Var.f();
        }
        super.onFragmentDestroy();
    }
}
