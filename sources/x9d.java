// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class x9d extends View {
    public static int d2;
    public static int e2;
    public static float f2;
    public static long h2;
    public float A0;
    public boolean A1;
    public float B0;
    public VelocityTracker B1;
    public float C0;
    public final int C1;
    public float D0;
    public String D1;
    public float E0;
    public int E1;
    public float F0;
    public boolean F1;
    public boolean G0;
    public boolean G1;
    public final LinearGradient H;
    public float H0;
    public long H1;
    public final Matrix I;
    public float I0;
    public long I1;
    public final Drawable J;
    public float J0;
    public StaticLayout J1;
    public final Drawable K;
    public float K0;
    public final ArrayList K1;
    public final String L;
    public float L0;
    public final Paint L1;
    public final String M;
    public float M0;
    public final Paint M1;
    public Drawable N;
    public float N0;
    private final Path N1;
    public final String O;
    public float O0;
    public final Paint O1;
    public final String P;
    public float P0;
    public final RectF P1;
    public String Q;
    public boolean Q0;
    public final Paint Q1;
    public tz R;
    public boolean R0;
    private final Path R1;
    public final String S;
    public boolean S0;
    public final Paint S1;
    public String T;
    public float T0;
    public final Paint T1;
    public float U;
    public float U0;
    public float U1;
    public float V;
    public boolean V0;
    public boolean V1;
    public final RectF W;
    public float W0;
    public float W1;
    public long X0;
    public Paint X1;
    public long Y0;
    public Paint Y1;
    public float Z0;
    public float Z1;
    public final u9d a;
    public final RectF a0;
    public boolean a1;
    public final z6c b;
    public final RectF b0;
    public float b1;
    public final TextPaint c;
    public Drawable c0;
    public float c1;
    public final TextPaint d;
    public Drawable d0;
    public float d1;
    public final TextPaint e;
    public boolean e0;
    public float e1;
    public final Paint f;
    public String[] f0;
    public boolean f1;
    public boolean g0;
    public float g1;
    public final Paint h;
    public Paint h0;
    public float h1;
    public Object i0;
    public int i1;
    public Object j0;
    public final RectF j1;
    public float k0;
    public final RectF k1;
    public long l0;
    public final RectF l1;
    public boolean m0;
    public final RectF m1;
    public final Paint n;
    public int n0;
    public final RectF n1;
    public int o0;
    public final RectF o1;
    public boolean p0;
    public float p1;
    public String q0;
    public float q1;
    public int r;
    public StaticLayout r0;
    public int r1;
    public final Paint s;
    public StaticLayout s0;
    public final float[] s1;
    public int t0;
    public final RectF t1;
    public final ArrayList u0;
    public float u1;
    public boolean v0;
    public Drawable v1;
    public final Paint w;
    public boolean w0;
    public float w1;
    public final Paint x;
    public long x0;
    public float x1;
    public final Paint y;
    public long y0;
    public float y1;
    public long z0;
    public boolean z1;
    public static final k93 a2 = new k93(0.4d, 0.0d, 0.2d, 1.0d);
    public static final k93 b2 = k93.h;
    public static final k93 c2 = new k93(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator g2 = new OvershootInterpolator(1.3f);

    static {
        new k93(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public x9d(Context context, z6c z6cVar, u9d u9dVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint();
        this.h = new Paint(1);
        this.n = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{-603979776, -1073741824, TLObject.FLAG_31, 939524096, 201326592, 0}, new float[]{0.0f, 0.18f, 0.42f, 0.66f, 0.86f, 1.0f}, Shader.TileMode.CLAMP);
        this.H = linearGradient;
        this.I = new Matrix();
        String M0 = uo6.M0(2131744766, null);
        this.O = M0;
        this.P = M0;
        this.S = uo6.M0(2131744785, null);
        this.W = new RectF();
        this.a0 = new RectF();
        this.b0 = new RectF();
        this.k0 = -1.0f;
        this.o0 = -12939291;
        this.q0 = "";
        this.u0 = new ArrayList();
        this.G0 = true;
        this.M0 = -1.0f;
        this.N0 = -1.0f;
        this.P0 = -1.0f;
        this.W0 = -1.0f;
        this.a1 = true;
        this.f1 = true;
        this.g1 = 1.0f;
        this.i1 = -1;
        this.j1 = new RectF();
        this.k1 = new RectF();
        this.l1 = new RectF();
        this.m1 = new RectF();
        this.n1 = new RectF();
        this.o1 = new RectF();
        this.q1 = 1.0f;
        this.r1 = -1;
        this.s1 = new float[6];
        this.t1 = new RectF();
        this.E1 = -1;
        this.K1 = new ArrayList();
        this.L1 = new Paint(1);
        this.M1 = new Paint();
        this.N1 = new Path();
        this.O1 = new Paint(1);
        this.P1 = new RectF();
        this.Q1 = new Paint(1);
        new Paint(1);
        this.R1 = new Path();
        this.S1 = new Paint(1);
        this.T1 = new Paint(1);
        this.Z1 = 1.0f;
        this.b = z6cVar;
        this.a = u9dVar;
        this.C1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(cn.M(21.0f));
        textPaint2.setTextSize(cn.M(21.0f));
        hd9.o(textPaint3, cn.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.J = context.getResources().getDrawable(R.drawable.msg_edit).mutate();
        this.K = y50.e(context, R.drawable.send_plane_24);
        this.L = uo6.M0(2131751258, null);
        this.M = uo6.M0(2131744737, null);
        setVisibility(8);
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float c(int i) {
        return Math.max(cn.M(28.0f), (i - cn.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f3, float f4, float f5) {
        return pl4.z(1.0f, (float) Math.exp((-f3) / f5), f4 - f, f);
    }

    public static String p(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(Character.toLowerCase(charAt));
            }
        }
        return sb.toString();
    }

    public final StaticLayout a(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.t0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(cn.M(4.0f), 1.0f).setIncludePad(false).build();
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int indexOfChild = viewGroup.indexOfChild(this);
            canvas.save();
            canvas.translate(-getLeft(), -getTop());
            int i = 0;
            while (i < indexOfChild) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt == null || childAt.getVisibility() != 0 || childAt.getAlpha() <= 0.01f || childAt.getWidth() <= 0 || childAt.getHeight() <= 0 || (childAt instanceof SurfaceView)) {
                    canvas2 = canvas;
                } else {
                    int save = canvas.save();
                    canvas.translate(childAt.getLeft(), childAt.getTop());
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        canvas.concat(matrix);
                    }
                    if (childAt.getAlpha() < 0.99f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getWidth(), childAt.getHeight(), (int) (childAt.getAlpha() * 255.0f));
                    } else {
                        canvas2 = canvas;
                    }
                    try {
                        childAt.draw(canvas2);
                    } catch (Throwable th) {
                        rk4.g(th, true);
                    }
                    canvas2.restoreToCount(save);
                }
                i++;
                canvas = canvas2;
            }
            canvas.restore();
        }
    }

    public final void e(Canvas canvas, RectF rectF, int i, float f) {
        i(canvas, this.L, rectF.left + cn.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float M = rectF.right - (cn.M(10.0f) + (cn.M(14.0f) + (cn.M(8.0f) + cn.M(1.0f))));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M, centerY - cn.M(9.0f), cn.O(1.0f) + M, centerY + cn.M(9.0f), paint);
        if (this.N1.isEmpty()) {
            this.N1.moveTo(-cn.O(3.8f), cn.O(3.8f));
            this.N1.lineTo(0.0f, 0.0f);
            this.N1.lineTo(cn.O(3.8f), cn.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.O1;
        bs1.r(paint2, style, 1.75f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f3 = f * 255.0f;
        int i2 = (int) f3;
        paint2.setAlpha(i2);
        float M2 = M + cn.M(1.0f) + cn.M(8.0f) + cn.M(7.0f);
        if (this.F1) {
            float M3 = cn.M(6.5f);
            Paint paint3 = this.T1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(cn.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f3 * 0.9f));
            RectF rectF2 = cn.P;
            rectF2.set(M2 - M3, centerY - M3, M2 + M3, centerY + M3);
            canvas.drawArc(rectF2, ((SystemClock.uptimeMillis() % 900) / 900.0f) * 360.0f, 270.0f, false, paint3);
            return;
        }
        if (this.N == null) {
            canvas.save();
            canvas.translate(M2, (centerY - cn.O(1.9f)) - cn.O(0.4f));
            canvas.drawPath(this.N1, paint2);
            canvas.restore();
            return;
        }
        int M4 = cn.M(20.0f);
        Drawable drawable = this.N;
        float f4 = M4 / 2.0f;
        drawable.setBounds((int) (M2 - f4), (int) (centerY - f4), (int) (M2 + f4), (int) (centerY + f4));
        this.N.setAlpha(i2);
        this.N.draw(canvas);
    }

    public final void f(Canvas canvas, float f, float f3, float f4, float f5, boolean z, float f6) {
        Matrix matrix = this.I;
        matrix.reset();
        if (z) {
            matrix.setScale(1.0f, -(f5 - f3));
            matrix.postTranslate(0.0f, f5);
        } else {
            matrix.setScale(1.0f, f5 - f3);
            matrix.postTranslate(0.0f, f3);
        }
        this.H.setLocalMatrix(matrix);
        Paint paint = this.y;
        paint.setAlpha((int) (f6 * 255.0f));
        canvas.drawRect(f, f3, f4, f5, paint);
    }

    public final void g(float f, float f3, float f4, Canvas canvas, RectF rectF) {
        canvas.save();
        float height = rectF.height() / 2.0f;
        boolean z = this.m0;
        RectF rectF2 = this.k1;
        Paint paint = this.Q1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.j0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.X1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.X1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.X1.setAlpha((int) (255.0f * f3));
                canvas.save();
                this.R1.rewind();
                this.R1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.R1);
                float f5 = 1.0f / f4;
                canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                float f6 = 1.0f / this.Z1;
                canvas.scale(f6, f6, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.p1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.X1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(oo0.f(this.j0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(d7c.q1(f3 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(cn.O(0.66f));
            paint.setColor(d7c.q1(0.12f * f3, -1));
            RectF rectF3 = cn.P;
            rectF3.set(rectF);
            rectF3.inset(cn.O(0.33f), cn.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.S1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(cn.O(1.0f));
            int q1 = d7c.q1(0.19f * f3, -16777216);
            int i = 16777215 & q1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{q1, i, i, q1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-cn.O(0.5f), -cn.O(0.5f));
            canvas.drawRoundRect(rectF3, cn.O(0.5f) + height, cn.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.j0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.Y1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.Y1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.Y1.setAlpha((int) (255.0f * f3));
                canvas.save();
                this.R1.rewind();
                this.R1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.R1);
                float f7 = 1.0f / f4;
                canvas.scale(f7, f7, rectF.centerX(), rectF.centerY());
                float f8 = 1.0f / this.Z1;
                canvas.scale(f8, f8, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.p1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.Y1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(oo0.f(this.j0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(d7c.q1(0.62f * f3, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{d7c.q1(0.95f * f3, -1), d7c.q1(0.25f * f3, -1), d7c.q1(f3 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = cn.P;
            rectF4.set(rectF);
            rectF4.inset(cn.O(0.5f), cn.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(cn.O(0.66f));
            paint.setColor(d7c.q1(0.07f * f3, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-cn.O(0.33f), -cn.O(0.33f));
            canvas.drawRoundRect(rectF4, cn.O(0.33f) + height, cn.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            int i2 = this.m0 ? -1 : -16777216;
            Paint paint6 = this.w;
            paint6.setColor(i2);
            paint6.setAlpha((int) (20.4f * f * f3));
            canvas.drawRoundRect(rectF, height, height, paint6);
        }
        canvas.restore();
    }

    public final void h(float f, float f3, float f4, int i, Canvas canvas, boolean z) {
        float[] fArr;
        char c;
        float b;
        float f5;
        float f6;
        float f7;
        int i2 = 0;
        while (true) {
            fArr = this.s1;
            float f8 = 1.0f;
            if (i2 >= fArr.length) {
                break;
            }
            float f9 = fArr[i2];
            if (this.r1 == i2) {
                f7 = 40.0f;
            } else {
                f8 = 0.0f;
                f7 = 70.0f;
            }
            fArr[i2] = k(f9, f4, f8, f7);
            i2++;
        }
        this.u1 = k(this.u1, f4, (this.N == null || this.F1) ? 0.0f : 1.0f, 90.0f);
        String str = this.L;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.M);
        float c3 = c(i) - cn.M(2.0f);
        float M = cn.M(10.0f) + cn.M(14.0f) + cn.M(8.0f) + cn.M(1.0f) + (this.N != null ? cn.M(4.0f) : 0);
        float M2 = cn.M(14.0f) + measureText + cn.M(12.0f);
        float f10 = this.U1;
        if (f10 > 0.0f) {
            M2 = k(f10, f4, M2, 110.0f);
        }
        this.U1 = M2;
        float f11 = f + f3;
        RectF rectF = this.n1;
        rectF.set(c3, f, M2 + c3, f11);
        float f12 = rectF.right;
        RectF rectF2 = this.o1;
        rectF2.set(f12, f, M + f12, f11);
        float f13 = rectF.left;
        float f14 = rectF2.right;
        RectF rectF3 = this.l1;
        rectF3.set(f13, f, f14, f11);
        float f15 = this.u1 * f3;
        float M3 = rectF3.right + cn.M(8.0f);
        float M4 = rectF3.right + cn.M(8.0f) + f3;
        RectF rectF4 = this.t1;
        rectF4.set(M3, f, M4, f11);
        float M5 = ((f15 + cn.M(8.0f)) * this.u1) + rectF3.right + cn.M(8.0f);
        RectF rectF5 = this.m1;
        rectF5.set(M5, f, measureText2 + M5 + cn.M(32.0f), f11);
        float f16 = rectF3.left;
        float f17 = rectF5.right;
        RectF rectF6 = this.k1;
        rectF6.set(f16, f, f17, f11);
        if (this.F0 > 0.001f) {
            if (z && this.Y0 == 0) {
                this.Y0 = SystemClock.uptimeMillis();
            }
            if (this.Y0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b((SystemClock.uptimeMillis() - this.Y0) / 460.0f);
            }
            float interpolation = !this.v0 ? this.Z0 : g2.getInterpolation(b);
            this.Z0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.v0;
            float f18 = this.F0;
            if (z2) {
                f18 = b(f18 * 1.6f);
            }
            float b3 = f18 * b(this.Z0 * 1.8f);
            float V1 = cn.V1(0.6f, 1.0f, this.h1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.p1);
            float V12 = cn.V1(0.6f, 1.0f, this.Z0) * this.q1;
            canvas.scale(V12, V12, rectF6.left, rectF6.centerY());
            this.Z1 = V12;
            int i3 = this.m0 ? -1 : this.n0;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.V1) {
                float b4 = b(1.0f - (this.W1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i3, b4 * V1);
                }
                f5 = 2.0f;
                f6 = b3;
            } else {
                canvas.save();
                float f19 = 1.0f - (max * 0.05f);
                f5 = 2.0f;
                canvas.scale(f19, f19, rectF3.centerX(), rectF3.centerY());
                g(max, b3, f19, canvas, rectF3);
                f6 = b3;
                e(canvas, rectF3, i3, V1);
                canvas.restore();
            }
            if (this.u1 > 0.01f) {
                canvas.save();
                float V13 = cn.V1(0.6f, 1.0f, this.u1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(V13, V13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.u1 * f6, V13, canvas, rectF4);
                Drawable drawable = this.v1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
                    this.v1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                this.v1.setAlpha((int) (255.0f * V1 * this.u1));
                float M6 = cn.M(22.0f) / f5;
                this.v1.setBounds((int) (rectF4.centerX() - M6), (int) (rectF4.centerY() - M6), (int) (rectF4.centerX() + M6), (int) (rectF4.centerY() + M6));
                this.v1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f20 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f20, f20, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f6 * 1.0f, f20, canvas, rectF5);
            i(canvas, this.M, rectF5.left + cn.M(16.0f), rectF5.centerY(), i3, V1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f3, int i, float f4) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f4 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, yw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f3), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.c0 == null) {
            this.c0 = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
            this.d0 = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.c0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.c0.setAlpha(i2);
        int M = (int) (rectF.left + cn.M(10.0f));
        int M2 = (int) (centerY - cn.M(10.0f));
        this.c0.setBounds(M, M2, cn.M(20.0f) + M, cn.M(20.0f) + M2);
        this.c0.draw(canvas);
        float M3 = (((rectF.right - cn.M(9.0f)) - cn.M(20.0f)) - cn.M(8.0f)) - cn.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - cn.M(4.0f), rectF.bottom);
        String str = this.T;
        if (str == null) {
            str = this.S;
        }
        i(canvas, str, rectF.left + cn.M(10.0f) + cn.M(20.0f) + cn.M(6.0f), centerY, i, cn.V1(0.5f, 1.0f, this.U) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - cn.M(9.0f), cn.O(1.0f) + M3, centerY + cn.M(9.0f), paint);
        this.d0.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.d0.setAlpha(i2);
        int M4 = (int) ((rectF.right - cn.M(9.0f)) - cn.M(10.0f));
        int i3 = (int) centerY;
        this.d0.setBounds(M4 - cn.M(10.0f), i3 - cn.M(10.0f), cn.M(10.0f) + M4, cn.M(10.0f) + i3);
        this.d0.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.Z1;
        RectF rectF2 = this.k1;
        float centerY = rectF2.centerY();
        float f3 = rectF2.left;
        RectF rectF3 = this.l1;
        float z = pl4.z(rectF3.left, f3, f, f3);
        float z2 = pl4.z(rectF3.top, centerY, f, centerY);
        float f4 = this.p1;
        rectF.set(z, z2 + f4, pl4.z(rectF3.right, f3, f, f3), ((rectF3.bottom - centerY) * f) + centerY + f4);
    }

    public final void m() {
        x9d x9dVar;
        if (!this.v0) {
            if (getVisibility() == 0 || (x9dVar = this.a.h) == null) {
                return;
            }
            cn.F2(x9dVar);
            rk4.b("VoiceLive: overlay removed");
            return;
        }
        this.v0 = false;
        this.w0 = false;
        this.y0 = SystemClock.uptimeMillis();
        this.A0 = this.D0;
        this.B0 = this.E0;
        this.C0 = this.F0;
        this.r1 = -1;
        invalidate();
    }

    public final int n(float f, float f3) {
        float f4 = 0.7f;
        if (this.F0 >= 0.7f && this.Z0 >= 0.7f) {
            float M = cn.M(4.0f);
            float f5 = f3 - this.p1;
            int i = 0;
            RectF[] rectFArr = {this.n1, this.m1, this.o1, this.t1};
            while (i < 4) {
                if (i != 3 || this.u1 >= f4) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.k1;
                    float f6 = rectF2.left;
                    float f7 = rectF.left - f6;
                    float f8 = this.q1;
                    float f9 = (f7 * f8) + f6;
                    float z = pl4.z(rectF.right, f6, f8, f6);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.q1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.q1) + rectF2.centerY();
                    if (f < f9 - (i == 2 ? 0.0f : M)) {
                        continue;
                    } else {
                        if (f <= z + (i != 0 ? M : 0.0f) && f5 >= centerY - M && f5 <= centerY2 + M) {
                            return i;
                        }
                    }
                }
                i++;
                f4 = 0.7f;
            }
        }
        return -1;
    }

    public final int o(float f, float f3) {
        if (this.E0 >= 0.7f) {
            RectF rectF = this.W;
            if (!rectF.isEmpty() && !this.e0) {
                float M = cn.M(4.0f);
                if (f3 >= rectF.top - M && f3 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    return f >= this.b0.left - ((float) cn.M(4.0f)) ? 5 : 4;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
        VelocityTracker velocityTracker = this.B1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.B1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x051e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0c17  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0c1d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0c24  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0c77  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0c85  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0c95  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0cf3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c7a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0c1f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x046d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        long j;
        float f;
        float f3;
        float f4;
        boolean z;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        long j2;
        int i2;
        StaticLayout staticLayout;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        TextPaint textPaint;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float z2;
        float f19;
        float max;
        float f20;
        float textSize;
        float max2;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        int i3;
        float min;
        boolean z3;
        float f28;
        float f29;
        String str;
        float f30;
        float f31;
        x9d x9dVar;
        float f32;
        float f33;
        ArrayList arrayList;
        int i4;
        int size;
        TextPaint textPaint2;
        int i5;
        TextPaint textPaint3;
        float y;
        ArrayList arrayList2;
        float f34;
        RectF rectF;
        int i6;
        TextPaint textPaint4;
        float f35;
        int i7;
        float f36;
        float f37;
        TextPaint textPaint5;
        RectF rectF2;
        int i8;
        float f38;
        float f39;
        float f40;
        float f41;
        float f42;
        float f43;
        float f44;
        RecordingCanvas beginRecording;
        float f45;
        float f46;
        float A;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float max3 = this.z0 == 0 ? 16.0f : Math.max(1L, Math.min(48L, uptimeMillis - r2));
        this.z0 = uptimeMillis;
        h2 = uptimeMillis;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        boolean z4 = this.v0;
        byte b = 11;
        k93 k93Var = a2;
        if (z4) {
            j = uptimeMillis;
            long j3 = j - this.x0;
            f3 = 200.0f;
            this.D0 = k93Var.getInterpolation(b(j3 / 360.0f));
            float b3 = b((j3 - 60) / 460.0f);
            k93 k93Var2 = b2;
            this.E0 = k93Var2.getInterpolation(b3);
            f = 1.0f;
            this.F0 = k93Var2.getInterpolation(b((j3 - 120) / 520.0f));
            float M = (1.0f - this.E0) * cn.M(14.0f);
            this.p1 = (1.0f - this.F0) * cn.M(18.0f);
            z = j3 < 700;
            f4 = M;
        } else {
            j = uptimeMillis;
            f = 1.0f;
            f3 = 200.0f;
            long j4 = j - this.y0;
            float interpolation = c2.getInterpolation(b(j4 / 200.0f));
            this.D0 = (1.0f - k93Var.getInterpolation(b((j4 - 40) / 300.0f))) * this.A0;
            float f47 = 1.0f - interpolation;
            this.E0 = this.B0 * f47;
            this.F0 = this.C0 * f47;
            float f48 = (-cn.M(6.0f)) * interpolation;
            this.p1 = cn.M(6.0f) * interpolation;
            if (j4 >= 340) {
                this.F0 = 0.0f;
                this.E0 = 0.0f;
                this.D0 = 0.0f;
                if (this.w0) {
                    return;
                }
                this.w0 = true;
                cn.g3(new z5d(this, b));
                return;
            }
            f4 = f48;
            z = true;
        }
        this.q1 = cn.V1(0.92f, f, this.F0);
        float f49 = this.D0;
        boolean z5 = z;
        if (f49 > 0.001f) {
            int width2 = getWidth();
            int height2 = getHeight();
            boolean z6 = this.p0 && canvas2.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 31;
            if (z6) {
                int width3 = getWidth();
                i = 31;
                int height3 = getHeight();
                RenderNode f50 = oo0.f(this.j0);
                if (f50 == null) {
                    f44 = 0.25f;
                    f50 = new RenderNode("VoiceLiveBackdrop");
                    this.j0 = f50;
                    this.k0 = -1.0f;
                    f43 = f4;
                    this.l0 = 0L;
                } else {
                    f43 = f4;
                    f44 = 0.25f;
                }
                int max4 = Math.max(1, (int) Math.ceil(width3 * f44));
                int max5 = Math.max(1, (int) Math.ceil(height3 * f44));
                f8 = f43;
                try {
                    if (!z5) {
                        long j5 = this.l0;
                        if (j5 != 0 && j - j5 < 100 && f50.getWidth() == max4 && f50.getHeight() == max5) {
                            j2 = j;
                            f45 = f44;
                            i2 = 1;
                            f46 = f45;
                            A = bxb.A(f49, 0.65f, 0.35f, cn.M(30.0f) * f45);
                            if (Math.abs(A - this.k0) > f46) {
                                this.k0 = A;
                                f50.setRenderEffect(RenderEffect.createBlurEffect(A, A, Shader.TileMode.CLAMP));
                            }
                            f50.setAlpha(f49);
                            canvas2.save();
                            f41 = 4.0f;
                            canvas2.scale(4.0f, 4.0f);
                            canvas2.drawRenderNode(f50);
                            canvas2.restore();
                        }
                    }
                    beginRecording.scale(f45, f45);
                    d(beginRecording);
                    f46 = f45;
                    A = bxb.A(f49, 0.65f, 0.35f, cn.M(30.0f) * f45);
                    if (Math.abs(A - this.k0) > f46) {
                    }
                    f50.setAlpha(f49);
                    canvas2.save();
                    f41 = 4.0f;
                    canvas2.scale(4.0f, 4.0f);
                    canvas2.drawRenderNode(f50);
                    canvas2.restore();
                } finally {
                }
                j2 = j;
                this.l0 = j2;
                i2 = 1;
                f50.setPosition(0, 0, max4, max5);
                beginRecording = f50.beginRecording(max4, max5);
                f45 = f44;
            } else {
                i = 31;
                f41 = 4.0f;
                f8 = f4;
                j2 = j;
                i2 = 1;
            }
            int i9 = this.m0 ? z6 ? -1978658282 : -300936682 : z6 ? 1811413242 : -285738758;
            f7 = f41;
            Paint paint = this.f;
            paint.setColor(i9);
            paint.setAlpha((int) (Color.alpha(i9) * f49));
            float f51 = width2;
            float f52 = height2;
            f5 = 2.0f;
            f6 = 80.0f;
            canvas2.drawRect(0.0f, 0.0f, f51, f52, paint);
            float f53 = f51 / 2.0f;
            float M2 = cn.M(80.0f) + cn.m;
            float max6 = Math.max(width2, cn.M(f3)) * 0.95f;
            int i10 = (((((int) (f49 * 64.0f)) * 31) + width2) * 31) + this.o0 + (this.m0 ? 1 : 0);
            int i11 = this.r;
            Paint paint2 = this.h;
            if (i10 != i11) {
                this.r = i10;
                f42 = M2;
                paint2.setShader(new RadialGradient(f53, f42, max6, d7c.q1((this.m0 ? 0.16f : 0.1f) * f49, this.o0), 0, Shader.TileMode.CLAMP));
            } else {
                f42 = M2;
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, f51, Math.min(f52, f42 + max6), paint2);
        } else {
            i = 31;
            f5 = 2.0f;
            f6 = 80.0f;
            f7 = 4.0f;
            f8 = f4;
            j2 = j;
            i2 = 1;
        }
        if (this.i1 < 0) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            this.i1 = iArr[i2];
        }
        float c = c(width);
        float M3 = cn.M(36.0f);
        float M4 = cn.M(16.0f);
        float f54 = height;
        u9d u9dVar = this.a;
        c cVar = u9dVar.b;
        c cVar2 = u9dVar.b;
        float f55 = f5;
        ChatActivityEnterView chatActivityEnterView = cVar.a;
        chatActivityEnterView.getLocationInWindow(new int[2]);
        chatActivityEnterView.e2.getLocationInWindow(new int[2]);
        float min2 = Math.min(f54, (r7[i2] - r9[i2]) - getTop()) - cn.M(18.0f);
        boolean z7 = (this.r0 == null || this.q0.trim().isEmpty()) ? false : i2;
        this.h1 = k(this.h1, max3, z7 ? 1.0f : 0.0f, 60.0f);
        StaticLayout staticLayout2 = z7 ? this.r0 : this.s0;
        float height4 = staticLayout2 != null ? staticLayout2.getHeight() : cn.M(30.0f);
        float M5 = cn.M(8.0f) + Math.max(0, cn.m - this.i1);
        float M6 = cn.M(36.0f) + M5 + cn.M(12.0f);
        float f56 = (min2 - M3) - M4;
        float max7 = Math.max(M6, ((Math.max(0.0f, f56 - M6) * 0.3f) + M6) - cn.M(36.0f));
        ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
        l lVar = chatActivityEnterView2.G2;
        RectF rectF3 = chatActivityEnterView2.J4;
        if (lVar == null || rectF3.isEmpty() || chatActivityEnterView2.G2.getVisibility() != 0) {
            staticLayout = staticLayout2;
            f9 = f8;
            f10 = -1.0f;
        } else {
            staticLayout = staticLayout2;
            f9 = f8;
            chatActivityEnterView2.G2.getLocationInWindow(new int[2]);
            chatActivityEnterView2.e2.getLocationInWindow(new int[2]);
            f10 = (r8[i2] - r14[i2]) + rectF3.centerY();
        }
        float top = f10 - getTop();
        if (!this.S0 || top <= 0.0f) {
            ChatActivityEnterView chatActivityEnterView3 = cVar2.a;
            chatActivityEnterView3.getLocationInWindow(new int[2]);
            chatActivityEnterView3.e2.getLocationInWindow(new int[2]);
            top = Math.min(f54, (r7[i2] - r8[i2]) - getTop()) - cn.M(42.0f);
        }
        float f57 = top - (M3 / f55);
        if (!this.V0 || this.S0) {
            f11 = 0.0f;
        } else {
            float f58 = this.W0;
            f11 = 0.0f;
            if (f58 > 0.0f) {
                f12 = f58;
                this.W0 = f12;
                float min3 = Math.min(f56, f12 - M4);
                f13 = this.T0;
                textPaint = this.c;
                if (f13 <= f11 && this.t0 > 0) {
                    StaticLayout a = a("A\nA", textPaint);
                    StaticLayout a3 = a("A", textPaint);
                    this.T0 = a.getLineTop(i2) - a.getLineTop(0);
                    this.U0 = a3.getHeight();
                }
                f14 = this.T0;
                if (f14 <= 0.0f) {
                    f14 = textPaint.getFontMetrics(null) + cn.M(f7);
                }
                f15 = this.U0;
                if (f15 <= 0.0f) {
                    f15 = textPaint.getFontMetrics(null);
                }
                if (f14 > 0.0f) {
                    float f59 = min3 - f15;
                    if (f59 > max7) {
                        f16 = height4;
                        f17 = f59 - (((int) Math.floor((f59 - max7) / f14)) * f14);
                        if (this.R0) {
                            z2 = Math.max(M6, min3 - f16);
                            f18 = f16;
                        } else {
                            f18 = f16;
                            z2 = bxb.z(min3, f18, f17, M6);
                        }
                        f19 = this.M0;
                        if (f19 >= 0.0f) {
                            z2 = Math.min(f19, z2);
                        }
                        this.M0 = z2;
                        if (!this.G0 && !this.Q0) {
                            f40 = this.N0;
                            if (f40 >= 0.0f) {
                                z2 = k(f40, max3, z2, 160.0f);
                            }
                        }
                        float f60 = z2;
                        this.N0 = f60;
                        max = Math.max(this.K0, Math.min(f18, Math.max(cn.M(64.0f), min3 - this.M0)));
                        this.K0 = max;
                        if (!this.G0 || this.Q0) {
                            this.H0 = max;
                            f20 = max;
                        } else {
                            f20 = k(this.H0, max3, max, 140.0f);
                            this.H0 = f20;
                        }
                        float max8 = Math.max(0.0f, f18 - f20);
                        textSize = textPaint.getTextSize() * 1.35f;
                        max2 = Math.max(0.0f, f18 - max);
                        TextPaint textPaint6 = textPaint;
                        boolean z8 = j2 - this.X0 < 900;
                        if (this.a1 && z8) {
                            max2 = bxb.y(max2, textSize, this.L0, max2);
                        }
                        this.L0 = max2;
                        float max9 = Math.max(max8, max2);
                        if (this.a1) {
                            this.I0 = (this.G0 || this.Q0) ? this.L0 : k(this.I0, max3, this.L0, 160.0f);
                        } else if (!this.A1) {
                            if (Math.abs(this.J0) > 0.01f) {
                                float f61 = this.I0;
                                float f62 = this.J0;
                                this.I0 = (f62 * max3) + f61;
                                float exp = f62 * ((float) Math.exp((-max3) / 325.0f));
                                this.J0 = exp;
                                if (Math.abs(exp) <= 0.01f) {
                                    f21 = 0.0f;
                                    this.J0 = 0.0f;
                                    if (this.I0 >= max8 - cn.M(6.0f) && this.J0 >= f21) {
                                        this.a1 = true;
                                        this.J0 = f21;
                                    }
                                    this.I0 = Math.max(f21, Math.min(max9, this.I0));
                                    float c3 = (width - (c(width) * f55)) + c + cn.M(12.0f);
                                    float M7 = this.H0 + f60 + cn.M(8.0f);
                                    RectF rectF4 = this.j1;
                                    rectF4.set(c - cn.M(12.0f), f60 - cn.M(8.0f), c3, M7);
                                    if (this.E0 > 0.001f || staticLayout == null) {
                                        f22 = c;
                                        f23 = f12;
                                        f24 = f60;
                                        f25 = f55;
                                        f26 = M5;
                                        f27 = 90.0f;
                                        i3 = width;
                                    } else {
                                        StaticLayout staticLayout3 = this.J1;
                                        ArrayList arrayList3 = this.K1;
                                        if (staticLayout3 == null && arrayList3.isEmpty()) {
                                            f32 = c;
                                            f33 = max8;
                                            textPaint2 = textPaint6;
                                            i4 = 3;
                                        } else {
                                            canvas2.save();
                                            canvas2.translate(c, this.O0);
                                            if (this.J1 != null) {
                                                arrayList = arrayList3;
                                                float b4 = b((j2 - this.I1) / 520.0f);
                                                if (b4 >= 1.0f) {
                                                    this.J1 = null;
                                                    f32 = c;
                                                    f33 = max8;
                                                } else {
                                                    float M8 = cn.M(60.0f);
                                                    i4 = 3;
                                                    float g = bs1.g(M8, f55, this.t0, b4, -M8);
                                                    f32 = c;
                                                    f33 = max8;
                                                    canvas2 = canvas;
                                                    int saveLayer = canvas2.saveLayer(-cn.M(10.0f), -cn.M(10.0f), cn.M(30.0f) + this.t0, cn.M(10.0f) + this.J1.getHeight(), null);
                                                    this.J1.draw(canvas2);
                                                    PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                                                    Paint paint3 = this.M1;
                                                    paint3.setXfermode(porterDuffXfermode);
                                                    paint3.setShader(new LinearGradient(g - M8, 0.0f, g + M8, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                                                    canvas2.drawRect(-cn.M(10.0f), -cn.M(10.0f), cn.M(30.0f) + this.t0, cn.M(10.0f) + this.J1.getHeight(), paint3);
                                                    canvas2.restoreToCount(saveLayer);
                                                    size = arrayList.size() - 1;
                                                    while (size >= 0) {
                                                        ArrayList arrayList4 = arrayList;
                                                        float[] fArr = (float[]) arrayList4.get(size);
                                                        float f63 = j2 - fArr[4];
                                                        if (f63 >= 0.0f) {
                                                            float f64 = fArr[5];
                                                            if (f63 > f64) {
                                                                arrayList4.remove(size);
                                                            } else {
                                                                float f65 = f63 / f64;
                                                                if (f65 < 0.15f) {
                                                                    y = f65 / 0.15f;
                                                                    i5 = size;
                                                                    textPaint3 = textPaint6;
                                                                } else {
                                                                    i5 = size;
                                                                    textPaint3 = textPaint6;
                                                                    y = pl4.y(f65, 0.15f, 0.85f, 1.0f);
                                                                }
                                                                int i12 = (int) fArr[6];
                                                                Paint paint4 = this.L1;
                                                                paint4.setColor(i12);
                                                                paint4.setAlpha((int) (b(y) * 255.0f));
                                                                arrayList2 = arrayList4;
                                                                canvas2.drawCircle((fArr[2] * f63) + fArr[0], (fArr[i4] * f63) + fArr[1], bxb.B(f65, 0.4f, 1.0f, fArr[7]), paint4);
                                                                size = i5 - 1;
                                                                textPaint6 = textPaint3;
                                                                arrayList = arrayList2;
                                                            }
                                                        }
                                                        i5 = size;
                                                        arrayList2 = arrayList4;
                                                        textPaint3 = textPaint6;
                                                        size = i5 - 1;
                                                        textPaint6 = textPaint3;
                                                        arrayList = arrayList2;
                                                    }
                                                    textPaint2 = textPaint6;
                                                    canvas2.restore();
                                                }
                                            } else {
                                                f32 = c;
                                                f33 = max8;
                                                arrayList = arrayList3;
                                            }
                                            i4 = 3;
                                            size = arrayList.size() - 1;
                                            while (size >= 0) {
                                            }
                                            textPaint2 = textPaint6;
                                            canvas2.restore();
                                        }
                                        float M9 = this.I0 > 0.5f ? -getTop() : f60 - cn.M(f7);
                                        int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left, Math.min(rectF4.top, M9) + f9, rectF4.right, rectF4.bottom + f9, (int) (this.E0 * 255.0f));
                                        float f66 = f9;
                                        canvas2.translate(0.0f, f66);
                                        canvas2.save();
                                        canvas2.clipRect(rectF4.left, M9, rectF4.right, Math.max(this.H0, this.K0) + f60 + cn.M(6.0f));
                                        float f67 = f32;
                                        canvas2.translate(f67, f60 - this.I0);
                                        float f68 = this.h1;
                                        if (f68 >= 0.999f || this.s0 == null) {
                                            f22 = f67;
                                            f34 = M9;
                                            rectF = rectF4;
                                            i6 = saveLayerAlpha;
                                            i3 = width;
                                            f24 = f60;
                                            f26 = M5;
                                            textPaint4 = textPaint2;
                                            f35 = 2.0f;
                                            i7 = 0;
                                            f36 = 140.0f;
                                            f27 = 90.0f;
                                            f37 = 1.0f;
                                        } else {
                                            f37 = 1.0f;
                                            float f69 = (1.0f - f68) * (this.m0 ? 0.9f : 0.85f);
                                            tz tzVar = this.R;
                                            TextPaint textPaint7 = this.d;
                                            if (tzVar == null) {
                                                tz tzVar2 = new tz(this, textPaint7.getTextSize());
                                                this.R = tzVar2;
                                                String str2 = this.Q;
                                                if (str2 == null) {
                                                    str2 = this.O;
                                                }
                                                f34 = M9;
                                                i8 = 0;
                                                tzVar2.j(str2, false);
                                            } else {
                                                f34 = M9;
                                                i8 = 0;
                                            }
                                            tz tzVar3 = this.R;
                                            ((io) tzVar3.d).e(tzVar3.b);
                                            if (this.j0 == null || Build.VERSION.SDK_INT < i || !canvas2.isHardwareAccelerated()) {
                                                f22 = f67;
                                                rectF = rectF4;
                                                i6 = saveLayerAlpha;
                                                i3 = width;
                                                f24 = f60;
                                                f26 = M5;
                                                textPaint4 = textPaint2;
                                                f36 = 140.0f;
                                                f27 = 90.0f;
                                                i7 = i8;
                                                textPaint7.setShader(null);
                                                f35 = 2.0f;
                                                this.R.d(canvas, 0.0f, this.t0, this.s0.getHeight() / 2.0f, textPaint7.getTextSize(), (-16777216) | this.n0, null, (int) ((1.0f - this.h1) * (this.m0 ? 0.42f : 0.36f) * 255.0f));
                                                canvas2 = canvas;
                                            } else {
                                                float f70 = -f67;
                                                f22 = f67;
                                                int saveLayer2 = canvas.saveLayer(f70, (this.I0 - f60) - f66, getWidth() - f67, ((this.I0 - f60) - f66) + getHeight(), null);
                                                textPaint7.setShader(null);
                                                i3 = width;
                                                f24 = f60;
                                                f26 = M5;
                                                i6 = saveLayerAlpha;
                                                textPaint4 = textPaint2;
                                                rectF = rectF4;
                                                i7 = 0;
                                                f36 = 140.0f;
                                                f27 = 90.0f;
                                                this.R.d(canvas, 0.0f, this.t0, this.s0.getHeight() / 2.0f, textPaint7.getTextSize(), -1, null, (int) (f69 * 255.0f));
                                                if (this.h0 == null || this.g0 != this.m0) {
                                                    this.g0 = this.m0;
                                                    ColorMatrix colorMatrix = new ColorMatrix();
                                                    colorMatrix.setSaturation(2.2f);
                                                    if (this.m0) {
                                                        f39 = 1.45f;
                                                        f38 = 72.0f;
                                                    } else {
                                                        f38 = -4.0f;
                                                        f39 = 0.5f;
                                                    }
                                                    float[] fArr2 = new float[20];
                                                    fArr2[0] = f39;
                                                    fArr2[1] = 0.0f;
                                                    fArr2[2] = 0.0f;
                                                    fArr2[i4] = 0.0f;
                                                    fArr2[4] = f38;
                                                    fArr2[5] = 0.0f;
                                                    fArr2[6] = f39;
                                                    fArr2[7] = 0.0f;
                                                    fArr2[8] = 0.0f;
                                                    fArr2[9] = f38;
                                                    fArr2[10] = 0.0f;
                                                    fArr2[11] = 0.0f;
                                                    fArr2[12] = f39;
                                                    fArr2[13] = 0.0f;
                                                    fArr2[14] = f38;
                                                    fArr2[15] = 0.0f;
                                                    fArr2[16] = 0.0f;
                                                    fArr2[17] = 0.0f;
                                                    fArr2[18] = 1.0f;
                                                    fArr2[19] = 0.0f;
                                                    colorMatrix.postConcat(new ColorMatrix(fArr2));
                                                    Paint paint5 = new Paint();
                                                    this.h0 = paint5;
                                                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                                    this.h0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                                }
                                                canvas2 = canvas;
                                                int saveLayer3 = canvas2.saveLayer(f70, (this.I0 - f24) - f66, getWidth() - f22, ((this.I0 - f24) - f66) + getHeight(), this.h0);
                                                canvas2.save();
                                                canvas2.translate(f70, (this.I0 - f24) - f66);
                                                float f71 = f7;
                                                canvas2.scale(f71, f71);
                                                RenderNode f72 = oo0.f(this.j0);
                                                RenderNode f73 = oo0.f(this.i0);
                                                if (f73 == null) {
                                                    f73 = new RenderNode("VoiceLiveListen");
                                                    this.i0 = f73;
                                                    f73.setRenderEffect(RenderEffect.createBlurEffect(cn.M(90.0f) * 0.25f, cn.M(24.0f) * 0.25f, Shader.TileMode.CLAMP));
                                                }
                                                f73.setPosition(0, 0, f72.getWidth(), f72.getHeight());
                                                try {
                                                    f73.beginRecording(f72.getWidth(), f72.getHeight()).drawRenderNode(f72);
                                                    f73.endRecording();
                                                    canvas2.drawRenderNode(f73);
                                                    canvas2.restore();
                                                    canvas2.restoreToCount(saveLayer3);
                                                    canvas2.restoreToCount(saveLayer2);
                                                    f35 = 2.0f;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (this.F1) {
                                            float max10 = Math.max(cn.M(f36), this.t0 * 0.45f);
                                            float g3 = bs1.g(max10, f35, this.t0, ((j2 - this.H1) % 1300) / 1300.0f, -max10);
                                            float[] fArr3 = new float[i4];
                                            // fill-array-data instruction
                                            fArr3[0] = 0.0f;
                                            fArr3[1] = 0.5f;
                                            fArr3[2] = 1.0f;
                                            textPaint5 = textPaint4;
                                            textPaint5.setShader(new LinearGradient(g3, 0.0f, g3 + max10, 0.0f, new int[]{this.n0, d7c.q1(f37, d2), this.n0}, fArr3, Shader.TileMode.CLAMP));
                                        } else {
                                            textPaint5 = textPaint4;
                                        }
                                        StaticLayout staticLayout4 = this.r0;
                                        if (staticLayout4 != null) {
                                            staticLayout4.draw(canvas2);
                                        }
                                        if (this.F1) {
                                            textPaint5.setShader(null);
                                        }
                                        if (z7) {
                                            StaticLayout staticLayout5 = this.r0;
                                            int i13 = d2;
                                            float k = k(this.g1, max3, this.f1 ? 1.0f : 0.0f, f6);
                                            this.g1 = k;
                                            if (staticLayout5 != null && k >= 0.01f) {
                                                float lineRight = staticLayout5.getLineRight(staticLayout5.getLineCount() - 1) + cn.M(10.0f);
                                                float lineBaseline = staticLayout5.getLineBaseline(r4) - (textPaint5.getTextSize() * 0.34f);
                                                this.b1 = lineRight;
                                                this.c1 = lineBaseline;
                                                float f74 = this.e1;
                                                float f75 = this.d1;
                                                this.e1 = k(f74, max3, f75, f75 > f74 ? 60.0f : 220.0f);
                                                float O = cn.O(2.2f);
                                                float O2 = cn.O(f35);
                                                float f76 = j2 / 1000.0f;
                                                Paint paint6 = this.x;
                                                paint6.setColor(i13);
                                                paint6.setAlpha((int) (Color.alpha(i13) * this.g1 * 1.0f));
                                                int i14 = i7;
                                                while (i14 < 3) {
                                                    double d = f76 * f35 * 3.141592653589793d;
                                                    double d3 = i14;
                                                    float f77 = f35;
                                                    float f78 = f12;
                                                    float V1 = cn.V1(0.4f, 1.0f, this.g1) * cn.Y1(b((((((((float) Math.sin((1.9d * d3) + (1.6d * d))) * 0.5f) + 0.5f) * 0.55f) + 0.45f) * this.e1) + (((float) Math.sin((d3 * 1.3d) + (0.7d * d))) * 0.1f) + 0.16f), cn.M(2.5f), cn.M(10.5f));
                                                    float f79 = bxb.f(O, O2, i14, this.b1);
                                                    RectF rectF5 = cn.P;
                                                    float f80 = this.c1;
                                                    float f81 = V1 / f77;
                                                    float f82 = O;
                                                    rectF5.set(f79, f80 - f81, f79 + f82, f80 + f81);
                                                    float f83 = f82 / f77;
                                                    canvas2.drawRoundRect(rectF5, f83, f83, paint6);
                                                    i14++;
                                                    f12 = f78;
                                                    O = f82;
                                                    f35 = f77;
                                                }
                                            }
                                        }
                                        f25 = f35;
                                        f23 = f12;
                                        canvas2.restore();
                                        float f84 = this.I0;
                                        if (f84 > 0.5f) {
                                            rectF2 = rectF;
                                            f(canvas2, rectF2.left, f34, rectF2.right, f24 + cn.M(30.0f), false, Math.min(1.0f, f84 / cn.M(40.0f)));
                                        } else {
                                            rectF2 = rectF;
                                        }
                                        if (!this.a1) {
                                            float f85 = f33 - this.I0;
                                            if (f85 > 0.5f) {
                                                canvas2 = canvas;
                                                f(canvas2, rectF2.left, (f24 + this.H0) - cn.M(28.0f), rectF2.right, f24 + this.H0 + cn.M(6.0f), true, Math.min(1.0f, f85 / cn.M(28.0f)));
                                                canvas2.restoreToCount(i6);
                                            }
                                        }
                                        canvas2 = canvas;
                                        canvas2.restoreToCount(i6);
                                    }
                                    min = Math.min(f24 + this.H0 + M4, f23);
                                    z3 = true;
                                    if (min >= f23 - cn.M(1.0f)) {
                                        this.R0 = true;
                                    }
                                    float f86 = this.R0 ? f23 : min;
                                    if (this.J1 == null && j2 - this.I1 >= 600) {
                                        z3 = false;
                                    }
                                    f28 = this.P0;
                                    if (f28 >= 0.0f || this.G0 || !z3) {
                                        f29 = f27;
                                    } else {
                                        f29 = f27;
                                        f86 = k(f28, max3, f86, f29);
                                    }
                                    this.P0 = f86;
                                    this.Q0 = false;
                                    float f87 = max3;
                                    h(f86, M3, f87, i3, canvas2, z7);
                                    float M10 = f22 - cn.M(f25);
                                    float max11 = Math.max(f26, (f24 - cn.M(12.0f)) - cn.M(36.0f));
                                    this.U = k(this.U, f87, this.T != null ? 1.0f : 0.0f, f29);
                                    str = this.T;
                                    if (str == null) {
                                        str = this.S;
                                    }
                                    float measureText = this.e.measureText(str);
                                    f30 = this.V;
                                    if (f30 > 0.0f) {
                                        measureText = k(f30, f87, measureText, 110.0f);
                                    }
                                    this.V = measureText;
                                    float M11 = cn.M(36.0f);
                                    float M12 = cn.M(10.0f) + M10 + cn.M(20.0f) + cn.M(6.0f) + this.V + cn.M(12.0f);
                                    float f88 = M11 + max11;
                                    RectF rectF6 = this.W;
                                    rectF6.set(M10, max11, cn.M(1.0f) + M12 + cn.M(8.0f) + cn.M(20.0f) + cn.M(9.0f), f88);
                                    this.a0.set(M10, max11, M12, f88);
                                    this.b0.set(M12, max11, rectF6.right, f88);
                                    f31 = this.E0;
                                    if (f31 <= 0.001f) {
                                        x9dVar = this;
                                    } else {
                                        int i15 = this.m0 ? -1 : this.n0;
                                        iu3.b(canvas, this.f0, M10, max11 - cn.M(8.0f), i15, this.m0, f31);
                                        Canvas canvas3 = canvas;
                                        float[] fArr4 = this.s1;
                                        float max12 = Math.max(fArr4[4], fArr4[5]);
                                        canvas3.save();
                                        canvas3.translate(0.0f, (1.0f - this.E0) * (-cn.M(6.0f)));
                                        if (this.e0) {
                                            j(canvas3, rectF6, i15, f31);
                                            x9dVar = this;
                                        } else {
                                            float f89 = 1.0f - (0.04f * max12);
                                            canvas3.scale(f89, f89, rectF6.centerX(), rectF6.centerY());
                                            float f90 = this.Z1;
                                            float f91 = this.p1;
                                            RectF rectF7 = this.P1;
                                            RectF rectF8 = this.k1;
                                            rectF7.set(rectF8);
                                            this.Z1 = 1.0f;
                                            this.p1 = 0.0f;
                                            rectF8.set(rectF6);
                                            x9dVar = this;
                                            x9dVar.g(max12, f31, f89, canvas3, rectF6);
                                            canvas3 = canvas3;
                                            x9dVar.Z1 = f90;
                                            x9dVar.p1 = f91;
                                            rectF8.set(rectF7);
                                            x9dVar.j(canvas3, rectF6, i15, f31);
                                        }
                                        canvas3.restore();
                                    }
                                    x9dVar.G0 = false;
                                    x9dVar.invalidate();
                                }
                            }
                            f21 = 0.0f;
                            if (this.I0 >= max8 - cn.M(6.0f)) {
                                this.a1 = true;
                                this.J0 = f21;
                            }
                            this.I0 = Math.max(f21, Math.min(max9, this.I0));
                            float c32 = (width - (c(width) * f55)) + c + cn.M(12.0f);
                            float M72 = this.H0 + f60 + cn.M(8.0f);
                            RectF rectF42 = this.j1;
                            rectF42.set(c - cn.M(12.0f), f60 - cn.M(8.0f), c32, M72);
                            if (this.E0 > 0.001f) {
                            }
                            f22 = c;
                            f23 = f12;
                            f24 = f60;
                            f25 = f55;
                            f26 = M5;
                            f27 = 90.0f;
                            i3 = width;
                            min = Math.min(f24 + this.H0 + M4, f23);
                            z3 = true;
                            if (min >= f23 - cn.M(1.0f)) {
                            }
                            if (this.R0) {
                            }
                            if (this.J1 == null) {
                                z3 = false;
                            }
                            f28 = this.P0;
                            if (f28 >= 0.0f) {
                            }
                            f29 = f27;
                            this.P0 = f86;
                            this.Q0 = false;
                            float f872 = max3;
                            h(f86, M3, f872, i3, canvas2, z7);
                            float M102 = f22 - cn.M(f25);
                            float max112 = Math.max(f26, (f24 - cn.M(12.0f)) - cn.M(36.0f));
                            this.U = k(this.U, f872, this.T != null ? 1.0f : 0.0f, f29);
                            str = this.T;
                            if (str == null) {
                            }
                            float measureText2 = this.e.measureText(str);
                            f30 = this.V;
                            if (f30 > 0.0f) {
                            }
                            this.V = measureText2;
                            float M112 = cn.M(36.0f);
                            float M122 = cn.M(10.0f) + M102 + cn.M(20.0f) + cn.M(6.0f) + this.V + cn.M(12.0f);
                            float f882 = M112 + max112;
                            RectF rectF62 = this.W;
                            rectF62.set(M102, max112, cn.M(1.0f) + M122 + cn.M(8.0f) + cn.M(20.0f) + cn.M(9.0f), f882);
                            this.a0.set(M102, max112, M122, f882);
                            this.b0.set(M122, max112, rectF62.right, f882);
                            f31 = this.E0;
                            if (f31 <= 0.001f) {
                            }
                            x9dVar.G0 = false;
                            x9dVar.invalidate();
                        }
                        f21 = 0.0f;
                        this.I0 = Math.max(f21, Math.min(max9, this.I0));
                        float c322 = (width - (c(width) * f55)) + c + cn.M(12.0f);
                        float M722 = this.H0 + f60 + cn.M(8.0f);
                        RectF rectF422 = this.j1;
                        rectF422.set(c - cn.M(12.0f), f60 - cn.M(8.0f), c322, M722);
                        if (this.E0 > 0.001f) {
                        }
                        f22 = c;
                        f23 = f12;
                        f24 = f60;
                        f25 = f55;
                        f26 = M5;
                        f27 = 90.0f;
                        i3 = width;
                        min = Math.min(f24 + this.H0 + M4, f23);
                        z3 = true;
                        if (min >= f23 - cn.M(1.0f)) {
                        }
                        if (this.R0) {
                        }
                        if (this.J1 == null) {
                        }
                        f28 = this.P0;
                        if (f28 >= 0.0f) {
                        }
                        f29 = f27;
                        this.P0 = f86;
                        this.Q0 = false;
                        float f8722 = max3;
                        h(f86, M3, f8722, i3, canvas2, z7);
                        float M1022 = f22 - cn.M(f25);
                        float max1122 = Math.max(f26, (f24 - cn.M(12.0f)) - cn.M(36.0f));
                        this.U = k(this.U, f8722, this.T != null ? 1.0f : 0.0f, f29);
                        str = this.T;
                        if (str == null) {
                        }
                        float measureText22 = this.e.measureText(str);
                        f30 = this.V;
                        if (f30 > 0.0f) {
                        }
                        this.V = measureText22;
                        float M1122 = cn.M(36.0f);
                        float M1222 = cn.M(10.0f) + M1022 + cn.M(20.0f) + cn.M(6.0f) + this.V + cn.M(12.0f);
                        float f8822 = M1122 + max1122;
                        RectF rectF622 = this.W;
                        rectF622.set(M1022, max1122, cn.M(1.0f) + M1222 + cn.M(8.0f) + cn.M(20.0f) + cn.M(9.0f), f8822);
                        this.a0.set(M1022, max1122, M1222, f8822);
                        this.b0.set(M1222, max1122, rectF622.right, f8822);
                        f31 = this.E0;
                        if (f31 <= 0.001f) {
                        }
                        x9dVar.G0 = false;
                        x9dVar.invalidate();
                    }
                }
                f16 = height4;
                f17 = max7;
                if (this.R0) {
                }
                f19 = this.M0;
                if (f19 >= 0.0f) {
                }
                this.M0 = z2;
                if (!this.G0) {
                    f40 = this.N0;
                    if (f40 >= 0.0f) {
                    }
                }
                float f602 = z2;
                this.N0 = f602;
                max = Math.max(this.K0, Math.min(f18, Math.max(cn.M(64.0f), min3 - this.M0)));
                this.K0 = max;
                if (this.G0) {
                }
                this.H0 = max;
                f20 = max;
                float max82 = Math.max(0.0f, f18 - f20);
                textSize = textPaint.getTextSize() * 1.35f;
                max2 = Math.max(0.0f, f18 - max);
                TextPaint textPaint62 = textPaint;
                if (j2 - this.X0 < 900) {
                }
                if (this.a1) {
                    max2 = bxb.y(max2, textSize, this.L0, max2);
                }
                this.L0 = max2;
                float max92 = Math.max(max82, max2);
                if (this.a1) {
                }
                f21 = 0.0f;
                this.I0 = Math.max(f21, Math.min(max92, this.I0));
                float c3222 = (width - (c(width) * f55)) + c + cn.M(12.0f);
                float M7222 = this.H0 + f602 + cn.M(8.0f);
                RectF rectF4222 = this.j1;
                rectF4222.set(c - cn.M(12.0f), f602 - cn.M(8.0f), c3222, M7222);
                if (this.E0 > 0.001f) {
                }
                f22 = c;
                f23 = f12;
                f24 = f602;
                f25 = f55;
                f26 = M5;
                f27 = 90.0f;
                i3 = width;
                min = Math.min(f24 + this.H0 + M4, f23);
                z3 = true;
                if (min >= f23 - cn.M(1.0f)) {
                }
                if (this.R0) {
                }
                if (this.J1 == null) {
                }
                f28 = this.P0;
                if (f28 >= 0.0f) {
                }
                f29 = f27;
                this.P0 = f86;
                this.Q0 = false;
                float f87222 = max3;
                h(f86, M3, f87222, i3, canvas2, z7);
                float M10222 = f22 - cn.M(f25);
                float max11222 = Math.max(f26, (f24 - cn.M(12.0f)) - cn.M(36.0f));
                this.U = k(this.U, f87222, this.T != null ? 1.0f : 0.0f, f29);
                str = this.T;
                if (str == null) {
                }
                float measureText222 = this.e.measureText(str);
                f30 = this.V;
                if (f30 > 0.0f) {
                }
                this.V = measureText222;
                float M11222 = cn.M(36.0f);
                float M12222 = cn.M(10.0f) + M10222 + cn.M(20.0f) + cn.M(6.0f) + this.V + cn.M(12.0f);
                float f88222 = M11222 + max11222;
                RectF rectF6222 = this.W;
                rectF6222.set(M10222, max11222, cn.M(1.0f) + M12222 + cn.M(8.0f) + cn.M(20.0f) + cn.M(9.0f), f88222);
                this.a0.set(M10222, max11222, M12222, f88222);
                this.b0.set(M12222, max11222, rectF6222.right, f88222);
                f31 = this.E0;
                if (f31 <= 0.001f) {
                }
                x9dVar.G0 = false;
                x9dVar.invalidate();
            }
        }
        f12 = f57;
        this.W0 = f12;
        float min32 = Math.min(f56, f12 - M4);
        f13 = this.T0;
        textPaint = this.c;
        if (f13 <= f11) {
            StaticLayout a4 = a("A\nA", textPaint);
            StaticLayout a32 = a("A", textPaint);
            this.T0 = a4.getLineTop(i2) - a4.getLineTop(0);
            this.U0 = a32.getHeight();
        }
        f14 = this.T0;
        if (f14 <= 0.0f) {
        }
        f15 = this.U0;
        if (f15 <= 0.0f) {
        }
        if (f14 > 0.0f) {
        }
        f16 = height4;
        f17 = max7;
        if (this.R0) {
        }
        f19 = this.M0;
        if (f19 >= 0.0f) {
        }
        this.M0 = z2;
        if (!this.G0) {
        }
        float f6022 = z2;
        this.N0 = f6022;
        max = Math.max(this.K0, Math.min(f18, Math.max(cn.M(64.0f), min32 - this.M0)));
        this.K0 = max;
        if (this.G0) {
        }
        this.H0 = max;
        f20 = max;
        float max822 = Math.max(0.0f, f18 - f20);
        textSize = textPaint.getTextSize() * 1.35f;
        max2 = Math.max(0.0f, f18 - max);
        TextPaint textPaint622 = textPaint;
        if (j2 - this.X0 < 900) {
        }
        if (this.a1) {
        }
        this.L0 = max2;
        float max922 = Math.max(max822, max2);
        if (this.a1) {
        }
        f21 = 0.0f;
        this.I0 = Math.max(f21, Math.min(max922, this.I0));
        float c32222 = (width - (c(width) * f55)) + c + cn.M(12.0f);
        float M72222 = this.H0 + f6022 + cn.M(8.0f);
        RectF rectF42222 = this.j1;
        rectF42222.set(c - cn.M(12.0f), f6022 - cn.M(8.0f), c32222, M72222);
        if (this.E0 > 0.001f) {
        }
        f22 = c;
        f23 = f12;
        f24 = f6022;
        f25 = f55;
        f26 = M5;
        f27 = 90.0f;
        i3 = width;
        min = Math.min(f24 + this.H0 + M4, f23);
        z3 = true;
        if (min >= f23 - cn.M(1.0f)) {
        }
        if (this.R0) {
        }
        if (this.J1 == null) {
        }
        f28 = this.P0;
        if (f28 >= 0.0f) {
        }
        f29 = f27;
        this.P0 = f86;
        this.Q0 = false;
        float f872222 = max3;
        h(f86, M3, f872222, i3, canvas2, z7);
        float M102222 = f22 - cn.M(f25);
        float max112222 = Math.max(f26, (f24 - cn.M(12.0f)) - cn.M(36.0f));
        this.U = k(this.U, f872222, this.T != null ? 1.0f : 0.0f, f29);
        str = this.T;
        if (str == null) {
        }
        float measureText2222 = this.e.measureText(str);
        f30 = this.V;
        if (f30 > 0.0f) {
        }
        this.V = measureText2222;
        float M112222 = cn.M(36.0f);
        float M122222 = cn.M(10.0f) + M102222 + cn.M(20.0f) + cn.M(6.0f) + this.V + cn.M(12.0f);
        float f882222 = M112222 + max112222;
        RectF rectF62222 = this.W;
        rectF62222.set(M102222, max112222, cn.M(1.0f) + M122222 + cn.M(8.0f) + cn.M(20.0f) + cn.M(9.0f), f882222);
        this.a0.set(M102222, max112222, M122222, f882222);
        this.b0.set(M122222, max112222, rectF62222.right, f882222);
        f31 = this.E0;
        if (f31 <= 0.001f) {
        }
        x9dVar.G0 = false;
        x9dVar.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - cn.M(28.0f));
        if (c != this.t0 && c > 0) {
            this.t0 = c;
            this.U0 = 0.0f;
            this.T0 = 0.0f;
            this.s0 = a(this.P, this.d);
            q();
        }
        this.i1 = -1;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            StringBuilder sb = new StringBuilder("VoiceLive: overlay bounds top=");
            sb.append(getTop());
            sb.append(" h=");
            sb.append(i2);
            sb.append(" parent h=");
            sb.append(view.getHeight());
            hd9.r((getTop() == 0 && i2 == view.getHeight()) ? " (full-screen ok)" : "  ← NOT full-screen: a strip stays unblurred", sb);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.v0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.w1 = x;
            this.y1 = y;
            this.x1 = y;
            this.A1 = false;
            boolean isEmpty = this.q0.trim().isEmpty();
            int o = o(x, y);
            this.r1 = o;
            if (o < 0) {
                int n = isEmpty ? -1 : n(x, y);
                this.r1 = n;
                o = n;
            }
            if (o < 0 && this.j1.contains(x, y)) {
                z = true;
            }
            this.z1 = z;
            if (z) {
                VelocityTracker velocityTracker2 = this.B1;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.B1 = velocityTracker2;
                }
                velocityTracker2.clear();
                this.B1.addMovement(motionEvent);
                this.J0 = 0.0f;
            }
            invalidate();
            return true;
        }
        byte b = 3;
        if (actionMasked == 1) {
            int i = this.r1;
            this.r1 = -1;
            if (i >= 0) {
                int o2 = o(x, y);
                if (o2 < 0) {
                    o2 = n(x, y);
                }
                if (o2 == i) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    post(new twc(this, i, b));
                }
            }
            if (this.z1 && this.A1 && (velocityTracker = this.B1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.B1.computeCurrentVelocity(1);
                this.J0 = -this.B1.getYVelocity();
            }
            this.A1 = false;
            this.z1 = false;
            invalidate();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.r1 = -1;
            this.A1 = false;
            this.z1 = false;
            invalidate();
            return true;
        }
        int i2 = this.r1;
        int i3 = this.C1;
        if (i2 >= 0) {
            int o3 = o(x, y);
            if (o3 < 0) {
                o3 = n(x, y);
            }
            if (o3 != this.r1 && Math.hypot(x - this.w1, y - this.x1) > i3) {
                this.r1 = -1;
            }
        }
        if (this.z1) {
            this.B1.addMovement(motionEvent);
            if (!this.A1 && Math.abs(y - this.x1) > i3) {
                this.A1 = true;
                this.a1 = false;
                this.y1 = y;
            }
            if (this.A1) {
                this.I0 -= y - this.y1;
                this.y1 = y;
            }
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.t0 <= 0) {
            return;
        }
        if (this.q0.isEmpty()) {
            this.r0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.q0);
        ArrayList arrayList = this.u0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w9d w9dVar = (w9d) obj;
            int i2 = w9dVar.b;
            if (i2 > w9dVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new zu3(w9dVar, (byte) 2), w9dVar.a, w9dVar.b, 65569);
            }
        }
        int i3 = this.E1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new g9d((byte) 1), this.E1, spannableString.length(), 33);
        }
        this.r0 = a(spannableString, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.r0;
        this.J1 = staticLayout;
        this.I1 = uptimeMillis;
        int i = 1;
        if (this.V0) {
            this.S0 = true;
        }
        float f = this.N0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.O0 = f - this.I0;
        this.N0 = -1.0f;
        this.M0 = -1.0f;
        this.K0 = 0.0f;
        this.L0 = 0.0f;
        this.a1 = true;
        this.J0 = 0.0f;
        this.Q0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = d2;
            float f3 = 0.45f;
            float f4 = 0.5f;
            int[] iArr = {i2, mr2.f(0.45f, i2, -1), mr2.f(0.5f, d2, -10493697), -1};
            int i3 = 0;
            while (i3 < this.J1.getLineCount()) {
                float lineLeft = this.J1.getLineLeft(i3);
                float lineRight = this.J1.getLineRight(i3);
                float lineTop = this.J1.getLineTop(i3);
                float lineBottom = this.J1.getLineBottom(i3);
                float f5 = lineRight - lineLeft;
                float f6 = f3;
                float f7 = f4;
                int min = (int) Math.min(140.0f, f5 / cn.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float f8 = k09.f(random, f5, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = y50.B(f8, Math.max(i, this.t0), 520.0f, uptimeMillis);
                    float nextFloat2 = ((random.nextFloat() - f7) * cn.M(36.0f)) / 1000.0f;
                    long j = uptimeMillis;
                    float f9 = (-((random.nextFloat() * cn.M(34.0f)) + cn.M(10.0f))) / 1000.0f;
                    float f10 = k09.f(random, 380.0f, 480.0f);
                    float f11 = iArr[random.nextInt(4)];
                    float e = bs1.e(0.75f, random.nextFloat(), cn.O(f6));
                    float[] fArr = new float[8];
                    fArr[0] = f8;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = nextFloat2;
                    fArr[3] = f9;
                    fArr[4] = B;
                    fArr[5] = f10;
                    fArr[6] = f11;
                    fArr[7] = e;
                    this.K1.add(fArr);
                    i4++;
                    i = i5;
                    uptimeMillis = j;
                    random = random;
                }
                i3++;
                f4 = f7;
                f3 = f6;
            }
        }
        long j2 = uptimeMillis;
        this.q0 = "";
        ArrayList arrayList = this.u0;
        arrayList.clear();
        this.G1 = i;
        setText(str);
        this.G1 = false;
        if (this.r0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                w9d w9dVar = (w9d) obj;
                if (w9dVar.a < this.q0.length()) {
                    w9dVar.c = j2 + ((long) (b((this.r0.getPrimaryHorizontal(Math.max(w9dVar.a, Math.min(w9dVar.b, this.q0.length()) - 1)) + cn.M(60.0f)) / jz6.d(120.0f, this.t0, 1)) * 520.0f)) + 60;
                    w9dVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.j0) != null) {
            oo0.f(obj).discardDisplayList();
        }
        this.j0 = null;
        this.k0 = -1.0f;
    }

    public void setAccent(int i) {
        this.o0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.F1 == z) {
            return;
        }
        this.F1 = z;
        this.H1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.f0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.W1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.V1 = z;
        if (!z) {
            this.W1 = 0.0f;
            if (this.V0) {
                this.D1 = null;
            }
            String str = this.D1;
            if (str != null) {
                this.D1 = null;
                setText(str);
            }
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.T = charSequence2;
        if (this.E0 < 0.01f) {
            this.U = charSequence2 != null ? 1.0f : 0.0f;
            this.V = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.e0 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.d1 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.f1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.Q)) {
            return;
        }
        this.Q = str;
        if (str == null) {
            str = this.O;
        }
        tz tzVar = this.R;
        if (tzVar == null) {
            tz tzVar2 = new tz(this, this.d.getTextSize());
            this.R = tzVar2;
            tzVar2.j(str, false);
        } else {
            tzVar.j(str, true);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.V0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.N;
        if (drawable2 instanceof rn) {
            ((rn) drawable2).o(this);
        }
        this.N = drawable;
        if (drawable instanceof rn) {
            ((rn) drawable).b(this);
        }
        invalidate();
    }

    public void setStyleLabel(String str) {
        invalidate();
    }

    public void setText(String str) {
        t(-1, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i, String str) {
        boolean z;
        long min;
        String str2;
        ArrayList arrayList;
        int i2;
        int i3 = i;
        String str3 = str == null ? "" : str;
        if (i3 < 0 || i3 >= str3.length()) {
            i3 = -1;
        }
        if (i3 != this.E1) {
            this.E1 = i3;
            if (str3.equals(this.q0) && !this.V1) {
                q();
                invalidate();
            }
        }
        if (this.V1) {
            this.D1 = str3;
            return;
        }
        if (str3.equals(this.q0)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str4 = this.q0;
        int min2 = Math.min(str4.length(), str3.length());
        int i4 = 0;
        while (i4 < min2 && str4.charAt(i4) == str3.charAt(i4)) {
            i4++;
        }
        ArrayList arrayList2 = this.u0;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            w9d w9dVar = (w9d) arrayList2.get(size);
            if (w9dVar.a >= i4 || uptimeMillis - w9dVar.c > 1950) {
                arrayList2.remove(size);
            } else if (w9dVar.b > i4) {
                w9dVar.b = i4;
            }
        }
        int i5 = 0;
        boolean z2 = false;
        while (i4 < str3.length()) {
            int i6 = i4;
            while (i6 < str3.length() && Character.isWhitespace(str3.charAt(i6))) {
                i6++;
            }
            while (i6 < str3.length() && !Character.isWhitespace(str3.charAt(i6))) {
                i6++;
            }
            w9d w9dVar2 = new w9d();
            w9dVar2.a = i4;
            w9dVar2.b = i6;
            if (this.G1) {
                z = z2;
                min = (i5 * 28) + 200 + uptimeMillis;
            } else {
                z = z2;
                min = (Math.min(i5, 5) * 45) + uptimeMillis;
            }
            w9dVar2.c = min;
            w9dVar2.d = 0.0f;
            if (this.G1 || i4 >= str4.length()) {
                str2 = str4;
                arrayList = arrayList3;
                z2 = z;
            } else {
                w9dVar2.d = 1.0f;
                if (!z) {
                    int i7 = i4;
                    while (i7 < str4.length() && Character.isWhitespace(str4.charAt(i7))) {
                        i7++;
                    }
                    while (i7 < str4.length() && !Character.isWhitespace(str4.charAt(i7))) {
                        i7++;
                    }
                    if (!p(str4.substring(i4, i7)).equals(p(str3.substring(i4, i6)))) {
                        z2 = true;
                        if (z2) {
                            long j = uptimeMillis - 2000;
                            int size2 = arrayList3.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    str2 = str4;
                                    arrayList = arrayList3;
                                    break;
                                }
                                Object obj = arrayList3.get(i8);
                                int i9 = i8 + 1;
                                str2 = str4;
                                w9d w9dVar3 = (w9d) obj;
                                arrayList = arrayList3;
                                int i10 = w9dVar3.a;
                                if (i10 <= i4) {
                                    i2 = i9;
                                    if (i4 < Math.max(w9dVar3.b, i10 + 1)) {
                                        j = w9dVar3.c;
                                        break;
                                    }
                                } else {
                                    i2 = i9;
                                }
                                arrayList3 = arrayList;
                                str4 = str2;
                                i8 = i2;
                            }
                            w9dVar2.c = j;
                        } else {
                            str2 = str4;
                            arrayList = arrayList3;
                            w9dVar2.c = uptimeMillis;
                        }
                    }
                }
                z2 = z;
                if (z2) {
                }
            }
            arrayList2.add(w9dVar2);
            i5++;
            i4 = i6;
            arrayList3 = arrayList;
            str4 = str2;
        }
        this.q0 = str3;
        this.X0 = uptimeMillis;
        q();
        invalidate();
    }
}
