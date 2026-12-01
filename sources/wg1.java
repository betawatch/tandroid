// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wg1 extends ov1 {
    public final /* synthetic */ yx0 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg1(Bundle bundle, yx0 yx0Var) {
        super(bundle);
        this.Nd = yx0Var;
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yx0 yx0Var = this.Nd;
        yx0Var.U(null);
        yx0Var.show();
    }
}
