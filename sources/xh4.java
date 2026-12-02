// default package

import android.animation.ValueAnimator;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xh4 extends fd3 {
    public final /* synthetic */ fi4 F;

    public xh4(fi4 fi4Var) {
        this.F = fi4Var;
    }

    @Override // fd3
    public final void C(zc9 zc9Var, ed3 ed3Var) {
        super.C(zc9Var, ed3Var);
        View view = zc9Var.a;
        if (view instanceof di4) {
            di4 di4Var = (di4) view;
            if (di4Var.x) {
                ValueAnimator valueAnimator = di4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    di4Var.a.removeAllUpdateListeners();
                    di4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wh4(di4Var, (byte) 0));
                ofFloat.addListener(new rh2(di4Var, (byte) 23));
                di4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override // fd3, hc9
    public final void f(zc9 zc9Var) {
        super.f(zc9Var);
        View view = zc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof di4) {
            ((di4) view).a();
        }
    }

    @Override // fd3, hc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new ch4((Object) this, (byte) 2));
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
    @Override // fd3, cra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(zc9 zc9Var, e59 e59Var, int i, int i2, int i3, int i4) {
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
        View view = zc9Var.a;
        if (!(view instanceof di4)) {
            return super.r(zc9Var, e59Var, i, i2, i3, i4);
        }
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) view.getTranslationY());
        R(zc9Var);
        int i13 = i3 - translationX;
        int i14 = i4 - translationY;
        if (i13 != 0) {
            view.setTranslationX(-i13);
        }
        if (i14 != 0) {
            view.setTranslationY(-i14);
        }
        di4 di4Var = (di4) view;
        fi4 fi4Var = di4Var.n0;
        TextPaint textPaint = fi4Var.b;
        TextPaint textPaint2 = fi4Var.c;
        int i15 = di4Var.b.d;
        int i16 = di4Var.J;
        if (i15 != i16) {
            di4Var.I = true;
            di4Var.K = i16;
            di4Var.g0 = di4Var.e0;
            di4Var.h0 = di4Var.f0;
            if (i16 <= 0 || i15 <= 0) {
                i5 = translationX;
                i6 = translationY;
                i7 = i13;
                z7 = true;
                z8 = false;
            } else {
                String valueOf = String.valueOf(i16);
                String valueOf2 = String.valueOf(di4Var.b.d);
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
                    int ceil = (int) Math.ceil(etb.K0.measureText(valueOf));
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                    z7 = true;
                    di4Var.M = new StaticLayout(spannableStringBuilder, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    di4Var.N = new StaticLayout(spannableStringBuilder3, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                    di4Var.L = new StaticLayout(spannableStringBuilder2, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
                } else {
                    i5 = translationX;
                    i6 = translationY;
                    i7 = i13;
                    z7 = true;
                    z8 = false;
                    int ceil2 = (int) Math.ceil(etb.K0.measureText(valueOf));
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    di4Var.M = new StaticLayout(valueOf, textPaint2, ceil2, alignment2, 1.0f, 0.0f, false);
                    di4Var.L = new StaticLayout(valueOf2, textPaint2, (int) Math.ceil(etb.K0.measureText(valueOf2)), alignment2, 1.0f, 0.0f, false);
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
        int i20 = di4Var.b.d;
        if (i20 > 0) {
            Object[] objArr = new Object[i8];
            objArr[r4] = Integer.valueOf(i20);
            str = String.format("%d", objArr);
            i9 = Math.max(gl.M(7.333f), (int) Math.ceil(textPaint2.measureText(str))) + gl.M(10.0f);
        } else {
            i9 = r4;
            str = null;
        }
        int i21 = di4Var.b.c;
        if (i9 != 0) {
            i10 = gl.M((str != null ? 1.0f : fi4Var.x) * 6.0f) + i9;
        } else {
            i10 = r4;
        }
        int i22 = i10 + i21;
        float measuredWidth = (di4Var.getMeasuredWidth() - i22) / 2;
        float f = di4Var.F;
        if (measuredWidth != f) {
            di4Var.H = i8;
            di4Var.G = f;
            z2 = i8;
        } else {
            z2 = z;
        }
        CharSequence charSequence3 = di4Var.O;
        if (charSequence3 == null || di4Var.b.b.equals(charSequence3)) {
            z3 = r4;
            z4 = z2;
        } else {
            if (di4Var.O.length() > di4Var.b.b.length()) {
                charSequence = di4Var.O;
                charSequence2 = di4Var.b.b;
                z6 = i8;
            } else {
                charSequence = di4Var.b.b;
                charSequence2 = di4Var.O;
                z6 = r4;
            }
            int t = gl.t(charSequence, charSequence2);
            if (t >= 0) {
                CharSequence m = yw3.m(charSequence, textPaint.getFontMetricsInt(), r4, null, r4);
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
                di4Var.Q = staticLayout;
                if (di4Var.m0) {
                    int i23 = di4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar = di4Var.P;
                    Layout[] layoutArr = new Layout[i8];
                    layoutArr[z3 ? 1 : 0] = staticLayout;
                    di4Var.P = gm.update(i23, di4Var, cmVar, layoutArr);
                }
                StaticLayout staticLayout2 = new StaticLayout(spannableStringBuilder5, textPaint, gl.M(400.0f), alignment3, 1.0f, 0.0f, false);
                di4Var.U = staticLayout2;
                if (di4Var.m0) {
                    int i24 = di4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar2 = di4Var.T;
                    Layout[] layoutArr2 = new Layout[i8];
                    layoutArr2[z3 ? 1 : 0] = staticLayout2;
                    di4Var.T = gm.update(i24, di4Var, cmVar2, layoutArr2);
                }
                di4Var.V = i8;
                di4Var.W = z9;
                di4Var.b0 = t == 0 ? 0.0f : -di4Var.U.getPrimaryHorizontal(t);
                di4Var.d0 = di4Var.c0;
                di4Var.S = null;
                gm.release(di4Var, di4Var.R);
            } else {
                z3 = r4;
                CharSequence charSequence5 = di4Var.b.b;
                int M2 = gl.M(400.0f);
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayout3 = new StaticLayout(charSequence5, textPaint, M2, alignment4, 1.0f, 0.0f, false);
                di4Var.Q = staticLayout3;
                if (di4Var.m0) {
                    int i25 = di4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar3 = di4Var.P;
                    Layout[] layoutArr3 = new Layout[i8];
                    layoutArr3[z3 ? 1 : 0] = staticLayout3;
                    di4Var.P = gm.update(i25, di4Var, cmVar3, layoutArr3);
                }
                StaticLayout staticLayout4 = new StaticLayout(di4Var.O, textPaint, gl.M(400.0f), alignment4, 1.0f, 0.0f, false);
                di4Var.S = staticLayout4;
                if (di4Var.m0) {
                    int i26 = di4Var.b.g ? 26 : z3 ? 1 : 0;
                    cm cmVar4 = di4Var.R;
                    Layout[] layoutArr4 = new Layout[i8];
                    layoutArr4[z3 ? 1 : 0] = staticLayout4;
                    di4Var.R = gm.update(i26, di4Var, cmVar4, layoutArr4);
                }
                di4Var.U = null;
                gm.release(di4Var, di4Var.T);
                di4Var.V = i8;
                di4Var.b0 = 0.0f;
                di4Var.d0 = di4Var.c0;
            }
            z4 = i8;
        }
        if (i22 == di4Var.i0) {
            z5 = z4;
        }
        di4Var.a0 = i8;
        di4Var.j0 = di4Var.i0;
        z5 = i8;
        if (z5) {
            di4Var.y = 0.0f;
            di4Var.x = i8;
            fi4 fi4Var2 = this.F;
            fi4Var2.G.invalidate();
            fi4Var2.invalidate();
        }
        if (i7 == 0 && i14 == 0 && !z5) {
            v(zc9Var);
            return z3;
        }
        boolean z10 = i8;
        this.r.add(new ed3(zc9Var, i5, i6, i3, i4));
        return z10;
    }

    @Override // cra
    public final void x(zc9 zc9Var) {
        zc9Var.a.setTranslationX(0.0f);
        View view = zc9Var.a;
        if (view instanceof di4) {
            ((di4) view).a();
        }
    }
}
