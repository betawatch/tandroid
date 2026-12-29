// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x66 implements um3, re {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x66(c61 c61Var, bw0 bw0Var, int i, ib9 ib9Var, TextView textView, ubf ubfVar) {
        this.b = c61Var;
        this.c = bw0Var;
        this.a = i;
        this.d = ib9Var;
        this.e = textView;
        this.f = ubfVar;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final k2d k2dVar = (k2d) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final an3 an3Var2 = (an3) this.f;
        String str3 = LaunchActivity.I1;
        final long j = ((bn7) arrayList.get(0)).a;
        final bxb O0 = mk7.w1(launchActivity.S).O0(Long.valueOf(-j));
        final int i3 = this.a;
        if (O0 == null || (!O0.creator && ((tL_chatAdminRights = O0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = fj6.M0(2131754456, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0("AddMembersAlertNamesText", null, 2131754392, faf.r(k2dVar), O0 == null ? "" : O0.title));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131754456, null), new re() { // from class: l76
                @Override // re
                public final void u(ze zeVar2, int i4) {
                    String str4 = LaunchActivity.I1;
                    Bundle m = eu2.m("scrollToTopOnResume", true);
                    long j2 = -j;
                    m.putLong("chat_id", j2);
                    yv1 yv1Var = new yv1(m);
                    int i5 = i3;
                    ex7.f(i5).k(ex7.s, new Object[0]);
                    mk7.w1(i5).k(j2, k2dVar, str2, yv1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.O()).U(yv1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            mk7.w1(i3).I(O0, k2dVar, new ak7() { // from class: k76
                @Override // ak7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.I1;
                    nm.h3(new v76(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, O0, an3Var2, k2dVar, j, str4));
                }
            });
        }
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        c61 c61Var = (c61) this.b;
        bw0 bw0Var = (bw0) this.c;
        ib9 ib9Var = (ib9) this.d;
        TextView textView = (TextView) this.e;
        ubf ubfVar = (ubf) this.f;
        String obj = c61Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            nm.E3(c61Var);
            bw0Var.a(Boolean.FALSE);
            return;
        }
        jb9 f = jb9.f(this.a);
        int i2 = ib9Var == null ? -1 : ib9Var.a;
        ib9 d = f.d(obj);
        if (d == null || d.a == i2) {
            ubfVar.a(obj);
            zeVar.dismiss();
        } else {
            nm.E3(c61Var);
            textView.setText(fj6.M0(2131752605, null));
            bw0Var.a(Boolean.TRUE);
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    public /* synthetic */ x66(LaunchActivity launchActivity, int i, k2d k2dVar, String str, String str2, an3 an3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = k2dVar;
        this.d = str;
        this.e = str2;
        this.f = an3Var;
    }
}
