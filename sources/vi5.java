// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vi5 extends pl5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ nl5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = nl5Var;
        this.d = new OvershootInterpolator(1.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x06c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        Paint paint;
        Matrix matrix;
        RadialProgressView radialProgressView;
        ml5 ml5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        dn0 dn0Var;
        dn0 dn0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        dn0 dn0Var3;
        dn0 dn0Var4;
        float measuredWidth;
        float y;
        dn0 dn0Var5;
        ml5 ml5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        ml5 ml5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        nl5 nl5Var = this.f;
        Paint paint4 = nl5Var.B3;
        lre lreVar = nl5Var.r1;
        lre lreVar2 = nl5Var.t1;
        Matrix matrix2 = nl5Var.L2;
        RadialProgressView radialProgressView4 = nl5Var.W1;
        dn0 dn0Var6 = nl5Var.G2;
        dn0 dn0Var7 = nl5Var.F2;
        RectF rectF2 = nl5Var.o2;
        Paint paint5 = nl5Var.M2;
        zj5 zj5Var = nl5Var.L1;
        int[] iArr = nl5Var.P3;
        lre lreVar3 = nl5Var.u1;
        Paint paint6 = nl5Var.A3;
        if (nl5Var.c4 && nl5Var.Y3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - nl5Var.G3;
        nl5Var.G3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        ml5 ml5Var4 = nl5Var.F3;
        if (ml5Var4 != null) {
            ml5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, nl5Var.H2);
        }
        dn0Var7.a = an.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        dn0Var7.b = uwb.A(an.M(20.0f), 0.6f, an.M(62.0f), 0.48076922f);
        dn0Var6.a = an.M(65.0f) * 0.46296296f;
        dn0Var6.b = uwb.A(an.M(20.0f), 0.6f, an.M(65.0f), 0.48076922f);
        float f10 = nl5Var.I2;
        float f11 = nl5Var.H2;
        if (f10 != f11) {
            float f12 = nl5Var.J2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            nl5Var.H2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    nl5Var.H2 = f10;
                }
            } else if (f13 < f10) {
                nl5Var.H2 = f10;
            }
        } else {
            f = 0.0f;
        }
        ml5 ml5Var5 = nl5Var.E3;
        if (ml5Var5 != null) {
            if (ml5Var5.i == 3) {
                radialProgressView4.L = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = nl5Var.D3;
                        if (f14 != f3) {
                            ml5 ml5Var6 = nl5Var.E3;
                            if (ml5Var6 == null || ml5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                nl5Var.D3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                nl5Var.D3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                nl5Var.D3 = 1.0f;
                                nl5Var.E3 = null;
                                ml5 ml5Var7 = nl5Var.F3;
                                if (ml5Var7 != null && ml5Var7.i == 3) {
                                    radialProgressView4.L = false;
                                }
                            }
                            nl5Var.O3 = true;
                        }
                        if (!nl5Var.O3 || (ml5Var3 = nl5Var.F3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            nl5Var.O3 = false;
                            ml5 ml5Var8 = nl5Var.E3;
                            if (ml5Var8 != null) {
                                nl5Var.Q0(iArr, ml5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                nl5Var.Q0(iArr, nl5Var.F3.i);
                                paint = paint4;
                                i3 = fr2.f(nl5Var.D3, i7, iArr[0]);
                                i4 = fr2.f(nl5Var.D3, i8, iArr[1]);
                                i5 = fr2.f(nl5Var.D3, i9, iArr[2]);
                                i6 = fr2.f(nl5Var.D3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                nl5Var.Q0(iArr, ml5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(45.454548f), new int[]{fr2.p(i3, 60), fr2.p(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                nl5Var.K2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            lreVar2.a(i5, i4);
                            lreVar.a(i5, i4);
                            nl5Var.q1.a(i5, i4);
                            nl5Var.o1.a(i5, i4);
                            lre lreVar4 = nl5Var.s1;
                            int i11 = fqd.mh;
                            lreVar4.a(fqd.v0(null, i11, false), fqd.v0(null, i11, false));
                            nl5Var.p1.a(i4, i6);
                        }
                        ml5 ml5Var9 = nl5Var.F3;
                        if (ml5Var9 != null) {
                            byte b3 = ml5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || nl5.d1(b3);
                            ml5 ml5Var10 = nl5Var.F3;
                            b2 = b;
                            z3 = ml5Var10.i != b2;
                            z2 = z4;
                            ml5Var9 = ml5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (nl5Var.E3 == null || ml5Var9 == null || ml5Var9.i != b2) {
                            float f15 = nl5Var.H3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    nl5Var.H3 = f16;
                                    if (f16 > 1.0f) {
                                        nl5Var.H3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                nl5Var.H3 = f17;
                                if (f17 < 0.0f) {
                                    nl5Var.H3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = nl5Var.H3 - (j2 / 180.0f);
                            nl5Var.H3 = f18;
                            if (f18 < f) {
                                nl5Var.H3 = f;
                            }
                        }
                        float f19 = nl5Var.I3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                nl5Var.I3 = f20;
                                if (f20 > 1.0f) {
                                    nl5Var.I3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            nl5Var.I3 = f21;
                            if (f21 < 0.0f) {
                                nl5Var.I3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(nl5Var.H3) * 0.6f) + 0.4f;
                    dn0Var6.e(nl5Var.H2, 1.0f);
                    dn0Var7.e(nl5Var.H2, 1.0f);
                    ml5Var = nl5Var.E3;
                    if (ml5Var == null && (ml5Var2 = nl5Var.F3) != null) {
                        if (ml5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = nl5Var.D3;
                            paint3.setShader(ml5Var.g);
                            f8 = f22;
                        } else if (ml5Var.i == 3) {
                            f8 = 1.0f - nl5Var.D3;
                            Shader shader = ml5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(an.U0(nl5Var.M3, 1.0f, fqd.v0(null, fqd.Tg, false), fqd.v0(null, fqd.th, false)));
                        float measuredWidth3 = (int) ((lreVar3.getMeasuredWidth() / 2.0f) + lreVar3.getX());
                        float y2 = (int) (lreVar3.getY() + an.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        nl5Var.K2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(lreVar3.getScaleX() * 1.0f, lreVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float y3 = w50.y(0.807f, nl5Var.H2, 0.5f, 0.878f) * nl5Var.I3;
                        canvas.scale(y3, y3, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, an.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (nl5Var.S2 != null) {
                            canvas.save();
                            float A = uwb.A(0.807f, nl5Var.H2, 0.878f, interpolation);
                            canvas.scale(A, A, measuredWidth3, y2);
                            dn0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float A2 = uwb.A(0.704f, nl5Var.H2, 0.926f, interpolation);
                            canvas.scale(A2, A2, measuredWidth3, y2);
                            dn0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(q28.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, an.M(25.909092f), paint3);
                            paint3.setColor(fqd.v0(null, fqd.xh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, an.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, an.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (nl5Var.S3.r == null) {
                            return;
                        }
                        invalidate();
                        return;
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView5 = radialProgressView;
                    Matrix matrix4 = matrix;
                    i2 = 0;
                    for (i = 2; i2 < i; i = 2) {
                        float M2 = an.M(25.909092f);
                        if (i2 == 0 && nl5Var.E3 != null) {
                            if (!nl5Var.e1()) {
                                paint2.setShader(nl5Var.E3.g);
                            }
                            f5 = 1.0f - nl5Var.D3;
                            if (nl5Var.E3.i == 3) {
                                M = an.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (nl5Var.e1()) {
                            }
                            measuredWidth = (int) ((lreVar3.getMeasuredWidth() / 2.0f) + lreVar3.getX());
                            y = (int) (lreVar3.getY() + an.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            nl5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * nl5Var.N2));
                            canvas2.save();
                            canvas2.scale(lreVar3.getScaleX() * 1.0f, lreVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y4 = w50.y(0.807f, nl5Var.H2, 0.5f, 0.878f) * nl5Var.I3;
                            canvas2.scale(y4, y4, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - nl5Var.n5.e) * alpha * nl5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, an.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (nl5Var.e1()) {
                            }
                            dn0Var2 = dn0Var4;
                            dn0Var5 = dn0Var3;
                            if (nl5.t5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - an.M(21.0f);
                            float M3 = an.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = nl5Var.N2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            dn0Var = dn0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - an.M(4.0f)) + an.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * nl5Var.N2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (zj5Var != null) {
                                paint2.setAlpha((int) (zj5Var.getAlpha() * 255.0f));
                                float x = zj5Var.getX() - getX();
                                float y5 = zj5Var.getY() - getY();
                                rectF.set(x, y5, zj5Var.getMeasuredWidth() + x, zj5Var.getMeasuredHeight() + y5);
                                canvas2.save();
                                canvas2.scale(zj5Var.getScaleX(), zj5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || nl5Var.F3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            dn0Var = dn0Var6;
                            dn0Var2 = dn0Var7;
                            rectF = rectF3;
                        } else {
                            if (!nl5Var.e1()) {
                                paint2.setShader(nl5Var.F3.g);
                            }
                            f5 = nl5Var.D3;
                            if (nl5Var.F3.i == 3) {
                                M = an.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || nl5Var.e1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(an.U0(nl5Var.M3, 1.0f, fqd.v0(null, fqd.Tg, false), fqd.v0(null, fqd.th, false)));
                            }
                            if (nl5Var.e1()) {
                                radialProgressView3 = radialProgressView5;
                                dn0Var3 = dn0Var6;
                                dn0Var4 = dn0Var7;
                            } else {
                                int v0 = fqd.v0(null, fqd.uh, false);
                                int i12 = fqd.th;
                                radialProgressView3 = radialProgressView5;
                                int U0 = an.U0(nl5Var.M3, 1.0f, v0, fqd.v0(null, i12, false));
                                paint2.setColor(U0);
                                paint2.setShader(null);
                                int i13 = fqd.Tg;
                                dn0Var4 = dn0Var7;
                                dn0Var3 = dn0Var6;
                                lreVar.a(an.U0(nl5Var.M3, 1.0f, fqd.v0(null, i13, false), fqd.v0(null, i12, false)), U0);
                                lreVar2.a(an.U0(nl5Var.M3, 1.0f, fqd.v0(null, i13, false), fqd.v0(null, i12, false)), U0);
                            }
                            measuredWidth = (int) ((lreVar3.getMeasuredWidth() / 2.0f) + lreVar3.getX());
                            y = (int) (lreVar3.getY() + an.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            nl5Var.K2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * nl5Var.N2));
                            canvas2.save();
                            canvas2.scale(lreVar3.getScaleX() * 1.0f, lreVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float y42 = w50.y(0.807f, nl5Var.H2, 0.5f, 0.878f) * nl5Var.I3;
                            canvas2.scale(y42, y42, measuredWidth, y);
                            if (i2 == 1 && !nl5Var.e1() && gl6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - nl5Var.n5.e) * alpha2 * nl5Var.N2));
                                canvas2.drawCircle(measuredWidth, y, an.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!nl5Var.e1() || nl5Var.N2 <= 0.0f) {
                                dn0Var2 = dn0Var4;
                                dn0Var5 = dn0Var3;
                            } else {
                                canvas2.save();
                                float y6 = w50.y(0.807f, nl5Var.H2, interpolation, 0.878f);
                                canvas2.scale(y6, y6, measuredWidth, y);
                                dn0Var5 = dn0Var3;
                                dn0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float y7 = w50.y(0.704f, nl5Var.H2, interpolation, 0.926f);
                                canvas2.scale(y7, y7, measuredWidth, y);
                                dn0Var2 = dn0Var4;
                                dn0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (nl5.t5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(q28.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (nl5Var.O2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * nl5Var.O2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - an.M(21.0f);
                            float M32 = an.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = nl5Var.N2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            dn0Var = dn0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - an.M(4.0f)) + an.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * nl5Var.N2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || nl5Var.F3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (zj5Var != null && zj5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (zj5Var.getAlpha() * 255.0f));
                                float x2 = zj5Var.getX() - getX();
                                float y52 = zj5Var.getY() - getY();
                                rectF.set(x2, y52, zj5Var.getMeasuredWidth() + x2, zj5Var.getMeasuredHeight() + y52);
                                canvas2.save();
                                canvas2.scale(zj5Var.getScaleX(), zj5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        dn0Var7 = dn0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        dn0Var6 = dn0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (nl5Var.S3.r == null) {
                    }
                }
            } else {
                ml5 ml5Var11 = nl5Var.F3;
                if (ml5Var11 != null && ml5Var11.i == 3) {
                    radialProgressView4.L = true;
                    f2 = 1.0f;
                    radialProgressView4.M = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(nl5Var.H3) * 0.6f) + 0.4f;
                    dn0Var6.e(nl5Var.H2, 1.0f);
                    dn0Var7.e(nl5Var.H2, 1.0f);
                    ml5Var = nl5Var.E3;
                    if (ml5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (nl5Var.S3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(nl5Var.H3) * 0.6f) + 0.4f;
        dn0Var6.e(nl5Var.H2, 1.0f);
        dn0Var7.e(nl5Var.H2, 1.0f);
        ml5Var = nl5Var.E3;
        if (ml5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (nl5Var.S3.r == null) {
        }
    }
}
