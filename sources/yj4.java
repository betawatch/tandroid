// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yj4 extends ve3 {
    public final /* synthetic */ gk4 F;

    public yj4(gk4 gk4Var) {
        this.F = gk4Var;
    }

    @Override // ve3
    public final void C(fh9 fh9Var, ue3 ue3Var) {
        super.C(fh9Var, ue3Var);
        View view = fh9Var.a;
        if (view instanceof ek4) {
            ek4 ek4Var = (ek4) view;
            if (ek4Var.x) {
                ValueAnimator valueAnimator = ek4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ek4Var.a.removeAllUpdateListeners();
                    ek4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xj4(ek4Var, (byte) 0));
                ofFloat.addListener(new zi2(ek4Var, (byte) 27));
                ek4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // ve3, og9
    public final void f(fh9 fh9Var) {
        super.f(fh9Var);
        View view = fh9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ek4) {
            ((ek4) view).a();
        }
    }

    @Override // ve3, og9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new nd4((Object) this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0326, code lost:
    
        if (r1.getMeasuredWidth() != r1.k0) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // ve3, uva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(fh9 fh9Var, p99 p99Var, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        ?? r4;
        boolean z;
        int i9;
        String str;
        int i10;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z6;
        boolean z7;
        boolean z8;
        int i11;
        int i12;
        View view = fh9Var.a;
        if (!(view instanceof ek4)) {
            return super.r(fh9Var, p99Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(fh9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ek4 ek4Var = (ek4) view;
        gk4 gk4Var = ek4Var.n0;
        TextPaint textPaint = gk4Var.b;
        TextPaint textPaint2 = gk4Var.c;
        int i15 = ek4Var.b.d;
        int i16 = ek4Var.J;
        if (i15 != i16) {
            ek4Var.I = true;
            ek4Var.K = i16;
            ek4Var.g0 = ek4Var.e0;
            ek4Var.h0 = ek4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(ek4Var.b.d);
                if (valueOf.length() == valueOf2.length()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(valueOf);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(valueOf2);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(valueOf2);
                    int i17 = 0;
                    while (i17 < valueOf.length()) {
                        int i18 = translationX;
                        if (valueOf.charAt(i17) == valueOf2.charAt(i17)) {
                            int i19 = i17 + 1;
                            i11 = translationY;
                            spannableStringBuilder.setSpan(new w03((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new w03((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new w03((byte) 1), i17, i17 + 1, 0);
                        }
                        i17++;
                        i13 = i12;
                        translationY = i11;
                        translationX = i18;
                    }
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z8 = false;
                    int ceil = (int) Math.ceil(eyb.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    ek4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ek4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ek4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(eyb.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ek4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    ek4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(eyb.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
                }
            }
            z = z7;
            i8 = z7;
            r4 = z8;
        } else {
            i5 = translationX;
            i6 = translationY;
            i7 = i13;
            i8 = 1;
            r4 = 0;
            z = false;
        }
        int i20 = ek4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(bm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + bm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = ek4Var.b.c;
        if (i9 != 0) {
            i10 = bm.M((str != null ? 1.0f : gk4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (ek4Var.getMeasuredWidth() - i22) / 2;
        float f = ek4Var.F;
        if (measuredWidth != f) {
            ek4Var.H = i8;
            ek4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = ek4Var.O;
        if (charSequence3 == null || ek4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (ek4Var.O.length() > ek4Var.b.b.length()) {
                charSequence = ek4Var.O;
                charSequence2 = ek4Var.b.b;
                z6 = i8;
            } else {
                charSequence = ek4Var.b.b;
                charSequence2 = ek4Var.O;
                z6 = r4;
            }
            int t = bm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = ry3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new w03(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new w03(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new w03(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = bm.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                ek4Var.Q = staticLayout;
                if (ek4Var.m0) {
                    int i23 = ek4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar = ek4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    ek4Var.P = bn.update(i23, ek4Var, xmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, bm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                ek4Var.U = staticLayout2;
                if (ek4Var.m0) {
                    int i24 = ek4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar2 = ek4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    ek4Var.T = bn.update(i24, ek4Var, xmVar2, layoutArr2);
                }
                ek4Var.V = i8;
                ek4Var.W = z9;
                ek4Var.b0 = t == 0 ? 0.0f : -ek4Var.U.getPrimaryHorizontal(t);
                ek4Var.d0 = ek4Var.c0;
                ek4Var.S = null;
                bn.release(ek4Var, ek4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = ek4Var.b.b;
                int M2 = bm.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                ek4Var.Q = staticLayout3;
                if (ek4Var.m0) {
                    int i25 = ek4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar3 = ek4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    ek4Var.P = bn.update(i25, ek4Var, xmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(ek4Var.O, textPaint, bm.M(400.0f), alignment4, 1.0f, 0.0f, false);
                ek4Var.S = staticLayout4;
                if (ek4Var.m0) {
                    int i26 = ek4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar4 = ek4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    ek4Var.R = bn.update(i26, ek4Var, xmVar4, layoutArr4);
                }
                ek4Var.U = null;
                bn.release(ek4Var, ek4Var.T);
                ek4Var.V = i8;
                ek4Var.b0 = 0.0f;
                ek4Var.d0 = ek4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == ek4Var.i0) {
            z5 = z4;
        }
        ek4Var.a0 = i8;
        ek4Var.j0 = ek4Var.i0;
        z5 = i8;
        if (z5) {
            ek4Var.y = 0.0f;
            ek4Var.x = i8;
            gk4 gk4Var2 = this.F;
            gk4Var2.G.invalidate();
            gk4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(fh9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new ue3(fh9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // uva
    public final void x(fh9 fh9Var) {
        fh9Var.a.setTranslationX(0.0f);
        View view = fh9Var.a;
        if (view instanceof ek4) {
            ((ek4) view).a();
        }
    }
}
