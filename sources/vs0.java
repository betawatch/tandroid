// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vs0 extends yk3 {
    public final /* synthetic */ p I4;
    public final /* synthetic */ xs0 J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs0(xs0 xs0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = xs0Var;
        this.I4 = pVar;
    }

    @Override // yk3
    public final boolean e3() {
        return true;
    }

    @Override // yk3, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xs0 xs0Var = this.J4;
        if (xs0Var.T1) {
            return;
        }
        xs0Var.T1 = true;
        this.I4.a("USER_DECLINED", null);
    }
}
