// default package

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xs9 extends FrameLayout implements m28, l3b {
    public final int a;
    public final LinearLayout b;
    public final ip c;
    public final ip d;
    public final gr2[] e;
    public final gr2[] f;
    public SpannableString h;
    public long n;
    public long r;
    public long s;
    public boolean w;

    public xs9(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = new gr2[1];
        this.f = new gr2[1];
        this.n = -1L;
        this.a = i;
        int M = an.M(6.0f);
        setPadding(M, M, M, M);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(an.M(13.0f), 0, an.M(14.0f), 0);
        addView(linearLayout, hyg.c(-1.0f, -2));
        ip a = a(context, bqdVar);
        this.c = a;
        linearLayout.addView(a, hyg.r(-2, 18, 5));
        ip a2 = a(context, bqdVar);
        this.d = a2;
        linearLayout.addView(a2, hyg.r(-2, 18, 5));
        b(false);
    }

    public static ip a(Context context, bqd bqdVar) {
        ip ipVar = new ip(context, false, true, false);
        ipVar.n = true;
        ipVar.setOnWidthUpdatedListener(new zo(ipVar, (byte) 1));
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(5);
        hrd.U(ipVar, fqd.A6, bqdVar);
        return ipVar;
    }

    public final void b(boolean z) {
        tfb tfbVar;
        hl hlVar;
        boolean z2;
        boolean z3;
        int i = this.a;
        tfb v = tfb.v(i, false);
        tfb v2 = tfb.v(i, true);
        long j = v.m().amount;
        hl p = v2.p();
        if (md5.c(i)) {
            tfbVar = v2;
            hlVar = hl.j(Math.max(0L, c.F(i).C()) + p.b, il.b);
        } else {
            tfbVar = v2;
            hlVar = p;
        }
        boolean z4 = v.e;
        ip ipVar = this.d;
        ip ipVar2 = this.c;
        if (z4 && tfbVar.e) {
            this.r = Math.max(0L, p.b);
            this.s = md5.c(i) ? Math.max(0L, c.F(i).C()) : 0L;
            ipVar2.c(xhb.j1(false, "⭐️".concat(oo6.E(j, ' ')), 0.7f, this.e), z, true);
            if (hlVar.l()) {
                ipVar.setVisibility(8);
            } else {
                ipVar.setVisibility(0);
                String concat = "⭐️".concat(hlVar.o(2).d());
                gr2[] gr2VarArr = this.f;
                ipVar.c(xhb.j1(true, concat, 0.7f, gr2VarArr), z, true);
                gr2 gr2Var = gr2VarArr[0];
                if (gr2Var != null) {
                    gr2Var.a(fqd.Rl);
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
            spannableString.setSpan(new xn6(an.M(48.0f), ipVar2), 0, 1, 33);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.E3 || i == q28.i4) {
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
        q28.f(i).a(this, q28.E3);
        q28.f(i).a(this, q28.i4);
        if (md5.c(i) && c.F(i).A() == null) {
            c.F(i).O();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        q28.f(i).n(this, q28.E3);
        q28.f(i).n(this, q28.i4);
    }

    public void setSearchCloseMorph(float f) {
        this.b.setAlpha(1.0f - Utilities.l(2.0f * f));
        boolean z = f > 0.0f;
        if (this.w == z || getBackground() == null) {
            return;
        }
        this.w = z;
        getBackground().setAlpha(z ? 0 : q28.d4);
        invalidate();
    }
}
