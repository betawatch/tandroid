// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x36 implements ml3, nd {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x36(o52 o52Var, jv0 jv0Var, int i, k69 k69Var, TextView textView, qic qicVar) {
        this.b = o52Var;
        this.c = jv0Var;
        this.a = i;
        this.d = k69Var;
        this.e = textView;
        this.f = qicVar;
    }

    @Override // ml3
    public final boolean F() {
        return false;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        o52 o52Var = (o52) this.b;
        jv0 jv0Var = (jv0) this.c;
        k69 k69Var = (k69) this.d;
        TextView textView = (TextView) this.e;
        qic qicVar = (qic) this.f;
        String obj = o52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            pl.B3(o52Var);
            jv0Var.a(Boolean.FALSE);
            return;
        }
        l69 f = l69.f(this.a);
        int i2 = k69Var == null ? -1 : k69Var.a;
        k69 d = f.d(obj);
        if (d == null || d.a == i2) {
            qicVar.a(obj);
            qdVar.dismiss();
        } else {
            pl.B3(o52Var);
            textView.setText(qf6.M0(2131752635, null));
            jv0Var.a(Boolean.TRUE);
        }
    }

    @Override // ml3
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final sl3 sl3Var2 = (sl3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((oj7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = ah7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = qf6.M0(2131754456, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M02;
            qdVar.U = pl.U2(qf6.a0("AddMembersAlertNamesText", null, 2131754392, mhc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            alertDialog$Builder.j(qf6.M0(2131754456, null), new nd() { // from class: e46
                @Override // nd
                public final void n(qd qdVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle k = zt2.k("scrollToTopOnResume", true);
                    long j2 = -j;
                    k.putLong("chat_id", j2);
                    cw1 cw1Var = new cw1(k);
                    int i5 = i3;
                    es7.f(i5).k(es7.s, new Object[0]);
                    ah7.s1(i5).k(j2, user, str2, cw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(cw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            ah7.s1(i3).I(M0, user, new og7() { // from class: d46
                @Override // og7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    pl.e3(new t46(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, sl3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // ml3
    public final boolean t(sl3 sl3Var) {
        return false;
    }

    public /* synthetic */ x36(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, sl3 sl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = sl3Var;
    }
}
