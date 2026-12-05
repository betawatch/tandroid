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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class va5 extends pd5 {
    public final OvershootInterpolator d;
    public int e;
    public final /* synthetic */ nd5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = nd5Var;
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
        md5 md5Var;
        Canvas canvas2;
        Paint paint2;
        int i;
        int i2;
        float f4;
        RadialProgressView radialProgressView2;
        el0 el0Var;
        el0 el0Var2;
        RectF rectF;
        float f5;
        int M;
        float f6;
        float f7;
        RadialProgressView radialProgressView3;
        el0 el0Var3;
        el0 el0Var4;
        float measuredWidth;
        float y;
        el0 el0Var5;
        md5 md5Var2;
        Paint paint3;
        float f8;
        byte b;
        byte b2;
        boolean z2;
        boolean z3;
        md5 md5Var3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f9;
        nd5 nd5Var = this.f;
        Paint paint4 = nd5Var.y3;
        cuc cucVar = nd5Var.o1;
        cuc cucVar2 = nd5Var.q1;
        Matrix matrix2 = nd5Var.I2;
        RadialProgressView radialProgressView4 = nd5Var.T1;
        el0 el0Var6 = nd5Var.D2;
        el0 el0Var7 = nd5Var.C2;
        RectF rectF2 = nd5Var.l2;
        Paint paint5 = nd5Var.J2;
        zb5 zb5Var = nd5Var.I1;
        int[] iArr = nd5Var.M3;
        cuc cucVar3 = nd5Var.r1;
        Paint paint6 = nd5Var.x3;
        if (nd5Var.Z3 && nd5Var.V3) {
            return;
        }
        int measuredWidth2 = (getMeasuredWidth() - getMeasuredHeight()) / 2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - nd5Var.D3;
        nd5Var.D3 = elapsedRealtime;
        if (j > 20) {
            j = 17;
        }
        long j2 = j;
        md5 md5Var4 = nd5Var.C3;
        if (md5Var4 != null) {
            md5Var4.b(0, measuredWidth2, getMeasuredHeight(), j2, nd5Var.E2);
        }
        el0Var7.a = pl.M(62.0f) * 0.46296296f;
        RectF rectF3 = rectF2;
        el0Var7.b = wub.A(pl.M(20.0f), 0.6f, pl.M(62.0f), 0.48076922f);
        el0Var6.a = pl.M(65.0f) * 0.46296296f;
        el0Var6.b = wub.A(pl.M(20.0f), 0.6f, pl.M(65.0f), 0.48076922f);
        float f10 = nd5Var.F2;
        float f11 = nd5Var.E2;
        if (f10 != f11) {
            float f12 = nd5Var.G2;
            f = 0.0f;
            float f13 = (j2 * f12) + f11;
            nd5Var.E2 = f13;
            if (f12 > 0.0f) {
                if (f13 > f10) {
                    nd5Var.E2 = f10;
                }
            } else if (f13 < f10) {
                nd5Var.E2 = f10;
            }
        } else {
            f = 0.0f;
        }
        md5 md5Var5 = nd5Var.B3;
        if (md5Var5 != null) {
            if (md5Var5.i == 3) {
                radialProgressView4.I = true;
                if (Math.abs(radialProgressView4.n) < 360.0f) {
                    f3 = 1.0f;
                    z = false;
                    if (z) {
                        float f14 = nd5Var.A3;
                        if (f14 != f3) {
                            md5 md5Var6 = nd5Var.B3;
                            if (md5Var6 == null || md5Var6.i != 3) {
                                f9 = (j2 / 180.0f) + f14;
                                nd5Var.A3 = f9;
                            } else {
                                f9 = (j2 / 100.0f) + f14;
                                nd5Var.A3 = f9;
                            }
                            if (f9 >= 1.0f) {
                                nd5Var.A3 = 1.0f;
                                nd5Var.B3 = null;
                                md5 md5Var7 = nd5Var.C3;
                                if (md5Var7 != null && md5Var7.i == 3) {
                                    radialProgressView4.I = false;
                                }
                            }
                            nd5Var.L3 = true;
                        }
                        if (!nd5Var.L3 || (md5Var3 = nd5Var.C3) == null) {
                            paint = paint4;
                            matrix = matrix2;
                            radialProgressView = radialProgressView4;
                            b = 3;
                        } else {
                            nd5Var.L3 = false;
                            md5 md5Var8 = nd5Var.B3;
                            if (md5Var8 != null) {
                                nd5Var.P0(iArr, md5Var8.i);
                                int i7 = iArr[0];
                                b = 3;
                                int i8 = iArr[1];
                                int i9 = iArr[2];
                                radialProgressView = radialProgressView4;
                                int i10 = iArr[3];
                                matrix = matrix2;
                                nd5Var.P0(iArr, nd5Var.C3.i);
                                paint = paint4;
                                i3 = mo2.f(nd5Var.A3, i7, iArr[0]);
                                i4 = mo2.f(nd5Var.A3, i8, iArr[1]);
                                i5 = mo2.f(nd5Var.A3, i9, iArr[2]);
                                i6 = mo2.f(nd5Var.A3, i10, iArr[3]);
                            } else {
                                paint = paint4;
                                matrix = matrix2;
                                radialProgressView = radialProgressView4;
                                b = 3;
                                nd5Var.P0(iArr, md5Var3.i);
                                i3 = iArr[0];
                                i4 = iArr[1];
                                i5 = iArr[2];
                                i6 = iArr[3];
                            }
                            if (this.e != i3) {
                                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pl.M(45.454548f), new int[]{mo2.o(i3, 60), mo2.o(i3, 0)}, (float[]) null, Shader.TileMode.CLAMP);
                                nd5Var.H2 = radialGradient;
                                paint5.setShader(radialGradient);
                                this.e = i3;
                            }
                            cucVar2.a(i5, i4);
                            cucVar.a(i5, i4);
                            nd5Var.n1.a(i5, i4);
                            nd5Var.l1.a(i5, i4);
                            cuc cucVar4 = nd5Var.p1;
                            int i11 = lvb.uh;
                            cucVar4.a(lvb.w0(null, i11, false), lvb.w0(null, i11, false));
                            nd5Var.m1.a(i4, i6);
                        }
                        md5 md5Var9 = nd5Var.C3;
                        if (md5Var9 != null) {
                            byte b3 = md5Var9.i;
                            boolean z4 = b3 == 1 || b3 == 0 || nd5.c1(b3);
                            md5 md5Var10 = nd5Var.C3;
                            b2 = b;
                            z3 = md5Var10.i != b2;
                            z2 = z4;
                            md5Var9 = md5Var10;
                        } else {
                            b2 = b;
                            z2 = false;
                            z3 = false;
                        }
                        if (nd5Var.B3 == null || md5Var9 == null || md5Var9.i != b2) {
                            float f15 = nd5Var.E3;
                            if (z2) {
                                if (f15 != 1.0f) {
                                    float f16 = (j2 / 350.0f) + f15;
                                    nd5Var.E3 = f16;
                                    if (f16 > 1.0f) {
                                        nd5Var.E3 = 1.0f;
                                    }
                                }
                            } else if (f15 != 0.0f) {
                                float f17 = f15 - (j2 / 350.0f);
                                nd5Var.E3 = f17;
                                if (f17 < 0.0f) {
                                    nd5Var.E3 = 0.0f;
                                }
                            }
                        } else {
                            float f18 = nd5Var.E3 - (j2 / 180.0f);
                            nd5Var.E3 = f18;
                            if (f18 < f) {
                                nd5Var.E3 = f;
                            }
                        }
                        float f19 = nd5Var.F3;
                        if (z3) {
                            if (f19 != 1.0f) {
                                float f20 = (j2 / 350.0f) + f19;
                                nd5Var.F3 = f20;
                                if (f20 > 1.0f) {
                                    nd5Var.F3 = 1.0f;
                                }
                            }
                        } else if (f19 != 0.0f) {
                            float f21 = f19 - (j2 / 350.0f);
                            nd5Var.F3 = f21;
                            if (f21 < 0.0f) {
                                nd5Var.F3 = 0.0f;
                            }
                        }
                    } else {
                        paint = paint4;
                        matrix = matrix2;
                        radialProgressView = radialProgressView4;
                    }
                    float interpolation = (this.d.getInterpolation(nd5Var.E3) * 0.6f) + 0.4f;
                    el0Var6.e(nd5Var.E2, 1.0f);
                    el0Var7.e(nd5Var.E2, 1.0f);
                    md5Var = nd5Var.B3;
                    if (md5Var == null && (md5Var2 = nd5Var.C3) != null) {
                        if (md5Var2.i == 3) {
                            paint3 = paint6;
                            float f22 = nd5Var.A3;
                            paint3.setShader(md5Var.g);
                            f8 = f22;
                        } else if (md5Var.i == 3) {
                            f8 = 1.0f - nd5Var.A3;
                            Shader shader = md5Var2.g;
                            paint3 = paint6;
                            paint3.setShader(shader);
                        } else {
                            paint2 = paint6;
                            canvas2 = canvas;
                        }
                        Paint paint7 = paint;
                        paint7.setColor(pl.S0(nd5Var.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, lvb.Bh, false)));
                        float measuredWidth3 = (int) ((cucVar3.getMeasuredWidth() / 2.0f) + cucVar3.getX());
                        float y2 = (int) (cucVar3.getY() + pl.M(25.0f));
                        Matrix matrix3 = matrix;
                        matrix3.setTranslate(measuredWidth3, y2);
                        nd5Var.H2.setLocalMatrix(matrix3);
                        paint3.setAlpha(76);
                        canvas.save();
                        canvas.scale(cucVar3.getScaleX() * 1.0f, cucVar3.getScaleY() * 1.0f, measuredWidth3, y2);
                        canvas.save();
                        float x = a10.x(0.807f, nd5Var.E2, 0.5f, 0.878f) * nd5Var.F3;
                        canvas.scale(x, x, measuredWidth3, y2);
                        canvas.save();
                        canvas.scale(1.2f, 1.2f, measuredWidth3, y2);
                        canvas.drawCircle(measuredWidth3, y2, pl.M(160.0f), paint5);
                        canvas.restore();
                        canvas.restore();
                        if (nd5Var.P2 != null) {
                            canvas.save();
                            float A = wub.A(0.807f, nd5Var.E2, 0.878f, interpolation);
                            canvas.scale(A, A, measuredWidth3, y2);
                            el0Var6.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                            canvas.save();
                            float A2 = wub.A(0.704f, nd5Var.E2, 0.926f, interpolation);
                            canvas.scale(A2, A2, measuredWidth3, y2);
                            el0Var7.a(measuredWidth3, y2, canvas, paint3);
                            canvas.restore();
                        }
                        paint3.setAlpha(rt7.d4);
                        if (z) {
                            canvas.drawCircle(measuredWidth3, y2, pl.M(25.909092f), paint3);
                            paint3.setColor(lvb.w0(null, lvb.Fh, false));
                            if (f8 != 0.0f) {
                                paint3.setAlpha((int) (f8 * 255.0f));
                                paint3.setShader(null);
                                canvas.drawCircle(measuredWidth3, y2, pl.M(25.909092f), paint3);
                            }
                        }
                        canvas.drawCircle(measuredWidth3, y2, pl.M(25.0f) * f8, paint7);
                        if (!z) {
                            radialProgressView.a(canvas, measuredWidth3, y2);
                        }
                        canvas.restore();
                        super.dispatchDraw(canvas);
                        if (nd5Var.P3.r == null) {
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
                        float M2 = pl.M(25.909092f);
                        if (i2 == 0 && nd5Var.B3 != null) {
                            if (!nd5Var.d1()) {
                                paint2.setShader(nd5Var.B3.g);
                            }
                            f5 = 1.0f - nd5Var.A3;
                            if (nd5Var.B3.i == 3) {
                                M = pl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null) {
                            }
                            f6 = M2;
                            f7 = f5;
                            if (nd5Var.d1()) {
                            }
                            measuredWidth = (int) ((cucVar3.getMeasuredWidth() / 2.0f) + cucVar3.getX());
                            y = (int) (cucVar3.getY() + pl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            nd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * nd5Var.K2));
                            canvas2.save();
                            canvas2.scale(cucVar3.getScaleX() * 1.0f, cucVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x2 = a10.x(0.807f, nd5Var.E2, 0.5f, 0.878f) * nd5Var.F3;
                            canvas2.scale(x2, x2, measuredWidth, y);
                            if (i2 == 1) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - nd5Var.k5.e) * alpha * nd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, pl.M(160.0f), paint5);
                                paint5.setAlpha(alpha);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (nd5Var.d1()) {
                            }
                            el0Var2 = el0Var4;
                            el0Var5 = el0Var3;
                            if (nd5.q5) {
                            }
                            float measuredWidth4 = (getMeasuredWidth() / 2.0f) - pl.M(21.0f);
                            float M3 = pl.M(24.0f);
                            float f23 = (f6 - measuredWidth4) + measuredWidth4;
                            float f24 = nd5Var.K2;
                            float f25 = f23 * f24;
                            float f26 = ((f6 - M3) + M3) * f24;
                            float f27 = measuredWidth + f25;
                            f4 = interpolation;
                            el0Var = el0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f25, y - f26, f27, y + f26);
                            float M4 = (f6 - pl.M(4.0f)) + pl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * nd5Var.K2));
                            canvas2.drawRoundRect(rectF, M4, M4, paint2);
                            if (i2 == 1) {
                            }
                            radialProgressView2 = radialProgressView3;
                            canvas2.restore();
                            if (zb5Var != null) {
                                paint2.setAlpha((int) (zb5Var.getAlpha() * 255.0f));
                                float x3 = zb5Var.getX() - getX();
                                float y3 = zb5Var.getY() - getY();
                                rectF.set(x3, y3, zb5Var.getMeasuredWidth() + x3, zb5Var.getMeasuredHeight() + y3);
                                canvas2.save();
                                canvas2.scale(zb5Var.getScaleX(), zb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        } else if (i2 != 1 || nd5Var.C3 == null) {
                            f4 = interpolation;
                            radialProgressView2 = radialProgressView5;
                            el0Var = el0Var6;
                            el0Var2 = el0Var7;
                            rectF = rectF3;
                        } else {
                            if (!nd5Var.d1()) {
                                paint2.setShader(nd5Var.C3.g);
                            }
                            f5 = nd5Var.A3;
                            if (nd5Var.C3.i == 3) {
                                M = pl.M(2.0f);
                                M2 -= M * f5;
                            }
                            if (paint2.getShader() == null || nd5Var.d1()) {
                                f6 = M2;
                                f7 = f5;
                            } else {
                                f6 = M2;
                                f7 = f5;
                                paint2.setColor(pl.S0(nd5Var.J3, 1.0f, lvb.w0(null, lvb.bh, false), lvb.w0(null, lvb.Bh, false)));
                            }
                            if (nd5Var.d1()) {
                                radialProgressView3 = radialProgressView5;
                                el0Var3 = el0Var6;
                                el0Var4 = el0Var7;
                            } else {
                                int w0 = lvb.w0(null, lvb.Ch, false);
                                int i12 = lvb.Bh;
                                radialProgressView3 = radialProgressView5;
                                int S0 = pl.S0(nd5Var.J3, 1.0f, w0, lvb.w0(null, i12, false));
                                paint2.setColor(S0);
                                paint2.setShader(null);
                                int i13 = lvb.bh;
                                el0Var4 = el0Var7;
                                el0Var3 = el0Var6;
                                cucVar.a(pl.S0(nd5Var.J3, 1.0f, lvb.w0(null, i13, false), lvb.w0(null, i12, false)), S0);
                                cucVar2.a(pl.S0(nd5Var.J3, 1.0f, lvb.w0(null, i13, false), lvb.w0(null, i12, false)), S0);
                            }
                            measuredWidth = (int) ((cucVar3.getMeasuredWidth() / 2.0f) + cucVar3.getX());
                            y = (int) (cucVar3.getY() + pl.M(25.0f));
                            matrix4.setTranslate(measuredWidth, y);
                            nd5Var.H2.setLocalMatrix(matrix4);
                            paint2.setAlpha((int) (f7 * 76.0f * nd5Var.K2));
                            canvas2.save();
                            canvas2.scale(cucVar3.getScaleX() * 1.0f, cucVar3.getScaleX() * 1.0f, measuredWidth, y);
                            canvas2.save();
                            float x22 = a10.x(0.807f, nd5Var.E2, 0.5f, 0.878f) * nd5Var.F3;
                            canvas2.scale(x22, x22, measuredWidth, y);
                            if (i2 == 1 && !nd5Var.d1() && rc6.e(512)) {
                                canvas2.save();
                                canvas2.scale(1.2f, 1.2f, measuredWidth, y);
                                int alpha2 = paint5.getAlpha();
                                paint5.setAlpha((int) ((1.0f - nd5Var.k5.e) * alpha2 * nd5Var.K2));
                                canvas2.drawCircle(measuredWidth, y, pl.M(160.0f), paint5);
                                paint5.setAlpha(alpha2);
                                canvas2.restore();
                            }
                            canvas2.restore();
                            if (!nd5Var.d1() || nd5Var.K2 <= 0.0f) {
                                el0Var2 = el0Var4;
                                el0Var5 = el0Var3;
                            } else {
                                canvas2.save();
                                float x4 = a10.x(0.807f, nd5Var.E2, interpolation, 0.878f);
                                canvas2.scale(x4, x4, measuredWidth, y);
                                el0Var5 = el0Var3;
                                el0Var5.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                                canvas2.save();
                                float x5 = a10.x(0.704f, nd5Var.E2, interpolation, 0.926f);
                                canvas2.scale(x5, x5, measuredWidth, y);
                                el0Var2 = el0Var4;
                                el0Var2.a(measuredWidth, y, canvas2, paint2);
                                canvas2.restore();
                            }
                            if (nd5.q5) {
                                if (i2 == 0) {
                                    paint2.setAlpha(rt7.d4);
                                } else {
                                    paint2.setAlpha((int) (f7 * 255.0f));
                                }
                            } else if (i2 == 0) {
                                paint2.setAlpha((int) (nd5Var.L2 * 255.0f));
                            } else {
                                paint2.setAlpha((int) (f7 * 255.0f * nd5Var.L2));
                            }
                            float measuredWidth42 = (getMeasuredWidth() / 2.0f) - pl.M(21.0f);
                            float M32 = pl.M(24.0f);
                            float f232 = (f6 - measuredWidth42) + measuredWidth42;
                            float f242 = nd5Var.K2;
                            float f252 = f232 * f242;
                            float f262 = ((f6 - M32) + M32) * f242;
                            float f272 = measuredWidth + f252;
                            f4 = interpolation;
                            el0Var = el0Var5;
                            rectF = rectF3;
                            rectF.set(measuredWidth - f252, y - f262, f272, y + f262);
                            float M42 = (f6 - pl.M(4.0f)) + pl.M(4.0f);
                            paint2.setAlpha((int) (paint2.getAlpha() * nd5Var.K2));
                            canvas2.drawRoundRect(rectF, M42, M42, paint2);
                            if (i2 == 1 || nd5Var.C3.i != 3) {
                                radialProgressView2 = radialProgressView3;
                            } else {
                                radialProgressView2 = radialProgressView3;
                                radialProgressView2.a(canvas2, measuredWidth, y);
                            }
                            canvas2.restore();
                            if (zb5Var != null && zb5Var.getVisibility() == 0) {
                                paint2.setAlpha((int) (zb5Var.getAlpha() * 255.0f));
                                float x32 = zb5Var.getX() - getX();
                                float y32 = zb5Var.getY() - getY();
                                rectF.set(x32, y32, zb5Var.getMeasuredWidth() + x32, zb5Var.getMeasuredHeight() + y32);
                                canvas2.save();
                                canvas2.scale(zb5Var.getScaleX(), zb5Var.getScaleY(), rectF.centerX(), rectF.centerY());
                                canvas2.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
                                canvas2.restore();
                            }
                        }
                        i2++;
                        rectF3 = rectF;
                        el0Var7 = el0Var2;
                        radialProgressView5 = radialProgressView2;
                        interpolation = f4;
                        el0Var6 = el0Var;
                    }
                    super.dispatchDraw(canvas);
                    if (nd5Var.P3.r == null) {
                    }
                }
            } else {
                md5 md5Var11 = nd5Var.C3;
                if (md5Var11 != null && md5Var11.i == 3) {
                    radialProgressView4.I = true;
                    f2 = 1.0f;
                    radialProgressView4.J = 1.0f;
                    f3 = f2;
                    z = true;
                    if (z) {
                    }
                    float interpolation2 = (this.d.getInterpolation(nd5Var.E3) * 0.6f) + 0.4f;
                    el0Var6.e(nd5Var.E2, 1.0f);
                    el0Var7.e(nd5Var.E2, 1.0f);
                    md5Var = nd5Var.B3;
                    if (md5Var == null) {
                    }
                    canvas2 = canvas;
                    paint2 = paint6;
                    RadialProgressView radialProgressView52 = radialProgressView;
                    Matrix matrix42 = matrix;
                    i2 = 0;
                    while (i2 < i) {
                    }
                    super.dispatchDraw(canvas);
                    if (nd5Var.P3.r == null) {
                    }
                }
            }
        }
        f2 = 1.0f;
        f3 = f2;
        z = true;
        if (z) {
        }
        float interpolation22 = (this.d.getInterpolation(nd5Var.E3) * 0.6f) + 0.4f;
        el0Var6.e(nd5Var.E2, 1.0f);
        el0Var7.e(nd5Var.E2, 1.0f);
        md5Var = nd5Var.B3;
        if (md5Var == null) {
        }
        canvas2 = canvas;
        paint2 = paint6;
        RadialProgressView radialProgressView522 = radialProgressView;
        Matrix matrix422 = matrix;
        i2 = 0;
        while (i2 < i) {
        }
        super.dispatchDraw(canvas);
        if (nd5Var.P3.r == null) {
        }
    }
}
