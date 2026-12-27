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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xi9 extends Drawable implements Animator.AnimatorListener {
    public static final RectF f0 = new RectF();
    public static final Rect g0 = new Rect();
    public static final int[] h0 = new int[2];
    public static final po i0 = new po("openFactor", (byte) 12);
    public static final po j0 = new po("openFactor", (byte) 13);
    public final wf2 H;
    public final vh7 I;
    public float J;
    public Bitmap M;
    public BitmapShader N;
    public Paint P;
    public vn0 T;
    public boolean W;
    public boolean X;
    public int Y;
    public int Z;
    public final yi9 a;
    public x41 a0;
    public final wg9 b;
    public float b0;
    public float c0;
    public final LinearGradient f;
    public final ti9[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float K = 0.0f;
    public float L = 0.0f;
    public final Matrix O = new Matrix();
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean U = true;
    public int V = -1;
    public final ObjectAnimator d0 = ObjectAnimator.ofFloat(this, i0, 1.0f).setDuration(560L);
    public final ObjectAnimator e0 = ObjectAnimator.ofFloat(this, j0, 1.0f).setDuration(240L);

    public xi9(yi9 yi9Var, wf2 wf2Var, ArrayList arrayList, wg9 wg9Var) {
        this.b = wg9Var;
        this.a = yi9Var;
        this.H = wf2Var;
        this.I = wf2Var.getMessageObject();
        this.x = new ti9[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            ti9[] ti9VarArr = this.x;
            if (i >= ti9VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = yi9Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                wf2Var.setHideSideButtonByQuickShare(true);
                yi9Var.performHapticFeedback(3, 1);
                int u0 = ord.u0(ord.A8, this.H.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.Ee, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(100.0f), new int[]{u0, 16777215 & u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.d0;
                LinearInterpolator linearInterpolator = wi9.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.d0.addListener(this);
                this.e0.setInterpolator(linearInterpolator);
                this.e0.addListener(this);
                an.n2(new gi7(this, (byte) 27), 15.0f);
                return;
            }
            ti9VarArr[i] = new ti9(this, ((Long) arrayList.get(i)).longValue());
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
        float c = qz6.c(f9, f7, sqrt, f);
        float c2 = qz6.c(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = c + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = c2 - f12;
        float f14 = c - f10;
        float f15 = c2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return kl4.z(f2, f, f3, f);
    }

    public static vi9 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new vi9(z, i / f, i2 / f, interpolator);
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
            this.U = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        float interpolation = 1.0f - wi9.p.getInterpolation(this.K);
        float interpolation2 = (wi9.h.getInterpolation(this.K) - wi9.i.getInterpolation(this.K)) * an.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (an.M(2.0f) * interpolation) + an.M(e5h.a), wi9.l.getInterpolation(this.K)) / 2.0f;
        vi9 vi9Var = wi9.m;
        float h2 = h(rectF.width(), (an.M(10.0f) * interpolation) + i(), vi9Var.getInterpolation(this.K));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (vi9Var.getInterpolation(this.K) * Math.min(an.M(-12.0f) + this.J, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (wi9.n.getInterpolation(this.K) * ((an.M(6.0f) * interpolation) + an.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.U || this.Q) {
            return;
        }
        float h3 = h(an.M(5.0f), an.M(3.0f), wi9.o.getInterpolation(this.K));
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
                this.U = false;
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
                this.U = false;
            }
        }
        RectF rectF5 = this.w;
        rectF5.set(centerX2 - h3, f3 - h3, centerX2 + h3, f3 + h3);
        float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
        float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
        if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.U) {
            this.U = false;
        }
        if (this.U) {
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
            RectF rectF6 = f0;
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
        this.e0.start();
        this.S = true;
        if (this.Q && !this.X) {
            vn0 vn0Var = new vn0(new ui9((Object) this, (byte) 0));
            this.T = vn0Var;
            RectF rectF = this.r;
            vn0Var.b((int) rectF.width(), (int) (rectF.height() + an.M(30.0f)), 4.0f, an.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, e38.d4);
    }

    public final void e() {
        this.H.setHideSideButtonByQuickShare(false);
        if (this.X) {
            return;
        }
        this.X = true;
        Bitmap bitmap = this.M;
        if (bitmap != null) {
            bitmap.recycle();
        }
        vn0 vn0Var = this.T;
        if (vn0Var != null) {
            vn0Var.a();
        }
        for (ti9 ti9Var : this.x) {
            vn0 vn0Var2 = ti9Var.f;
            if (vn0Var2 != null) {
                vn0Var2.a();
            }
            vn0 vn0Var3 = ti9Var.e;
            if (vn0Var3 != null) {
                vn0Var3.a();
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
        yi9 yi9Var;
        float f3;
        float f4;
        int i2;
        final ti9 ti9Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        vn0 vn0Var;
        xi9 xi9Var = this;
        boolean z2 = xi9Var.W;
        yi9 yi9Var2 = xi9Var.a;
        byte b2 = 0;
        wf2 wf2Var = xi9Var.H;
        if (!z2) {
            int[] iArr = h0;
            wf2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            yi9Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            xi9Var.Y = i5 - i7;
            xi9Var.Z = i6 - i8;
            float M = an.M(16.0f);
            float sideButtonStartX = wf2Var.getSideButtonStartX() + xi9Var.Y + M;
            float sideButtonStartY = wf2Var.getSideButtonStartY() + xi9Var.Z + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = xi9Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = an.M(16.0f);
            if (rectF2.right + an.M(48.0f) + M2 > yi9Var2.getMeasuredWidth()) {
                xi9Var.J = Math.max(0.0f, (yi9Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + an.M(48.0f)) - xi9Var.i()) - M2 < 0.0f) {
                xi9Var.J = Math.max(0.0f, (M2 + xi9Var.i()) - rectF2.right);
            } else {
                xi9Var.J = an.M(48.0f);
            }
            xi9Var.d0.start();
            xi9Var.W = true;
        }
        vn0 vn0Var2 = xi9Var.T;
        float f11 = 53.0f;
        ti9[] ti9VarArr = xi9Var.x;
        int i9 = 2;
        RectF rectF3 = xi9Var.r;
        if (vn0Var2 != null && !z) {
            vn0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - an.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            xi9Var.T.i = (int) ((1.0f - wi9.c.getInterpolation(xi9Var.L)) * 255.0f);
            xi9Var.T.draw(canvas);
            if (xi9Var.V != -1) {
                float interpolation = 1.0f - wi9.e.getInterpolation(xi9Var.L);
                float interpolation2 = wi9.d.getInterpolation(xi9Var.L);
                float centerX = rectF3.centerX() + (an.M(53.0f) * (xi9Var.V - 2));
                float centerY = rectF3.centerY();
                float f12 = xi9Var.b0;
                float f13 = xi9Var.c0;
                float f14 = (centerX + f12) / 2.0f;
                x41 x41Var = xi9Var.a0;
                float min = (x41Var == null || !x41Var.top) ? Math.min(centerY, f13) - an.M(15.0f) : Math.max(centerY, f13) + an.M(15.0f);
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
                float h3 = h((an.M(42.0f) / 2.0f) + an.M(2.0f), an.M(12.0f), interpolation2);
                final ti9 ti9Var2 = ti9VarArr[xi9Var.V];
                if (ti9Var2.e == null) {
                    final byte b3 = 1;
                    vn0 vn0Var3 = new vn0(new un0() { // from class: si9
                        @Override // un0
                        public final void l(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    ti9 ti9Var3 = ti9Var2;
                                    ti9Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-ti9Var3.i, -ti9Var3.j);
                                    float f16 = ti9Var3.i;
                                    float f17 = ti9Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = an.P;
                                    float M3 = an.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, ti9Var3.h.getWidth() + f16 + (an.M(8.0f) << 1), an.M(21.0f) + f17);
                                    wf2 wf2Var2 = ti9Var3.b;
                                    boolean q2 = wf2Var2.q2();
                                    Paint paint = ti9Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = an.q;
                                        wf2Var2.R3(0.0f, 0.0f, point.x, point.y);
                                        Paint e2 = wf2Var2.e2(1.0f, 1);
                                        int alpha2 = e2.getAlpha();
                                        e2.setAlpha((int) ((q2 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, e2);
                                        e2.setAlpha(alpha2);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + an.M(8.0f), ((an.M(21.0f) - ti9Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha3 = ti9Var3.h.getPaint().getAlpha();
                                    ti9Var3.h.getPaint().setAlpha((int) (alpha3 * f18));
                                    ti9Var3.h.draw(canvas2);
                                    ti9Var3.h.getPaint().setAlpha(alpha3);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = an.M(21.0f);
                                    ti9Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    ti9Var2.e = vn0Var3;
                    vn0Var3.b(an.M(42.0f), an.M(42.0f), 4.0f, an.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / an.M(21.0f), h3 / an.M(21.0f));
                vn0 vn0Var4 = ti9Var2.e;
                vn0Var4.i = (int) (interpolation * 255.0f);
                vn0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - xi9Var.L : i / 255.0f;
        float h4 = h(0.3f, 0.075f, wi9.k.getInterpolation(xi9Var.K));
        Matrix matrix = xi9Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        xi9Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (wi9.j.getInterpolation(xi9Var.K) * 255.0f * f16);
        Paint paint = xi9Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = f0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-an.M(8.0f), -an.M(8.0f));
        Rect rect = g0;
        rectF4.round(rect);
        Drawable drawable = xi9Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = xi9Var.Q;
        RectF rectF5 = xi9Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (wi9.f.getInterpolation(xi9Var.K) - wi9.g.getInterpolation(xi9Var.K)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, an.M(16.0f), an.M(16.0f));
            canvas.translate(-wf2Var.getSideButtonStartX(), -wf2Var.getSideButtonStartY());
            wf2Var.z1(canvas, true);
            canvas.restore();
        }
        if (!xi9Var.U || xi9Var.Q) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!xi9Var.Q) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(xi9Var.e, paint);
        }
        float interpolation5 = wi9.t.getInterpolation(xi9Var.K) * an.M(2.0f);
        float interpolation6 = ((wi9.q.getInterpolation(xi9Var.K) * an.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((wi9.r.getInterpolation(xi9Var.K) * an.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((wi9.s.getInterpolation(xi9Var.K) * an.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < ti9VarArr.length) {
                if (!(i10 == 0 && i11 == xi9Var.V) && (i10 != 1 || i11 == xi9Var.V)) {
                    f2 = f17;
                    float length = i11 - ((ti9VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (an.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    ti9 ti9Var3 = ti9VarArr[i11];
                    float M4 = an.M(f);
                    float measuredWidth = yi9Var2.getMeasuredWidth() - an.M(f);
                    yi9Var = yi9Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == xi9Var.V && xi9Var.S) {
                        f4 = M3;
                        i2 = i11;
                        ti9Var = ti9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        ti9Var3.getClass();
                        float M5 = (an.M(2.0f) * ti9Var3.o) + f18;
                        i2 = i11;
                        ti9Var = ti9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        ti9Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = ti9Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || ti9Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = ti9Var.o * f6;
                        float width = ti9Var.h.getWidth() + (an.M(f2) << 1);
                        ti9Var.i = ti9.b(ti9.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        ti9Var.j = centerY2 - an.M(58.0f);
                        if (ti9Var.f == null) {
                            xi9 xi9Var2 = ti9Var.a;
                            if (!xi9Var2.X) {
                                ti9Var.g = xi9Var2.P;
                                b = 0;
                                vn0 vn0Var5 = new vn0(new un0() { // from class: si9
                                    @Override // un0
                                    public final void l(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                ti9 ti9Var32 = ti9Var;
                                                ti9Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-ti9Var32.i, -ti9Var32.j);
                                                float f162 = ti9Var32.i;
                                                float f172 = ti9Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = an.P;
                                                float M32 = an.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, ti9Var32.h.getWidth() + f162 + (an.M(8.0f) << 1), an.M(21.0f) + f172);
                                                wf2 wf2Var2 = ti9Var32.b;
                                                boolean q2 = wf2Var2.q2();
                                                Paint paint2 = ti9Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = an.q;
                                                    wf2Var2.R3(0.0f, 0.0f, point.x, point.y);
                                                    Paint e2 = wf2Var2.e2(1.0f, 1);
                                                    int alpha2 = e2.getAlpha();
                                                    e2.setAlpha((int) ((q2 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, e2);
                                                    e2.setAlpha(alpha2);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + an.M(8.0f), ((an.M(21.0f) - ti9Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha3 = ti9Var32.h.getPaint().getAlpha();
                                                ti9Var32.h.getPaint().setAlpha((int) (alpha3 * f182));
                                                ti9Var32.h.draw(canvas2);
                                                ti9Var32.h.getPaint().setAlpha(alpha3);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = an.M(21.0f);
                                                ti9Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                ti9Var.f = vn0Var5;
                                vn0Var5.b((int) width, an.M(21.0f), 3.0f, an.M(4.0f));
                                vn0Var = ti9Var.f;
                                if (vn0Var != null) {
                                    float f24 = ti9Var.i;
                                    float f25 = ti9Var.j;
                                    vn0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + an.M(21.0f)));
                                    vn0 vn0Var6 = ti9Var.f;
                                    vn0Var6.i = (int) (f23 * 255.0f);
                                    vn0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        vn0Var = ti9Var.f;
                        if (vn0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    yi9Var = yi9Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                xi9Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                yi9Var2 = yi9Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            xi9Var = this;
            rectF3 = rectF3;
            yi9Var2 = yi9Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return an.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.d0;
        wg9 wg9Var = this.b;
        if (animator == objectAnimator) {
            this.H.setHideSideButtonByQuickShare(false);
            this.Q = true;
            invalidateSelf();
            if (this.R) {
                wg9Var.run();
                return;
            }
            return;
        }
        if (animator == this.e0) {
            this.R = true;
            invalidateSelf();
            x41 x41Var = this.a0;
            if (x41Var != null) {
                x41Var.a.setVisibility(0);
            }
            if (this.Q) {
                wg9Var.run();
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
