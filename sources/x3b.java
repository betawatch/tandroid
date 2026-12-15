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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x3b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final ayb g;
    public final de h;
    public final jo5 i;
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
    public vm5 u;

    public x3b(Context context, ayb aybVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, v3b v3bVar, int i, long j, String str, boolean z, smc smcVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        jk jkVar = v3bVar.a;
        this.t = jkVar;
        hashMap.put(jkVar, v3bVar);
        this.g = aybVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? mj7.s1(i).X1(Long.valueOf(j)) : mj7.s1(i).M0(Long.valueOf(-j));
        LinearLayout i2 = qs9.i(context, 1);
        w3b w3bVar = new w3b(this, context);
        w3bVar.addView(i2, j3f.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            gzb.X(textView, eyb.s6, aybVar);
            zu2.p(14.0f, 1, 2131750226, textView, null);
            textView.setGravity(17);
            i2.addView(textView, j3f.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            jo5 jo5Var = new jo5(context, aybVar);
            this.i = jo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ii6.M0(2131750228, null));
            arrayList.add(ii6.M0(2131750227, null));
            jo5Var.b(arrayList, new mg1(this, (byte) 6));
            i2.addView(jo5Var, j3f.t(-2, -2, 1, 18, 0, 18, 12));
        }
        i2.addView(new t3b(context, tL_starGiftUnique, X1), j3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        gzb.X(textView2, eyb.d5, aybVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, j3f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            mtb mtbVar = new mtb(context, aybVar);
            t4b.U0(mtbVar, e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            t4b.U0(mtbVar, e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            t4b.U0(mtbVar, e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                mj0.h();
                mtbVar.g(ii6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(mtbVar, j3f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        alertDialog$Builder.n(w3bVar);
        alertDialog$Builder.j("_", new yg(this, context, i, aybVar, smcVar));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        vm5 vm5Var;
        jk jkVar = this.t;
        du0 du0Var = this.k;
        jk jkVar2 = jk.b;
        byte b = 1;
        boolean z2 = du0Var != null && jkVar == jkVar2;
        v3b v3bVar = z2 ? null : (v3b) this.r.get(jkVar);
        TextView textView = this.j;
        textView.animate().alpha((v3bVar != null || z2) ? 1.0f : 0.25f).start();
        textView.setEnabled(v3bVar != null || z2);
        this.m.setEnabled(v3bVar != null || z2);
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
        jo5 jo5Var = this.i;
        if (jo5Var != null) {
            jo5Var.a(jkVar == jkVar2 ? 1 : 0, z);
        }
        if (jkVar == jkVar2 && (vm5Var = this.u) != null && vm5Var.W) {
            vm5Var.f(true);
        }
        rf0 rf0Var3 = this.l;
        jk jkVar3 = jk.a;
        if (rf0Var3 != null) {
            if (jkVar == jkVar3) {
                rf0Var3.setOnClickListener(new nra(this, (byte) 7));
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
            boolean z4 = j == glc.h(i).e();
            this.m.setText(k9b.W0(ii6.a0(null, null, 2131750231, d), true));
            textView.setText(bm.V2(z4 ? ii6.a0(null, null, 2131750223, d, str) : ii6.a0(null, null, 2131750219, d, str, si3.s(j))));
            return;
        }
        if (v3bVar == null) {
            u11 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(jkVar)) {
                e7b.u(i, jkVar).E(this.a, this.d, this.p, this.q, new uo9(this, jkVar, (byte) 15));
                return;
            }
            return;
        }
        jk jkVar4 = v3bVar.a;
        ik ikVar = v3bVar.c;
        boolean z5 = j == glc.h(i).e();
        if (jkVar4 == jkVar3) {
            this.m.setText(k9b.U0(ii6.H(',', "Gift2BuyDoPrice2", (int) ikVar.a())));
            textView.setText(bm.V2(z5 ? ii6.K("Gift2BuyPriceSelfText", (int) ikVar.a(), ',', str) : ii6.K("Gift2BuyPriceText", (int) ikVar.a(), ',', str, si3.s(j))));
        }
        if (jkVar4 == jkVar2) {
            this.m.setText(k9b.W0(ii6.a0(null, null, 2131750231, ikVar.d()), true));
            textView.setText(bm.V2(z5 ? ii6.a0(null, null, 2131750223, ikVar.d(), str) : ii6.a0(null, null, 2131750219, ikVar.d(), str, si3.s(j))));
        }
    }

    public final void b() {
        de deVar = this.h;
        deVar.V0 = true;
        deVar.show();
        this.m = (TextView) deVar.d(-1);
        this.l = deVar.X0;
        this.n = deVar.W0;
        jo5 jo5Var = this.i;
        if (jo5Var != null && this.k == null) {
            jo5Var.setVisibility(8);
            this.t = jk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            vm5 vm5Var = new vm5(this.b, 3);
            vm5Var.q(true);
            vm5Var.L = Layout.Alignment.ALIGN_NORMAL;
            vm5Var.d = 5000L;
            vm5Var.u(ii6.M0(2131750225, null));
            vm5Var.w();
            this.u = vm5Var;
            vm5Var.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
            this.n.addView(this.u, j3f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
