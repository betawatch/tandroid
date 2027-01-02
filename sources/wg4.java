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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wg4 extends View {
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
    public ln S;
    public StaticLayout T;
    public ln U;
    public StaticLayout V;
    public ln W;
    public ValueAnimator a;
    public StaticLayout a0;
    public ug4 b;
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
    public final /* synthetic */ yg4 q0;
    public ln r;
    public StaticLayout s;
    public int w;
    public boolean x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg4(yg4 yg4Var, Context context) {
        super(context);
        this.q0 = yg4Var;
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
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, pm.M(f));
        ofFloat.addUpdateListener(new pg4(this, (byte) 1));
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(50L);
        animatorSet.addListener(new vg4(this, i, f, (byte) 0));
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
        this.r = pn.update(this.b.g ? 26 : 0, this, this.r, this.s);
        this.S = pn.update(this.b.g ? 26 : 0, this, this.S, this.T);
        this.U = pn.update(this.b.g ? 26 : 0, this, this.U, this.V);
        this.W = pn.update(this.b.g ? 26 : 0, this, this.W, this.a0);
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
        pn.release(this, this.r);
        pn.release(this, this.S);
        pn.release(this, this.U);
        pn.release(this, this.W);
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
        ave aveVar;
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
        yg4 yg4Var = this.q0;
        TextPaint textPaint4 = yg4Var.d;
        Paint paint3 = yg4Var.e;
        TextPaint textPaint5 = yg4Var.c;
        TextPaint textPaint6 = yg4Var.b;
        ave aveVar2 = yg4Var.a;
        if (yg4Var.w != 0.0f) {
            canvas2.save();
            float f11 = yg4Var.w;
            float sin = (float) Math.sin(((f11 * (this.e % 2 == 0 ? 1.0f : -1.0f)) + r8) * 3.141592653589793d * 2.5d);
            f = 0.0f;
            f2 = 400.0f;
            double elapsedRealtime = (float) ((SystemClock.elapsedRealtime() / 400.0f) * 3.141592653589793d * (this.e % 2 == 0 ? 1.0f : -1.0f));
            canvas2.translate((float) (Math.cos(elapsedRealtime) * pm.M(0.33f) * (this.e % 2 == 0 ? 1.0f : -1.0f)), (float) (Math.sin(elapsedRealtime) * (-pm.M(0.33f))));
            canvas2.rotate(1.4f * sin, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        } else {
            f = 0.0f;
            f2 = 400.0f;
        }
        int i15 = yg4Var.W;
        int i16 = yg4Var.P;
        if (i15 != -1) {
            i = i16;
            i16 = i15;
        } else {
            i = yg4Var.w0;
        }
        int i17 = this.b.a;
        if (i17 == i16) {
            i2 = yg4Var.d0;
            int i18 = yg4Var.i0;
            int i19 = yg4Var.e0;
            int i20 = yg4Var.j0;
            i5 = eve.N9;
            i6 = eve.O9;
            i3 = i20;
            i4 = i19;
            z = z2;
            i7 = i18;
        } else {
            i2 = yg4Var.e0;
            i3 = yg4Var.j0;
            i4 = yg4Var.d0;
            i5 = eve.O9;
            i6 = eve.N9;
            z = z2;
            i7 = i3;
        }
        if (i7 >= 0) {
            int u0 = eve.u0(i2, aveVar2);
            int u02 = eve.u0(i7, aveVar2);
            if ((yg4Var.T || yg4Var.V != -1) && ((i8 = this.b.a) == i16 || i8 == i)) {
                textPaint6.setColor(im2.f(yg4Var.U, im2.f(yg4Var.B0, eve.u0(i4, aveVar2), eve.u0(i3, aveVar2)), im2.f(yg4Var.B0, u0, u02)));
            } else {
                textPaint6.setColor(im2.f(yg4Var.B0, u0, u02));
            }
        } else if ((yg4Var.T || i15 != -1) && (i17 == i16 || i17 == i)) {
            textPaint6.setColor(im2.f(yg4Var.U, eve.u0(i4, aveVar2), eve.u0(i2, aveVar2)));
        } else {
            textPaint6.setColor(eve.u0(i2, aveVar2));
        }
        yg4Var.f = new PorterDuffColorFilter(textPaint6.getColor(), PorterDuff.Mode.SRC_IN);
        int i21 = this.N;
        boolean z3 = i21 == 0 && this.L;
        boolean z4 = i21 > 0 && this.b.d == 0 && this.L;
        boolean z5 = i21 > 0 && this.b.d > 0 && this.L;
        int i22 = this.b.d;
        if (i22 > 0 || z4) {
            format = z4 ? String.format("%d", Integer.valueOf(i21)) : String.format("%d", Integer.valueOf(i22));
            float ceil = (int) Math.ceil(textPaint5.measureText(format));
            f3 = ceil;
            M = pm.M(10.0f) + ((int) Math.max(pm.M(7.333f), ceil));
        } else {
            format = null;
            M = 0;
            f3 = f;
        }
        if (!z && (yg4Var.n || yg4Var.x != f)) {
            M = (int) (((pm.M(17.333f) - M) * yg4Var.x) + M);
        }
        int i23 = this.b.c;
        if (M == 0 || z4) {
            i9 = 0;
        } else {
            i9 = pm.M((format != null ? 1.0f : yg4Var.x) * (-2.0f)) + M;
        }
        this.d = i23 + i9;
        float measuredWidth = (getMeasuredWidth() - this.d) / 2.0f;
        if (this.K) {
            float f12 = this.y;
            measuredWidth = vd4.A(1.0f, f12, this.J, measuredWidth * f12);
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
            StaticLayout staticLayout = new StaticLayout(this.h, textPaint6, pm.M(f2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout;
            this.r = pn.update(this.b.g ? 26 : 0, this, this.r, staticLayout);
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
                aveVar = aveVar2;
                textPaint3 = textPaint6;
                textPaint = textPaint4;
                f10 = 1.0f;
                pn.drawAnimatedEmojis(canvas2, this.a0, this.W, 0.0f, null, computeVerticalScrollOffset() - pm.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, yg4Var.f);
                canvas2.restore();
            } else {
                textPaint3 = textPaint6;
                f9 = 6.0f;
                textPaint = textPaint4;
                f10 = 1.0f;
                aveVar = aveVar2;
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
                ln lnVar = this.S;
                float computeVerticalScrollOffset = computeVerticalScrollOffset() - pm.M(f9);
                float computeVerticalScrollOffset2 = computeVerticalScrollOffset() + computeVerticalScrollExtent();
                boolean z8 = this.c0;
                float f18 = this.y;
                if (z8) {
                    f18 = f10 - f18;
                }
                paint = paint3;
                f5 = f10;
                textPaint2 = textPaint7;
                pn.drawAnimatedEmojis(canvas2, staticLayout2, lnVar, 0.0f, null, computeVerticalScrollOffset, computeVerticalScrollOffset2, 0.0f, f18, yg4Var.f);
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
                ln lnVar2 = this.U;
                float computeVerticalScrollOffset3 = computeVerticalScrollOffset() - pm.M(f9);
                float computeVerticalScrollOffset4 = computeVerticalScrollOffset() + computeVerticalScrollExtent();
                boolean z10 = this.c0;
                float f21 = this.y;
                if (!z10) {
                    f21 = f5 - f21;
                }
                pn.drawAnimatedEmojis(canvas2, staticLayout3, lnVar2, 0.0f, null, computeVerticalScrollOffset3, computeVerticalScrollOffset4, 0.0f, f21, yg4Var.f);
                canvas2.restore();
                textPaint2.setAlpha(alpha2);
            }
            f6 = f15;
        } else {
            textPaint = textPaint4;
            paint = paint3;
            f5 = 1.0f;
            textPaint2 = textPaint6;
            aveVar = aveVar2;
            if (this.s != null) {
                canvas2.save();
                canvas2.translate(f4 + this.w, ((getMeasuredHeight() - this.c) / 2.0f) + 1.0f);
                this.s.draw(canvas2);
                pn.drawAnimatedEmojis(canvas2, this.s, this.r, 0.0f, null, computeVerticalScrollOffset() - pm.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, yg4Var.f);
                canvas2.restore();
            }
            f6 = f;
        }
        String str2 = str;
        if (z3 || str2 != null || (!z && (yg4Var.n || yg4Var.x != f))) {
            if (yg4Var.k0 < 0) {
                textPaint5.setColor(eve.u0(yg4Var.g0, aveVar));
            } else {
                textPaint5.setColor(im2.f(yg4Var.B0, eve.u0(yg4Var.g0, aveVar), eve.u0(yg4Var.k0, aveVar)));
            }
            if (eve.e1(i5) && eve.e1(i6)) {
                int u03 = eve.u0(i5, aveVar);
                if (yg4Var.T || yg4Var.V != -1) {
                    int i24 = this.b.a;
                    if (i24 == i10) {
                        paint2 = paint;
                        i14 = i6;
                    } else if (i24 == i11) {
                        i14 = i6;
                        paint2 = paint;
                    }
                    paint2.setColor(im2.f(yg4Var.U, eve.u0(i14, aveVar), u03));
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
                M2 = pm.M(5.0f);
            } else {
                f7 = f4 + f22;
                M2 = pm.M(5.0f);
            }
            float f25 = f7 + M2;
            int E = qm8.E(17.333f, getMeasuredHeight(), 2);
            if (z || ((!yg4Var.n && yg4Var.x == f) || str2 != null)) {
                paint2.setAlpha(jq7.d4);
            } else {
                paint2.setAlpha((int) (yg4Var.x * 255.0f));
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
                    float M4 = pm.M(17.333f) + E;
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
                    float f33 = pm.p * 11.5f;
                    canvas2.drawRoundRect(rectF, f33, f33, paint2);
                    if (!z5) {
                        if (this.O != null) {
                            M3 = pm.M(17.333f);
                            lineBottom = this.O.getLineBottom(0);
                            lineTop = this.O.getLineTop(0);
                        } else if (this.P != null) {
                            M3 = pm.M(17.333f);
                            lineBottom = this.P.getLineBottom(0);
                            lineTop = this.P.getLineTop(0);
                        } else {
                            if (this.Q != null) {
                                M3 = pm.M(17.333f);
                                lineBottom = this.Q.getLineBottom(0);
                                lineTop = this.Q.getLineTop(0);
                            }
                            float M5 = f31 - pm.M(0.5f);
                            float f34 = z ? f5 - yg4Var.x : f5;
                            if (this.O != null) {
                                canvas2.save();
                                textPaint5.setAlpha((int) (f34 * 255.0f * this.y));
                                canvas2.translate(((rectF.width() - f3) / 2.0f) + rectF.left, ((f5 - this.y) * pm.M(15.0f)) + M5);
                                this.O.draw(canvas2);
                                canvas2.restore();
                            }
                            if (this.P != null) {
                                canvas2.save();
                                textPaint5.setAlpha((int) ((f5 - this.y) * f34 * 255.0f));
                                canvas2.translate(((rectF.width() - f3) / 2.0f) + rectF.left, (this.y * (-pm.M(15.0f))) + M5);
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
                            textPaint5.setAlpha(jq7.d4);
                        }
                        f31 += (M3 - (lineBottom - lineTop)) / 2.0f;
                        float M52 = f31 - pm.M(0.5f);
                        if (z) {
                        }
                        if (this.O != null) {
                        }
                        if (this.P != null) {
                        }
                        if (this.Q != null) {
                        }
                        textPaint5.setAlpha(jq7.d4);
                    } else if (str2 != null) {
                        if (!z) {
                            textPaint5.setAlpha((int) ((f5 - yg4Var.x) * 255.0f));
                        }
                        canvas2.drawText(str2, ((rectF.width() - f3) / 2.0f) + rectF.left, pm.M(12.5f) + E, textPaint5);
                    }
                    if (!z3 || z4) {
                        canvas2.restore();
                    }
                    if (!z && (yg4Var.n || yg4Var.x != f)) {
                        TextPaint textPaint8 = textPaint;
                        textPaint8.setColor(textPaint5.getColor());
                        textPaint8.setAlpha((int) (yg4Var.x * 255.0f));
                        float M6 = pm.M(3.0f);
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
            float M42 = pm.M(17.333f) + E;
            rectF = this.f;
            rectF.set(f25, f312, f8 + f25, M42);
            if (!z3) {
            }
            canvas2.save();
            float f322 = this.y;
            if (!z3) {
            }
            canvas2.scale(f322, f322, rectF.centerX(), rectF.centerY());
            float f332 = pm.p * 11.5f;
            canvas2.drawRoundRect(rectF, f332, f332, paint2);
            if (!z5) {
            }
            if (!z3) {
            }
            canvas2.restore();
            if (!z) {
                TextPaint textPaint82 = textPaint;
                textPaint82.setColor(textPaint5.getColor());
                textPaint82.setAlpha((int) (yg4Var.x * 255.0f));
                float M62 = pm.M(3.0f);
                canvas2.drawLine(rectF.centerX() - M62, rectF.centerY() - M62, rectF.centerX() + M62, rectF.centerY() + M62, textPaint82);
                canvas2 = canvas;
                canvas2.drawLine(rectF.centerX() - M62, rectF.centerY() + M62, rectF.centerX() + M62, rectF.centerY() - M62, textPaint82);
            }
        } else {
            i13 = i12;
        }
        float f35 = f3;
        if (yg4Var.w != f) {
            canvas2.restore();
        }
        this.I = f4;
        ug4 ug4Var = this.b;
        this.M = ug4Var.d;
        this.R = this.h;
        this.f0 = ug4Var.c;
        this.h0 = i13;
        this.i0 = f35;
        this.l0 = this.d;
        this.n0 = getMeasuredWidth();
        if (this.b.f || this.o0 != f) {
            if (yg4Var.y0 == null) {
                yg4Var.y0 = getContext().getDrawable(R.drawable.other_lockedfolders);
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
            int u04 = eve.u0(yg4Var.e0, aveVar);
            int i25 = yg4Var.j0;
            if (i25 >= 0) {
                u04 = im2.f(yg4Var.B0, u04, eve.u0(i25, aveVar));
            }
            if (yg4Var.z0 != u04) {
                yg4Var.z0 = u04;
                yg4Var.y0.setColorFilter(new PorterDuffColorFilter(u04, PorterDuff.Mode.MULTIPLY));
            }
            int measuredWidth2 = (int) (((getMeasuredWidth() - yg4Var.y0.getIntrinsicWidth()) / 2.0f) + this.H);
            int measuredHeight = getMeasuredHeight() - pm.M(12.0f);
            Drawable drawable = yg4Var.y0;
            drawable.setBounds(measuredWidth2, measuredHeight, drawable.getIntrinsicWidth() + measuredWidth2, yg4Var.y0.getIntrinsicHeight() + measuredHeight);
            if (this.o0 == 1.0f) {
                yg4Var.y0.draw(canvas2);
                return;
            }
            canvas2.save();
            float f37 = this.o0;
            canvas2.scale(f37, f37, yg4Var.y0.getBounds().centerX(), yg4Var.y0.getBounds().centerY());
            yg4Var.y0.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ug4 ug4Var = this.b;
        accessibilityNodeInfo.setSelected((ug4Var == null || (i = this.q0.P) == -1 || ug4Var.a != i) ? false : true);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, md6.M0(2131754811, null)));
        if (this.b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b.b);
            ug4 ug4Var2 = this.b;
            int i2 = ug4Var2 != null ? ug4Var2.d : 0;
            if (i2 > 0) {
                sb.append("\n");
                sb.append(md6.G(i2, "AccDescrUnreadCount", new Object[0]));
            }
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(24.0f) + this.b.a(false) + this.q0.R, View.MeasureSpec.getSize(i2));
    }
}
