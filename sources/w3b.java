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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w3b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final yxb g;
    public final de h;
    public final io5 i;
    public final TextView j;
    public du0 k;
    public rf0 l;
    public TextView m;
    public FrameLayout n;
    public u11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public jk t;
    public um5 u;

    public w3b(Context context, yxb yxbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, u3b u3bVar, int i, long j, String str, boolean z, qmc qmcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = u3bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, u3bVar);
        this.g = yxbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? lj7.s1(i).X1(Long.valueOf(j)) : lj7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = ps9.i(context, 1);
        v3b v3bVar = new v3b(this, context);
        v3bVar.addView(i2, h3f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            ezb.X(textView, cyb.s6, yxbVar);
            zu2.p(14.0f, 1, 2131750226, textView, null);
            textView.setGravity(17);
            i2.addView(textView, h3f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            io5 io5Var = new io5(context, yxbVar);
            this.i = io5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(hi6.M0(2131750228, null));
            arrayList.add(hi6.M0(2131750227, null));
            io5Var.b(arrayList, new mg1(this, (byte) 6));
            i2.addView(io5Var, h3f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new s3b(context, tL_starGiftUnique, X1), h3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        ezb.X(textView2, cyb.d5, yxbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, h3f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            jtb jtbVar = new jtb(context, yxbVar);
            s4b.U0(jtbVar, d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            s4b.U0(jtbVar, d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            s4b.U0(jtbVar, d7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                jtbVar.g(hi6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(jtbVar, h3f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        alertDialog$Builder.n(v3bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, yxbVar, qmcVar));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        um5 um5Var;
        jk jkVar = this.t;
        du0 du0Var = this.k;
        jk jkVar2 = jk.b;
        byte b = 1;
        boolean z2 = du0Var != null && jkVar == jkVar2;
        u3b u3bVar = z2 ? null : (u3b) this.r.get(jkVar);
        TextView textView = this.j;
        textView.animate().alpha((u3bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(u3bVar != null || z2);
        this.m.setEnabled(u3bVar != null || z2);
        rf0 rf0Var = this.l;
        boolean z3 = this.k != null;
        if (rf0Var.n != z3) {
            rf0Var.n = z3;
            rf0Var.b();
        }
        rf0 rf0Var2 = this.l;
        if (rf0Var2.e != jkVar) {
            rf0Var2.e = jkVar;
            rf0Var2.b();
        }
        io5 io5Var = this.i;
        if (io5Var != null) {
            io5Var.a(jkVar == jkVar2 ? 1 : 0, z);
        }
        if (jkVar == jkVar2 && (um5Var = this.u) != null && um5Var.W) {
            um5Var.f(true);
        }
        rf0 rf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (rf0Var3 != null) {
            if (jkVar == jkVar3) {
                rf0Var3.setOnClickListener(new mra(this, (byte) 7));
            } else {
                rf0Var3.setOnClickListener(new f20(b));
            }
        }
        u11 u11Var = this.o;
        if (u11Var != null) {
            u11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(jkVar2).d();
            boolean z4 = j == dlc.h(i).e();
            this.m.setText(j9b.W0(hi6.a0(null, null, 2131750231, d), true));
            textView.setText(bm.V2(z4 ? hi6.a0(null, null, 2131750223, d, str) : hi6.a0(null, null, 2131750219, d, str, si3.s(j))));
            return;
        }
        if (u3bVar == null) {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                d7b.u(i, jkVar).E(this.a, this.d, this.p, this.q, new to9(this, jkVar, (byte) 15));
                return;
            }
            return;
        }
        jk jkVar4 = u3bVar.a;
        ik ikVar = u3bVar.c;
        boolean z5 = j == dlc.h(i).e();
        if (jkVar4 == jkVar3) {
            this.m.setText(j9b.U0(hi6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
            textView.setText(bm.V2(z5 ? hi6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str) : hi6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, si3.s(j))));
        }
        if (jkVar4 == jkVar2) {
            this.m.setText(j9b.W0(hi6.a0(null, null, 2131750231, ikVar.d()), true));
            textView.setText(bm.V2(z5 ? hi6.a0(null, null, 2131750223, ikVar.d(), str) : hi6.a0(null, null, 2131750219, ikVar.d(), str, si3.s(j))));
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        io5 io5Var = this.i;
        if (io5Var != null && this.k == null) {
            io5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            um5 um5Var = new um5(this.b, 3);
            um5Var.q(true);
            um5Var.L = Layout.Alignment.ALIGN_NORMAL;
            um5Var.d = 5000L;
            um5Var.u(hi6.M0(2131750225, null));
            um5Var.w();
            this.u = um5Var;
            um5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, h3f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
