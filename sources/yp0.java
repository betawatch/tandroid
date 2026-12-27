// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yp0 extends d01 {
    public static yp0 n1;
    public final vp0 k1;
    public final yka l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp0(Activity activity, vq0 vq0Var, yka ykaVar, krd krdVar, boolean z) {
        super(1, krdVar, (Context) activity, true);
        byte b = 1;
        this.l1 = ykaVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        an.q3(this, gr2.h(ord.u0(ord.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        vp0 vp0Var = new vp0(this, getContext(), ykaVar, krdVar, vq0Var);
        this.k1 = vp0Var;
        vp0Var.setOverScrollMode(2);
        vp0Var.setClipToPadding(false);
        vp0Var.setAdapter(new wp0(vq0Var, ykaVar));
        vp0Var.setPosition(0);
        this.Q = vp0Var;
        vq0Var.n2 = new up0(this, b2);
        vq0Var.l2 = new sl2(this, ykaVar, (byte) 9);
        ykaVar.o2 = new xp0(this, vq0Var, krdVar);
        ykaVar.m2 = new up0(this, b);
        if (!z) {
            kq7.w1(this.a).S1().T();
        }
        q51.a(this.c, new d10(b));
    }

    public static void z0(e eVar, krd krdVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (n1 != null) {
            return;
        }
        boolean z = krdVar instanceof ua3;
        e hx0Var = z ? new hx0(eVar) : eVar;
        yp0 yp0Var = new yp0(eVar.getParentActivity(), new vq0(hx0Var, j, prepaidGiveaway), new yka(hx0Var, j), hx0Var.getResourceProvider(), z);
        yp0Var.show();
        n1 = yp0Var;
    }

    @Override // d01
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override // d01
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        vp0 vp0Var = this.k1;
        if (vp0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        yka ykaVar = this.l1;
        HashSet hashSet = ykaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = ykaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                an.x1(ykaVar.b);
            }
            vp0Var.E(0);
            return;
        }
        byte b = ykaVar.l2;
        Context context = ykaVar.getContext();
        krd krdVar = ykaVar.K0;
        tka tkaVar = new tka(ykaVar, (byte) 0);
        byte b2 = 6;
        tka tkaVar2 = new tka(ykaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131743284, "UnsavedChanges");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = b != 1 ? b != 2 ? b != 3 ? "" : qo6.M0(2131753551, "BoostingApplyChangesCountries") : qo6.M0(2131753552, "BoostingApplyChangesChannels") : qo6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(qo6.M0(2131754169, "ApplyTheme"), new tg0(tkaVar, b2));
        alertDialog$Builder.g(qo6.M0(2131751329, "Discard"), new tg0(tkaVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
