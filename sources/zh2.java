// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zh2 extends d01 {
    public static final int e2 = -2;
    public final xzb R1;
    public final k2d S1;
    public final l61 T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final w61 W1;
    public final w61 X1;
    public f8f Y1;
    public boolean Z1;
    public Boolean a2;
    public int b2;
    public int c2;
    public int d2;

    public zh2(Activity activity, xzb xzbVar, yl7 yl7Var, ule uleVar) {
        super(2, uleVar, (Context) activity, false);
        this.R1 = xzbVar;
        k2d b2 = mk7.w1(this.a).b2(Long.valueOf(xzbVar.bot_id));
        this.S1 = b2;
        this.D1 = nm.M(36.0f);
        this.t1 = 0.15f;
        l61 l61Var = new l61(activity, this.a, new wa2(this, (byte) 6), uleVar);
        this.T1 = l61Var;
        dub dubVar = xzbVar.recipients;
        this.Z1 = dubVar.exclude_selected;
        l61Var.i(dubVar);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        sd0 sd0Var = new sd0((ule) null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(40.0f));
        sd0Var.p(b2);
        cg0Var.g(b2, sd0Var);
        linearLayout.addView(cg0Var, euh.t(80, 80, 1, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        ane.X(textView, yle.A6, uleVar);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setText(faf.r(b2));
        linearLayout.addView(textView, euh.s(-1, -2, 1, 32.0f, 15.66f, 32.0f, 3.66f));
        this.n1.setTitle(faf.r(b2));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.s6, uleVar);
        y69.p(textView2, 17, null, 2131745083);
        linearLayout.addView(textView2, euh.s(-1, -2, 1, 32.0f, 0.0f, 32.0f, 3.66f));
        String p = faf.p(b2);
        if (!TextUtils.isEmpty(p)) {
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            ane.X(textView3, yle.Rc, uleVar);
            textView3.setText("@" + p);
            textView3.setGravity(17);
            linearLayout.addView(textView3, euh.t(-1, -2, 1, 32, 0, 32, 18));
        }
        int i = yle.U6;
        p0(yle.u0(i, this.K0));
        F(i);
        this.b2 = this.I0;
        ch9 ch9Var = this.m1;
        int i2 = this.v0;
        ch9Var.setPadding(i2, 0, i2, nm.M(72.0f));
        this.m1.z1();
        this.m1.setOnItemClickListener(new t(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        frameLayout.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i, this.K0)), yle.u0(i, this.K0), yle.u0(i, this.K0)}));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        this.W1 = w61Var;
        int u0 = yle.u0(yle.fk, this.K0);
        this.d2 = u0;
        w61Var.setColor(u0);
        w61Var.setText(fj6.M0(2131743620, null));
        w61Var.setOnClickListener(new b0(this, xzbVar, yl7Var, (byte) 23));
        frameLayout.addView(w61Var, euh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        w61 w61Var2 = new w61(uleVar, activity, true);
        w61Var2.setRoundRadius(24);
        this.X1 = w61Var2;
        w61Var2.setText(fj6.M0(2131752728, null));
        w61Var2.setOnClickListener(new hd1((Object) this, (Object) xzbVar, (byte) 21));
        frameLayout.addView(w61Var2, euh.d(-1, 48.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        U0(false);
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i3 = e.leftMargin;
        int i4 = this.v0;
        e.leftMargin = i3 + i4;
        e.rightMargin += i4;
        this.b.addView(frameLayout, e);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        f8f f8fVar = this.Y1;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override // dz0
    public final boolean A() {
        l61 l61Var = this.T1;
        if (l61Var == null || !l61Var.g()) {
            return this.f0;
        }
        return false;
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 4), this.K0);
        this.Y1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return null;
    }

    @Override // d01
    public final void H0(float f) {
        bwa titleTextView = this.n1.getTitleTextView();
        if (titleTextView != null) {
            titleTextView.setAlpha(f);
        }
    }

    public final void U0(boolean z) {
        final byte b = 1;
        l61 l61Var = this.T1;
        final boolean z2 = l61Var != null && l61Var.g();
        Boolean bool = this.a2;
        if (bool == null || bool.booleanValue() != z2) {
            this.a2 = Boolean.valueOf(z2);
            w61 w61Var = this.X1;
            w61 w61Var2 = this.W1;
            if (z) {
                w61Var.setVisibility(0);
                ViewPropertyAnimator duration = w61Var.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.8f).scaleY(z2 ? 1.0f : 0.8f).setDuration(320L);
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: yh2
                    public final /* synthetic */ zh2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = r3;
                        boolean z3 = z2;
                        zh2 zh2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    zh2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    zh2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                w61Var2.setVisibility(0);
                w61Var2.animate().alpha(z2 ? 0.0f : 1.0f).scaleX(!z2 ? 1.0f : 0.8f).scaleY(z2 ? 0.8f : 1.0f).setDuration(320L).setInterpolator(i63Var).withEndAction(new Runnable(this) { // from class: yh2
                    public final /* synthetic */ zh2 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        boolean z3 = z2;
                        zh2 zh2Var = this.b;
                        switch (b2) {
                            case 0:
                                if (!z3) {
                                    zh2Var.X1.setVisibility(8);
                                    break;
                                }
                                break;
                            default:
                                if (z3) {
                                    zh2Var.W1.setVisibility(8);
                                    break;
                                }
                                break;
                        }
                    }
                }).start();
                return;
            }
            w61Var.setVisibility(z2 ? 0 : 8);
            w61Var.animate().cancel();
            w61Var.setAlpha(z2 ? 1.0f : 0.0f);
            w61Var.setScaleX(z2 ? 1.0f : 0.8f);
            w61Var.setScaleY(z2 ? 1.0f : 0.8f);
            w61Var2.setVisibility(z2 ? (byte) 8 : (byte) 0);
            w61Var2.animate().cancel();
            w61Var2.setAlpha(z2 ? 0.0f : 1.0f);
            w61Var2.setScaleX(!z2 ? 1.0f : 0.8f);
            w61Var2.setScaleY(z2 ? 0.8f : 1.0f);
        }
    }

    @Override // dz0
    public final void m0() {
        int i;
        try {
            super.m0();
            int i2 = yle.U6;
            int u0 = yle.u0(i2, this.K0);
            if (u0 != this.c2) {
                this.c2 = u0;
                p0(u0);
                FrameLayout frameLayout = this.V1;
                if (frameLayout != null) {
                    frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
                }
            }
            int u02 = yle.u0(yle.fk, this.K0);
            w61 w61Var = this.W1;
            if (w61Var != null && u02 != this.d2) {
                this.d2 = u02;
                w61Var.setColor(u02);
            }
            int u03 = yle.u0(i2, this.K0);
            if (this.H0 >= 0 || (i = this.I0) != this.b2 || u03 == i) {
                return;
            }
            this.I0 = u03;
            this.b2 = u03;
            u0(u03);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // d01, dz0
    public final boolean z() {
        l61 l61Var = this.T1;
        if (l61Var != null) {
            l61Var.g();
        }
        return false;
    }
}
