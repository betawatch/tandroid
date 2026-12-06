// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class x78 extends TwoStepVerificationActivity {
    public final /* synthetic */ k54 e0;

    public x78(k54 k54Var) {
        this.e0 = k54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        k54 k54Var = this.e0;
        if ((((sk4) k54Var.c) != null || ((f65) k54Var.d) != null) && !k54Var.b) {
            k54Var.f();
        }
        super.onFragmentDestroy();
    }
}
