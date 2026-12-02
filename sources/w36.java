// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w36 implements ll3, md {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w36(n52 n52Var, iv0 iv0Var, int i, k69 k69Var, TextView textView, qic qicVar) {
        this.b = n52Var;
        this.c = iv0Var;
        this.a = i;
        this.d = k69Var;
        this.e = textView;
        this.f = qicVar;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        n52 n52Var = (n52) this.b;
        iv0 iv0Var = (iv0) this.c;
        k69 k69Var = (k69) this.d;
        TextView textView = (TextView) this.e;
        qic qicVar = (qic) this.f;
        String obj = n52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            ol.A3(n52Var);
            iv0Var.a(Boolean.FALSE);
            return;
        }
        l69 f = l69.f(this.a);
        int i2 = k69Var == null ? -1 : k69Var.a;
        k69 d = f.d(obj);
        if (d == null || d.a == i2) {
            qicVar.a(obj);
            pdVar.dismiss();
        } else {
            ol.A3(n52Var);
            textView.setText(pf6.M0(2131752635, null));
            iv0Var.a(Boolean.TRUE);
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final rl3 rl3Var2 = (rl3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((oj7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = zg7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = pf6.M0(2131754456, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M02;
            pdVar.U = ol.T2(pf6.a0("AddMembersAlertNamesText", null, 2131754392, mhc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            alertDialog$Builder.j(pf6.M0(2131754456, null), new md() { // from class: d46
                @Override // md
                public final void n(pd pdVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    long j2 = -j;
                    l.putLong("chat_id", j2);
                    bw1 bw1Var = new bw1(l);
                    int i5 = i3;
                    es7.f(i5).k(es7.s, new Object[0]);
                    zg7.s1(i5).k(j2, user, str2, bw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(bw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            zg7.s1(i3).I(M0, user, new ng7() { // from class: c46
                @Override // ng7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    ol.d3(new s46(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, rl3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public /* synthetic */ w36(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, rl3 rl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = rl3Var;
    }
}
