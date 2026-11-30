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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w49 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final qm f0 = new qm("openFactor", (byte) 11);
    public static final qm g0 = new qm("openFactor", (byte) 12);
    public final fc2 E;
    public final a77 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public al0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public d21 X;
    public float Y;
    public float Z;
    public final x49 a;
    public final c39 b;
    public final LinearGradient f;
    public final t49[] x;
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

    public w49(x49 x49Var, fc2 fc2Var, ArrayList arrayList, c39 c39Var) {
        this.b = c39Var;
        this.a = x49Var;
        this.E = fc2Var;
        this.F = fc2Var.getMessageObject();
        this.x = new t49[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            t49[] t49VarArr = this.x;
            if (i >= t49VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = x49Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                fc2Var.setHideSideButtonByQuickShare(true);
                x49Var.performHapticFeedback(3, 1);
                int v0 = xrb.v0(xrb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = v49.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                hl.k2(new uk7(this, (byte) 26), 15.0f);
                return;
            }
            t49VarArr[i] = new t49(this, ((Long) arrayList.get(i)).longValue());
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
        float d = uv6.d(f9, f7, sqrt, f);
        float d2 = uv6.d(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = d + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = d2 - f12;
        float f14 = d - f10;
        float f15 = d2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return se4.A(f2, f, f3, f);
    }

    public static u49 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new u49(z, i / f, i2 / f, interpolator);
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
        float interpolation = 1.0f - v49.p.getInterpolation(this.H);
        float interpolation2 = (v49.h.getInterpolation(this.H) - v49.i.getInterpolation(this.H)) * hl.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (hl.M(2.0f) * interpolation) + hl.M(r1f.a), v49.l.getInterpolation(this.H)) / 2.0f;
        u49 u49Var = v49.m;
        float h2 = h(rectF.width(), (hl.M(10.0f) * interpolation) + i(), u49Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (u49Var.getInterpolation(this.H) * Math.min(hl.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (v49.n.getInterpolation(this.H) * ((hl.M(6.0f) * interpolation) + hl.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(hl.M(5.0f), hl.M(3.0f), v49.o.getInterpolation(this.H));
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
            al0 al0Var = new al0(new o28((Object) this, (byte) 24));
            this.Q = al0Var;
            RectF rectF = this.r;
            al0Var.b((int) rectF.width(), (int) (rectF.height() + hl.M(30.0f)), 4.0f, hl.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, lq7.d4);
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
        al0 al0Var = this.Q;
        if (al0Var != null) {
            al0Var.a();
        }
        for (t49 t49Var : this.x) {
            al0 al0Var2 = t49Var.f;
            if (al0Var2 != null) {
                al0Var2.a();
            }
            al0 al0Var3 = t49Var.e;
            if (al0Var3 != null) {
                al0Var3.a();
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
        x49 x49Var;
        float f3;
        float f4;
        int i2;
        final t49 t49Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        al0 al0Var;
        w49 w49Var = this;
        boolean z2 = w49Var.T;
        x49 x49Var2 = w49Var.a;
        byte b2 = 0;
        fc2 fc2Var = w49Var.E;
        if (!z2) {
            int[] iArr = e0;
            fc2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            x49Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            w49Var.V = i5 - i7;
            w49Var.W = i6 - i8;
            float M = hl.M(16.0f);
            float sideButtonStartX = fc2Var.getSideButtonStartX() + w49Var.V + M;
            float sideButtonStartY = fc2Var.getSideButtonStartY() + w49Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = w49Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = hl.M(16.0f);
            if (rectF2.right + hl.M(48.0f) + M2 > x49Var2.getMeasuredWidth()) {
                w49Var.G = Math.max(0.0f, (x49Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + hl.M(48.0f)) - w49Var.i()) - M2 < 0.0f) {
                w49Var.G = Math.max(0.0f, (M2 + w49Var.i()) - rectF2.right);
            } else {
                w49Var.G = hl.M(48.0f);
            }
            w49Var.a0.start();
            w49Var.T = true;
        }
        al0 al0Var2 = w49Var.Q;
        float f11 = 53.0f;
        t49[] t49VarArr = w49Var.x;
        int i9 = 2;
        RectF rectF3 = w49Var.r;
        if (al0Var2 != null && !z) {
            al0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - hl.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            w49Var.Q.i = (int) ((1.0f - v49.c.getInterpolation(w49Var.I)) * 255.0f);
            w49Var.Q.draw(canvas);
            if (w49Var.S != -1) {
                float interpolation = 1.0f - v49.e.getInterpolation(w49Var.I);
                float interpolation2 = v49.d.getInterpolation(w49Var.I);
                float centerX = rectF3.centerX() + (hl.M(53.0f) * (w49Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = w49Var.Y;
                float f13 = w49Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                d21 d21Var = w49Var.X;
                float min = (d21Var == null || !d21Var.top) ? Math.min(centerY, f13) - hl.M(15.0f) : Math.max(centerY, f13) + hl.M(15.0f);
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
                float h3 = h((hl.M(42.0f) / 2.0f) + hl.M(2.0f), hl.M(12.0f), interpolation2);
                final t49 t49Var2 = t49VarArr[w49Var.S];
                if (t49Var2.e == null) {
                    final byte b3 = 1;
                    al0 al0Var3 = new al0(new zk0() { // from class: s49
                        @Override // zk0
                        public final void p(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    t49 t49Var3 = t49Var2;
                                    t49Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-t49Var3.i, -t49Var3.j);
                                    float f16 = t49Var3.i;
                                    float f17 = t49Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = hl.P;
                                    float M3 = hl.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, t49Var3.h.getWidth() + f16 + (hl.M(8.0f) << 1), hl.M(21.0f) + f17);
                                    fc2 fc2Var2 = t49Var3.b;
                                    boolean i22 = fc2Var2.i2();
                                    Paint paint = t49Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = hl.q;
                                        fc2Var2.C(0.0f, 0.0f, point.x, point.y);
                                        Paint c2 = fc2Var2.c2("paintChatActionBackground");
                                        int alpha2 = c2.getAlpha();
                                        c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, c2);
                                        c2.setAlpha(alpha2);
                                    }
                                    if (i22 || paint != null) {
                                        int alpha3 = xrb.h2.getAlpha();
                                        xrb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, xrb.h2);
                                        xrb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + hl.M(8.0f), ((hl.M(21.0f) - t49Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = t49Var3.h.getPaint().getAlpha();
                                    t49Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    t49Var3.h.draw(canvas2);
                                    t49Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = hl.M(21.0f);
                                    t49Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    t49Var2.e = al0Var3;
                    al0Var3.b(hl.M(42.0f), hl.M(42.0f), 4.0f, hl.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / hl.M(21.0f), h3 / hl.M(21.0f));
                al0 al0Var4 = t49Var2.e;
                al0Var4.i = (int) (interpolation * 255.0f);
                al0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - w49Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, v49.k.getInterpolation(w49Var.H));
        Matrix matrix = w49Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        w49Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (v49.j.getInterpolation(w49Var.H) * 255.0f * f16);
        Paint paint = w49Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-hl.M(8.0f), -hl.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = w49Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = w49Var.N;
        RectF rectF5 = w49Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (v49.f.getInterpolation(w49Var.H) - v49.g.getInterpolation(w49Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, hl.M(16.0f), hl.M(16.0f));
            canvas.translate(-fc2Var.getSideButtonStartX(), -fc2Var.getSideButtonStartY());
            fc2Var.x1(canvas, true);
            canvas.restore();
        }
        if (!w49Var.R || w49Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!w49Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(w49Var.e, paint);
        }
        float interpolation5 = v49.t.getInterpolation(w49Var.H) * hl.M(2.0f);
        float interpolation6 = ((v49.q.getInterpolation(w49Var.H) * hl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((v49.r.getInterpolation(w49Var.H) * hl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((v49.s.getInterpolation(w49Var.H) * hl.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < t49VarArr.length) {
                if (!(i10 == 0 && i11 == w49Var.S) && (i10 != 1 || i11 == w49Var.S)) {
                    f2 = f17;
                    float length = i11 - ((t49VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (hl.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    t49 t49Var3 = t49VarArr[i11];
                    float M4 = hl.M(f);
                    float measuredWidth = x49Var2.getMeasuredWidth() - hl.M(f);
                    x49Var = x49Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == w49Var.S && w49Var.P) {
                        f4 = M3;
                        i2 = i11;
                        t49Var = t49Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        t49Var3.getClass();
                        float M5 = (hl.M(2.0f) * t49Var3.o) + f18;
                        i2 = i11;
                        t49Var = t49Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        t49Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = t49Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || t49Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = t49Var.o * f6;
                        float width = t49Var.h.getWidth() + (hl.M(f2) << 1);
                        t49Var.i = t49.b(t49.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        t49Var.j = centerY2 - hl.M(58.0f);
                        if (t49Var.f == null) {
                            w49 w49Var2 = t49Var.a;
                            if (!w49Var2.U) {
                                t49Var.g = w49Var2.M;
                                b = 0;
                                al0 al0Var5 = new al0(new zk0() { // from class: s49
                                    @Override // zk0
                                    public final void p(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                t49 t49Var32 = t49Var;
                                                t49Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-t49Var32.i, -t49Var32.j);
                                                float f162 = t49Var32.i;
                                                float f172 = t49Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = hl.P;
                                                float M32 = hl.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, t49Var32.h.getWidth() + f162 + (hl.M(8.0f) << 1), hl.M(21.0f) + f172);
                                                fc2 fc2Var2 = t49Var32.b;
                                                boolean i22 = fc2Var2.i2();
                                                Paint paint2 = t49Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = hl.q;
                                                    fc2Var2.C(0.0f, 0.0f, point.x, point.y);
                                                    Paint c2 = fc2Var2.c2("paintChatActionBackground");
                                                    int alpha2 = c2.getAlpha();
                                                    c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, c2);
                                                    c2.setAlpha(alpha2);
                                                }
                                                if (i22 || paint2 != null) {
                                                    int alpha3 = xrb.h2.getAlpha();
                                                    xrb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, xrb.h2);
                                                    xrb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + hl.M(8.0f), ((hl.M(21.0f) - t49Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = t49Var32.h.getPaint().getAlpha();
                                                t49Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                t49Var32.h.draw(canvas2);
                                                t49Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = hl.M(21.0f);
                                                t49Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                t49Var.f = al0Var5;
                                al0Var5.b((int) width, hl.M(21.0f), 3.0f, hl.M(4.0f));
                                al0Var = t49Var.f;
                                if (al0Var != null) {
                                    float f24 = t49Var.i;
                                    float f25 = t49Var.j;
                                    al0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + hl.M(21.0f)));
                                    al0 al0Var6 = t49Var.f;
                                    al0Var6.i = (int) (f23 * 255.0f);
                                    al0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        al0Var = t49Var.f;
                        if (al0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    x49Var = x49Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                w49Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                x49Var2 = x49Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            w49Var = this;
            rectF3 = rectF3;
            x49Var2 = x49Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return hl.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        c39 c39Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                c39Var.run();
                return;
            }
            return;
        }
        if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            d21 d21Var = this.X;
            if (d21Var != null) {
                d21Var.a.setVisibility(0);
            }
            if (this.N) {
                c39Var.run();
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
