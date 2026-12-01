// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
