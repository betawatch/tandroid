// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xg9 extends FrameLayout implements ss7 {
    public final int a;
    public final LinearLayout b;
    public final xo c;
    public final xo d;
    public final fn2[] e;
    public final fn2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public xg9(int i, wue wueVar, Context context) {
        super(context);
        this.e = new fn2[1];
        this.f = new fn2[1];
        this.n = -1L;
        this.a = i;
        int M = pm.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(pm.M(13.0f), 0, pm.M(14.0f), 0);
        addView(linearLayout, g2i.c(-1.0f, -2));
        xo a = a(context, wueVar);
        this.c = a;
        linearLayout.addView(a, g2i.r(-2, 18, 5));
        xo a2 = a(context, wueVar);
        this.d = a2;
        linearLayout.addView(a2, g2i.r(-2, 18, 5));
        b(false);
    }

    public static xo a(Context context, wue wueVar) {
        xo xoVar = new xo(context, false, true, false);
        xoVar.n = true;
        xoVar.setOnWidthUpdatedListener(new oo(xoVar, (byte) 1));
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(5);
        bwe.U(xoVar, ave.A6, wueVar);
        return xoVar;
    }

    public final void b(boolean z) {
        l0b l0bVar;
        wk wkVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        l0b v = l0b.v(i, false);
        l0b v2 = l0b.v(i, true);
        long j = v.m().amount;
        wk p = v2.p();
        if (q65.c(i)) {
            l0bVar = v2;
            wkVar = wk.j(Math.max(0L, c.F(i).C()) + p.b, xk.b);
        } else {
            l0bVar = v2;
            wkVar = p;
        }
        boolean z4 = v.e;
        xo xoVar = this.d;
        xo xoVar2 = this.c;
        if (z4 && l0bVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = q65.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            xoVar2.c(n2b.j1(false, "⭐️".concat(rf6.E(j, ' ')), 0.7f, this.e), z, true);
            if (wkVar.l()) {
                xoVar.setVisibility(8);
            } else {
                xoVar.setVisibility(0);
                String concat = "⭐️".concat(wkVar.o(2).d());
                fn2[] fn2VarArr = this.f;
                xoVar.c(n2b.j1(true, concat, 0.7f, fn2VarArr), z, true);
                fn2 fn2Var = fn2VarArr[0];
                if (fn2Var != null) {
                    fn2Var.a(ave.Rl);
                }
            }
            this.n = j;
            return;
        }
        if (this.h == null) {
            SpannableString spannableString = new SpannableString("x");
            this.h = spannableString;
            z2 = false;
            z3 = true;
            spannableString.setSpan(new je6(pm.M(48.0f), xoVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        xoVar2.c(this.h, z2, z3);
        xoVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.E3 || i == ws7.i4) {
            b(true);
        }
    }

    public View getContent() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
        int i = this.a;
        ws7.f(i).a(this, ws7.E3);
        ws7.f(i).a(this, ws7.i4);
        if (q65.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.E3);
        ws7.f(i).n(this, ws7.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : ws7.d4);
        invalidate();
    }
}
