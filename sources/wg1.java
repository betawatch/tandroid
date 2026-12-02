// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
