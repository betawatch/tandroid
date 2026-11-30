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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xxa {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final trb g;
    public final id h;
    public final ck5 i;
    public final TextView j;
    public us0 k;
    public ie0 l;
    public TextView m;
    public FrameLayout n;
    public m01 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public pj t;
    public ni5 u;

    public xxa(Context context, trb trbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, vxa vxaVar, int i, long j, String str, boolean z, ggc ggcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        pj pjVar = vxaVar.a;
        this.t = pjVar;
        hashMap.put(pjVar, vxaVar);
        this.g = trbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? ef7.s1(i).X1(Long.valueOf(j)) : ef7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = jl9.i(context, 1);
        wxa wxaVar = new wxa(this, context);
        wxaVar.addView(i2, rwe.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            vsb.X(textView, xrb.y6, trbVar);
            ls2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, rwe.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            ck5 ck5Var = new ck5(context, trbVar);
            this.i = ck5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(xd6.M0(2131750230, null));
            arrayList.add(xd6.M0(2131750229, null));
            ck5Var.b(arrayList, new bf1(this, (byte) 6));
            i2.addView(ck5Var, rwe.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new txa(context, tL_starGiftUnique, X1), rwe.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        vsb.X(textView2, xrb.j5, trbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, rwe.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            fnb fnbVar = new fnb(context, trbVar);
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            sya.a1(fnbVar, e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                di0.h();
                fnbVar.g(xd6.M0(2131749354, null), b00.i("~", di0.f(tL_starGiftUnique.value_currency, di0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(fnbVar, rwe.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        alertDialog$Builder.n(wxaVar);
        alertDialog$Builder.j("_", new eg(this, context, i, trbVar, ggcVar));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        ni5 ni5Var;
        pj pjVar = this.t;
        us0 us0Var = this.k;
        pj pjVar2 = pj.b;
        byte b = 1;
        boolean z3 = us0Var != null && pjVar == pjVar2;
        vxa vxaVar = z3 ? null : (vxa) this.r.get(pjVar);
        TextView textView = this.j;
        textView.animate().alpha((vxaVar != null || z3) ? 1.0f : 0.25f).start();
        textView.setEnabled(vxaVar != null || z3);
        this.m.setEnabled(vxaVar != null || z3);
        ie0 ie0Var = this.l;
        boolean z4 = this.k != null;
        if (ie0Var.n != z4) {
            ie0Var.n = z4;
            ie0Var.b();
        }
        ie0 ie0Var2 = this.l;
        if (ie0Var2.e != pjVar) {
            ie0Var2.e = pjVar;
            ie0Var2.b();
        }
        ck5 ck5Var = this.i;
        if (ck5Var != null) {
            ck5Var.a(pjVar == pjVar2 ? 1 : 0, z);
        }
        if (pjVar == pjVar2 && (ni5Var = this.u) != null && ni5Var.W) {
            ni5Var.f(true);
        }
        ie0 ie0Var3 = this.l;
        byte b2 = 2;
        pj pjVar3 = pj.a;
        if (ie0Var3 != null) {
            if (pjVar == pjVar3) {
                ie0Var3.setOnClickListener(new iwa(this, b2));
            } else {
                ie0Var3.setOnClickListener(new x00(b));
            }
        }
        m01 m01Var = this.o;
        if (m01Var != null) {
            m01Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z3) {
            String d = this.a.getResellAmount(pjVar2).d();
            boolean z5 = j == wec.h(i).e();
            this.m.setText(h3b.U0(xd6.a0(null, null, 2131750233, d), true));
            textView.setText(hl.T2(z5 ? xd6.a0(null, null, 2131750225, d, str) : xd6.a0(null, null, 2131750221, d, str, ig3.s(j))));
            return;
        }
        if (vxaVar == null) {
            m01 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(pjVar)) {
                e1b.u(i, pjVar).E(this.a, this.d, this.p, this.q, new wu9(this, pjVar, (byte) 12));
                return;
            }
            return;
        }
        pj pjVar4 = vxaVar.a;
        oj ojVar = vxaVar.c;
        boolean z6 = j == wec.h(i).e();
        if (pjVar4 == pjVar3) {
            boolean z7 = z6;
            this.m.setText(h3b.S0(xd6.H(',', "Gift2BuyDoPrice2", (int) ojVar.a())));
            z2 = z7;
            textView.setText(hl.T2(z7 ? xd6.K("Gift2BuyPriceSelfText", (int) ojVar.a(), ',', str) : xd6.K("Gift2BuyPriceText", (int) ojVar.a(), ',', str, ig3.s(j))));
        } else {
            z2 = z6;
        }
        if (pjVar4 == pjVar2) {
            this.m.setText(h3b.U0(xd6.a0(null, null, 2131750233, ojVar.d()), true));
            textView.setText(hl.T2(z2 ? xd6.a0(null, null, 2131750225, ojVar.d(), str) : xd6.a0(null, null, 2131750221, ojVar.d(), str, ig3.s(j))));
        }
    }

    public final void b() {
        id idVar = this.h;
        idVar.Y0 = true;
        idVar.show();
        this.m = (TextView) idVar.c(-1);
        this.l = idVar.a1;
        this.n = idVar.Z0;
        ck5 ck5Var = this.i;
        if (ck5Var != null && this.k == null) {
            ck5Var.setVisibility(8);
            this.t = pj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ni5 ni5Var = new ni5(this.b, 3);
            ni5Var.q(true);
            ni5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ni5Var.d = 5000L;
            ni5Var.u(xd6.M0(2131750227, null));
            ni5Var.w();
            this.u = ni5Var;
            ni5Var.setPadding(hl.M(7.33f), 0, hl.M(7.33f), 0);
            this.n.addView(this.u, rwe.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
