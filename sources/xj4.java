// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xj4 extends ve3 {
    public final /* synthetic */ fk4 F;

    public xj4(fk4 fk4Var) {
        this.F = fk4Var;
    }

    @Override // ve3
    public final void C(eh9 eh9Var, ue3 ue3Var) {
        super.C(eh9Var, ue3Var);
        View view = eh9Var.a;
        if (view instanceof dk4) {
            dk4 dk4Var = (dk4) view;
            if (dk4Var.x) {
                ValueAnimator valueAnimator = dk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    dk4Var.a.removeAllUpdateListeners();
                    dk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wj4(dk4Var, (byte) 0));
                ofFloat.addListener(new zi2(dk4Var, (byte) 27));
                dk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // ve3, ng9
    public final void f(eh9 eh9Var) {
        super.f(eh9Var);
        View view = eh9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof dk4) {
            ((dk4) view).a();
        }
    }

    @Override // ve3, ng9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new md4((Object) this, (byte) 5));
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
    @Override // ve3, tva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(eh9 eh9Var, o99 o99Var, int i, int i2, int i3, int i4) {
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
        View view = eh9Var.a;
        if (!(view instanceof dk4)) {
            return super.r(eh9Var, o99Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(eh9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        dk4 dk4Var = (dk4) view;
        fk4 fk4Var = dk4Var.n0;
        TextPaint textPaint = fk4Var.b;
        TextPaint textPaint2 = fk4Var.c;
        int i15 = dk4Var.b.d;
        int i16 = dk4Var.J;
        if (i15 != i16) {
            dk4Var.I = true;
            dk4Var.K = i16;
            dk4Var.g0 = dk4Var.e0;
            dk4Var.h0 = dk4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(dk4Var.b.d);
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
                    int ceil = (int) Math.ceil(cyb.I0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    dk4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    dk4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    dk4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(cyb.I0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    dk4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    dk4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(cyb.I0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = dk4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(bm.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + bm.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = dk4Var.b.c;
        if (i9 != 0) {
            i10 = bm.M((str != null ? 1.0f : fk4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (dk4Var.getMeasuredWidth() - i22) / 2;
        float f = dk4Var.F;
        if (measuredWidth != f) {
            dk4Var.H = i8;
            dk4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = dk4Var.O;
        if (charSequence3 == null || dk4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (dk4Var.O.length() > dk4Var.b.b.length()) {
                charSequence = dk4Var.O;
                charSequence2 = dk4Var.b.b;
                z6 = i8;
            } else {
                charSequence = dk4Var.b.b;
                charSequence2 = dk4Var.O;
                z6 = r4;
            }
            int t = bm.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = qy3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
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
                dk4Var.Q = staticLayout;
                if (dk4Var.m0) {
                    int i23 = dk4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar = dk4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    dk4Var.P = bn.update(i23, dk4Var, xmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, bm.M(400.0f), alignment3, 1.0f, 0.0f, false);
                dk4Var.U = staticLayout2;
                if (dk4Var.m0) {
                    int i24 = dk4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar2 = dk4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    dk4Var.T = bn.update(i24, dk4Var, xmVar2, layoutArr2);
                }
                dk4Var.V = i8;
                dk4Var.W = z9;
                dk4Var.b0 = t == 0 ? 0.0f : -dk4Var.U.getPrimaryHorizontal(t);
                dk4Var.d0 = dk4Var.c0;
                dk4Var.S = null;
                bn.release(dk4Var, dk4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = dk4Var.b.b;
                int M2 = bm.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                dk4Var.Q = staticLayout3;
                if (dk4Var.m0) {
                    int i25 = dk4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar3 = dk4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    dk4Var.P = bn.update(i25, dk4Var, xmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(dk4Var.O, textPaint, bm.M(400.0f), alignment4, 1.0f, 0.0f, false);
                dk4Var.S = staticLayout4;
                if (dk4Var.m0) {
                    int i26 = dk4Var.b.g ? 26 : z3 ? 1 : 0;
                    xm xmVar4 = dk4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    dk4Var.R = bn.update(i26, dk4Var, xmVar4, layoutArr4);
                }
                dk4Var.U = null;
                bn.release(dk4Var, dk4Var.T);
                dk4Var.V = i8;
                dk4Var.b0 = 0.0f;
                dk4Var.d0 = dk4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == dk4Var.i0) {
            z5 = z4;
        }
        dk4Var.a0 = i8;
        dk4Var.j0 = dk4Var.i0;
        z5 = i8;
        if (z5) {
            dk4Var.y = 0.0f;
            dk4Var.x = i8;
            fk4 fk4Var2 = this.F;
            fk4Var2.G.invalidate();
            fk4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(eh9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new ue3(eh9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // tva
    public final void x(eh9 eh9Var) {
        eh9Var.a.setTranslationX(0.0f);
        View view = eh9Var.a;
        if (view instanceof dk4) {
            ((dk4) view).a();
        }
    }
}
