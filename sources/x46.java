// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class x46 implements uf7 {
    public final /* synthetic */ tj5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public x46(LaunchActivity launchActivity, tj5 tj5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = tj5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // uf7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ij.r0((e) m00.g(1, launchActivity.e0), null, ue6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // uf7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            zd4.g(e, true);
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
