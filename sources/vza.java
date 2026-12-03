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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vza {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final stb g;
    public final pd h;
    public final ul5 i;
    public final TextView j;
    public st0 k;
    public ff0 l;
    public TextView m;
    public FrameLayout n;
    public j11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public wj t;
    public fk5 u;

    public vza(Context context, stb stbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, tza tzaVar, int i, long j, String str, boolean z, jic jicVar) {
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        wj wjVar = tzaVar.a;
        this.t = wjVar;
        hashMap.put(wjVar, tzaVar);
        this.g = stbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        TLObject X1 = j >= 0 ? zg7.s1(i).X1(Long.valueOf(j)) : zg7.s1(i).M0(Long.valueOf(-j));
        LinearLayout j2 = dn9.j(context, 1);
        uza uzaVar = new uza(this, context);
        uzaVar.addView(j2, tye.c(-2.0f, -1));
        if (z2) {
            this.i = null;
            TextView textView = new TextView(context);
            vub.X(textView, xtb.y6, stbVar);
            wt2.r(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            j2.addView(textView, tye.t(-2, -2, 17, 24, 4, 24, 4));
        } else {
            ul5 ul5Var = new ul5(context, stbVar);
            this.i = ul5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(pf6.M0(2131750230, null));
            arrayList.add(pf6.M0(2131750229, null));
            ul5Var.b(arrayList, new ag1(this, (byte) 6));
            j2.addView(ul5Var, tye.t(-2, -2, 1, 18, 0, 18, 12));
        }
        j2.addView(new rza(context, tL_starGiftUnique, X1), tye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        vub.X(textView2, xtb.j5, stbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, tye.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            epb epbVar = new epb(context, stbVar);
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            q0b.U0(epbVar, c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                aj0.h();
                epbVar.g(pf6.M0(2131749354, null), z00.i("~", aj0.f(tL_starGiftUnique.value_currency, aj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(epbVar, tye.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.n(uzaVar);
        alertDialog$Builder.j("_", new lg(this, context, i, stbVar, jicVar));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        fk5 fk5Var;
        wj wjVar = this.t;
        st0 st0Var = this.k;
        wj wjVar2 = wj.b;
        byte b = 1;
        boolean z3 = st0Var != null && wjVar == wjVar2;
        tza tzaVar = z3 ? null : (tza) this.r.get(wjVar);
        TextView textView = this.j;
        textView.animate().alpha((tzaVar != null || z3) ? 1.0f : 0.25f).start();
        textView.setEnabled(tzaVar != null || z3);
        this.m.setEnabled(tzaVar != null || z3);
        ff0 ff0Var = this.l;
        boolean z4 = this.k != null;
        if (ff0Var.n != z4) {
            ff0Var.n = z4;
            ff0Var.b();
        }
        ff0 ff0Var2 = this.l;
        if (ff0Var2.e != wjVar) {
            ff0Var2.e = wjVar;
            ff0Var2.b();
        }
        ul5 ul5Var = this.i;
        if (ul5Var != null) {
            ul5Var.a(wjVar == wjVar2 ? 1 : 0, z);
        }
        if (wjVar == wjVar2 && (fk5Var = this.u) != null && fk5Var.W) {
            fk5Var.f(true);
        }
        ff0 ff0Var3 = this.l;
        byte b2 = 2;
        wj wjVar3 = wj.a;
        if (ff0Var3 != null) {
            if (wjVar == wjVar3) {
                ff0Var3.setOnClickListener(new gya(this, b2));
            } else {
                ff0Var3.setOnClickListener(new v10(b));
            }
        }
        j11 j11Var = this.o;
        if (j11Var != null) {
            j11Var.a(false);
            this.o = null;
        }
        int i = this.c;
        String str = this.e;
        long j = this.d;
        if (z3) {
            String d = this.a.getResellAmount(wjVar2).d();
            boolean z5 = j == ygc.h(i).e();
            this.m.setText(f5b.V0(pf6.a0(null, null, 2131750233, d), true));
            textView.setText(ol.T2(z5 ? pf6.a0(null, null, 2131750225, d, str) : pf6.a0(null, null, 2131750221, d, str, uh3.s(j))));
            return;
        }
        if (tzaVar == null) {
            j11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(wjVar)) {
                c3b.u(i, wjVar).E(this.a, this.d, this.p, this.q, new pw9(this, wjVar, (byte) 12));
                return;
            }
            return;
        }
        wj wjVar4 = tzaVar.a;
        vj vjVar = tzaVar.c;
        boolean z6 = j == ygc.h(i).e();
        if (wjVar4 == wjVar3) {
            boolean z7 = z6;
            this.m.setText(f5b.T0(pf6.H(',', "Gift2BuyDoPrice2", (int) vjVar.a())));
            z2 = z7;
            textView.setText(ol.T2(z7 ? pf6.K("Gift2BuyPriceSelfText", (int) vjVar.a(), ',', str) : pf6.K("Gift2BuyPriceText", (int) vjVar.a(), ',', str, uh3.s(j))));
        } else {
            z2 = z6;
        }
        if (wjVar4 == wjVar2) {
            this.m.setText(f5b.V0(pf6.a0(null, null, 2131750233, vjVar.d()), true));
            textView.setText(ol.T2(z2 ? pf6.a0(null, null, 2131750225, vjVar.d(), str) : pf6.a0(null, null, 2131750221, vjVar.d(), str, uh3.s(j))));
        }
    }

    public final void b() {
        pd pdVar = this.h;
        pdVar.Y0 = true;
        pdVar.show();
        this.m = (TextView) pdVar.c(-1);
        this.l = pdVar.a1;
        this.n = pdVar.Z0;
        ul5 ul5Var = this.i;
        if (ul5Var != null && this.k == null) {
            ul5Var.setVisibility(8);
            this.t = wj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            fk5 fk5Var = new fk5(this.b, 3);
            fk5Var.q(true);
            fk5Var.L = Layout.Alignment.ALIGN_NORMAL;
            fk5Var.d = 5000L;
            fk5Var.u(pf6.M0(2131750227, null));
            fk5Var.w();
            this.u = fk5Var;
            fk5Var.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
            this.n.addView(this.u, tye.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
