// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w16 implements vk3, fe {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w16(g52 g52Var, kv0 kv0Var, int i, p39 p39Var, TextView textView, rfc rfcVar) {
        this.b = g52Var;
        this.c = kv0Var;
        this.a = i;
        this.d = p39Var;
        this.e = textView;
        this.f = rfcVar;
    }

    @Override // vk3
    public final boolean E() {
        return false;
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final bl3 bl3Var2 = (bl3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((mh7) arrayList.get(0)).a;
        final TLRPC.Chat N0 = ye7.t1(launchActivity.P).N0(Long.valueOf(-j));
        final int i3 = this.a;
        if (N0 == null || (!N0.creator && ((tL_chatAdminRights = N0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = nd6.M0(2131754456, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = hm.S2(nd6.a0("AddMembersAlertNamesText", null, 2131754392, nec.r(user), N0 == null ? "" : N0.title));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.j(nd6.M0(2131754456, null), new fe() { // from class: d26
                @Override // fe
                public final void v(ie ieVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle l = ht2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    zv1 zv1Var = new zv1(l);
                    int i5 = i3;
                    op7.f(i5).k(op7.s, new Object[0]);
                    ye7.t1(i5).k(j2, user, str2, zv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(zv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ye7.t1(i3).I(N0, user, new me7() { // from class: c26
                @Override // me7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    hm.c3(new s26(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, N0, bl3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        g52 g52Var = (g52) this.b;
        kv0 kv0Var = (kv0) this.c;
        p39 p39Var = (p39) this.d;
        TextView textView = (TextView) this.e;
        rfc rfcVar = (rfc) this.f;
        String obj = g52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            hm.z3(g52Var);
            kv0Var.a(Boolean.FALSE);
            return;
        }
        q39 f = q39.f(this.a);
        int i2 = p39Var == null ? -1 : p39Var.a;
        p39 d = f.d(obj);
        if (d == null || d.a == i2) {
            rfcVar.a(obj);
            ieVar.dismiss();
        } else {
            hm.z3(g52Var);
            textView.setText(nd6.M0(2131752611, null));
            kv0Var.a(Boolean.TRUE);
        }
    }

    public /* synthetic */ w16(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, bl3 bl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = bl3Var;
    }
}
