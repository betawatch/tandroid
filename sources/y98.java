// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y98 extends TwoStepVerificationActivity {
    public final /* synthetic */ d64 d0;

    public y98(d64 d64Var) {
        this.d0 = d64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        d64 d64Var = this.d0;
        if ((((ll4) d64Var.c) != null || ((c85) d64Var.d) != null) && !d64Var.b) {
            d64Var.f();
        }
        super.onFragmentDestroy();
    }
}
