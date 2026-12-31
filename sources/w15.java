// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w15 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new w15());
    }

    public static aff i(int i, fwc fwcVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        aff M = aff.M(w15.class);
        M.v = 1;
        M.A = i;
        M.H = fwcVar;
        M.e = z;
        M.I = Boolean.valueOf(z2);
        M.s = z4;
        M.r = z3;
        M.u = z5;
        return M;
    }

    public static aff j(etc etcVar, boolean z, boolean z2) {
        aff M = aff.M(w15.class);
        M.v = 1;
        M.A = 0;
        M.H = etcVar;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // zef
    public final void a(rb9 rb9Var, View view, aff affVar) {
        ((x15) view).e(affVar.h, false);
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        x15 x15Var = (x15) view;
        Object obj = affVar.H;
        boolean z2 = false;
        if (obj instanceof y05) {
            y05 y05Var = (y05) obj;
            ke keVar = x15Var.N;
            TextView textView = x15Var.M;
            TextView textView2 = x15Var.L;
            TextView textView3 = x15Var.Q;
            u15 u15Var = x15Var.e;
            wf0 wf0Var = x15Var.H;
            TextView textView4 = x15Var.P;
            int d = y05Var.d();
            if (x15Var.o0 != y05Var) {
                h1b o1 = n2b.o1(wf0Var, wf0Var.getImageReceiver(), d);
                x15Var.R = o1;
                o1.run();
                x15Var.R = null;
            }
            u15Var.d(null);
            u15Var.e(null);
            u15Var.g(null);
            textView2.setText(rf6.G(d, "Gift2Months", new Object[0]));
            textView.setText(rf6.M0(2131743643, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            wf0Var.setTranslationY(-pm.M(8.0f));
            x15Var.n.setVisibility(8);
            x15Var.J.setVisibility(8);
            if (y05Var.c != null) {
                textView3.setTextColor(ave.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.E(y05Var.g(), ','));
                spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
                fn2[] fn2VarArr = new fn2[1];
                textView3.setText(n2b.j1(false, rf6.V(null, null, 2131746561, spannableStringBuilder), 0.48f, fn2VarArr));
                fn2VarArr[0].K = 0.8f;
            } else {
                textView3.setVisibility(8);
            }
            FrameLayout.LayoutParams layoutParams = x15Var.I;
            layoutParams.gravity = 49;
            wf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(y05Var.c());
            x15Var.x0 = (byte) 0;
            x15Var.O.setBackground(ave.Z(pm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(130.0f);
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            x15Var.o0 = y05Var;
            x15Var.p0 = null;
            x15Var.f0 = y05Var;
            x15Var.g0 = null;
            x15Var.i0 = false;
            x15Var.j0 = null;
            x15Var.k0 = false;
            x15Var.l0 = false;
            x15Var.m0 = false;
            x15Var.U = null;
            x15Var.V = null;
            x15Var.d(false, false);
            x15Var.l();
        } else if (obj instanceof fwc) {
            fwc fwcVar = (fwc) obj;
            boolean z3 = affVar.e;
            Object obj2 = affVar.I;
            x15Var.h(fwcVar, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, affVar.r, affVar.s, affVar.u);
        } else if (obj instanceof etc) {
            z2 = x15Var.i((etc) obj, affVar.r, affVar.s);
        }
        if (affVar.f) {
            x15Var.c(affVar.e, z2);
        }
        x15Var.e(affVar.h, z2);
        x15Var.d.setAlpha(affVar.g ? 1.0f : 0.65f);
        x15Var.f.setAlpha(affVar.g ? 1.0f : 0.5f);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new x15(i, wueVar, context);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.r != affVar2.r) {
            return false;
        }
        Object obj = affVar.H;
        if (obj != null || affVar2.H != null) {
            if (obj instanceof y05) {
                return obj == affVar2.H;
            }
            if (obj instanceof fwc) {
                Object obj2 = affVar2.H;
                if (obj2 instanceof fwc) {
                    return ((fwc) obj).id == ((fwc) obj2).id;
                }
            }
            if (obj instanceof etc) {
                Object obj3 = affVar2.H;
                if (obj3 instanceof etc) {
                    etc etcVar = (etc) obj;
                    etc etcVar2 = (etc) obj3;
                    return etcVar.gift.id == etcVar2.gift.id && etcVar.date == etcVar2.date && etcVar.saved_id == etcVar2.saved_id;
                }
            }
        }
        return affVar.A == affVar2.A && affVar.e == affVar2.e && affVar.C == affVar2.C && TextUtils.equals(affVar.m, affVar2.m);
    }
}
