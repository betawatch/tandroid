// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y46 implements uf7 {
    public final /* synthetic */ uj5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public y46(LaunchActivity launchActivity, uj5 uj5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = uj5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // uf7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ij.r0((e) m00.g(1, launchActivity.e0), null, ve6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // uf7
    public final void f() {
        try {
            this.a.run();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        ov1 ov1Var = new ov1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            ov1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(ov1Var);
    }
}
