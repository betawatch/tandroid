// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yh4 extends fd3 {
    public final /* synthetic */ gi4 F;

    public yh4(gi4 gi4Var) {
        this.F = gi4Var;
    }

    @Override // fd3
    public final void C(yc9 yc9Var, ed3 ed3Var) {
        super.C(yc9Var, ed3Var);
        View view = yc9Var.a;
        if (view instanceof ei4) {
            ei4 ei4Var = (ei4) view;
            if (ei4Var.x) {
                ValueAnimator valueAnimator = ei4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ei4Var.a.removeAllUpdateListeners();
                    ei4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new xh4(ei4Var, (byte) 0));
                ofFloat.addListener(new rh2(ei4Var, (byte) 23));
                ei4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // fd3, gc9
    public final void f(yc9 yc9Var) {
        super.f(yc9Var);
        View view = yc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ei4) {
            ((ei4) view).a();
        }
    }

    @Override // fd3, gc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new dh4((Object) this, (byte) 2));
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
    @Override // fd3, bra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(yc9 yc9Var, c59 c59Var, int i, int i2, int i3, int i4) {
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
        View view = yc9Var.a;
        if (!(view instanceof ei4)) {
            return super.r(yc9Var, c59Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(yc9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        ei4 ei4Var = (ei4) view;
        gi4 gi4Var = ei4Var.n0;
        TextPaint textPaint = gi4Var.b;
        TextPaint textPaint2 = gi4Var.c;
        int i15 = ei4Var.b.d;
        int i16 = ei4Var.J;
        if (i15 != i16) {
            ei4Var.I = true;
            ei4Var.K = i16;
            ei4Var.g0 = ei4Var.e0;
            ei4Var.h0 = ei4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(ei4Var.b.d);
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
                            spannableStringBuilder.setSpan(new jz2((byte) 1), i17, i19, 0);
                            i12 = i13;
                            spannableStringBuilder2.setSpan(new jz2((byte) 1), i17, i19, 0);
                        } else {
                            i11 = translationY;
                            i12 = i13;
                            spannableStringBuilder3.setSpan(new jz2((byte) 1), i17, i17 + 1, 0);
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
                    int ceil = (int) Math.ceil(ctb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    ei4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ei4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    ei4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(ctb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ei4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    ei4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(ctb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = ei4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(gl.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + gl.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = ei4Var.b.c;
        if (i9 != 0) {
            i10 = gl.M((str != null ? 1.0f : gi4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (ei4Var.getMeasuredWidth() - i22) / 2;
        float f = ei4Var.F;
        if (measuredWidth != f) {
            ei4Var.H = i8;
            ei4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = ei4Var.O;
        if (charSequence3 == null || ei4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (ei4Var.O.length() > ei4Var.b.b.length()) {
                charSequence = ei4Var.O;
                charSequence2 = ei4Var.b.b;
                z6 = i8;
            } else {
                charSequence = ei4Var.b.b;
                charSequence2 = ei4Var.O;
                z6 = r4;
            }
            int t = gl.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = zw3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
                CharSequence charSequence4 = charSequence2;
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m);
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(m);
                if (t != 0) {
                    spannableStringBuilder5.setSpan(new jz2(i8), r4, t, r4);
                }
                if (charSequence4.length() + t != charSequence.length()) {
                    spannableStringBuilder5.setSpan(new jz2(i8), charSequence4.length() + t, charSequence.length(), r4);
                }
                spannableStringBuilder4.setSpan(new jz2(i8), t, charSequence4.length() + t, r4);
                boolean z9 = z6;
                int M = gl.M(400.0f);
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                z3 = r4;
                StaticLayout staticLayout = new StaticLayout(spannableStringBuilder4, textPaint, M, alignment3, 1.0f, 0.0f, false);
                ei4Var.Q = staticLayout;
                if (ei4Var.m0) {
                    int i23 = ei4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar = ei4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    ei4Var.P = gm.update(i23, ei4Var, cmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, gl.M(400.0f), alignment3, 1.0f, 0.0f, false);
                ei4Var.U = staticLayout2;
                if (ei4Var.m0) {
                    int i24 = ei4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar2 = ei4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    ei4Var.T = gm.update(i24, ei4Var, cmVar2, layoutArr2);
                }
                ei4Var.V = i8;
                ei4Var.W = z9;
                ei4Var.b0 = t == 0 ? 0.0f : -ei4Var.U.getPrimaryHorizontal(t);
                ei4Var.d0 = ei4Var.c0;
                ei4Var.S = null;
                gm.release(ei4Var, ei4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = ei4Var.b.b;
                int M2 = gl.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                ei4Var.Q = staticLayout3;
                if (ei4Var.m0) {
                    int i25 = ei4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar3 = ei4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    ei4Var.P = gm.update(i25, ei4Var, cmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(ei4Var.O, textPaint, gl.M(400.0f), alignment4, 1.0f, 0.0f, false);
                ei4Var.S = staticLayout4;
                if (ei4Var.m0) {
                    int i26 = ei4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar4 = ei4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    ei4Var.R = gm.update(i26, ei4Var, cmVar4, layoutArr4);
                }
                ei4Var.U = null;
                gm.release(ei4Var, ei4Var.T);
                ei4Var.V = i8;
                ei4Var.b0 = 0.0f;
                ei4Var.d0 = ei4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == ei4Var.i0) {
            z5 = z4;
        }
        ei4Var.a0 = i8;
        ei4Var.j0 = ei4Var.i0;
        z5 = i8;
        if (z5) {
            ei4Var.y = 0.0f;
            ei4Var.x = i8;
            gi4 gi4Var2 = this.F;
            gi4Var2.G.invalidate();
            gi4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(yc9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new ed3(yc9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // bra
    public final void x(yc9 yc9Var) {
        yc9Var.a.setTranslationX(0.0f);
        View view = yc9Var.a;
        if (view instanceof ei4) {
            ((ei4) view).a();
        }
    }
}
