// default package

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x39 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final qn f0 = new qn("openFactor", (byte) 11);
    public static final qn g0 = new qn("openFactor", (byte) 12);
    public final bd2 E;
    public final s67 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public am0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public c31 X;
    public float Y;
    public float Z;
    public final y39 a;
    public final d29 b;
    public final LinearGradient f;
    public final u39[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float H = 0.0f;
    public float I = 0.0f;
    public final Matrix L = new Matrix();
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean R = true;
    public int S = -1;
    public final ObjectAnimator a0 = ObjectAnimator.ofFloat(this, f0, 1.0f).setDuration(560L);
    public final ObjectAnimator b0 = ObjectAnimator.ofFloat(this, g0, 1.0f).setDuration(240L);

    public x39(y39 y39Var, bd2 bd2Var, ArrayList arrayList, d29 d29Var) {
        this.b = d29Var;
        this.a = y39Var;
        this.E = bd2Var;
        this.F = bd2Var.getMessageObject();
        this.x = new u39[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            u39[] u39VarArr = this.x;
            if (i >= u39VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = y39Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                bd2Var.setHideSideButtonByQuickShare(true);
                y39Var.performHapticFeedback(3, 1);
                int v0 = brb.v0(brb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = w39.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                hm.j2(new nk7(this, (byte) 26), 15.0f);
                return;
            }
            u39VarArr[i] = new u39(this, ((Long) arrayList.get(i)).longValue());
            i++;
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (float) Math.toDegrees((float) Math.atan2(f4 - f2, f3 - f));
    }

    public static PointF g(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f4 - f;
        float f8 = f5 - f2;
        float sqrt = (float) Math.sqrt(Math.pow(f8, 2.0d) + Math.pow(f7, 2.0d));
        if (sqrt > f3 + f6 || sqrt < Math.abs(f3 - f6)) {
            return null;
        }
        float f9 = ((sqrt * sqrt) + ((f3 * f3) - (f6 * f6))) / (2.0f * sqrt);
        float sqrt2 = (float) Math.sqrt(r8 - (f9 * f9));
        float d = ow6.d(f9, f7, sqrt, f);
        float d2 = ow6.d(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = d + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = d2 - f12;
        float f14 = d - f10;
        float f15 = d2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return te4.A(f2, f, f3, f);
    }

    public static v39 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new v39(z, i / f, i2 / f, interpolator);
    }

    public static float k(float f) {
        return f <= 0.0f ? f + 180.0f : f - 180.0f;
    }

    public final void a(Path path, RectF rectF, float f, float f2, boolean z, boolean z2) {
        float f3 = f2 - f;
        if (z) {
            if (f3 > 0.0f) {
                f3 -= 360.0f;
            }
        } else if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        if (Math.abs(f3) > 270.0f && z2) {
            this.R = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        float interpolation = 1.0f - w39.p.getInterpolation(this.H);
        float interpolation2 = (w39.h.getInterpolation(this.H) - w39.i.getInterpolation(this.H)) * hm.L(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (hm.L(2.0f) * interpolation) + hm.L(i0f.a), w39.l.getInterpolation(this.H)) / 2.0f;
        v39 v39Var = w39.m;
        float h2 = h(rectF.width(), (hm.L(10.0f) * interpolation) + i(), v39Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (v39Var.getInterpolation(this.H) * Math.min(hm.L(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (w39.n.getInterpolation(this.H) * ((hm.L(6.0f) * interpolation) + hm.L(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(hm.L(5.0f), hm.L(3.0f), w39.o.getInterpolation(this.H));
        float f2 = rectF3.bottom + h3;
        double width = (rectF.width() / 2.0f) + h3;
        double abs = Math.abs(f2 - rectF.centerY());
        float sqrt = (float) (width <= abs ? 0.0d : Math.sqrt((width * width) - (abs * abs)));
        float centerX = rectF.centerX() - sqrt;
        boolean z = centerX < (rectF3.height() / 2.0f) + rectF3.left;
        if (z) {
            PointF g = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY(), (rectF3.height() / 2.0f) + h3, true);
            if (g != null) {
                centerX = g.x;
                f2 = g.y;
            } else {
                this.R = false;
            }
        }
        RectF rectF4 = this.s;
        rectF4.set(centerX - h3, f2 - h3, centerX + h3, f2 + h3);
        float f3 = rectF3.bottom + h3;
        float centerX2 = rectF.centerX() + sqrt;
        boolean z2 = centerX2 > rectF3.right - (rectF3.height() / 2.0f);
        if (z2) {
            PointF g2 = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY(), (rectF3.height() / 2.0f) + h3, false);
            if (g2 != null) {
                centerX2 = g2.x;
                f3 = g2.y;
            } else {
                this.R = false;
            }
        }
        RectF rectF5 = this.w;
        rectF5.set(centerX2 - h3, f3 - h3, centerX2 + h3, f3 + h3);
        float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
        float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
        if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.R) {
            this.R = false;
        }
        if (this.R) {
            Path path = this.e;
            path.reset();
            float b = b(rectF.centerX(), rectF.centerY(), rectF5.centerX(), rectF5.centerY());
            float b2 = b(rectF.centerX(), rectF.centerY(), rectF4.centerX(), rectF4.centerY());
            a(path, rectF, b, b2, false, false);
            float b3 = z ? b(rectF4.centerX(), rectF4.centerY(), (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY()) : -90.0f;
            float k = k(b2);
            float f4 = b3;
            a(path, rectF4, k, f4, true, true);
            if (!z) {
                path.lineTo((rectF3.height() / 2.0f) + rectF3.left, rectF3.bottom);
            }
            float f5 = rectF3.left;
            float f6 = rectF3.top;
            float height = rectF3.height() + f5;
            float f7 = rectF3.bottom;
            RectF rectF6 = c0;
            rectF6.set(f5, f6, height, f7);
            a(path, rectF6, k(f4), -90.0f, false, false);
            path.lineTo(rectF3.right - (rectF3.height() / 2.0f), rectF3.top);
            float b4 = z2 ? b(rectF5.centerX(), rectF5.centerY(), rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY()) : -90.0f;
            rectF6.set(rectF3.right - rectF3.height(), rectF3.top, rectF3.right, rectF3.bottom);
            a(path, rectF6, -90.0f, k(b4), false, false);
            if (!z2) {
                path.lineTo(rectF5.centerX(), rectF3.bottom);
            }
            a(path, rectF5, b4, k(b), true, true);
            path.close();
        }
    }

    public final void d() {
        this.b0.start();
        this.P = true;
        if (this.N && !this.U) {
            am0 am0Var = new am0(new ez7(this, (byte) 27));
            this.Q = am0Var;
            RectF rectF = this.r;
            am0Var.b((int) rectF.width(), (int) (rectF.height() + hm.L(30.0f)), 4.0f, hm.L(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, op7.d4);
    }

    public final void e() {
        this.E.setHideSideButtonByQuickShare(false);
        if (this.U) {
            return;
        }
        this.U = true;
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
        }
        am0 am0Var = this.Q;
        if (am0Var != null) {
            am0Var.a();
        }
        for (u39 u39Var : this.x) {
            am0 am0Var2 = u39Var.f;
            if (am0Var2 != null) {
                am0Var2.a();
            }
            am0 am0Var3 = u39Var.e;
            if (am0Var3 != null) {
                am0Var3.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0439  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, boolean z, int i) {
        float f;
        float f2;
        y39 y39Var;
        float f3;
        float f4;
        int i2;
        final u39 u39Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        am0 am0Var;
        x39 x39Var = this;
        boolean z2 = x39Var.T;
        y39 y39Var2 = x39Var.a;
        byte b2 = 0;
        bd2 bd2Var = x39Var.E;
        if (!z2) {
            int[] iArr = e0;
            bd2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            y39Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            x39Var.V = i5 - i7;
            x39Var.W = i6 - i8;
            float L = hm.L(16.0f);
            float sideButtonStartX = bd2Var.getSideButtonStartX() + x39Var.V + L;
            float sideButtonStartY = bd2Var.getSideButtonStartY() + x39Var.W + L;
            float f7 = sideButtonStartX - L;
            float f8 = sideButtonStartY - L;
            float f9 = sideButtonStartX + L;
            float f10 = sideButtonStartY + L;
            RectF rectF2 = x39Var.h;
            rectF2.set(f7, f8, f9, f10);
            float L2 = hm.L(16.0f);
            if (rectF2.right + hm.L(48.0f) + L2 > y39Var2.getMeasuredWidth()) {
                x39Var.G = Math.max(0.0f, (y39Var2.getMeasuredWidth() - L2) - rectF2.right);
            } else if (((rectF2.right + hm.L(48.0f)) - x39Var.i()) - L2 < 0.0f) {
                x39Var.G = Math.max(0.0f, (L2 + x39Var.i()) - rectF2.right);
            } else {
                x39Var.G = hm.L(48.0f);
            }
            x39Var.a0.start();
            x39Var.T = true;
        }
        am0 am0Var2 = x39Var.Q;
        float f11 = 53.0f;
        u39[] u39VarArr = x39Var.x;
        int i9 = 2;
        RectF rectF3 = x39Var.r;
        if (am0Var2 != null && !z) {
            am0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - hm.L(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            x39Var.Q.i = (int) ((1.0f - w39.c.getInterpolation(x39Var.I)) * 255.0f);
            x39Var.Q.draw(canvas);
            if (x39Var.S != -1) {
                float interpolation = 1.0f - w39.e.getInterpolation(x39Var.I);
                float interpolation2 = w39.d.getInterpolation(x39Var.I);
                float centerX = rectF3.centerX() + (hm.L(53.0f) * (x39Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = x39Var.Y;
                float f13 = x39Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                c31 c31Var = x39Var.X;
                float min = (c31Var == null || !c31Var.top) ? Math.min(centerY, f13) - hm.L(15.0f) : Math.max(centerY, f13) + hm.L(15.0f);
                float h = h(centerX, f12, interpolation2);
                double d = centerX;
                double d2 = centerY;
                double d3 = f12;
                double d4 = f13;
                double d5 = f14;
                double d6 = d3 - d;
                double d7 = ((d3 * d) + ((d5 * d5) - (d3 * d5))) - (d5 * d);
                double d8 = d7 == 0.0d ? 0.0d : ((min - (((d4 - d2) * (d5 - d)) / d6)) - d2) / d7;
                double d9 = d * d;
                double d10 = d6 != 0.0d ? ((d4 - (((d3 * d3) - d9) * d8)) - d2) / d6 : 0.0d;
                double h2 = h(centerX, f12, interpolation2);
                float f15 = (float) ((d10 * h2) + (d8 * h2 * h2) + ((d2 - (d9 * d8)) - (d10 * d)));
                float h3 = h((hm.L(42.0f) / 2.0f) + hm.L(2.0f), hm.L(12.0f), interpolation2);
                final u39 u39Var2 = u39VarArr[x39Var.S];
                if (u39Var2.e == null) {
                    final byte b3 = 1;
                    am0 am0Var3 = new am0(new zl0() { // from class: t39
                        @Override // zl0
                        public final void o(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    u39 u39Var3 = u39Var2;
                                    u39Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-u39Var3.i, -u39Var3.j);
                                    float f16 = u39Var3.i;
                                    float f17 = u39Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = hm.P;
                                    float L3 = hm.L(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, u39Var3.h.getWidth() + f16 + (hm.L(8.0f) << 1), hm.L(21.0f) + f17);
                                    bd2 bd2Var2 = u39Var3.b;
                                    boolean i22 = bd2Var2.i2();
                                    Paint paint = u39Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, L3, L3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = hm.q;
                                        bd2Var2.C(0.0f, 0.0f, point.x, point.y);
                                        Paint c2 = bd2Var2.c2("paintChatActionBackground");
                                        int alpha2 = c2.getAlpha();
                                        c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, L3, L3, c2);
                                        c2.setAlpha(alpha2);
                                    }
                                    if (i22 || paint != null) {
                                        int alpha3 = brb.h2.getAlpha();
                                        brb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, L3, L3, brb.h2);
                                        brb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + hm.L(8.0f), ((hm.L(21.0f) - u39Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = u39Var3.h.getPaint().getAlpha();
                                    u39Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    u39Var3.h.draw(canvas2);
                                    u39Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float L4 = hm.L(21.0f);
                                    u39Var2.a(L4, L4, L4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    u39Var2.e = am0Var3;
                    am0Var3.b(hm.L(42.0f), hm.L(42.0f), 4.0f, hm.L(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / hm.L(21.0f), h3 / hm.L(21.0f));
                am0 am0Var4 = u39Var2.e;
                am0Var4.i = (int) (interpolation * 255.0f);
                am0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - x39Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, w39.k.getInterpolation(x39Var.H));
        Matrix matrix = x39Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        x39Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (w39.j.getInterpolation(x39Var.H) * 255.0f * f16);
        Paint paint = x39Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-hm.L(8.0f), -hm.L(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = x39Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = x39Var.N;
        RectF rectF5 = x39Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (w39.f.getInterpolation(x39Var.H) - w39.g.getInterpolation(x39Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, hm.L(16.0f), hm.L(16.0f));
            canvas.translate(-bd2Var.getSideButtonStartX(), -bd2Var.getSideButtonStartY());
            bd2Var.x1(canvas, true);
            canvas.restore();
        }
        if (!x39Var.R || x39Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!x39Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(x39Var.e, paint);
        }
        float interpolation5 = w39.t.getInterpolation(x39Var.H) * hm.L(2.0f);
        float interpolation6 = ((w39.q.getInterpolation(x39Var.H) * hm.L(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((w39.r.getInterpolation(x39Var.H) * hm.L(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((w39.s.getInterpolation(x39Var.H) * hm.L(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < u39VarArr.length) {
                if (!(i10 == 0 && i11 == x39Var.S) && (i10 != 1 || i11 == x39Var.S)) {
                    f2 = f17;
                    float length = i11 - ((u39VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float L3 = (hm.L(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    u39 u39Var3 = u39VarArr[i11];
                    float L4 = hm.L(f);
                    float measuredWidth = y39Var2.getMeasuredWidth() - hm.L(f);
                    y39Var = y39Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == x39Var.S && x39Var.P) {
                        f4 = L3;
                        i2 = i11;
                        u39Var = u39Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        u39Var3.getClass();
                        float L5 = (hm.L(2.0f) * u39Var3.o) + f18;
                        i2 = i11;
                        u39Var = u39Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = L3;
                        u39Var.a(f4, centerY2, L5, f6, canvas);
                    }
                    float f21 = u39Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || u39Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = u39Var.o * f6;
                        float width = u39Var.h.getWidth() + (hm.L(f2) << 1);
                        u39Var.i = u39.b(u39.b(f4, width, f19, f20), width, L4, f5) - (width / 2.0f);
                        u39Var.j = centerY2 - hm.L(58.0f);
                        if (u39Var.f == null) {
                            x39 x39Var2 = u39Var.a;
                            if (!x39Var2.U) {
                                u39Var.g = x39Var2.M;
                                b = 0;
                                am0 am0Var5 = new am0(new zl0() { // from class: t39
                                    @Override // zl0
                                    public final void o(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                u39 u39Var32 = u39Var;
                                                u39Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-u39Var32.i, -u39Var32.j);
                                                float f162 = u39Var32.i;
                                                float f172 = u39Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = hm.P;
                                                float L32 = hm.L(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, u39Var32.h.getWidth() + f162 + (hm.L(8.0f) << 1), hm.L(21.0f) + f172);
                                                bd2 bd2Var2 = u39Var32.b;
                                                boolean i22 = bd2Var2.i2();
                                                Paint paint2 = u39Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, L32, L32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = hm.q;
                                                    bd2Var2.C(0.0f, 0.0f, point.x, point.y);
                                                    Paint c2 = bd2Var2.c2("paintChatActionBackground");
                                                    int alpha2 = c2.getAlpha();
                                                    c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, L32, L32, c2);
                                                    c2.setAlpha(alpha2);
                                                }
                                                if (i22 || paint2 != null) {
                                                    int alpha3 = brb.h2.getAlpha();
                                                    brb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, L32, L32, brb.h2);
                                                    brb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + hm.L(8.0f), ((hm.L(21.0f) - u39Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = u39Var32.h.getPaint().getAlpha();
                                                u39Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                u39Var32.h.draw(canvas2);
                                                u39Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float L42 = hm.L(21.0f);
                                                u39Var.a(L42, L42, L42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                u39Var.f = am0Var5;
                                am0Var5.b((int) width, hm.L(21.0f), 3.0f, hm.L(4.0f));
                                am0Var = u39Var.f;
                                if (am0Var != null) {
                                    float f24 = u39Var.i;
                                    float f25 = u39Var.j;
                                    am0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + hm.L(21.0f)));
                                    am0 am0Var6 = u39Var.f;
                                    am0Var6.i = (int) (f23 * 255.0f);
                                    am0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        am0Var = u39Var.f;
                        if (am0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    y39Var = y39Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                x39Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                y39Var2 = y39Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            x39Var = this;
            rectF3 = rectF3;
            y39Var2 = y39Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return hm.L((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        d29 d29Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                d29Var.run();
                return;
            }
            return;
        }
        if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            c31 c31Var = this.X;
            if (c31Var != null) {
                c31Var.a.setVisibility(0);
            }
            if (this.N) {
                d29Var.run();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
