// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xo4 extends View {
    public float H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public StaticLayout O;
    public StaticLayout P;
    public StaticLayout Q;
    public CharSequence R;
    public yn S;
    public StaticLayout T;
    public yn U;
    public StaticLayout V;
    public yn W;
    public ValueAnimator a;
    public StaticLayout a0;
    public vo4 b;
    public boolean b0;
    public int c;
    public boolean c0;
    public int d;
    public boolean d0;
    public int e;
    public float e0;
    public final RectF f;
    public int f0;
    public int g0;
    public CharSequence h;
    public int h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public float n0;
    public float o0;
    public boolean p0;
    public final /* synthetic */ ap4 q0;
    public yn r;
    public StaticLayout s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(ap4 ap4Var, Context context) {
        super(context);
        this.q0 = ap4Var;
        this.f = new RectF();
        this.M = -1;
    }

    public final void a() {
        this.x = false;
        this.L = false;
        this.b0 = false;
        this.K = false;
        this.d0 = false;
        this.a = null;
        invalidate();
    }

    public final void b(float f, int i) {
        if (i == 6) {
            this.H = 0.0f;
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, cn.M(f));
        ofFloat.addUpdateListener(new po4(this, (byte) 1));
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(50L);
        animatorSet.addListener(new wo4(this, i, f, (byte) 0));
        animatorSet.start();
    }

    @Override // android.view.View
    public int getId() {
        return this.b.a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        this.p0 = true;
        super.onAttachedToWindow();
        this.r = co.update(this.b.g ? 26 : 0, this, this.r, this.s);
        this.S = co.update(this.b.g ? 26 : 0, this, this.S, this.T);
        this.U = co.update(this.b.g ? 26 : 0, this, this.U, this.V);
        this.W = co.update(this.b.g ? 26 : 0, this, this.W, this.a0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.p0 = false;
        super.onDetachedFromWindow();
        this.x = false;
        this.L = false;
        this.b0 = false;
        this.K = false;
        this.d0 = false;
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.a.removeAllUpdateListeners();
            this.a.cancel();
            this.a = null;
        }
        invalidate();
        co.release(this, this.r);
        co.release(this, this.S);
        co.release(this, this.U);
        co.release(this, this.W);
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0569  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        String format;
        float f3;
        int M;
        int i9;
        String str;
        int i10;
        float f4;
        int i11;
        int i12;
        TextPaint textPaint;
        Paint paint;
        float f5;
        TextPaint textPaint2;
        z6c z6cVar;
        float f6;
        Paint paint2;
        float f7;
        int M2;
        int i13;
        float f8;
        RectF rectF;
        int M3;
        int lineBottom;
        int lineTop;
        int i14;
        TextPaint textPaint3;
        float f9;
        float f10;
        Canvas canvas2 = canvas;
        boolean z2 = this.b.e;
        ap4 ap4Var = this.q0;
        TextPaint textPaint4 = ap4Var.d;
        Paint paint3 = ap4Var.e;
        TextPaint textPaint5 = ap4Var.c;
        TextPaint textPaint6 = ap4Var.b;
        z6c z6cVar2 = ap4Var.a;
        if (ap4Var.w != 0.0f) {
            canvas2.save();
            float f11 = ap4Var.w;
            float sin = (float) Math.sin(((f11 * (this.e % 2 == 0 ? 1.0f : -1.0f)) + r8) * 3.141592653589793d * 2.5d);
            f = 0.0f;
            f2 = 400.0f;
            double elapsedRealtime = (float) ((SystemClock.elapsedRealtime() / 400.0f) * 3.141592653589793d * (this.e % 2 == 0 ? 1.0f : -1.0f));
            canvas2.translate((float) (Math.cos(elapsedRealtime) * cn.M(0.33f) * (this.e % 2 == 0 ? 1.0f : -1.0f)), (float) (Math.sin(elapsedRealtime) * (-cn.M(0.33f))));
            canvas2.rotate(1.4f * sin, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        } else {
            f = 0.0f;
            f2 = 400.0f;
        }
        int i15 = ap4Var.W;
        int i16 = ap4Var.P;
        if (i15 != -1) {
            i = i16;
            i16 = i15;
        } else {
            i = ap4Var.w0;
        }
        int i17 = this.b.a;
        if (i17 == i16) {
            i2 = ap4Var.d0;
            int i18 = ap4Var.i0;
            int i19 = ap4Var.e0;
            int i20 = ap4Var.j0;
            i5 = d7c.N9;
            i6 = d7c.O9;
            i3 = i20;
            i4 = i19;
            z = z2;
            i7 = i18;
        } else {
            i2 = ap4Var.e0;
            i3 = ap4Var.j0;
            i4 = ap4Var.d0;
            i5 = d7c.O9;
            i6 = d7c.N9;
            z = z2;
            i7 = i3;
        }
        if (i7 >= 0) {
            int u0 = d7c.u0(i2, z6cVar2);
            int u02 = d7c.u0(i7, z6cVar2);
            if ((ap4Var.T || ap4Var.V != -1) && ((i8 = this.b.a) == i16 || i8 == i)) {
                textPaint6.setColor(mr2.f(ap4Var.U, mr2.f(ap4Var.B0, d7c.u0(i4, z6cVar2), d7c.u0(i3, z6cVar2)), mr2.f(ap4Var.B0, u0, u02)));
            } else {
                textPaint6.setColor(mr2.f(ap4Var.B0, u0, u02));
            }
        } else if ((ap4Var.T || i15 != -1) && (i17 == i16 || i17 == i)) {
            textPaint6.setColor(mr2.f(ap4Var.U, d7c.u0(i4, z6cVar2), d7c.u0(i2, z6cVar2)));
        } else {
            textPaint6.setColor(d7c.u0(i2, z6cVar2));
        }
        ap4Var.f = new PorterDuffColorFilter(textPaint6.getColor(), PorterDuff.Mode.SRC_IN);
        int i21 = this.N;
        boolean z3 = i21 == 0 && this.L;
        boolean z4 = i21 > 0 && this.b.d == 0 && this.L;
        boolean z5 = i21 > 0 && this.b.d > 0 && this.L;
        int i22 = this.b.d;
        if (i22 > 0 || z4) {
            format = z4 ? String.format("%d", Integer.valueOf(i21)) : String.format("%d", Integer.valueOf(i22));
            float ceil = (int) Math.ceil(textPaint5.measureText(format));
            f3 = ceil;
            M = cn.M(10.0f) + ((int) Math.max(cn.M(7.333f), ceil));
        } else {
            format = null;
            M = 0;
            f3 = f;
        }
        if (!z && (ap4Var.n || ap4Var.x != f)) {
            M = (int) (((cn.M(17.333f) - M) * ap4Var.x) + M);
        }
        int i23 = this.b.c;
        if (M == 0 || z4) {
            i9 = 0;
        } else {
            i9 = cn.M((format != null ? 1.0f : ap4Var.x) * (-2.0f)) + M;
        }
        this.d = i23 + i9;
        float measuredWidth = (getMeasuredWidth() - this.d) / 2.0f;
        if (this.K) {
            float f12 = this.y;
            measuredWidth = pl4.z(1.0f, f12, this.J, measuredWidth * f12);
        }
        if (TextUtils.equals(this.b.b, this.h)) {
            str = format;
            i10 = i16;
            f4 = measuredWidth;
            i11 = i;
            i12 = M;
        } else {
            this.h = this.b.b;
            f4 = measuredWidth;
            i11 = i;
            i12 = M;
            i10 = i16;
            str = format;
            StaticLayout staticLayout = new StaticLayout(this.h, textPaint6, cn.M(f2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout;
            this.r = co.update(this.b.g ? 26 : 0, this, this.r, staticLayout);
            this.c = this.s.getHeight();
            this.w = (int) (-this.s.getLineLeft(0));
        }
        if (this.b0) {
            float f13 = this.e0;
            boolean z6 = this.c0;
            float f14 = this.y;
            if (!z6) {
                f14 = 1.0f - f14;
            }
            float f15 = f13 * f14;
            if (this.a0 != null) {
                canvas2.save();
                canvas2.translate(f4 + this.w + f15, ((getMeasuredHeight() - this.c) / 2.0f) + 1.0f);
                this.a0.draw(canvas2);
                f9 = 6.0f;
                z6cVar = z6cVar2;
                textPaint3 = textPaint6;
                textPaint = textPaint4;
                f10 = 1.0f;
                co.drawAnimatedEmojis(canvas2, this.a0, this.W, 0.0f, null, computeVerticalScrollOffset() - cn.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, ap4Var.f);
                canvas2.restore();
            } else {
                textPaint3 = textPaint6;
                f9 = 6.0f;
                textPaint = textPaint4;
                f10 = 1.0f;
                z6cVar = z6cVar2;
            }
            if (this.T != null) {
                canvas2.save();
                int alpha = textPaint3.getAlpha();
                float f16 = alpha;
                boolean z7 = this.c0;
                float f17 = this.y;
                if (z7) {
                    f17 = f10 - f17;
                }
                TextPaint textPaint7 = textPaint3;
                textPaint7.setAlpha((int) (f16 * f17));
                canvas2.translate(f4 + this.w + f15, ((getMeasuredHeight() - this.c) / 2.0f) + f10);
                this.T.draw(canvas2);
                StaticLayout staticLayout2 = this.T;
                yn ynVar = this.S;
                float computeVerticalScrollOffset = computeVerticalScrollOffset() - cn.M(f9);
                float computeVerticalScrollOffset2 = computeVerticalScrollOffset() + computeVerticalScrollExtent();
                boolean z8 = this.c0;
                float f18 = this.y;
                if (z8) {
                    f18 = f10 - f18;
                }
                paint = paint3;
                f5 = f10;
                textPaint2 = textPaint7;
                co.drawAnimatedEmojis(canvas2, staticLayout2, ynVar, 0.0f, null, computeVerticalScrollOffset, computeVerticalScrollOffset2, 0.0f, f18, ap4Var.f);
                canvas2.restore();
                textPaint2.setAlpha(alpha);
            } else {
                f5 = f10;
                textPaint2 = textPaint3;
                paint = paint3;
            }
            if (this.V != null) {
                canvas2.save();
                int alpha2 = textPaint2.getAlpha();
                float f19 = alpha2;
                boolean z9 = this.c0;
                float f20 = this.y;
                if (!z9) {
                    f20 = f5 - f20;
                }
                textPaint2.setAlpha((int) (f19 * f20));
                canvas2.translate(f4 + this.w + f15, ((getMeasuredHeight() - this.c) / 2.0f) + f5);
                this.V.draw(canvas2);
                StaticLayout staticLayout3 = this.V;
                yn ynVar2 = this.U;
                float computeVerticalScrollOffset3 = computeVerticalScrollOffset() - cn.M(f9);
                float computeVerticalScrollOffset4 = computeVerticalScrollOffset() + computeVerticalScrollExtent();
                boolean z10 = this.c0;
                float f21 = this.y;
                if (!z10) {
                    f21 = f5 - f21;
                }
                co.drawAnimatedEmojis(canvas2, staticLayout3, ynVar2, 0.0f, null, computeVerticalScrollOffset3, computeVerticalScrollOffset4, 0.0f, f21, ap4Var.f);
                canvas2.restore();
                textPaint2.setAlpha(alpha2);
            }
            f6 = f15;
        } else {
            textPaint = textPaint4;
            paint = paint3;
            f5 = 1.0f;
            textPaint2 = textPaint6;
            z6cVar = z6cVar2;
            if (this.s != null) {
                canvas2.save();
                canvas2.translate(f4 + this.w, ((getMeasuredHeight() - this.c) / 2.0f) + 1.0f);
                this.s.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, this.s, this.r, 0.0f, null, computeVerticalScrollOffset() - cn.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, ap4Var.f);
                canvas2.restore();
            }
            f6 = f;
        }
        String str2 = str;
        if (z3 || str2 != null || (!z && (ap4Var.n || ap4Var.x != f))) {
            if (ap4Var.k0 < 0) {
                textPaint5.setColor(d7c.u0(ap4Var.g0, z6cVar));
            } else {
                textPaint5.setColor(mr2.f(ap4Var.B0, d7c.u0(ap4Var.g0, z6cVar), d7c.u0(ap4Var.k0, z6cVar)));
            }
            if (d7c.e1(i5) && d7c.e1(i6)) {
                int u03 = d7c.u0(i5, z6cVar);
                if (ap4Var.T || ap4Var.V != -1) {
                    int i24 = this.b.a;
                    if (i24 == i10) {
                        paint2 = paint;
                        i14 = i6;
                    } else if (i24 == i11) {
                        i14 = i6;
                        paint2 = paint;
                    }
                    paint2.setColor(mr2.f(ap4Var.U, d7c.u0(i14, z6cVar), u03));
                }
                paint2 = paint;
                paint2.setColor(u03);
            } else {
                paint2 = paint;
                paint2.setColor(textPaint2.getColor());
            }
            float f22 = this.b.c;
            boolean z11 = this.b0;
            if (z11) {
                float f23 = this.g0;
                float f24 = this.y;
                f22 = (f22 * f24) + ((f5 - f24) * f23);
            }
            if (z11 && this.V == null) {
                f7 = (f4 - this.e0) + f6 + f22;
                M2 = cn.M(5.0f);
            } else {
                f7 = f4 + f22;
                M2 = cn.M(5.0f);
            }
            float f25 = f7 + M2;
            int E = k09.E(17.333f, getMeasuredHeight(), 2);
            if (z || ((!ap4Var.n && ap4Var.x == f) || str2 != null)) {
                paint2.setAlpha(v28.d4);
            } else {
                paint2.setAlpha((int) (ap4Var.x * 255.0f));
            }
            if (z5) {
                float f26 = this.j0;
                i13 = i12;
                float f27 = i13;
                if (f26 != f27) {
                    float f28 = this.y;
                    f8 = (f27 * f28) + ((f5 - f28) * f26);
                    if (z5) {
                        float f29 = this.k0;
                        float f30 = this.y;
                        f3 = (f3 * f30) + ((f5 - f30) * f29);
                    }
                    float f31 = E;
                    float M4 = cn.M(17.333f) + E;
                    rectF = this.f;
                    rectF.set(f25, f31, f8 + f25, M4);
                    if (!z3 || z4) {
                        canvas2.save();
                        float f32 = this.y;
                        if (!z3) {
                            f32 = f5 - f32;
                        }
                        canvas2.scale(f32, f32, rectF.centerX(), rectF.centerY());
                    }
                    float f33 = cn.p * 11.5f;
                    canvas2.drawRoundRect(rectF, f33, f33, paint2);
                    if (!z5) {
                        if (this.O != null) {
                            M3 = cn.M(17.333f);
                            lineBottom = this.O.getLineBottom(0);
                            lineTop = this.O.getLineTop(0);
                        } else if (this.P != null) {
                            M3 = cn.M(17.333f);
                            lineBottom = this.P.getLineBottom(0);
                            lineTop = this.P.getLineTop(0);
                        } else {
                            if (this.Q != null) {
                                M3 = cn.M(17.333f);
                                lineBottom = this.Q.getLineBottom(0);
                                lineTop = this.Q.getLineTop(0);
                            }
                            float M5 = f31 - cn.M(0.5f);
                            float f34 = z ? f5 - ap4Var.x : f5;
                            if (this.O != null) {
                                canvas2.save();
                                textPaint5.setAlpha((int) (f34 * 255.0f * this.y));
                                canvas2.translate(((rectF.width() - f3) / 2.0f) + rectF.left, ((f5 - this.y) * cn.M(15.0f)) + M5);
                                this.O.draw(canvas2);
                                canvas2.restore();
                            }
                            if (this.P != null) {
                                canvas2.save();
                                textPaint5.setAlpha((int) ((f5 - this.y) * f34 * 255.0f));
                                canvas2.translate(((rectF.width() - f3) / 2.0f) + rectF.left, (this.y * (-cn.M(15.0f))) + M5);
                                this.P.draw(canvas2);
                                canvas2.restore();
                            }
                            if (this.Q != null) {
                                canvas2.save();
                                textPaint5.setAlpha((int) (f34 * 255.0f));
                                canvas2.translate(((rectF.width() - f3) / 2.0f) + rectF.left, M5);
                                this.Q.draw(canvas2);
                                canvas2.restore();
                            }
                            textPaint5.setAlpha(v28.d4);
                        }
                        f31 += (M3 - (lineBottom - lineTop)) / 2.0f;
                        float M52 = f31 - cn.M(0.5f);
                        if (z) {
                        }
                        if (this.O != null) {
                        }
                        if (this.P != null) {
                        }
                        if (this.Q != null) {
                        }
                        textPaint5.setAlpha(v28.d4);
                    } else if (str2 != null) {
                        if (!z) {
                            textPaint5.setAlpha((int) ((f5 - ap4Var.x) * 255.0f));
                        }
                        canvas2.drawText(str2, ((rectF.width() - f3) / 2.0f) + rectF.left, cn.M(12.5f) + E, textPaint5);
                    }
                    if (!z3 || z4) {
                        canvas2.restore();
                    }
                    if (!z && (ap4Var.n || ap4Var.x != f)) {
                        TextPaint textPaint8 = textPaint;
                        textPaint8.setColor(textPaint5.getColor());
                        textPaint8.setAlpha((int) (ap4Var.x * 255.0f));
                        float M6 = cn.M(3.0f);
                        canvas2.drawLine(rectF.centerX() - M6, rectF.centerY() - M6, rectF.centerX() + M6, rectF.centerY() + M6, textPaint8);
                        canvas2 = canvas;
                        canvas2.drawLine(rectF.centerX() - M6, rectF.centerY() + M6, rectF.centerX() + M6, rectF.centerY() - M6, textPaint8);
                    }
                }
            } else {
                i13 = i12;
            }
            f8 = i13;
            if (z5) {
            }
            float f312 = E;
            float M42 = cn.M(17.333f) + E;
            rectF = this.f;
            rectF.set(f25, f312, f8 + f25, M42);
            if (!z3) {
            }
            canvas2.save();
            float f322 = this.y;
            if (!z3) {
            }
            canvas2.scale(f322, f322, rectF.centerX(), rectF.centerY());
            float f332 = cn.p * 11.5f;
            canvas2.drawRoundRect(rectF, f332, f332, paint2);
            if (!z5) {
            }
            if (!z3) {
            }
            canvas2.restore();
            if (!z) {
                TextPaint textPaint82 = textPaint;
                textPaint82.setColor(textPaint5.getColor());
                textPaint82.setAlpha((int) (ap4Var.x * 255.0f));
                float M62 = cn.M(3.0f);
                canvas2.drawLine(rectF.centerX() - M62, rectF.centerY() - M62, rectF.centerX() + M62, rectF.centerY() + M62, textPaint82);
                canvas2 = canvas;
                canvas2.drawLine(rectF.centerX() - M62, rectF.centerY() + M62, rectF.centerX() + M62, rectF.centerY() - M62, textPaint82);
            }
        } else {
            i13 = i12;
        }
        float f35 = f3;
        if (ap4Var.w != f) {
            canvas2.restore();
        }
        this.I = f4;
        vo4 vo4Var = this.b;
        this.M = vo4Var.d;
        this.R = this.h;
        this.f0 = vo4Var.c;
        this.h0 = i13;
        this.i0 = f35;
        this.l0 = this.d;
        this.n0 = getMeasuredWidth();
        if (this.b.f || this.o0 != f) {
            if (ap4Var.y0 == null) {
                ap4Var.y0 = getContext().getDrawable(R.drawable.other_lockedfolders);
            }
            boolean z12 = this.b.f;
            float f36 = this.o0;
            if (!z12) {
                f36 -= 0.10666667f;
                this.o0 = f36;
            } else if (f36 != f5) {
                f36 += 0.10666667f;
                this.o0 = f36;
            }
            this.o0 = Utilities.i(f36, f5, f);
            int u04 = d7c.u0(ap4Var.e0, z6cVar);
            int i25 = ap4Var.j0;
            if (i25 >= 0) {
                u04 = mr2.f(ap4Var.B0, u04, d7c.u0(i25, z6cVar));
            }
            if (ap4Var.z0 != u04) {
                ap4Var.z0 = u04;
                ap4Var.y0.setColorFilter(new PorterDuffColorFilter(u04, PorterDuff.Mode.MULTIPLY));
            }
            int measuredWidth2 = (int) (((getMeasuredWidth() - ap4Var.y0.getIntrinsicWidth()) / 2.0f) + this.H);
            int measuredHeight = getMeasuredHeight() - cn.M(12.0f);
            Drawable drawable = ap4Var.y0;
            drawable.setBounds(measuredWidth2, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth2, ap4Var.y0.getIntrinsicHeight() + measuredHeight);
            if (this.o0 == 1.0f) {
                ap4Var.y0.draw(canvas2);
                return;
            }
            canvas2.save();
            float f37 = this.o0;
            canvas2.scale(f37, f37, ap4Var.y0.getBounds().centerX(), ap4Var.y0.getBounds().centerY());
            ap4Var.y0.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vo4 vo4Var = this.b;
        accessibilityNodeInfo.setSelected((vo4Var == null || (i = this.q0.P) == -1 || vo4Var.a != i) ? false : true);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, uo6.M0(2131754811, null)));
        if (this.b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b.b);
            vo4 vo4Var2 = this.b;
            int i2 = vo4Var2 != null ? vo4Var2.d : 0;
            if (i2 > 0) {
                sb.append("\n");
                sb.append(uo6.G(i2, "AccDescrUnreadCount", new Object[0]));
            }
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(24.0f) + this.b.a(false) + this.q0.R, View.MeasureSpec.getSize(i2));
    }
}
