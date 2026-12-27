// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wt9 extends FrameLayout implements a38, k4b {
    public final int a;
    public final LinearLayout b;
    public final ip c;
    public final ip d;
    public final hr2[] e;
    public final hr2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public wt9(int i, krd krdVar, Context context) {
        super(context);
        this.e = new hr2[1];
        this.f = new hr2[1];
        this.n = -1L;
        this.a = i;
        int M = an.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(an.M(13.0f), 0, an.M(14.0f), 0);
        addView(linearLayout, tzg.c(-1.0f, -2));
        ip a = a(context, krdVar);
        this.c = a;
        linearLayout.addView(a, tzg.r(-2, 18, 5));
        ip a2 = a(context, krdVar);
        this.d = a2;
        linearLayout.addView(a2, tzg.r(-2, 18, 5));
        b(false);
    }

    public static ip a(Context context, krd krdVar) {
        ip ipVar = new ip(context, false, true, false);
        ipVar.n = true;
        ipVar.setOnWidthUpdatedListener(new zo(ipVar, (byte) 1));
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(5);
        qsd.U(ipVar, ord.A6, krdVar);
        return ipVar;
    }

    public final void b(boolean z) {
        sgb sgbVar;
        hl hlVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        sgb v = sgb.v(i, false);
        sgb v2 = sgb.v(i, true);
        long j = v.m().amount;
        hl p = v2.p();
        if (nd5.c(i)) {
            sgbVar = v2;
            hlVar = hl.j(Math.max(0L, c.F(i).C()) + p.b, il.b);
        } else {
            sgbVar = v2;
            hlVar = p;
        }
        boolean z4 = v.e;
        ip ipVar = this.d;
        ip ipVar2 = this.c;
        if (z4 && sgbVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = nd5.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            ipVar2.c(wib.j1(false, "⭐️".concat(qo6.E(j, ' ')), 0.7f, this.e), z, true);
            if (hlVar.l()) {
                ipVar.setVisibility(8);
            } else {
                ipVar.setVisibility(0);
                String concat = "⭐️".concat(hlVar.o(2).d());
                hr2[] hr2VarArr = this.f;
                ipVar.c(wib.j1(true, concat, 0.7f, hr2VarArr), z, true);
                hr2 hr2Var = hr2VarArr[0];
                if (hr2Var != null) {
                    hr2Var.a(ord.Rl);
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
            spannableString.setSpan(new zn6(an.M(48.0f), ipVar2), 0, 1, 33);
        } else {
            z2 = false;
            z3 = true;
        }
        ipVar2.c(this.h, z2, z3);
        ipVar.setVisibility(8);
        this.n = -1L;
        this.s = 0L;
        this.r = 0L;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E3 || i == e38.i4) {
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
        e38.f(i).a(this, e38.E3);
        e38.f(i).a(this, e38.i4);
        if (nd5.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        e38.f(i).n(this, e38.E3);
        e38.f(i).n(this, e38.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : e38.d4);
        invalidate();
    }
}
