// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vb7 extends qy0 {
    public final lf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final x08 k1;
    public final EditTextBoldCursor l1;
    public final bu0 m1;
    public final g61 n1;
    public final ao o1;
    public final ck p1;
    public final ck q1;
    public ck r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final ro2[] v1;
    public boolean w1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vb7(Context context, int i, long j, wb7 wb7Var, gw1 gw1Var, nvb nvbVar, int i2, mkc mkcVar) {
        super(1, nvbVar, context, true);
        dk dkVar;
        long j2;
        this.s1 = -1L;
        this.v1 = new ro2[1];
        this.j1 = i2;
        this.y = true;
        this.O0 = true;
        boolean z = se2.z(i, 24, j);
        this.i1 = z;
        long f = qh7.s1(i).n4.e.f();
        dk dkVar2 = dk.a;
        this.p1 = ck.h(f, dkVar2);
        ck h = ck.h(r8.f.f(), dkVar2);
        this.q1 = h;
        if (z) {
            this.h1 = null;
        } else {
            lf0 lf0Var = new lf0(i, nvbVar, context);
            this.h1 = lf0Var;
            lf0Var.setScaleX(0.6f);
            lf0Var.setScaleY(0.6f);
            lf0Var.setAlpha(0.0f);
            lf0Var.setEnabled(false);
            lf0Var.setClickable(false);
            this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            b7f.a(lf0Var);
            lf0Var.setOnClickListener(new pz(context, nvbVar, (byte) 1));
        }
        H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j3 = to9.j(context, 0);
        linearLayout.addView(j3, n0f.t(-1, 56, 55, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        int i3 = svb.G6;
        qwb.X(textView, i3, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(8388627);
        textView.setText(fg6.M0(i2 == 0 ? 2131746753 : 2131746759, null));
        textView.setTypeface(ul.o());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        j3.addView(textView, n0f.q(-1, -1, 1.0f, yt7.D1, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i4 = svb.W5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i4, nvbVar, mode);
        b7f.a(imageView);
        imageView.setOnClickListener(new bf5(this, (byte) 29));
        j3.addView(imageView, n0f.q(48, 48, 0.0f, 21, 0, 0, 6, 0));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        LinearLayout j4 = to9.j(context, 1);
        linearLayout.addView(j4, n0f.l(1.0f, -1, -2));
        x08 x08Var = new x08(context, null);
        this.k1 = x08Var;
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ul.M(42.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        qwb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        x08Var.setLeftPadding(ul.M(28.0f));
        x08Var.e(editTextBoldCursor);
        ck ckVar = wb7Var.a;
        x08Var.b(1.0f, ckVar != null && !ckVar.l() ? 1.0f : 0.0f, false);
        x08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 14));
        x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
        j4.addView(x08Var, n0f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.star_small_inner);
        x08Var.addView(imageView2, n0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ao aoVar = new ao(context, false, false, false);
        this.o1 = aoVar;
        int i5 = svb.y6;
        qwb.U(aoVar, i5, null);
        aoVar.setTextSize(ul.M(13.0f));
        aoVar.setGravity(5);
        x08Var.addView(aoVar, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, i5, null);
        textView2.setTextSize(1, 13.0f);
        j4.addView(textView2, n0f.t(-1, -2, 55, 33, 4, 33, 0));
        bu0 bu0Var = new bu0(context, (byte) 4);
        this.m1 = bu0Var;
        bu0Var.setCursorSize(ul.M(20.0f));
        bu0Var.setCursorWidth(1.5f);
        bu0Var.setTextSize(1, 17.0f);
        bu0Var.setMaxLines(1);
        bu0Var.setBackground(null);
        bu0Var.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        qwb.X(bu0Var, i3, null);
        bu0Var.setFocusable(false);
        bu0Var.setClickable(false);
        bu0Var.setEnabled(false);
        x08 x08Var2 = new x08(context, null);
        x08Var2.setText(fg6.M0(2131746751, null));
        x08Var2.e(bu0Var);
        x08Var2.addView(bu0Var, n0f.d(-1, -2.0f, 48, 0.0f, 0.0f, 48.0f, 0.0f));
        b7f.b(x08Var2, 0.02f, 1.2f);
        x08Var2.setOnClickListener(new j05(this, context, nvbVar, (byte) 9));
        j4.addView(x08Var2, n0f.k(18.0f, 24.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(R.drawable.arrow_more);
        qwb.s(imageView3, i4, nvbVar, mode);
        x08Var2.addView(imageView3, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        qwb.X(textView3, i5, null);
        textView3.setTextSize(1, 13.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ul.U2(fg6.M0(2131746769, null)));
        spannableStringBuilder.append(' ');
        ez6.s(null, null, 2131746768, new Object[]{Long.valueOf(qh7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
        textView3.setText(spannableStringBuilder);
        j4.addView(textView3, n0f.t(-1, -2, 55, 33, 4, 33, 24));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, n0f.r(-1, -2, 80));
        g61 i6 = pvb.i(24, nvbVar, context, true);
        this.n1 = i6;
        i6.setOnClickListener(new mh1(this, gw1Var, i, context, nvbVar, j, mkcVar));
        if (i2 == 1) {
            i6.i(fg6.M0(2131746758, null), false, true);
        }
        linearLayout2.addView(i6, n0f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        textView2.setText(fg6.M0(2131746755, null));
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(h.a()).length())});
        if (ckVar != null) {
            dkVar = dkVar2;
            if (ckVar.a == dkVar) {
                B0(ck.j(ckVar.b, dkVar), !ckVar.l(), true, false);
                j2 = wb7Var.b;
                if (this.s1 != j2) {
                    this.s1 = j2;
                    bu0Var.setText(A0(j2));
                }
                z0(false);
                this.N = linearLayout;
                editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 1));
            }
        } else {
            dkVar = dkVar2;
        }
        B0(ck.j(0L, dkVar), false, true, false);
        j2 = wb7Var.b;
        if (this.s1 != j2) {
        }
        z0(false);
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 1));
    }

    public static String A0(long j) {
        if (j <= 0) {
            return fg6.M0(2131746767, null);
        }
        String x = fg6.x(j, true);
        if (x.isEmpty()) {
            return x;
        }
        return Character.toUpperCase(x.charAt(0)) + x.substring(1);
    }

    public final void B0(ck ckVar, boolean z, boolean z2, boolean z3) {
        int i;
        ck ckVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (ckVar != null) {
            this.r1 = ckVar;
            i = 0;
        } else {
            ckVar = ck.j(0L, dk.a);
            this.r1 = ckVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < ckVar.b) {
            this.t1 = i | 4;
        }
        if (!ckVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        boolean z4 = z2 || ckVar2.b != this.r1.b;
        boolean z5 = z2 || i2 != this.t1;
        if (z5) {
            this.k1.a(this.t1 == 0 ? 0.0f : 1.0f);
            x08 x08Var = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                x08Var.setText(fg6.a0(null, null, 2131744013, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                x08Var.setText(fg6.a0(null, null, 2131744012, this.p1.g()));
            } else {
                x08Var.setText(fg6.M0(2131746752, null));
            }
        }
        if (z4 || z5) {
            g61 g61Var = this.n1;
            if (this.j1) {
                g61Var.i(fg6.M0(2131746758, null), z3, true);
            } else if (this.r1.l()) {
                g61Var.i(fg6.M0(2131746757, null), z3, true);
            } else {
                g61Var.i(c7b.Z0(false, fg6.a0(null, null, 2131746756, fg6.E(this.r1.a(), ',')), this.v1), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            double d = qh7.s1(this.a).n4.D3.i * 1.0E-5d;
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (this.r1.c() * d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override // qy0
    public final boolean R(float f, float f2) {
        lf0 lf0Var;
        if (!this.u1 || (lf0Var = this.h1) == null || f < lf0Var.getX() || f > lf0Var.getX() + lf0Var.getWidth() || f2 < lf0Var.getY() || f2 > lf0Var.getY() + lf0Var.getHeight()) {
            return super.R(f, f2);
        }
        return false;
    }

    @Override // qy0
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override // qy0
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        ul.f3(new ub7(this, (byte) 0), 50L);
    }

    public final void y0() {
        boolean z = this.w1;
        lf0 lf0Var = this.h1;
        boolean z2 = z && !this.I && lf0Var != null && this.b.getY() > ((float) ul.M(32.0f));
        if (this.u1 != z2) {
            this.u1 = z2;
            if (lf0Var != null) {
                lf0Var.setEnabled(z2);
                lf0Var.setClickable(z2);
                er8.s(lf0Var.animate().scaleX(z2 ? 1.0f : 0.6f).scaleY(z2 ? 1.0f : 0.6f), z2 ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2 = this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0);
        g61 g61Var = this.n1;
        if (g61Var.e0 != z2) {
            g61Var.setEnabled(z2);
            g61Var.setClickable(z2);
            if (z) {
                er8.s(g61Var.animate(), z2 ? 1.0f : 0.6f, 180L);
            } else {
                g61Var.setAlpha(z2 ? 1.0f : 0.6f);
            }
        }
    }
}
