// default package

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xwa {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final wqb g;
    public final ie h;
    public final tj5 i;
    public final TextView j;
    public vt0 k;
    public if0 l;
    public TextView m;
    public FrameLayout n;
    public l11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public pk t;
    public ei5 u;

    public xwa(Context context, wqb wqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, vwa vwaVar, int i, long j, String str, boolean z, kfc kfcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        pk pkVar = vwaVar.a;
        this.t = pkVar;
        hashMap.put(pkVar, vwaVar);
        this.g = wqbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject Y1 = j >= 0 ? ye7.t1(i).Y1(Long.valueOf(j)) : ye7.t1(i).N0(Long.valueOf(-j));
        LinearLayout j2 = mk9.j(context, 1);
        wwa wwaVar = new wwa(this, context);
        wwaVar.addView(j2, dve.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            asb.X(textView, brb.y6, wqbVar);
            ht2.r(14.0f, 1, 2131750204, textView, null);
            textView.setGravity(17);
            j2.addView(textView, dve.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            tj5 tj5Var = new tj5(context, wqbVar);
            this.i = tj5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(nd6.M0(2131750206, null));
            arrayList.add(nd6.M0(2131750205, null));
            tj5Var.b(arrayList, new zf1(this, (byte) 6));
            j2.addView(tj5Var, dve.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new twa(context, tL_starGiftUnique, Y1), dve.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        asb.X(textView2, brb.j5, wqbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, dve.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            hmb hmbVar = new hmb(context, wqbVar);
            sxa.a1(hmbVar, e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            sxa.a1(hmbVar, e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            sxa.a1(hmbVar, e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                dj0.h();
                hmbVar.g(nd6.M0(2131749330, null), b10.i("~", dj0.f(tL_starGiftUnique.value_currency, dj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(hmbVar, dve.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        alertDialog$Builder.n(wwaVar);
        alertDialog$Builder.j("_", new eh(this, context, i, wqbVar, kfcVar));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        ei5 ei5Var;
        pk pkVar = this.t;
        vt0 vt0Var = this.k;
        pk pkVar2 = pk.b;
        byte b = 1;
        boolean z2 = vt0Var != null && pkVar == pkVar2;
        vwa vwaVar = z2 ? null : (vwa) this.r.get(pkVar);
        TextView textView = this.j;
        textView.animate().alpha((vwaVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(vwaVar != null || z2);
        this.m.setEnabled(vwaVar != null || z2);
        if0 if0Var = this.l;
        boolean z3 = this.k != null;
        if (if0Var.n != z3) {
            if0Var.n = z3;
            if0Var.b();
        }
        if0 if0Var2 = this.l;
        if (if0Var2.e != pkVar) {
            if0Var2.e = pkVar;
            if0Var2.b();
        }
        tj5 tj5Var = this.i;
        if (tj5Var != null) {
            tj5Var.a(pkVar == pkVar2 ? 1 : 0, z);
        }
        if (pkVar == pkVar2 && (ei5Var = this.u) != null && ei5Var.W) {
            ei5Var.f(true);
        }
        if0 if0Var3 = this.l;
        pk pkVar3 = pk.a;
        if (if0Var3 != null) {
            if (pkVar == pkVar3) {
                if0Var3.setOnClickListener(new ama(this, (byte) 5));
            } else {
                if0Var3.setOnClickListener(new x10(b));
            }
        }
        l11 l11Var = this.o;
        if (l11Var != null) {
            l11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(pkVar2).d();
            boolean z4 = j == aec.h(i).e();
            this.m.setText(h2b.V0(nd6.a0(null, null, 2131750209, d), true));
            textView.setText(hm.S2(z4 ? nd6.a0(null, null, 2131750201, d, str) : nd6.a0(null, null, 2131750197, d, str, fh3.s(j))));
            return;
        }
        if (vwaVar == null) {
            l11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(pkVar)) {
                e0b.u(i, pkVar).E(this.a, this.d, this.p, this.q, new xt9(this, pkVar, (byte) 12));
                return;
            }
            return;
        }
        pk pkVar4 = vwaVar.a;
        ok okVar = vwaVar.c;
        boolean z5 = j == aec.h(i).e();
        if (pkVar4 == pkVar3) {
            this.m.setText(h2b.T0(nd6.H(',', "Gift2BuyDoPrice2", (int) okVar.a())));
            textView.setText(hm.S2(z5 ? nd6.K("Gift2BuyPriceSelfText", (int) okVar.a(), ',', str) : nd6.K("Gift2BuyPriceText", (int) okVar.a(), ',', str, fh3.s(j))));
        }
        if (pkVar4 == pkVar2) {
            this.m.setText(h2b.V0(nd6.a0(null, null, 2131750209, okVar.d()), true));
            textView.setText(hm.S2(z5 ? nd6.a0(null, null, 2131750201, okVar.d(), str) : nd6.a0(null, null, 2131750197, okVar.d(), str, fh3.s(j))));
        }
    }

    public final void b() {
        ie ieVar = this.h;
        ieVar.Y0 = true;
        ieVar.show();
        this.m = (TextView) ieVar.c(-1);
        this.l = ieVar.a1;
        this.n = ieVar.Z0;
        tj5 tj5Var = this.i;
        if (tj5Var != null && this.k == null) {
            tj5Var.setVisibility(8);
            this.t = pk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ei5 ei5Var = new ei5(this.b, 3);
            ei5Var.q(true);
            ei5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ei5Var.d = 5000L;
            ei5Var.u(nd6.M0(2131750203, null));
            ei5Var.w();
            this.u = ei5Var;
            ei5Var.setPadding(hm.L(7.33f), 0, hm.L(7.33f), 0);
            this.n.addView(this.u, dve.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
