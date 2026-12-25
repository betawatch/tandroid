// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xe6 implements rp7 {
    public final /* synthetic */ mc6 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public xe6(LaunchActivity launchActivity, mc6 mc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = mc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // rp7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            el.r0((e) y50.g(1, launchActivity.h0), null, uo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // rp7
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        wx1 wx1Var = new wx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            wx1Var.g6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(wx1Var);
    }
}
