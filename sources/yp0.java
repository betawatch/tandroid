// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yp0 extends d01 {
    public static yp0 n1;
    public final vp0 k1;
    public final yja l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp0(Activity activity, vq0 vq0Var, yja yjaVar, bqd bqdVar, boolean z) {
        super(1, bqdVar, (Context) activity, true);
        byte b = 1;
        this.l1 = yjaVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        an.q3(this, fr2.h(fqd.u0(fqd.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        vp0 vp0Var = new vp0(this, getContext(), yjaVar, bqdVar, vq0Var);
        this.k1 = vp0Var;
        vp0Var.setOverScrollMode(2);
        vp0Var.setClipToPadding(false);
        vp0Var.setAdapter(new wp0(vq0Var, yjaVar));
        vp0Var.setPosition(0);
        this.Q = vp0Var;
        vq0Var.n2 = new up0(this, b2);
        vq0Var.l2 = new rl2(this, yjaVar, (byte) 9);
        yjaVar.o2 = new xp0(this, vq0Var, bqdVar);
        yjaVar.m2 = new up0(this, b);
        if (!z) {
            wp7.w1(this.a).S1().T();
        }
        p51.a(this.c, new d10(b));
    }

    public static void z0(e eVar, bqd bqdVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (n1 != null) {
            return;
        }
        boolean z = bqdVar instanceof ta3;
        e hx0Var = z ? new hx0(eVar) : eVar;
        yp0 yp0Var = new yp0(eVar.getParentActivity(), new vq0(hx0Var, j, prepaidGiveaway), new yja(hx0Var, j), hx0Var.getResourceProvider(), z);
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
        yja yjaVar = this.l1;
        HashSet hashSet = yjaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = yjaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                an.x1(yjaVar.b);
            }
            vp0Var.E(0);
            return;
        }
        byte b = yjaVar.l2;
        Context context = yjaVar.getContext();
        bqd bqdVar = yjaVar.K0;
        sja sjaVar = new sja(yjaVar, (byte) 0);
        byte b2 = 6;
        sja sjaVar2 = new sja(yjaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(2131743284, "UnsavedChanges");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = b != 1 ? b != 2 ? b != 3 ? "" : oo6.M0(2131753551, "BoostingApplyChangesCountries") : oo6.M0(2131753552, "BoostingApplyChangesChannels") : oo6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(oo6.M0(2131754169, "ApplyTheme"), new tg0(sjaVar, b2));
        alertDialog$Builder.g(oo6.M0(2131751329, "Discard"), new tg0(sjaVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
