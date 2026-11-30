// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x26 implements rd7 {
    public final /* synthetic */ sh5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.ChatInvite d;
    public final /* synthetic */ LaunchActivity e;

    public x26(LaunchActivity launchActivity, sh5 sh5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = sh5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override // rd7
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ij.r0((e) b00.g(1, launchActivity.e0), null, sc6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // rd7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        cv1 cv1Var = new cv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            cv1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(cv1Var);
    }
}
