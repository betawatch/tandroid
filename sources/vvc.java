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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vvc extends View {
    public static int a2;
    public static int b2;
    public static float c2;
    public static long e2;
    public float A0;
    public String A1;
    public float B0;
    public int B1;
    public float C0;
    public boolean C1;
    public boolean D0;
    public boolean D1;
    public final LinearGradient E;
    public float E0;
    public long E1;
    public final Matrix F;
    public float F0;
    public long F1;
    public final Drawable G;
    public float G0;
    public StaticLayout G1;
    public final Drawable H;
    public float H0;
    public final ArrayList H1;
    public final String I;
    public float I0;
    public final Paint I1;
    public final String J;
    public float J0;
    public final Paint J1;
    public Drawable K;
    public float K0;
    private final Path K1;
    public final String L;
    public float L0;
    public final Paint L1;
    public final String M;
    public float M0;
    public final RectF M1;
    public String N;
    public boolean N0;
    public final Paint N1;
    public jy O;
    public boolean O0;
    private final Path O1;
    public final String P;
    public boolean P0;
    public final Paint P1;
    public String Q;
    public float Q0;
    public final Paint Q1;
    public float R;
    public float R0;
    public float R1;
    public float S;
    public boolean S0;
    public boolean S1;
    public final RectF T;
    public float T0;
    public float T1;
    public final RectF U;
    public long U0;
    public Paint U1;
    public final RectF V;
    public long V0;
    public Paint V1;
    public Drawable W;
    public float W0;
    public float W1;
    public boolean X0;
    public float Y0;
    public float Z0;
    public final svc a;
    public Drawable a0;
    public float a1;
    public final nvb b;
    public boolean b0;
    public float b1;
    public final TextPaint c;
    public String[] c0;
    public boolean c1;
    public final TextPaint d;
    public boolean d0;
    public float d1;
    public final TextPaint e;
    public Paint e0;
    public float e1;
    public final Paint f;
    public Object f0;
    public int f1;
    public Object g0;
    public final RectF g1;
    public final Paint h;
    public float h0;
    public final RectF h1;
    public long i0;
    public final RectF i1;
    public boolean j0;
    public final RectF j1;
    public int k0;
    public final RectF k1;
    public int l0;
    public final RectF l1;
    public boolean m0;
    public float m1;
    public final Paint n;
    public String n0;
    public float n1;
    public StaticLayout o0;
    public int o1;
    public StaticLayout p0;
    public final float[] p1;
    public int q0;
    public final RectF q1;
    public int r;
    public final ArrayList r0;
    public float r1;
    public final Paint s;
    public boolean s0;
    public Drawable s1;
    public boolean t0;
    public float t1;
    public long u0;
    public float u1;
    public long v0;
    public float v1;
    public final Paint w;
    public long w0;
    public boolean w1;
    public final Paint x;
    public float x0;
    public boolean x1;
    public final Paint y;
    public float y0;
    public VelocityTracker y1;
    public float z0;
    public final int z1;
    public static final n63 X1 = new n63(0.4d, 0.0d, 0.2d, 1.0d);
    public static final n63 Y1 = n63.h;
    public static final n63 Z1 = new n63(0.4d, 0.0d, 1.0d, 1.0d);
    public static final OvershootInterpolator d2 = new OvershootInterpolator(1.3f);

    static {
        new n63(0.3d, 0.0d, 0.1d, 1.0d);
    }

    public vvc(Context context, nvb nvbVar, svc svcVar) {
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
        this.E = linearGradient;
        this.F = new Matrix();
        String M0 = fg6.M0(2131744912, null);
        this.L = M0;
        this.M = M0;
        this.P = fg6.M0(2131744931, null);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.h0 = -1.0f;
        this.l0 = -12939291;
        this.n0 = "";
        this.r0 = new ArrayList();
        this.D0 = true;
        this.J0 = -1.0f;
        this.K0 = -1.0f;
        this.M0 = -1.0f;
        this.T0 = -1.0f;
        this.X0 = true;
        this.c1 = true;
        this.d1 = 1.0f;
        this.f1 = -1;
        this.g1 = new RectF();
        this.h1 = new RectF();
        this.i1 = new RectF();
        this.j1 = new RectF();
        this.k1 = new RectF();
        this.l1 = new RectF();
        this.n1 = 1.0f;
        this.o1 = -1;
        this.p1 = new float[6];
        this.q1 = new RectF();
        this.B1 = -1;
        this.H1 = new ArrayList();
        this.I1 = new Paint(1);
        this.J1 = new Paint();
        this.K1 = new Path();
        this.L1 = new Paint(1);
        this.M1 = new RectF();
        this.N1 = new Paint(1);
        new Paint(1);
        this.O1 = new Path();
        this.P1 = new Paint(1);
        this.Q1 = new Paint(1);
        this.W1 = 1.0f;
        this.b = nvbVar;
        this.a = svcVar;
        this.z1 = ViewConfiguration.get(context).getScaledTouchSlop();
        textPaint.setTextSize(ul.M(21.0f));
        textPaint2.setTextSize(ul.M(21.0f));
        to9.p(textPaint3, ul.M(14.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.O(0.66f));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.G = context.getResources().getDrawable(R.drawable.msg_edit).mutate();
        this.H = f10.e(context, R.drawable.send_plane_24);
        this.I = fg6.M0(2131751293, null);
        this.J = fg6.M0(2131744883, null);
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
        return Math.max(ul.M(28.0f), (i - ul.M(560.0f)) / 2.0f);
    }

    public static float k(float f, float f2, float f3, float f4) {
        return xg4.A(1.0f, (float) Math.exp((-f2) / f4), f3 - f, f);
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
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, this.q0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(ul.M(4.0f), 1.0f).setIncludePad(false).build();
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
                        if4.g(th, true);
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
        i(canvas, this.I, rectF.left + ul.M(14.0f), rectF.centerY(), i, f);
        float centerY = rectF.centerY();
        float M = rectF.right - (ul.M(10.0f) + (ul.M(14.0f) + (ul.M(8.0f) + ul.M(1.0f))));
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M, centerY - ul.M(9.0f), ul.O(1.0f) + M, centerY + ul.M(9.0f), paint);
        if (this.K1.isEmpty()) {
            this.K1.moveTo(-ul.O(3.8f), ul.O(3.8f));
            this.K1.lineTo(0.0f, 0.0f);
            this.K1.lineTo(ul.O(3.8f), ul.O(3.8f));
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.L1;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ul.O(1.75f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(i);
        float f2 = f * 255.0f;
        int i2 = (int) f2;
        paint2.setAlpha(i2);
        float M2 = M + ul.M(1.0f) + ul.M(8.0f) + ul.M(7.0f);
        if (this.C1) {
            float M3 = ul.M(6.5f);
            Paint paint3 = this.Q1;
            paint3.setStyle(style);
            paint3.setStrokeWidth(ul.O(1.75f));
            paint3.setStrokeCap(cap);
            paint3.setColor(i);
            paint3.setAlpha((int) (f2 * 0.9f));
            RectF rectF2 = ul.P;
            rectF2.set(M2 - M3, centerY - M3, M2 + M3, centerY + M3);
            canvas.drawArc(rectF2, ((SystemClock.uptimeMillis() % 900) / 900.0f) * 360.0f, 270.0f, false, paint3);
            return;
        }
        if (this.K == null) {
            canvas.save();
            canvas.translate(M2, (centerY - ul.O(1.9f)) - ul.O(0.4f));
            canvas.drawPath(this.K1, paint2);
            canvas.restore();
            return;
        }
        int M4 = ul.M(20.0f);
        Drawable drawable = this.K;
        float f3 = M4 / 2.0f;
        drawable.setBounds((int) (M2 - f3), (int) (centerY - f3), (int) (M2 + f3), (int) (centerY + f3));
        this.K.setAlpha(i2);
        this.K.draw(canvas);
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z, float f5) {
        Matrix matrix = this.F;
        matrix.reset();
        if (z) {
            matrix.setScale(1.0f, -(f4 - f2));
            matrix.postTranslate(0.0f, f4);
        } else {
            matrix.setScale(1.0f, f4 - f2);
            matrix.postTranslate(0.0f, f2);
        }
        this.E.setLocalMatrix(matrix);
        Paint paint = this.y;
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void g(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        canvas.save();
        float height = rectF.height() / 2.0f;
        boolean z = this.j0;
        RectF rectF2 = this.h1;
        Paint paint = this.N1;
        Paint paint2 = this.n;
        if (z) {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.U1 == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.7f);
                    colorMatrix.postConcat(new ColorMatrix(new float[]{0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.95f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint3 = new Paint();
                    this.U1 = paint3;
                    paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
                this.U1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f4 = 1.0f / f3;
                canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
                float f5 = 1.0f / this.W1;
                canvas.scale(f5, f5, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.U1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(un0.f(this.g0));
                canvas.restoreToCount(saveLayer);
                canvas.restore();
            }
            paint2.setColor(svb.r1(f2 * 0.55f, -14276047));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setShader(null);
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            paint.setStrokeWidth(ul.O(0.66f));
            paint.setColor(svb.r1(0.12f * f2, -1));
            RectF rectF3 = ul.P;
            rectF3.set(rectF);
            rectF3.inset(ul.O(0.33f), ul.O(0.33f));
            canvas.drawRoundRect(rectF3, height, height, paint);
            Paint paint4 = this.P1;
            paint4.setStyle(style);
            paint4.setStrokeWidth(ul.O(1.0f));
            int r1 = svb.r1(0.19f * f2, -16777216);
            int i = 16777215 & r1;
            paint4.setShader(new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, new int[]{r1, i, i, r1}, new float[]{0.0f, Math.min(0.45f, (height / rectF.width()) * 1.1f), Math.max(0.55f, 1.0f - ((height / rectF.width()) * 1.1f)), 1.0f}, Shader.TileMode.CLAMP));
            rectF3.set(rectF);
            rectF3.inset(-ul.O(0.5f), -ul.O(0.5f));
            canvas.drawRoundRect(rectF3, ul.O(0.5f) + height, ul.O(0.5f) + height, paint4);
        } else {
            paint2.clearShadowLayer();
            if (this.g0 != null && Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated()) {
                if (this.V1 == null) {
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setSaturation(1.3f);
                    colorMatrix2.postConcat(new ColorMatrix(new float[]{1.04f, 0.0f, 0.0f, 0.0f, 14.0f, 0.0f, 1.04f, 0.0f, 0.0f, 14.0f, 0.0f, 0.0f, 1.04f, 0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                    Paint paint5 = new Paint();
                    this.V1 = paint5;
                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                this.V1.setAlpha((int) (255.0f * f2));
                canvas.save();
                this.O1.rewind();
                this.O1.addRoundRect(rectF, height, height, Path.Direction.CW);
                canvas.clipPath(this.O1);
                float f6 = 1.0f / f3;
                canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
                float f7 = 1.0f / this.W1;
                canvas.scale(f7, f7, rectF2.left, rectF2.centerY());
                canvas.translate(0.0f, -this.m1);
                int saveLayer2 = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.V1);
                canvas.scale(4.0f, 4.0f);
                canvas.drawRenderNode(un0.f(this.g0));
                canvas.restoreToCount(saveLayer2);
                canvas.restore();
            }
            paint2.setColor(svb.r1(0.62f * f2, -1));
            canvas.drawRoundRect(rectF, height, height, paint2);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.O(1.0f));
            paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, new int[]{svb.r1(0.95f * f2, -1), svb.r1(0.25f * f2, -1), svb.r1(f2 * 0.55f, -1)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            RectF rectF4 = ul.P;
            rectF4.set(rectF);
            rectF4.inset(ul.O(0.5f), ul.O(0.5f));
            canvas.drawRoundRect(rectF4, height, height, paint);
            paint.setShader(null);
            paint.setStrokeWidth(ul.O(0.66f));
            paint.setColor(svb.r1(0.07f * f2, -16777216));
            rectF4.set(rectF);
            rectF4.inset(-ul.O(0.33f), -ul.O(0.33f));
            canvas.drawRoundRect(rectF4, ul.O(0.33f) + height, ul.O(0.33f) + height, paint);
        }
        if (f > 0.01f) {
            int i2 = this.j0 ? -1 : -16777216;
            Paint paint6 = this.w;
            paint6.setColor(i2);
            paint6.setAlpha((int) (20.4f * f * f2));
            canvas.drawRoundRect(rectF, height, height, paint6);
        }
        canvas.restore();
    }

    public final void h(float f, float f2, float f3, int i, Canvas canvas, boolean z) {
        float[] fArr;
        char c;
        float b;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        while (true) {
            fArr = this.p1;
            float f7 = 1.0f;
            if (i2 >= fArr.length) {
                break;
            }
            float f8 = fArr[i2];
            if (this.o1 == i2) {
                f6 = 40.0f;
            } else {
                f7 = 0.0f;
                f6 = 70.0f;
            }
            fArr[i2] = k(f8, f3, f7, f6);
            i2++;
        }
        this.r1 = k(this.r1, f3, (this.K == null || this.C1) ? 0.0f : 1.0f, 90.0f);
        String str = this.I;
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText(str);
        float measureText2 = textPaint.measureText(this.J);
        float c3 = c(i) - ul.M(2.0f);
        float M = ul.M(10.0f) + ul.M(14.0f) + ul.M(8.0f) + ul.M(1.0f) + (this.K != null ? ul.M(4.0f) : 0);
        float M2 = ul.M(14.0f) + measureText + ul.M(12.0f);
        float f9 = this.R1;
        if (f9 > 0.0f) {
            M2 = k(f9, f3, M2, 110.0f);
        }
        this.R1 = M2;
        float f10 = f + f2;
        RectF rectF = this.k1;
        rectF.set(c3, f, M2 + c3, f10);
        float f11 = rectF.right;
        RectF rectF2 = this.l1;
        rectF2.set(f11, f, M + f11, f10);
        float f12 = rectF.left;
        float f13 = rectF2.right;
        RectF rectF3 = this.i1;
        rectF3.set(f12, f, f13, f10);
        float f14 = this.r1 * f2;
        float M3 = rectF3.right + ul.M(8.0f);
        float M4 = rectF3.right + ul.M(8.0f) + f2;
        RectF rectF4 = this.q1;
        rectF4.set(M3, f, M4, f10);
        float M5 = ((f14 + ul.M(8.0f)) * this.r1) + rectF3.right + ul.M(8.0f);
        RectF rectF5 = this.j1;
        rectF5.set(M5, f, measureText2 + M5 + ul.M(32.0f), f10);
        float f15 = rectF3.left;
        float f16 = rectF5.right;
        RectF rectF6 = this.h1;
        rectF6.set(f15, f, f16, f10);
        if (this.C0 > 0.001f) {
            if (z && this.V0 == 0) {
                this.V0 = SystemClock.uptimeMillis();
            }
            if (this.V0 == 0) {
                c = 0;
                b = 0.0f;
            } else {
                c = 0;
                b = b((SystemClock.uptimeMillis() - this.V0) / 460.0f);
            }
            float interpolation = !this.s0 ? this.W0 : d2.getInterpolation(b);
            this.W0 = interpolation;
            if (interpolation <= 0.001f) {
                return;
            }
            boolean z2 = this.s0;
            float f17 = this.C0;
            if (z2) {
                f17 = b(f17 * 1.6f);
            }
            float b3 = f17 * b(this.W0 * 1.8f);
            float T1 = ul.T1(0.6f, 1.0f, this.e1) * b3;
            canvas.save();
            canvas.translate(0.0f, this.m1);
            float T12 = ul.T1(0.6f, 1.0f, this.W0) * this.n1;
            canvas.scale(T12, T12, rectF6.left, rectF6.centerY());
            this.W1 = T12;
            int i3 = this.j0 ? -1 : this.k0;
            float max = Math.max(fArr[c], fArr[2]);
            if (this.S1) {
                float b4 = b(1.0f - (this.T1 / 0.35f));
                if (b4 > 0.01f) {
                    e(canvas, rectF3, i3, b4 * T1);
                }
                f4 = 2.0f;
                f5 = b3;
            } else {
                canvas.save();
                float f18 = 1.0f - (max * 0.05f);
                f4 = 2.0f;
                canvas.scale(f18, f18, rectF3.centerX(), rectF3.centerY());
                g(max, b3, f18, canvas, rectF3);
                f5 = b3;
                e(canvas, rectF3, i3, T1);
                canvas.restore();
            }
            if (this.r1 > 0.01f) {
                canvas.save();
                float T13 = ul.T1(0.6f, 1.0f, this.r1) * (1.0f - (fArr[3] * 0.05f));
                canvas.scale(T13, T13, rectF4.centerX(), rectF4.centerY());
                g(fArr[3], this.r1 * f5, T13, canvas, rectF4);
                Drawable drawable = this.s1;
                if (drawable == null) {
                    drawable = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
                    this.s1 = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                this.s1.setAlpha((int) (255.0f * T1 * this.r1));
                float M6 = ul.M(22.0f) / f4;
                this.s1.setBounds((int) (rectF4.centerX() - M6), (int) (rectF4.centerY() - M6), (int) (rectF4.centerX() + M6), (int) (rectF4.centerY() + M6));
                this.s1.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            float f19 = 1.0f - (fArr[1] * 0.05f);
            canvas.scale(f19, f19, rectF5.centerX(), rectF5.centerY());
            g(fArr[1], f5 * 1.0f, f19, canvas, rectF5);
            i(canvas, this.J, rectF5.left + ul.M(16.0f), rectF5.centerY(), i3, T1 * 1.0f);
            canvas.restore();
            canvas.restore();
        }
    }

    public final void i(Canvas canvas, String str, float f, float f2, int i, float f3) {
        TextPaint textPaint = this.e;
        textPaint.setColor(i);
        textPaint.setAlpha((int) (f3 * 255.0f));
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, f, gu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
    }

    public final void j(Canvas canvas, RectF rectF, int i, float f) {
        if (this.W == null) {
            this.W = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
            this.a0 = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
        }
        float centerY = rectF.centerY();
        Drawable drawable = this.W;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i, mode));
        int i2 = (int) (255.0f * f);
        this.W.setAlpha(i2);
        int M = (int) (rectF.left + ul.M(10.0f));
        int M2 = (int) (centerY - ul.M(10.0f));
        this.W.setBounds(M, M2, ul.M(20.0f) + M, ul.M(20.0f) + M2);
        this.W.draw(canvas);
        float M3 = (((rectF.right - ul.M(9.0f)) - ul.M(20.0f)) - ul.M(8.0f)) - ul.M(1.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M3 - ul.M(4.0f), rectF.bottom);
        String str = this.Q;
        if (str == null) {
            str = this.P;
        }
        i(canvas, str, rectF.left + ul.M(10.0f) + ul.M(20.0f) + ul.M(6.0f), centerY, i, ul.T1(0.5f, 1.0f, this.R) * f);
        canvas.restore();
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) (35.7f * f));
        canvas.drawRect(M3, centerY - ul.M(9.0f), ul.O(1.0f) + M3, centerY + ul.M(9.0f), paint);
        this.a0.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.a0.setAlpha(i2);
        int M4 = (int) ((rectF.right - ul.M(9.0f)) - ul.M(10.0f));
        int i3 = (int) centerY;
        this.a0.setBounds(M4 - ul.M(10.0f), i3 - ul.M(10.0f), ul.M(10.0f) + M4, ul.M(10.0f) + i3);
        this.a0.draw(canvas);
    }

    public final void l(RectF rectF) {
        float f = this.W1;
        RectF rectF2 = this.h1;
        float centerY = rectF2.centerY();
        float f2 = rectF2.left;
        RectF rectF3 = this.i1;
        float A = xg4.A(rectF3.left, f2, f, f2);
        float A2 = xg4.A(rectF3.top, centerY, f, centerY);
        float f3 = this.m1;
        rectF.set(A, A2 + f3, xg4.A(rectF3.right, f2, f, f2), ((rectF3.bottom - centerY) * f) + centerY + f3);
    }

    public final void m() {
        vvc vvcVar;
        if (!this.s0) {
            if (getVisibility() == 0 || (vvcVar = this.a.h) == null) {
                return;
            }
            ul.D2(vvcVar);
            if4.b("VoiceLive: overlay removed");
            return;
        }
        this.s0 = false;
        this.t0 = false;
        this.v0 = SystemClock.uptimeMillis();
        this.x0 = this.A0;
        this.y0 = this.B0;
        this.z0 = this.C0;
        this.o1 = -1;
        invalidate();
    }

    public final int n(float f, float f2) {
        float f3 = 0.7f;
        if (this.C0 >= 0.7f && this.W0 >= 0.7f) {
            float M = ul.M(4.0f);
            float f4 = f2 - this.m1;
            int i = 0;
            RectF[] rectFArr = {this.k1, this.j1, this.l1, this.q1};
            while (i < 4) {
                if (i != 3 || this.r1 >= f3) {
                    RectF rectF = rectFArr[i];
                    RectF rectF2 = this.h1;
                    float f5 = rectF2.left;
                    float f6 = rectF.left - f5;
                    float f7 = this.n1;
                    float f8 = (f6 * f7) + f5;
                    float A = xg4.A(rectF.right, f5, f7, f5);
                    float centerY = ((rectF.top - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    float centerY2 = ((rectF.bottom - rectF2.centerY()) * this.n1) + rectF2.centerY();
                    if (f < f8 - (i == 2 ? 0.0f : M)) {
                        continue;
                    } else {
                        if (f <= A + (i != 0 ? M : 0.0f) && f4 >= centerY - M && f4 <= centerY2 + M) {
                            return i;
                        }
                    }
                }
                i++;
                f3 = 0.7f;
            }
        }
        return -1;
    }

    public final int o(float f, float f2) {
        if (this.B0 >= 0.7f) {
            RectF rectF = this.T;
            if (!rectF.isEmpty() && !this.b0) {
                float M = ul.M(4.0f);
                if (f2 >= rectF.top - M && f2 <= rectF.bottom + M && f >= rectF.left - M && f <= rectF.right + M) {
                    return f >= this.V.left - ((float) ul.M(4.0f)) ? 5 : 4;
                }
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
        VelocityTracker velocityTracker = this.y1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.y1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0522 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0c1b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0c21  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0c28  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0c3a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0c7b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0c99  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0cfb  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c7e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x049a  */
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
        float f2;
        float f3;
        boolean z;
        int i;
        float f4;
        float f5;
        float f6;
        float f7;
        long j2;
        int i2;
        StaticLayout staticLayout;
        float f8;
        float f9;
        float f10;
        float f11;
        float min;
        float f12;
        TextPaint textPaint;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float max;
        float f18;
        float textSize;
        float max2;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        int i3;
        float min2;
        boolean z2;
        float f26;
        float f27;
        String str;
        float f28;
        float f29;
        vvc vvcVar;
        float f30;
        float f31;
        ArrayList arrayList;
        int i4;
        int size;
        TextPaint textPaint2;
        int i5;
        TextPaint textPaint3;
        float x;
        ArrayList arrayList2;
        float f32;
        RectF rectF;
        int i6;
        TextPaint textPaint4;
        float f33;
        int i7;
        float f34;
        float f35;
        TextPaint textPaint5;
        RectF rectF2;
        int i8;
        float f36;
        float f37;
        float f38;
        float f39;
        float f40;
        float f41;
        float f42;
        RecordingCanvas beginRecording;
        float f43;
        float f44;
        float z3;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float max3 = this.w0 == 0 ? 16.0f : Math.max(1L, Math.min(48L, uptimeMillis - r2));
        this.w0 = uptimeMillis;
        e2 = uptimeMillis;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        boolean z4 = this.s0;
        byte b = 17;
        n63 n63Var = X1;
        if (z4) {
            j = uptimeMillis;
            long j3 = j - this.u0;
            f2 = 200.0f;
            this.A0 = n63Var.getInterpolation(b(j3 / 360.0f));
            float b3 = b((j3 - 60) / 460.0f);
            n63 n63Var2 = Y1;
            this.B0 = n63Var2.getInterpolation(b3);
            f = 1.0f;
            this.C0 = n63Var2.getInterpolation(b((j3 - 120) / 520.0f));
            float M = (1.0f - this.B0) * ul.M(14.0f);
            this.m1 = (1.0f - this.C0) * ul.M(18.0f);
            z = j3 < 700;
            f3 = M;
        } else {
            j = uptimeMillis;
            f = 1.0f;
            f2 = 200.0f;
            long j4 = j - this.v0;
            float interpolation = Z1.getInterpolation(b(j4 / 200.0f));
            this.A0 = (1.0f - n63Var.getInterpolation(b((j4 - 40) / 300.0f))) * this.x0;
            float f45 = 1.0f - interpolation;
            this.B0 = this.y0 * f45;
            this.C0 = this.z0 * f45;
            float f46 = (-ul.M(6.0f)) * interpolation;
            this.m1 = ul.M(6.0f) * interpolation;
            if (j4 >= 340) {
                this.C0 = 0.0f;
                this.B0 = 0.0f;
                this.A0 = 0.0f;
                if (this.t0) {
                    return;
                }
                this.t0 = true;
                ul.e3(new unc(this, b));
                return;
            }
            f3 = f46;
            z = true;
        }
        this.n1 = ul.T1(0.92f, f, this.C0);
        float f47 = this.A0;
        boolean z5 = z;
        if (f47 > 0.001f) {
            int width2 = getWidth();
            int height2 = getHeight();
            boolean z6 = this.m0 && canvas2.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 31;
            if (z6) {
                int width3 = getWidth();
                i = 31;
                int height3 = getHeight();
                RenderNode f48 = un0.f(this.g0);
                if (f48 == null) {
                    f42 = 0.25f;
                    f48 = new RenderNode("VoiceLiveBackdrop");
                    this.g0 = f48;
                    this.h0 = -1.0f;
                    f41 = f3;
                    this.i0 = 0L;
                } else {
                    f41 = f3;
                    f42 = 0.25f;
                }
                int max4 = Math.max(1, (int) Math.ceil(width3 * f42));
                int max5 = Math.max(1, (int) Math.ceil(height3 * f42));
                f7 = f41;
                try {
                    if (!z5) {
                        long j5 = this.i0;
                        if (j5 != 0 && j - j5 < 100 && f48.getWidth() == max4 && f48.getHeight() == max5) {
                            j2 = j;
                            f43 = f42;
                            i2 = 1;
                            f44 = f43;
                            z3 = pvb.z(f47, 0.65f, 0.35f, ul.M(30.0f) * f43);
                            if (Math.abs(z3 - this.h0) > f44) {
                                this.h0 = z3;
                                f48.setRenderEffect(RenderEffect.createBlurEffect(z3, z3, Shader.TileMode.CLAMP));
                            }
                            f48.setAlpha(f47);
                            canvas2.save();
                            f39 = 4.0f;
                            canvas2.scale(4.0f, 4.0f);
                            canvas2.drawRenderNode(f48);
                            canvas2.restore();
                        }
                    }
                    beginRecording.scale(f43, f43);
                    d(beginRecording);
                    f44 = f43;
                    z3 = pvb.z(f47, 0.65f, 0.35f, ul.M(30.0f) * f43);
                    if (Math.abs(z3 - this.h0) > f44) {
                    }
                    f48.setAlpha(f47);
                    canvas2.save();
                    f39 = 4.0f;
                    canvas2.scale(4.0f, 4.0f);
                    canvas2.drawRenderNode(f48);
                    canvas2.restore();
                } finally {
                }
                j2 = j;
                this.i0 = j2;
                i2 = 1;
                f48.setPosition(0, 0, max4, max5);
                beginRecording = f48.beginRecording(max4, max5);
                f43 = f42;
            } else {
                i = 31;
                f39 = 4.0f;
                f7 = f3;
                j2 = j;
                i2 = 1;
            }
            int i9 = this.j0 ? z6 ? -1978658282 : -300936682 : z6 ? 1811413242 : -285738758;
            f6 = f39;
            Paint paint = this.f;
            paint.setColor(i9);
            paint.setAlpha((int) (Color.alpha(i9) * f47));
            float f49 = width2;
            float f50 = height2;
            f4 = 2.0f;
            f5 = 80.0f;
            canvas2.drawRect(0.0f, 0.0f, f49, f50, paint);
            float f51 = f49 / 2.0f;
            float M2 = ul.M(80.0f) + ul.m;
            float max6 = Math.max(width2, ul.M(f2)) * 0.95f;
            int i10 = (((((int) (f47 * 64.0f)) * 31) + width2) * 31) + this.l0 + (this.j0 ? 1 : 0);
            int i11 = this.r;
            Paint paint2 = this.h;
            if (i10 != i11) {
                this.r = i10;
                f40 = M2;
                paint2.setShader(new RadialGradient(f51, f40, max6, svb.r1((this.j0 ? 0.16f : 0.1f) * f47, this.l0), 0, Shader.TileMode.CLAMP));
            } else {
                f40 = M2;
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, f49, Math.min(f50, f40 + max6), paint2);
        } else {
            i = 31;
            f4 = 2.0f;
            f5 = 80.0f;
            f6 = 4.0f;
            f7 = f3;
            j2 = j;
            i2 = 1;
        }
        if (this.f1 < 0) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            this.f1 = iArr[i2];
        }
        float c = c(width);
        float M3 = ul.M(36.0f);
        float M4 = ul.M(16.0f);
        float f52 = height;
        svc svcVar = this.a;
        c cVar = svcVar.b;
        c cVar2 = svcVar.b;
        float f53 = f4;
        ChatActivityEnterView chatActivityEnterView = cVar.a;
        chatActivityEnterView.getLocationInWindow(new int[2]);
        chatActivityEnterView.b2.getLocationInWindow(new int[2]);
        float min3 = Math.min(f52, (r7[i2] - r9[i2]) - getTop()) - ul.M(18.0f);
        boolean z7 = (this.o0 == null || this.n0.trim().isEmpty()) ? false : i2;
        this.e1 = k(this.e1, max3, z7 ? 1.0f : 0.0f, 60.0f);
        StaticLayout staticLayout2 = z7 ? this.o0 : this.p0;
        float height4 = staticLayout2 != null ? staticLayout2.getHeight() : ul.M(30.0f);
        float M5 = ul.M(8.0f) + Math.max(0, ul.m - this.f1);
        float M6 = ul.M(36.0f) + M5 + ul.M(12.0f);
        float f54 = (min3 - M3) - M4;
        float max7 = Math.max(M6, ((Math.max(0.0f, f54 - M6) * 0.3f) + M6) - ul.M(36.0f));
        ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
        l lVar = chatActivityEnterView2.D2;
        RectF rectF3 = chatActivityEnterView2.G4;
        if (lVar == null || rectF3.isEmpty() || chatActivityEnterView2.D2.getVisibility() != 0) {
            staticLayout = staticLayout2;
            f8 = f7;
            f9 = -1.0f;
        } else {
            staticLayout = staticLayout2;
            f8 = f7;
            chatActivityEnterView2.D2.getLocationInWindow(new int[2]);
            chatActivityEnterView2.b2.getLocationInWindow(new int[2]);
            f9 = (r8[i2] - r14[i2]) + rectF3.centerY();
        }
        float top = f9 - getTop();
        if (!this.P0 || top <= 0.0f) {
            ChatActivityEnterView chatActivityEnterView3 = cVar2.a;
            chatActivityEnterView3.getLocationInWindow(new int[2]);
            chatActivityEnterView3.b2.getLocationInWindow(new int[2]);
            top = Math.min(f52, (r7[i2] - r8[i2]) - getTop()) - ul.M(42.0f);
        }
        float f55 = top - (M3 / f53);
        if (!this.S0 || this.P0) {
            f10 = 0.0f;
        } else {
            float f56 = this.T0;
            f10 = 0.0f;
            if (f56 > 0.0f) {
                f11 = f56;
                this.T0 = f11;
                min = Math.min(f54, f11 - M4);
                f12 = this.Q0;
                textPaint = this.c;
                if (f12 <= f10 && this.q0 > 0) {
                    StaticLayout a = a("A\nA", textPaint);
                    StaticLayout a3 = a("A", textPaint);
                    this.Q0 = a.getLineTop(i2) - a.getLineTop(0);
                    this.R0 = a3.getHeight();
                }
                f13 = this.Q0;
                if (f13 <= 0.0f) {
                    f13 = textPaint.getFontMetrics(null) + ul.M(f6);
                }
                f14 = this.R0;
                if (f14 <= 0.0f) {
                    f14 = textPaint.getFontMetrics(null);
                }
                if (f13 > 0.0f) {
                    float f57 = min - f14;
                    if (f57 > max7) {
                        f15 = height4;
                        f16 = f57 - (((int) Math.floor((f57 - max7) / f13)) * f13);
                        float max8 = this.O0 ? Math.max(M6, min - f15) : Math.max(M6, Math.min(f16, min - f15));
                        f17 = this.J0;
                        if (f17 >= 0.0f) {
                            max8 = Math.min(f17, max8);
                        }
                        this.J0 = max8;
                        if (!this.D0 && !this.N0) {
                            f38 = this.K0;
                            if (f38 >= 0.0f) {
                                max8 = k(f38, max3, max8, 160.0f);
                            }
                        }
                        float f58 = max8;
                        this.K0 = f58;
                        float f59 = f15;
                        max = Math.max(this.H0, Math.min(f59, Math.max(ul.M(64.0f), min - this.J0)));
                        this.H0 = max;
                        if (!this.D0 || this.N0) {
                            this.E0 = max;
                            f18 = max;
                        } else {
                            f18 = k(this.E0, max3, max, 140.0f);
                            this.E0 = f18;
                        }
                        float max9 = Math.max(0.0f, f59 - f18);
                        textSize = textPaint.getTextSize() * 1.35f;
                        max2 = Math.max(0.0f, f59 - max);
                        TextPaint textPaint6 = textPaint;
                        boolean z8 = j2 - this.U0 < 900;
                        if (this.X0 && z8) {
                            max2 = pvb.f(max2, textSize, this.I0, max2);
                        }
                        this.I0 = max2;
                        float max10 = Math.max(max9, max2);
                        if (this.X0) {
                            this.F0 = (this.D0 || this.N0) ? this.I0 : k(this.F0, max3, this.I0, 160.0f);
                        } else if (!this.x1) {
                            if (Math.abs(this.G0) > 0.01f) {
                                float f60 = this.F0;
                                float f61 = this.G0;
                                this.F0 = (f61 * max3) + f60;
                                float exp = f61 * ((float) Math.exp((-max3) / 325.0f));
                                this.G0 = exp;
                                if (Math.abs(exp) <= 0.01f) {
                                    f19 = 0.0f;
                                    this.G0 = 0.0f;
                                    if (this.F0 >= max9 - ul.M(6.0f) && this.G0 >= f19) {
                                        this.X0 = true;
                                        this.G0 = f19;
                                    }
                                    this.F0 = Math.max(f19, Math.min(max10, this.F0));
                                    float c3 = (width - (c(width) * f53)) + c + ul.M(12.0f);
                                    float M7 = this.E0 + f58 + ul.M(8.0f);
                                    RectF rectF4 = this.g1;
                                    rectF4.set(c - ul.M(12.0f), f58 - ul.M(8.0f), c3, M7);
                                    if (this.B0 > 0.001f || staticLayout == null) {
                                        f20 = c;
                                        f21 = f11;
                                        f22 = f58;
                                        f23 = f53;
                                        f24 = M5;
                                        f25 = 90.0f;
                                        i3 = width;
                                    } else {
                                        StaticLayout staticLayout3 = this.G1;
                                        ArrayList arrayList3 = this.H1;
                                        if (staticLayout3 == null && arrayList3.isEmpty()) {
                                            f30 = c;
                                            f31 = max9;
                                            textPaint2 = textPaint6;
                                            i4 = 3;
                                        } else {
                                            canvas2.save();
                                            canvas2.translate(c, this.L0);
                                            if (this.G1 != null) {
                                                arrayList = arrayList3;
                                                float b4 = b((j2 - this.F1) / 520.0f);
                                                if (b4 >= 1.0f) {
                                                    this.G1 = null;
                                                    f30 = c;
                                                    f31 = max9;
                                                } else {
                                                    float M8 = ul.M(60.0f);
                                                    i4 = 3;
                                                    float i12 = iq1.i(M8, f53, this.q0, b4, -M8);
                                                    f30 = c;
                                                    f31 = max9;
                                                    canvas2 = canvas;
                                                    int saveLayer = canvas2.saveLayer(-ul.M(10.0f), -ul.M(10.0f), ul.M(30.0f) + this.q0, ul.M(10.0f) + this.G1.getHeight(), null);
                                                    this.G1.draw(canvas2);
                                                    PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                                                    Paint paint3 = this.J1;
                                                    paint3.setXfermode(porterDuffXfermode);
                                                    paint3.setShader(new LinearGradient(i12 - M8, 0.0f, i12 + M8, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                                                    canvas2.drawRect(-ul.M(10.0f), -ul.M(10.0f), ul.M(30.0f) + this.q0, ul.M(10.0f) + this.G1.getHeight(), paint3);
                                                    canvas2.restoreToCount(saveLayer);
                                                    size = arrayList.size() - 1;
                                                    while (size >= 0) {
                                                        ArrayList arrayList4 = arrayList;
                                                        float[] fArr = (float[]) arrayList4.get(size);
                                                        float f62 = j2 - fArr[4];
                                                        if (f62 >= 0.0f) {
                                                            float f63 = fArr[5];
                                                            if (f62 > f63) {
                                                                arrayList4.remove(size);
                                                            } else {
                                                                float f64 = f62 / f63;
                                                                if (f64 < 0.15f) {
                                                                    x = f64 / 0.15f;
                                                                    i5 = size;
                                                                    textPaint3 = textPaint6;
                                                                } else {
                                                                    i5 = size;
                                                                    textPaint3 = textPaint6;
                                                                    x = xg4.x(f64, 0.15f, 0.85f, 1.0f);
                                                                }
                                                                int i13 = (int) fArr[6];
                                                                Paint paint4 = this.I1;
                                                                paint4.setColor(i13);
                                                                paint4.setAlpha((int) (b(x) * 255.0f));
                                                                arrayList2 = arrayList4;
                                                                canvas2.drawCircle((fArr[2] * f62) + fArr[0], (fArr[i4] * f62) + fArr[1], pvb.B(f64, 0.4f, 1.0f, fArr[7]), paint4);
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
                                                f30 = c;
                                                f31 = max9;
                                                arrayList = arrayList3;
                                            }
                                            i4 = 3;
                                            size = arrayList.size() - 1;
                                            while (size >= 0) {
                                            }
                                            textPaint2 = textPaint6;
                                            canvas2.restore();
                                        }
                                        float M9 = this.F0 > 0.5f ? -getTop() : f58 - ul.M(f6);
                                        int saveLayerAlpha = canvas2.saveLayerAlpha(rectF4.left, Math.min(rectF4.top, M9) + f8, rectF4.right, rectF4.bottom + f8, (int) (this.B0 * 255.0f));
                                        float f65 = f8;
                                        canvas2.translate(0.0f, f65);
                                        canvas2.save();
                                        canvas2.clipRect(rectF4.left, M9, rectF4.right, Math.max(this.E0, this.H0) + f58 + ul.M(6.0f));
                                        float f66 = f30;
                                        canvas2.translate(f66, f58 - this.F0);
                                        float f67 = this.e1;
                                        if (f67 >= 0.999f || this.p0 == null) {
                                            f20 = f66;
                                            f32 = M9;
                                            rectF = rectF4;
                                            i6 = saveLayerAlpha;
                                            i3 = width;
                                            f22 = f58;
                                            f24 = M5;
                                            textPaint4 = textPaint2;
                                            f33 = 2.0f;
                                            i7 = 0;
                                            f34 = 140.0f;
                                            f25 = 90.0f;
                                            f35 = 1.0f;
                                        } else {
                                            f35 = 1.0f;
                                            float f68 = (1.0f - f67) * (this.j0 ? 0.9f : 0.85f);
                                            jy jyVar = this.O;
                                            TextPaint textPaint7 = this.d;
                                            if (jyVar == null) {
                                                jy jyVar2 = new jy(this, textPaint7.getTextSize());
                                                this.O = jyVar2;
                                                String str2 = this.N;
                                                if (str2 == null) {
                                                    str2 = this.L;
                                                }
                                                f32 = M9;
                                                i8 = 0;
                                                jyVar2.i(str2, false);
                                            } else {
                                                f32 = M9;
                                                i8 = 0;
                                            }
                                            jy jyVar3 = this.O;
                                            ((zm) jyVar3.d).d(jyVar3.b);
                                            if (this.g0 == null || Build.VERSION.SDK_INT < i || !canvas2.isHardwareAccelerated()) {
                                                f20 = f66;
                                                rectF = rectF4;
                                                i6 = saveLayerAlpha;
                                                i3 = width;
                                                f22 = f58;
                                                f24 = M5;
                                                textPaint4 = textPaint2;
                                                f34 = 140.0f;
                                                f25 = 90.0f;
                                                i7 = i8;
                                                textPaint7.setShader(null);
                                                f33 = 2.0f;
                                                this.O.d(canvas, 0.0f, this.q0, this.p0.getHeight() / 2.0f, textPaint7.getTextSize(), (-16777216) | this.k0, null, (int) ((1.0f - this.e1) * (this.j0 ? 0.42f : 0.36f) * 255.0f));
                                                canvas2 = canvas;
                                            } else {
                                                float f69 = -f66;
                                                f20 = f66;
                                                int saveLayer2 = canvas.saveLayer(f69, (this.F0 - f58) - f65, getWidth() - f66, ((this.F0 - f58) - f65) + getHeight(), null);
                                                textPaint7.setShader(null);
                                                i3 = width;
                                                f22 = f58;
                                                f24 = M5;
                                                i6 = saveLayerAlpha;
                                                textPaint4 = textPaint2;
                                                rectF = rectF4;
                                                i7 = 0;
                                                f34 = 140.0f;
                                                f25 = 90.0f;
                                                this.O.d(canvas, 0.0f, this.q0, this.p0.getHeight() / 2.0f, textPaint7.getTextSize(), -1, null, (int) (f68 * 255.0f));
                                                if (this.e0 == null || this.d0 != this.j0) {
                                                    this.d0 = this.j0;
                                                    ColorMatrix colorMatrix = new ColorMatrix();
                                                    colorMatrix.setSaturation(2.2f);
                                                    if (this.j0) {
                                                        f37 = 1.45f;
                                                        f36 = 72.0f;
                                                    } else {
                                                        f36 = -4.0f;
                                                        f37 = 0.5f;
                                                    }
                                                    float[] fArr2 = new float[20];
                                                    fArr2[0] = f37;
                                                    fArr2[1] = 0.0f;
                                                    fArr2[2] = 0.0f;
                                                    fArr2[i4] = 0.0f;
                                                    fArr2[4] = f36;
                                                    fArr2[5] = 0.0f;
                                                    fArr2[6] = f37;
                                                    fArr2[7] = 0.0f;
                                                    fArr2[8] = 0.0f;
                                                    fArr2[9] = f36;
                                                    fArr2[10] = 0.0f;
                                                    fArr2[11] = 0.0f;
                                                    fArr2[12] = f37;
                                                    fArr2[13] = 0.0f;
                                                    fArr2[14] = f36;
                                                    fArr2[15] = 0.0f;
                                                    fArr2[16] = 0.0f;
                                                    fArr2[17] = 0.0f;
                                                    fArr2[18] = 1.0f;
                                                    fArr2[19] = 0.0f;
                                                    colorMatrix.postConcat(new ColorMatrix(fArr2));
                                                    Paint paint5 = new Paint();
                                                    this.e0 = paint5;
                                                    paint5.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                                    this.e0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                                }
                                                canvas2 = canvas;
                                                int saveLayer3 = canvas2.saveLayer(f69, (this.F0 - f22) - f65, getWidth() - f20, ((this.F0 - f22) - f65) + getHeight(), this.e0);
                                                canvas2.save();
                                                canvas2.translate(f69, (this.F0 - f22) - f65);
                                                float f70 = f6;
                                                canvas2.scale(f70, f70);
                                                RenderNode f71 = un0.f(this.g0);
                                                RenderNode f72 = un0.f(this.f0);
                                                if (f72 == null) {
                                                    f72 = new RenderNode("VoiceLiveListen");
                                                    this.f0 = f72;
                                                    f72.setRenderEffect(RenderEffect.createBlurEffect(ul.M(90.0f) * 0.25f, ul.M(24.0f) * 0.25f, Shader.TileMode.CLAMP));
                                                }
                                                f72.setPosition(0, 0, f71.getWidth(), f71.getHeight());
                                                try {
                                                    f72.beginRecording(f71.getWidth(), f71.getHeight()).drawRenderNode(f71);
                                                    f72.endRecording();
                                                    canvas2.drawRenderNode(f72);
                                                    canvas2.restore();
                                                    canvas2.restoreToCount(saveLayer3);
                                                    canvas2.restoreToCount(saveLayer2);
                                                    f33 = 2.0f;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (this.C1) {
                                            float max11 = Math.max(ul.M(f34), this.q0 * 0.45f);
                                            float i14 = iq1.i(max11, f33, this.q0, ((j2 - this.E1) % 1300) / 1300.0f, -max11);
                                            float[] fArr3 = new float[i4];
                                            // fill-array-data instruction
                                            fArr3[0] = 0.0f;
                                            fArr3[1] = 0.5f;
                                            fArr3[2] = 1.0f;
                                            textPaint5 = textPaint4;
                                            textPaint5.setShader(new LinearGradient(i14, 0.0f, i14 + max11, 0.0f, new int[]{this.k0, svb.r1(f35, a2), this.k0}, fArr3, Shader.TileMode.CLAMP));
                                        } else {
                                            textPaint5 = textPaint4;
                                        }
                                        StaticLayout staticLayout4 = this.o0;
                                        if (staticLayout4 != null) {
                                            staticLayout4.draw(canvas2);
                                        }
                                        if (this.C1) {
                                            textPaint5.setShader(null);
                                        }
                                        if (z7) {
                                            StaticLayout staticLayout5 = this.o0;
                                            int i15 = a2;
                                            float k = k(this.d1, max3, this.c1 ? 1.0f : 0.0f, f5);
                                            this.d1 = k;
                                            if (staticLayout5 != null && k >= 0.01f) {
                                                float lineRight = staticLayout5.getLineRight(staticLayout5.getLineCount() - 1) + ul.M(10.0f);
                                                float lineBaseline = staticLayout5.getLineBaseline(r4) - (textPaint5.getTextSize() * 0.34f);
                                                this.Y0 = lineRight;
                                                this.Z0 = lineBaseline;
                                                float f73 = this.b1;
                                                float f74 = this.a1;
                                                this.b1 = k(f73, max3, f74, f74 > f73 ? 60.0f : 220.0f);
                                                float O = ul.O(2.2f);
                                                float O2 = ul.O(f33);
                                                float f75 = j2 / 1000.0f;
                                                Paint paint6 = this.x;
                                                paint6.setColor(i15);
                                                paint6.setAlpha((int) (Color.alpha(i15) * this.d1 * 1.0f));
                                                int i16 = i7;
                                                while (i16 < 3) {
                                                    double d = f75 * f33 * 3.141592653589793d;
                                                    double d3 = i16;
                                                    float f76 = f33;
                                                    float f77 = f11;
                                                    float T1 = ul.T1(0.4f, 1.0f, this.d1) * ul.W1(b((((((((float) Math.sin((1.9d * d3) + (1.6d * d))) * 0.5f) + 0.5f) * 0.55f) + 0.45f) * this.b1) + (((float) Math.sin((d3 * 1.3d) + (0.7d * d))) * 0.1f) + 0.16f), ul.M(2.5f), ul.M(10.5f));
                                                    float v = to9.v(O, O2, i16, this.Y0);
                                                    RectF rectF5 = ul.P;
                                                    float f78 = this.Z0;
                                                    float f79 = T1 / f76;
                                                    float f80 = O;
                                                    rectF5.set(v, f78 - f79, v + f80, f78 + f79);
                                                    float f81 = f80 / f76;
                                                    canvas2.drawRoundRect(rectF5, f81, f81, paint6);
                                                    i16++;
                                                    f11 = f77;
                                                    O = f80;
                                                    f33 = f76;
                                                }
                                            }
                                        }
                                        f23 = f33;
                                        f21 = f11;
                                        canvas2.restore();
                                        float f82 = this.F0;
                                        if (f82 > 0.5f) {
                                            rectF2 = rectF;
                                            f(canvas2, rectF2.left, f32, rectF2.right, f22 + ul.M(30.0f), false, Math.min(1.0f, f82 / ul.M(40.0f)));
                                        } else {
                                            rectF2 = rectF;
                                        }
                                        if (!this.X0) {
                                            float f83 = f31 - this.F0;
                                            if (f83 > 0.5f) {
                                                canvas2 = canvas;
                                                f(canvas2, rectF2.left, (f22 + this.E0) - ul.M(28.0f), rectF2.right, f22 + this.E0 + ul.M(6.0f), true, Math.min(1.0f, f83 / ul.M(28.0f)));
                                                canvas2.restoreToCount(i6);
                                            }
                                        }
                                        canvas2 = canvas;
                                        canvas2.restoreToCount(i6);
                                    }
                                    min2 = Math.min(f22 + this.E0 + M4, f21);
                                    z2 = true;
                                    if (min2 >= f21 - ul.M(1.0f)) {
                                        this.O0 = true;
                                    }
                                    float f84 = this.O0 ? f21 : min2;
                                    if (this.G1 == null && j2 - this.F1 >= 600) {
                                        z2 = false;
                                    }
                                    f26 = this.M0;
                                    if (f26 >= 0.0f || this.D0 || !z2) {
                                        f27 = f25;
                                    } else {
                                        f27 = f25;
                                        f84 = k(f26, max3, f84, f27);
                                    }
                                    this.M0 = f84;
                                    this.N0 = false;
                                    float f85 = max3;
                                    h(f84, M3, f85, i3, canvas2, z7);
                                    float M10 = f20 - ul.M(f23);
                                    float max12 = Math.max(f24, (f22 - ul.M(12.0f)) - ul.M(36.0f));
                                    this.R = k(this.R, f85, this.Q != null ? 1.0f : 0.0f, f27);
                                    str = this.Q;
                                    if (str == null) {
                                        str = this.P;
                                    }
                                    float measureText = this.e.measureText(str);
                                    f28 = this.S;
                                    if (f28 > 0.0f) {
                                        measureText = k(f28, f85, measureText, 110.0f);
                                    }
                                    this.S = measureText;
                                    float M11 = ul.M(36.0f);
                                    float M12 = ul.M(10.0f) + M10 + ul.M(20.0f) + ul.M(6.0f) + this.S + ul.M(12.0f);
                                    float f86 = M11 + max12;
                                    RectF rectF6 = this.T;
                                    rectF6.set(M10, max12, ul.M(1.0f) + M12 + ul.M(8.0f) + ul.M(20.0f) + ul.M(9.0f), f86);
                                    this.U.set(M10, max12, M12, f86);
                                    this.V.set(M12, max12, rectF6.right, f86);
                                    f29 = this.B0;
                                    if (f29 <= 0.001f) {
                                        vvcVar = this;
                                    } else {
                                        int i17 = this.j0 ? -1 : this.k0;
                                        xp3.b(canvas, this.c0, M10, max12 - ul.M(8.0f), i17, this.j0, f29);
                                        Canvas canvas3 = canvas;
                                        float[] fArr4 = this.p1;
                                        float max13 = Math.max(fArr4[4], fArr4[5]);
                                        canvas3.save();
                                        canvas3.translate(0.0f, (1.0f - this.B0) * (-ul.M(6.0f)));
                                        if (this.b0) {
                                            j(canvas3, rectF6, i17, f29);
                                            vvcVar = this;
                                        } else {
                                            float f87 = 1.0f - (0.04f * max13);
                                            canvas3.scale(f87, f87, rectF6.centerX(), rectF6.centerY());
                                            float f88 = this.W1;
                                            float f89 = this.m1;
                                            RectF rectF7 = this.M1;
                                            RectF rectF8 = this.h1;
                                            rectF7.set(rectF8);
                                            this.W1 = 1.0f;
                                            this.m1 = 0.0f;
                                            rectF8.set(rectF6);
                                            vvcVar = this;
                                            vvcVar.g(max13, f29, f87, canvas3, rectF6);
                                            canvas3 = canvas3;
                                            vvcVar.W1 = f88;
                                            vvcVar.m1 = f89;
                                            rectF8.set(rectF7);
                                            vvcVar.j(canvas3, rectF6, i17, f29);
                                        }
                                        canvas3.restore();
                                    }
                                    vvcVar.D0 = false;
                                    vvcVar.invalidate();
                                }
                            }
                            f19 = 0.0f;
                            if (this.F0 >= max9 - ul.M(6.0f)) {
                                this.X0 = true;
                                this.G0 = f19;
                            }
                            this.F0 = Math.max(f19, Math.min(max10, this.F0));
                            float c32 = (width - (c(width) * f53)) + c + ul.M(12.0f);
                            float M72 = this.E0 + f58 + ul.M(8.0f);
                            RectF rectF42 = this.g1;
                            rectF42.set(c - ul.M(12.0f), f58 - ul.M(8.0f), c32, M72);
                            if (this.B0 > 0.001f) {
                            }
                            f20 = c;
                            f21 = f11;
                            f22 = f58;
                            f23 = f53;
                            f24 = M5;
                            f25 = 90.0f;
                            i3 = width;
                            min2 = Math.min(f22 + this.E0 + M4, f21);
                            z2 = true;
                            if (min2 >= f21 - ul.M(1.0f)) {
                            }
                            if (this.O0) {
                            }
                            if (this.G1 == null) {
                                z2 = false;
                            }
                            f26 = this.M0;
                            if (f26 >= 0.0f) {
                            }
                            f27 = f25;
                            this.M0 = f84;
                            this.N0 = false;
                            float f852 = max3;
                            h(f84, M3, f852, i3, canvas2, z7);
                            float M102 = f20 - ul.M(f23);
                            float max122 = Math.max(f24, (f22 - ul.M(12.0f)) - ul.M(36.0f));
                            this.R = k(this.R, f852, this.Q != null ? 1.0f : 0.0f, f27);
                            str = this.Q;
                            if (str == null) {
                            }
                            float measureText2 = this.e.measureText(str);
                            f28 = this.S;
                            if (f28 > 0.0f) {
                            }
                            this.S = measureText2;
                            float M112 = ul.M(36.0f);
                            float M122 = ul.M(10.0f) + M102 + ul.M(20.0f) + ul.M(6.0f) + this.S + ul.M(12.0f);
                            float f862 = M112 + max122;
                            RectF rectF62 = this.T;
                            rectF62.set(M102, max122, ul.M(1.0f) + M122 + ul.M(8.0f) + ul.M(20.0f) + ul.M(9.0f), f862);
                            this.U.set(M102, max122, M122, f862);
                            this.V.set(M122, max122, rectF62.right, f862);
                            f29 = this.B0;
                            if (f29 <= 0.001f) {
                            }
                            vvcVar.D0 = false;
                            vvcVar.invalidate();
                        }
                        f19 = 0.0f;
                        this.F0 = Math.max(f19, Math.min(max10, this.F0));
                        float c322 = (width - (c(width) * f53)) + c + ul.M(12.0f);
                        float M722 = this.E0 + f58 + ul.M(8.0f);
                        RectF rectF422 = this.g1;
                        rectF422.set(c - ul.M(12.0f), f58 - ul.M(8.0f), c322, M722);
                        if (this.B0 > 0.001f) {
                        }
                        f20 = c;
                        f21 = f11;
                        f22 = f58;
                        f23 = f53;
                        f24 = M5;
                        f25 = 90.0f;
                        i3 = width;
                        min2 = Math.min(f22 + this.E0 + M4, f21);
                        z2 = true;
                        if (min2 >= f21 - ul.M(1.0f)) {
                        }
                        if (this.O0) {
                        }
                        if (this.G1 == null) {
                        }
                        f26 = this.M0;
                        if (f26 >= 0.0f) {
                        }
                        f27 = f25;
                        this.M0 = f84;
                        this.N0 = false;
                        float f8522 = max3;
                        h(f84, M3, f8522, i3, canvas2, z7);
                        float M1022 = f20 - ul.M(f23);
                        float max1222 = Math.max(f24, (f22 - ul.M(12.0f)) - ul.M(36.0f));
                        this.R = k(this.R, f8522, this.Q != null ? 1.0f : 0.0f, f27);
                        str = this.Q;
                        if (str == null) {
                        }
                        float measureText22 = this.e.measureText(str);
                        f28 = this.S;
                        if (f28 > 0.0f) {
                        }
                        this.S = measureText22;
                        float M1122 = ul.M(36.0f);
                        float M1222 = ul.M(10.0f) + M1022 + ul.M(20.0f) + ul.M(6.0f) + this.S + ul.M(12.0f);
                        float f8622 = M1122 + max1222;
                        RectF rectF622 = this.T;
                        rectF622.set(M1022, max1222, ul.M(1.0f) + M1222 + ul.M(8.0f) + ul.M(20.0f) + ul.M(9.0f), f8622);
                        this.U.set(M1022, max1222, M1222, f8622);
                        this.V.set(M1222, max1222, rectF622.right, f8622);
                        f29 = this.B0;
                        if (f29 <= 0.001f) {
                        }
                        vvcVar.D0 = false;
                        vvcVar.invalidate();
                    }
                }
                f15 = height4;
                f16 = max7;
                if (this.O0) {
                }
                f17 = this.J0;
                if (f17 >= 0.0f) {
                }
                this.J0 = max8;
                if (!this.D0) {
                    f38 = this.K0;
                    if (f38 >= 0.0f) {
                    }
                }
                float f582 = max8;
                this.K0 = f582;
                float f592 = f15;
                max = Math.max(this.H0, Math.min(f592, Math.max(ul.M(64.0f), min - this.J0)));
                this.H0 = max;
                if (this.D0) {
                }
                this.E0 = max;
                f18 = max;
                float max92 = Math.max(0.0f, f592 - f18);
                textSize = textPaint.getTextSize() * 1.35f;
                max2 = Math.max(0.0f, f592 - max);
                TextPaint textPaint62 = textPaint;
                if (j2 - this.U0 < 900) {
                }
                if (this.X0) {
                    max2 = pvb.f(max2, textSize, this.I0, max2);
                }
                this.I0 = max2;
                float max102 = Math.max(max92, max2);
                if (this.X0) {
                }
                f19 = 0.0f;
                this.F0 = Math.max(f19, Math.min(max102, this.F0));
                float c3222 = (width - (c(width) * f53)) + c + ul.M(12.0f);
                float M7222 = this.E0 + f582 + ul.M(8.0f);
                RectF rectF4222 = this.g1;
                rectF4222.set(c - ul.M(12.0f), f582 - ul.M(8.0f), c3222, M7222);
                if (this.B0 > 0.001f) {
                }
                f20 = c;
                f21 = f11;
                f22 = f582;
                f23 = f53;
                f24 = M5;
                f25 = 90.0f;
                i3 = width;
                min2 = Math.min(f22 + this.E0 + M4, f21);
                z2 = true;
                if (min2 >= f21 - ul.M(1.0f)) {
                }
                if (this.O0) {
                }
                if (this.G1 == null) {
                }
                f26 = this.M0;
                if (f26 >= 0.0f) {
                }
                f27 = f25;
                this.M0 = f84;
                this.N0 = false;
                float f85222 = max3;
                h(f84, M3, f85222, i3, canvas2, z7);
                float M10222 = f20 - ul.M(f23);
                float max12222 = Math.max(f24, (f22 - ul.M(12.0f)) - ul.M(36.0f));
                this.R = k(this.R, f85222, this.Q != null ? 1.0f : 0.0f, f27);
                str = this.Q;
                if (str == null) {
                }
                float measureText222 = this.e.measureText(str);
                f28 = this.S;
                if (f28 > 0.0f) {
                }
                this.S = measureText222;
                float M11222 = ul.M(36.0f);
                float M12222 = ul.M(10.0f) + M10222 + ul.M(20.0f) + ul.M(6.0f) + this.S + ul.M(12.0f);
                float f86222 = M11222 + max12222;
                RectF rectF6222 = this.T;
                rectF6222.set(M10222, max12222, ul.M(1.0f) + M12222 + ul.M(8.0f) + ul.M(20.0f) + ul.M(9.0f), f86222);
                this.U.set(M10222, max12222, M12222, f86222);
                this.V.set(M12222, max12222, rectF6222.right, f86222);
                f29 = this.B0;
                if (f29 <= 0.001f) {
                }
                vvcVar.D0 = false;
                vvcVar.invalidate();
            }
        }
        f11 = f55;
        this.T0 = f11;
        min = Math.min(f54, f11 - M4);
        f12 = this.Q0;
        textPaint = this.c;
        if (f12 <= f10) {
            StaticLayout a4 = a("A\nA", textPaint);
            StaticLayout a32 = a("A", textPaint);
            this.Q0 = a4.getLineTop(i2) - a4.getLineTop(0);
            this.R0 = a32.getHeight();
        }
        f13 = this.Q0;
        if (f13 <= 0.0f) {
        }
        f14 = this.R0;
        if (f14 <= 0.0f) {
        }
        if (f13 > 0.0f) {
        }
        f15 = height4;
        f16 = max7;
        if (this.O0) {
        }
        f17 = this.J0;
        if (f17 >= 0.0f) {
        }
        this.J0 = max8;
        if (!this.D0) {
        }
        float f5822 = max8;
        this.K0 = f5822;
        float f5922 = f15;
        max = Math.max(this.H0, Math.min(f5922, Math.max(ul.M(64.0f), min - this.J0)));
        this.H0 = max;
        if (this.D0) {
        }
        this.E0 = max;
        f18 = max;
        float max922 = Math.max(0.0f, f5922 - f18);
        textSize = textPaint.getTextSize() * 1.35f;
        max2 = Math.max(0.0f, f5922 - max);
        TextPaint textPaint622 = textPaint;
        if (j2 - this.U0 < 900) {
        }
        if (this.X0) {
        }
        this.I0 = max2;
        float max1022 = Math.max(max922, max2);
        if (this.X0) {
        }
        f19 = 0.0f;
        this.F0 = Math.max(f19, Math.min(max1022, this.F0));
        float c32222 = (width - (c(width) * f53)) + c + ul.M(12.0f);
        float M72222 = this.E0 + f5822 + ul.M(8.0f);
        RectF rectF42222 = this.g1;
        rectF42222.set(c - ul.M(12.0f), f5822 - ul.M(8.0f), c32222, M72222);
        if (this.B0 > 0.001f) {
        }
        f20 = c;
        f21 = f11;
        f22 = f5822;
        f23 = f53;
        f24 = M5;
        f25 = 90.0f;
        i3 = width;
        min2 = Math.min(f22 + this.E0 + M4, f21);
        z2 = true;
        if (min2 >= f21 - ul.M(1.0f)) {
        }
        if (this.O0) {
        }
        if (this.G1 == null) {
        }
        f26 = this.M0;
        if (f26 >= 0.0f) {
        }
        f27 = f25;
        this.M0 = f84;
        this.N0 = false;
        float f852222 = max3;
        h(f84, M3, f852222, i3, canvas2, z7);
        float M102222 = f20 - ul.M(f23);
        float max122222 = Math.max(f24, (f22 - ul.M(12.0f)) - ul.M(36.0f));
        this.R = k(this.R, f852222, this.Q != null ? 1.0f : 0.0f, f27);
        str = this.Q;
        if (str == null) {
        }
        float measureText2222 = this.e.measureText(str);
        f28 = this.S;
        if (f28 > 0.0f) {
        }
        this.S = measureText2222;
        float M112222 = ul.M(36.0f);
        float M122222 = ul.M(10.0f) + M102222 + ul.M(20.0f) + ul.M(6.0f) + this.S + ul.M(12.0f);
        float f862222 = M112222 + max122222;
        RectF rectF62222 = this.T;
        rectF62222.set(M102222, max122222, ul.M(1.0f) + M122222 + ul.M(8.0f) + ul.M(20.0f) + ul.M(9.0f), f862222);
        this.U.set(M102222, max122222, M122222, f862222);
        this.V.set(M122222, max122222, rectF62222.right, f862222);
        f29 = this.B0;
        if (f29 <= 0.001f) {
        }
        vvcVar.D0 = false;
        vvcVar.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int c = (int) ((i - (c(i) * 2.0f)) - ul.M(28.0f));
        if (c != this.q0 && c > 0) {
            this.q0 = c;
            this.R0 = 0.0f;
            this.Q0 = 0.0f;
            this.p0 = a(this.M, this.d);
            q();
        }
        this.f1 = -1;
        if (getParent() instanceof View) {
            View view = (View) getParent();
            StringBuilder sb = new StringBuilder("VoiceLive: overlay bounds top=");
            sb.append(getTop());
            sb.append(" h=");
            sb.append(i2);
            sb.append(" parent h=");
            sb.append(view.getHeight());
            to9.s((getTop() == 0 && i2 == view.getHeight()) ? " (full-screen ok)" : "  ← NOT full-screen: a strip stays unblurred", sb);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z = false;
        if (!this.s0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.t1 = x;
            this.v1 = y;
            this.u1 = y;
            this.x1 = false;
            boolean isEmpty = this.n0.trim().isEmpty();
            int o = o(x, y);
            this.o1 = o;
            if (o < 0) {
                int n = isEmpty ? -1 : n(x, y);
                this.o1 = n;
                o = n;
            }
            if (o < 0 && this.g1.contains(x, y)) {
                z = true;
            }
            this.w1 = z;
            if (z) {
                VelocityTracker velocityTracker2 = this.y1;
                if (velocityTracker2 == null) {
                    velocityTracker2 = VelocityTracker.obtain();
                    this.y1 = velocityTracker2;
                }
                velocityTracker2.clear();
                this.y1.addMovement(motionEvent);
                this.G0 = 0.0f;
            }
            invalidate();
            return true;
        }
        byte b = 2;
        if (actionMasked == 1) {
            int i = this.o1;
            this.o1 = -1;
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
                    post(new lqc(this, i, b));
                }
            }
            if (this.w1 && this.x1 && (velocityTracker = this.y1) != null) {
                velocityTracker.addMovement(motionEvent);
                this.y1.computeCurrentVelocity(1);
                this.G0 = -this.y1.getYVelocity();
            }
            this.x1 = false;
            this.w1 = false;
            invalidate();
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return true;
            }
            this.o1 = -1;
            this.x1 = false;
            this.w1 = false;
            invalidate();
            return true;
        }
        int i2 = this.o1;
        int i3 = this.z1;
        if (i2 >= 0) {
            int o3 = o(x, y);
            if (o3 < 0) {
                o3 = n(x, y);
            }
            if (o3 != this.o1 && Math.hypot(x - this.t1, y - this.u1) > i3) {
                this.o1 = -1;
            }
        }
        if (this.w1) {
            this.y1.addMovement(motionEvent);
            if (!this.x1 && Math.abs(y - this.u1) > i3) {
                this.x1 = true;
                this.X0 = false;
                this.v1 = y;
            }
            if (this.x1) {
                this.F0 -= y - this.v1;
                this.v1 = y;
            }
        }
        invalidate();
        return true;
    }

    public final void q() {
        if (this.q0 <= 0) {
            return;
        }
        if (this.n0.isEmpty()) {
            this.o0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.n0);
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            uvc uvcVar = (uvc) obj;
            int i2 = uvcVar.b;
            if (i2 > uvcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new nq3(uvcVar, (byte) 2), uvcVar.a, uvcVar.b, 65569);
            }
        }
        int i3 = this.B1;
        if (i3 >= 0 && i3 < spannableString.length()) {
            spannableString.setSpan(new hvc((byte) 1), this.B1, spannableString.length(), 33);
        }
        this.o0 = a(spannableString, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(String str) {
        if (str == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        StaticLayout staticLayout = this.o0;
        this.G1 = staticLayout;
        this.F1 = uptimeMillis;
        int i = 1;
        if (this.S0) {
            this.P0 = true;
        }
        float f = this.K0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.L0 = f - this.F0;
        this.K0 = -1.0f;
        this.J0 = -1.0f;
        this.H0 = 0.0f;
        this.I0 = 0.0f;
        this.X0 = true;
        this.G0 = 0.0f;
        this.N0 = true;
        if (staticLayout != null) {
            Random random = new Random();
            int i2 = a2;
            float f2 = 0.45f;
            float f3 = 0.5f;
            int[] iArr = {i2, qo2.f(0.45f, i2, -1), qo2.f(0.5f, a2, -10493697), -1};
            int i3 = 0;
            while (i3 < this.G1.getLineCount()) {
                float lineLeft = this.G1.getLineLeft(i3);
                float lineRight = this.G1.getLineRight(i3);
                float lineTop = this.G1.getLineTop(i3);
                float lineBottom = this.G1.getLineBottom(i3);
                float f4 = lineRight - lineLeft;
                float f5 = f2;
                float f6 = f3;
                int min = (int) Math.min(140.0f, f4 / ul.M(2.6f));
                int i4 = 0;
                while (i4 < min) {
                    float e = er8.e(random, f4, lineLeft);
                    float nextFloat = (random.nextFloat() * 0.6f) + 0.2f;
                    int i5 = i;
                    float B = f10.B(e, Math.max(i, this.q0), 520.0f, uptimeMillis);
                    float nextFloat2 = ((random.nextFloat() - f6) * ul.M(36.0f)) / 1000.0f;
                    long j = uptimeMillis;
                    float f7 = (-((random.nextFloat() * ul.M(34.0f)) + ul.M(10.0f))) / 1000.0f;
                    float e3 = er8.e(random, 380.0f, 480.0f);
                    float f8 = iArr[random.nextInt(4)];
                    float g = iq1.g(0.75f, random.nextFloat(), ul.O(f5));
                    float[] fArr = new float[8];
                    fArr[0] = e;
                    fArr[i5] = (nextFloat * (lineBottom - lineTop)) + lineTop;
                    fArr[2] = nextFloat2;
                    fArr[3] = f7;
                    fArr[4] = B;
                    fArr[5] = e3;
                    fArr[6] = f8;
                    fArr[7] = g;
                    this.H1.add(fArr);
                    i4++;
                    i = i5;
                    uptimeMillis = j;
                    random = random;
                }
                i3++;
                f3 = f6;
                f2 = f5;
            }
        }
        long j2 = uptimeMillis;
        this.n0 = "";
        ArrayList arrayList = this.r0;
        arrayList.clear();
        this.D1 = i;
        setText(str);
        this.D1 = false;
        if (this.o0 != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                uvc uvcVar = (uvc) obj;
                if (uvcVar.a < this.n0.length()) {
                    uvcVar.c = j2 + ((long) (b((this.o0.getPrimaryHorizontal(Math.max(uvcVar.a, Math.min(uvcVar.b, this.n0.length()) - 1)) + ul.M(60.0f)) / ez6.e(120.0f, this.q0, 1)) * 520.0f)) + 60;
                    uvcVar.d = 0.0f;
                }
            }
        }
        invalidate();
    }

    public final void s() {
        Object obj;
        if (Build.VERSION.SDK_INT >= 29 && (obj = this.g0) != null) {
            un0.f(obj).discardDisplayList();
        }
        this.g0 = null;
        this.h0 = -1.0f;
    }

    public void setAccent(int i) {
        this.l0 = i | (-16777216);
    }

    public void setBusy(boolean z) {
        if (this.C1 == z) {
            return;
        }
        this.C1 = z;
        this.E1 = SystemClock.uptimeMillis();
        if (!z) {
            this.c.setShader(null);
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.c0 = strArr;
        invalidate();
    }

    public void setEditMenuProgress(float f) {
        this.T1 = f;
        invalidate();
    }

    public void setEditPillHidden(boolean z) {
        this.S1 = z;
        if (!z) {
            this.T1 = 0.0f;
            if (this.S0) {
                this.A1 = null;
            }
            String str = this.A1;
            if (str != null) {
                this.A1 = null;
                setText(str);
            }
        }
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.Q = charSequence2;
        if (this.B0 < 0.01f) {
            this.R = charSequence2 != null ? 1.0f : 0.0f;
            this.S = 0.0f;
        }
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.b0 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.a1 = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.c1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.N)) {
            return;
        }
        this.N = str;
        if (str == null) {
            str = this.L;
        }
        jy jyVar = this.O;
        if (jyVar == null) {
            jy jyVar2 = new jy(this, this.d.getTextSize());
            this.O = jyVar2;
            jyVar2.i(str, false);
        } else {
            jyVar.i(str, true);
        }
        invalidate();
    }

    public void setReview(boolean z) {
        this.S0 = z;
        invalidate();
    }

    public void setStyleIcon(Drawable drawable) {
        Drawable drawable2 = this.K;
        if (drawable2 instanceof jm) {
            ((jm) drawable2).o(this);
        }
        this.K = drawable;
        if (drawable instanceof jm) {
            ((jm) drawable).b(this);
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
        if (i3 != this.B1) {
            this.B1 = i3;
            if (str3.equals(this.n0) && !this.S1) {
                q();
                invalidate();
            }
        }
        if (this.S1) {
            this.A1 = str3;
            return;
        }
        if (str3.equals(this.n0)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str4 = this.n0;
        int min2 = Math.min(str4.length(), str3.length());
        int i4 = 0;
        while (i4 < min2 && str4.charAt(i4) == str3.charAt(i4)) {
            i4++;
        }
        ArrayList arrayList2 = this.r0;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            uvc uvcVar = (uvc) arrayList2.get(size);
            if (uvcVar.a >= i4 || uptimeMillis - uvcVar.c > 1950) {
                arrayList2.remove(size);
            } else if (uvcVar.b > i4) {
                uvcVar.b = i4;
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
            uvc uvcVar2 = new uvc();
            uvcVar2.a = i4;
            uvcVar2.b = i6;
            if (this.D1) {
                z = z2;
                min = (i5 * 28) + 200 + uptimeMillis;
            } else {
                z = z2;
                min = (Math.min(i5, 5) * 45) + uptimeMillis;
            }
            uvcVar2.c = min;
            uvcVar2.d = 0.0f;
            if (this.D1 || i4 >= str4.length()) {
                str2 = str4;
                arrayList = arrayList3;
                z2 = z;
            } else {
                uvcVar2.d = 1.0f;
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
                                uvc uvcVar3 = (uvc) obj;
                                arrayList = arrayList3;
                                int i10 = uvcVar3.a;
                                if (i10 <= i4) {
                                    i2 = i9;
                                    if (i4 < Math.max(uvcVar3.b, i10 + 1)) {
                                        j = uvcVar3.c;
                                        break;
                                    }
                                } else {
                                    i2 = i9;
                                }
                                arrayList3 = arrayList;
                                str4 = str2;
                                i8 = i2;
                            }
                            uvcVar2.c = j;
                        } else {
                            str2 = str4;
                            arrayList = arrayList3;
                            uvcVar2.c = uptimeMillis;
                        }
                    }
                }
                z2 = z;
                if (z2) {
                }
            }
            arrayList2.add(uvcVar2);
            i5++;
            i4 = i6;
            arrayList3 = arrayList;
            str4 = str2;
        }
        this.n0 = str3;
        this.U0 = uptimeMillis;
        q();
        invalidate();
    }
}
