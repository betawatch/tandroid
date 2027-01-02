// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zma extends View {
    public final String H;
    public final yl0 I;
    public final yl0 J;
    public long K;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    private final Path f;
    public final Paint h;
    public final Drawable n;
    public final int r;
    public final boolean s;
    public LinearGradient w;
    public LinearGradient x;
    public int y;

    public zma(int i, ave aveVar, Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        Paint paint4 = new Paint(1);
        this.c = paint4;
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new Path();
        this.h = new Paint(1);
        this.H = md6.M0(2131744715, null).concat(" · ");
        this.I = new yl0(12, -1);
        this.J = new yl0(11, -1);
        int u0 = eve.u0(i, aveVar);
        this.r = u0;
        this.s = pm.B(eve.u0(eve.X5, aveVar)) >= 0.5f;
        eve.u0(eve.d5, aveVar);
        paint.setColor(u0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.O(1.6f));
        paint3.setColor(u0);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(pm.O(3.0f));
        textPaint.setTextSize(pm.M(17.0f));
        Drawable mutate = activity.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
        this.n = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public static float a(float f) {
        return op1.g((((float) Math.sin((f * 0.113f) + 0.4f)) * 0.5f) + 0.5f, 0.2f, (((((float) Math.sin((0.053f * f) + 1.7f)) * 0.5f) + 0.5f) * 0.35f) + (((((float) Math.sin(0.021f * f)) * 0.5f) + 0.5f) * 0.45f), 0.82f, 0.18f);
    }

    public final int b() {
        boolean z = this.s;
        int i = this.r;
        return z ? im2.f(0.18f, i, -16777216) : im2.f(0.22f, i, -1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z;
        float f15;
        float f16;
        float f17;
        int i2;
        float M;
        float M2;
        float f18;
        float f19;
        float e;
        float f20;
        float f21;
        int i3;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0) {
            return;
        }
        float uptimeMillis = (SystemClock.uptimeMillis() % 1000000) / 1000.0f;
        float f29 = width;
        float f30 = f29 / 2.0f;
        float f31 = height;
        float f32 = f31 / 2.0f;
        float M3 = pm.M(36.0f);
        float M4 = uptimeMillis * pm.M(36.3f);
        float M5 = (f30 - M3) - pm.M(6.0f);
        float M6 = f30 + M3 + pm.M(10.0f);
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f29, f31, null);
        float M7 = pm.M(6.0f);
        float f33 = (M5 - M7) + (M4 % M7);
        while (true) {
            float f34 = f33;
            f = f30;
            f2 = M4;
            float f35 = 0.5f;
            if (f33 <= (-M7)) {
                break;
            }
            float f36 = M5 - f34;
            float A = tm6.A(f36, pm.M(34.0f), 1.0f, 0.0f);
            float z2 = dja.z(A, 0.5f, 0.5f, (a(f34 - f2) * pm.M(24.0f)) + pm.M(5.0f));
            int z3 = (int) dja.z(A, 0.8f, 0.2f, 255.0f);
            Paint paint = this.b;
            paint.setAlpha(z3);
            if (A > 0.35f) {
                float max = Math.max(0.0f, Math.min(1.0f, 1.0f - (f36 / pm.M(30.0f))));
                float A2 = dja.A(max, 2.0f, 3.0f, max * max);
                if (A2 < 0.01f) {
                    float f37 = z2 / 2.0f;
                    f28 = M7;
                    canvas.drawLine(f34, f32 - f37, f34, f32 + f37, paint);
                    f27 = f34;
                    f26 = uptimeMillis;
                } else {
                    f27 = f34;
                    f28 = M7;
                    float max2 = Math.max(pm.M(8.0f), f - f27);
                    this.f.rewind();
                    int i4 = 0;
                    while (i4 <= 8) {
                        float f38 = ((i4 / 8.0f) - f35) * z2;
                        float f39 = f35;
                        float f40 = uptimeMillis;
                        double d = f38 / max2;
                        float cos = f - (((float) Math.cos(d)) * max2);
                        int i5 = i4;
                        float sin = (((float) Math.sin(d)) * max2) + f32;
                        float A3 = vd4.A(cos, f27, A2, f27);
                        float f41 = (((sin - f32) - f38) * A2) + f32 + f38;
                        Path path = this.f;
                        if (i5 == 0) {
                            path.moveTo(A3, f41);
                        } else {
                            path.lineTo(A3, f41);
                        }
                        i4 = i5 + 1;
                        f35 = f39;
                        uptimeMillis = f40;
                    }
                    f26 = uptimeMillis;
                    Paint paint2 = this.h;
                    paint2.set(paint);
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeCap(Paint.Cap.ROUND);
                    paint2.setStrokeJoin(Paint.Join.ROUND);
                    canvas.drawPath(this.f, paint2);
                }
            } else {
                f26 = uptimeMillis;
                f27 = f34;
                f28 = M7;
                float f42 = 1.0f - (A / 0.35f);
                float f43 = 2.0f;
                float A4 = dja.A(f42, 2.0f, 3.0f, f42 * f42);
                float alpha = paint.getAlpha();
                float max3 = Math.max(pm.O(0.8f), (paint.getStrokeWidth() / 2.0f) * (1.0f - (A4 * 0.5f)));
                int i6 = 0;
                while (i6 < 5) {
                    float f44 = ((i6 / 4.0f) * f43) - 1.0f;
                    int i7 = i6;
                    float f45 = z2;
                    float y = b50.y((float) Math.sin((r10 * 2.1f) + (0.37f * r22)), pm.M(1.5f), A4, (((Math.abs(f44) * pm.M(6.0f)) + pm.M(10.0f)) * Math.signum(f44) * A4) + tm6.f(f44, z2, 2.0f, f32));
                    float abs = (((Math.abs(f44) * 0.4f) + 0.6f) * pm.M(4.0f) * A4) + f27;
                    paint.setAlpha((int) ((f44 == 0.0f ? 1.0f - A4 : 1.0f - (A4 * 0.6f)) * alpha));
                    canvas.drawCircle(abs, y, max3, paint);
                    i6 = i7 + 1;
                    z2 = f45;
                    f43 = 2.0f;
                }
                paint.setAlpha((int) alpha);
            }
            f33 = f27 - f28;
            M7 = f28;
            f30 = f;
            M4 = f2;
            uptimeMillis = f26;
        }
        Canvas canvas2 = canvas;
        float f46 = uptimeMillis;
        LinearGradient linearGradient = this.x;
        Paint paint3 = this.e;
        if (linearGradient == null || this.y != width) {
            LinearGradient linearGradient2 = new LinearGradient(M6, 0.0f, M6 + 1.0f, 0.0f, b(), b(), Shader.TileMode.CLAMP);
            f3 = M6;
            this.x = linearGradient2;
            paint3.setShader(linearGradient2);
        } else {
            f3 = M6;
        }
        canvas2.save();
        canvas2.clipRect(f3, 0.0f, f29, f31);
        String str = this.H;
        float measureText = paint3.measureText(str);
        float descent = f32 - ((paint3.descent() + paint3.ascent()) / 2.0f);
        for (float M8 = (f3 + pm.M(4.0f)) - (measureText - ((pm.M(55.0f) * f46) % measureText)); M8 < f29; M8 += measureText) {
            canvas2.drawText(str, M8, descent, paint3);
        }
        canvas2.restore();
        LinearGradient linearGradient3 = this.w;
        Paint paint4 = this.c;
        if (linearGradient3 == null || this.y != width) {
            this.y = width;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            f4 = f31;
            f5 = M3;
            i = saveLayer;
            f6 = f32;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
            LinearGradient linearGradient4 = new LinearGradient(0.0f, 0.0f, f29, 0.0f, new int[]{0, -16777216, -16777216, 0}, new float[]{0.0f, 0.22f, 0.78f, 1.0f}, tileMode);
            this.w = linearGradient4;
            paint4.setShader(linearGradient4);
            f10 = f3;
            LinearGradient linearGradient5 = new LinearGradient(f10, 0.0f, f3 + 1.0f, 0.0f, b(), b(), tileMode);
            this.x = linearGradient5;
            paint3.setShader(linearGradient5);
        } else {
            f10 = f3;
            f6 = f32;
            i = saveLayer;
            f4 = f31;
            f5 = M3;
            f7 = f2;
            f8 = 2.0f;
            f9 = descent;
        }
        float f47 = f6;
        canvas2.drawRect(0.0f, 0.0f, f29, f4, paint4);
        canvas2.restoreToCount(i);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.K;
        long min = j == 0 ? 16L : Math.min(64L, uptimeMillis2 - j);
        this.K = uptimeMillis2;
        yl0 yl0Var = this.I;
        float f48 = yl0Var.a;
        Paint paint5 = yl0Var.d;
        int i8 = this.r;
        boolean z4 = this.s;
        yl0 yl0Var2 = this.J;
        if (f48 == 0.0f) {
            yl0Var2.a = pm.M(1.0f) + f5;
            f11 = 1.0f;
            f12 = 0.6f;
            yl0Var2.b = (pm.M(12.0f) * 0.6f) + pm.M(1.0f) + f5;
            yl0Var.a = pm.M(7.0f) + f5;
            yl0Var.b = (pm.M(12.0f) * 0.6f) + pm.M(7.0f) + f5;
            yl0Var2.b();
            yl0Var.b();
            paint5.setColor(im2.p(i8, z4 ? 20 : 48));
            yl0Var2.d.setColor(im2.p(i8, z4 ? 32 : 72));
        } else {
            f11 = 1.0f;
            f12 = 0.6f;
        }
        float a = (a(-f7) * f12) + 0.25f;
        yl0Var.d(true, a);
        yl0Var2.d(false, a);
        yl0Var.f(min);
        yl0Var2.f(min);
        float f49 = 0.5f;
        yl0Var.e(yl0Var.t, 0.5f);
        yl0Var2.e(yl0Var2.t, 0.5f);
        canvas2.save();
        float f50 = (yl0Var.t * 0.5f) + 0.878f;
        canvas2.scale(f50, f50, f, f47);
        yl0Var.a(f, f47, canvas2, paint5);
        canvas2.restore();
        canvas2.save();
        float f51 = (yl0Var2.t * 0.5f) + 0.926f;
        canvas2.scale(f51, f51, f, f47);
        yl0Var2.a(f, f47, canvas2, yl0Var2.d);
        canvas2.restore();
        int i9 = 0;
        while (i9 < 96) {
            double d2 = i9;
            float abs2 = (float) (Math.abs(Math.sin(78.233d * d2) * 43758.5453d) % 1.0d);
            float abs3 = (float) (Math.abs(Math.sin((d2 * 12.9898d) + 4.1d) * 43758.5453d) % 1.0d);
            float f52 = (((abs3 * 7.0f) + f46) / ((1.6f * abs2) + 2.4f)) % f11;
            float f53 = abs3 > f49 ? f11 : -1.0f;
            float f54 = f49;
            if (f52 < 0.55f) {
                float f55 = f52 / 0.55f;
                f14 = 0.55f;
                float f56 = f55 * f55;
                f15 = 0.45f;
                z = z4;
                float g = op1.g(abs2, 0.4f, f12, ((1.25f * f56) + 0.15f) * f53 * 3.1415927f, 3.1415927f);
                float A5 = vd4.A(f11, f56, (pm.M(18.0f) * abs2) + pm.M(34.0f), pm.M(4.0f) + f5);
                float f57 = f5;
                double d3 = g;
                float cos2 = (((float) Math.cos(d3)) * A5) + f;
                float sin2 = f47 - (((abs2 * 0.2f) + 0.62f) * (((float) Math.sin(d3)) * A5));
                float M9 = (M5 - pm.M(f8)) - (pm.M(10.0f) * abs2);
                float g2 = op1.g(pm.M(12.0f), abs3, pm.M(f8), f53, f47);
                float min2 = Math.min(1.0f, f55 / 0.35f);
                float f58 = f8;
                f16 = f57;
                f13 = abs3;
                float A6 = dja.A(min2, f58, 3.0f, min2 * min2);
                float A7 = vd4.A(cos2, M9, A6, M9);
                M2 = vd4.A(sin2, g2, A6, g2);
                M = A7;
                f17 = f58;
                i2 = i9;
            } else {
                f13 = abs3;
                f14 = 0.55f;
                z = z4;
                float f59 = f8;
                f15 = 0.45f;
                f16 = f5;
                float f60 = (f52 - 0.55f) / 0.45f;
                float f61 = f11 - f60;
                float f62 = f11 - (f61 * f61);
                float M10 = (pm.M(16.0f) * f62) + f16 + pm.M(3.0f);
                double d4 = (f11 - f62) * f53 * 0.55f * 3.1415927f;
                f17 = f59;
                i2 = i9;
                float cos3 = (((float) Math.cos(d4)) * M10) + f;
                float f63 = op1.f((float) Math.sin(d4), M10, 0.7f, f47);
                float f64 = f60 * f60;
                M = cos3 + ((((pm.M(26.0f) * abs2) + (f10 + pm.M(8.0f))) - cos3) * f64);
                M2 = (((((f13 - f54) * pm.M(4.0f)) + (f9 - pm.M(6.0f))) - f63) * f64) + f63;
            }
            float sin3 = (float) Math.sin(f52 * 3.141592653589793d);
            if (f52 < 0.55f) {
                f18 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
                f18 = 1.0f - (((f52 - f14) / f15) * f54);
            }
            float f65 = sin3 * f18;
            int f66 = z ? im2.f(f13 * 0.15f, i8, -16777216) : im2.f((f13 * 0.25f) + 0.12f, i8, -1);
            Paint paint6 = this.d;
            paint6.setColor(f66);
            boolean z5 = abs2 > 0.87f;
            if (z5) {
                e = pm.O(1.1f);
                f19 = 0.6f;
            } else {
                f19 = 0.6f;
                e = op1.e(0.6f, abs2, pm.O(f54));
            }
            if (z5) {
                i3 = i2;
                float sin4 = (((float) Math.sin((f46 * 6.0f) + i2)) * 0.4f) + f19;
                if (!z) {
                    paint6.setAlpha((int) (70.0f * f65 * sin4));
                    canvas2.drawCircle(M, M2, 3.2f * e, paint6);
                }
                paint6.setAlpha((int) (f65 * 255.0f * sin4));
                f21 = 0.6f;
                paint6.setStrokeWidth(pm.O(0.6f));
                float f67 = e * 3.0f * sin4;
                float f68 = f17;
                f24 = e;
                f25 = abs2;
                f22 = f68;
                canvas2.drawLine(M - f67, M2, M + f67, M2, paint6);
                float f69 = M;
                f20 = M;
                f23 = M2;
                canvas2 = canvas;
                canvas2.drawLine(f20, M2 - f67, f69, M2 + f67, paint6);
            } else {
                f20 = M;
                f21 = f19;
                i3 = i2;
                f22 = f17;
                f23 = M2;
                f24 = e;
                f25 = abs2;
            }
            paint6.setAlpha((int) dja.z(f25, f14, f15, f65 * 255.0f));
            canvas2.drawCircle(f20, f23, f24, paint6);
            i9 = i3 + 1;
            z4 = z;
            f5 = f16;
            f12 = f21;
            f49 = f54;
            f8 = f22;
        }
        canvas2.drawCircle(f, f47, f5, this.a);
        float M11 = pm.M(30.0f) / f8;
        Drawable drawable = this.n;
        drawable.setBounds((int) (f - M11), (int) (f47 - M11), (int) (f + M11), (int) (f47 + M11));
        drawable.draw(canvas2);
        invalidate();
    }
}
