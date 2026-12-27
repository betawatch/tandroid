// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class v81 extends View implements ypd {
    public static final int[] d0;
    public static final int[] e0;
    public static long f0;
    public static Long g0;
    public static Long h0;
    public final Paint H;
    public RectF I;
    private Path J;
    public final Paint K;
    public final Paint L;
    public final LinearGradient M;
    public final LinearGradient N;
    public final Matrix O;
    public final Matrix P;
    public final hp Q;
    public final hp R;
    public final hp S;
    public final hp T;
    public ndb U;
    public boolean V;
    public boolean W;
    public final RectF a;
    public int a0;
    public final RectF b;
    public int[] b0;
    public final RectF c;
    public float[] c0;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final go n;
    public boolean r;
    public final go s;
    public final t81[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = fqd.Uj;
        int i2 = fqd.Qj;
        int i3 = fqd.Rj;
        int i4 = fqd.Yj;
        int i5 = fqd.Vj;
        int i6 = fqd.Sj;
        int i7 = fqd.Wj;
        int i8 = fqd.Zj;
        int i9 = fqd.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        f0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v81(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        c93 c93Var = c93.h;
        this.n = new go(750L, this, c93Var);
        this.r = false;
        this.s = new go(650L, this, c93Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        hp hpVar = new hp(false, true, true);
        this.Q = hpVar;
        hp hpVar2 = new hp(false, true, true);
        this.R = hpVar2;
        hp hpVar3 = new hp(false, true, true);
        this.S = hpVar3;
        hp hpVar4 = new hp(false, true, true);
        this.T = hpVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new t81[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(fqd.v0(null, fqd.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        hpVar.n(0.2f, 450L, c93Var);
        hpVar.B = 0.6f;
        hpVar.u(fqd.v0(null, fqd.A6, false));
        hpVar.x(an.o());
        hpVar.w(an.M(32.0f));
        hpVar.b = 17;
        hpVar2.n(0.6f, 450L, c93Var);
        hpVar2.B = 0.6f;
        hpVar2.u(fqd.v0(null, fqd.s6, false));
        hpVar2.w(an.M(12.0f));
        hpVar2.b = 17;
        hpVar3.n(0.2f, 450L, c93Var);
        hpVar3.B = 0.6f;
        hpVar3.a.setShader(linearGradient2);
        hpVar3.x(an.o());
        hpVar3.w(an.M(32.0f));
        hpVar3.b = 17;
        hpVar4.n(0.6f, 450L, c93Var);
        hpVar4.B = 0.6f;
        hpVar4.a.setShader(linearGradient2);
        hpVar4.x(an.o());
        hpVar4.w(an.M(12.0f));
        hpVar4.b = 17;
        int i3 = 0;
        while (true) {
            t81[] t81VarArr = this.w;
            if (i3 >= t81VarArr.length) {
                return;
            }
            t81 t81Var = new t81(this);
            t81VarArr[i3] = t81Var;
            int s = fqd.s(fqd.v0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int s2 = fqd.s(fqd.v0(null, iArr[i3], false), 822083583);
            Typeface typeface = an.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            t81Var.v = radialGradient;
            Matrix matrix = new Matrix();
            t81Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            t81Var.q.setShader(t81Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, hp hpVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        hpVar.C = (int) (f4 * 255.0f);
        hpVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        hpVar.draw(canvas);
        canvas.restore();
        hpVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return q28.d3;
    }

    public abstract void c(int i, boolean z);

    public int d() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0721, code lost:
    
        if (r1.equals(r8) != false) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x060f A[EDGE_INSN: B:99:0x060f->B:100:0x060f BREAK  A[LOOP:0: B:22:0x00fa->B:30:0x05f1], SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        int i;
        float f3;
        char c2;
        int i2;
        t81[] t81VarArr;
        float f4;
        boolean z;
        boolean z2;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        float f5;
        float f6;
        float f7;
        float f8;
        RectF rectF4;
        float f9;
        float f10;
        RectF rectF5;
        float[] fArr;
        float f11;
        float f12;
        float f13;
        int i3;
        float f14;
        RectF rectF6;
        float f15;
        char c3;
        float f16;
        hp hpVar;
        float f17;
        float f18;
        RectF rectF7;
        t81 t81Var;
        Canvas canvas2 = canvas;
        float f19 = this.n.f(false, this.h ? 1.0f : 0.0f);
        float f20 = this.s.f(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float V1 = an.V1(0.0f, an.O(d()), f20);
        rectF8.inset(V1, V1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float V12 = an.V1(an.O(38.0f), an.O(10.0f), Math.max(f19, f20));
        rectF10.inset(V12, V12);
        float Y1 = an.Y1(f19, 0, an.M(60.0f));
        if (g0 == null) {
            g0 = Long.valueOf(System.currentTimeMillis());
        }
        boolean z3 = this.h;
        Long l = h0;
        if (z3) {
            if (l != null) {
                h0 = null;
            }
        } else if (l == null) {
            h0 = Long.valueOf(System.currentTimeMillis());
        }
        float currentTimeMillis = ((h0 == null ? System.currentTimeMillis() : r9.longValue()) - g0.longValue()) * 0.6f;
        float[] fArr2 = this.x;
        km2.a(currentTimeMillis % 5400.0f, fArr2);
        float f21 = fArr2[0];
        float f22 = fArr2[1];
        if (f19 > 0.0f) {
            c = 1;
            Paint paint = this.H;
            paint.setStrokeWidth(V12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * f19));
            i = 0;
            f = f20;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - V12) / 2.0f, paint);
            paint.setAlpha(alpha);
        } else {
            f = f20;
            c = 1;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
            if (f <= 0.0f) {
                c2 = 0;
                i2 = i;
                while (true) {
                    t81VarArr = this.w;
                    if (i2 < t81VarArr.length) {
                        break;
                    }
                    t81 t81Var2 = t81VarArr[i2];
                    km2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f21), f22);
                    float min2 = Math.min(Math.max(fArr2[c], f21), f22);
                    if (f19 < f3 || min < min2) {
                        char c4 = c2;
                        float f23 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (f19 <= f2) {
                            boolean z4 = i;
                            float f24 = t81Var2.e.f(z4, t81Var2.c);
                            abs = t81Var2.f.f(z4, t81Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f23 = f24;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (f19 < f3) {
                                rectF3 = rectF10;
                                f23 = an.V1((((float) Math.floor(f22 / 360.0f)) * 360.0f) + t81Var2.e.f(z5, t81Var2.c), f23, f19);
                                abs = an.V1(t81Var2.f.f(z5, t81Var2.d), abs, f19);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (t81Var2.e.i || t81Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f25 = f3 - f;
                        float f26 = f3 - f19;
                        f5 = V12;
                        hp hpVar2 = t81Var2.k;
                        f6 = f19;
                        Paint paint2 = t81Var2.s;
                        Paint paint3 = t81Var2.q;
                        RectF rectF11 = t81Var2.E.y;
                        RectF rectF12 = t81Var2.u;
                        f7 = Y1;
                        f8 = f21;
                        float f27 = t81Var2.o.f(false, t81Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-an.M(9.0f)) * f27, f27 * (-an.M(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f23))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f23))) / 4.0d) + rectF12.centerY());
                        float f28 = t81Var2.h.f(false, t81Var2.g) * f25 * f26;
                        float f29 = t81Var2.m.f(false, t81Var2.l);
                        paint3.setAlpha((int) (f25 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, q28.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = f28;
                            RectF rectF14 = rectF2;
                            f10 = f22;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            t81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f26 / 0.75f) - 0.75f) * f29);
                            t81Var = t81Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, t81Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            hpVar = hpVar2;
                            f18 = width2;
                            f15 = 0.0f;
                        } else {
                            rectF4 = rectF2;
                            f9 = f28;
                            f10 = f22;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            float min3 = Math.min(Math.min(f7, (rectF12.width() - rectF3.width()) / 4.0f), (float) ((rectF3.width() / 2.0f) * (abs / 180.0f) * 3.141592653589793d));
                            float width3 = (rectF12.width() - rectF3.width()) / 2.0f;
                            if (t81Var2.x == f23 && t81Var2.y == abs && t81Var2.z == min3 && t81Var2.A == width3 && t81Var2.B == rectF12.width() && t81Var2.C == rectF12.centerX() && t81Var2.D == rectF12.centerY()) {
                                f11 = f23;
                            } else {
                                t81Var2.x = f23;
                                t81Var2.y = abs;
                                t81Var2.z = min3;
                                t81Var2.A = width3;
                                t81Var2.B = rectF12.width();
                                t81Var2.C = rectF12.centerX();
                                t81Var2.D = rectF12.centerY();
                                float f30 = f23 - abs;
                                float f31 = f23 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f32 = min3 * 2.0f;
                                f11 = f23;
                                float width4 = (min3 / ((float) ((rectF12.width() - f32) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f32) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                t81Var2.p.rewind();
                                float f33 = f31 - f30;
                                if (f33 >= 0.5f) {
                                    if (z6) {
                                        f12 = f31;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = g09.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f34 = (float) d2;
                                        float f35 = (float) sin;
                                        rectF11.set(f34 - min3, f35 - min3, f34 + min3, f35 + min3);
                                        t81Var2.p.arcTo(rectF11, (f30 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f31;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    t81Var2.p.arcTo(rectF12, f30 + width4, f33 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f36 = f12 - width4;
                                        float d4 = (float) g09.d(f(f36), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f36)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        t81Var2.p.arcTo(rectF11, f36, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) g09.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        t81Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    t81Var2.p.arcTo(rectF6, f12 - width5, -(f33 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f37 = f30 + width5;
                                        double d8 = g09.d(f(f37), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f37)) * d7) + rectF6.centerY();
                                        float f38 = (float) d8;
                                        float f39 = (float) sin4;
                                        rectF11.set(f38 - min3, f39 - min3, f38 + min3, f39 + min3);
                                        t81Var2.p.arcTo(rectF11, f37 + 180.0f, 90.0f);
                                    }
                                    t81Var2.p.close();
                                    t81Var2.p.computeBounds(t81Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    t81Var2.w.reset();
                                    t81Var2.w.setTranslate(centerX, centerY);
                                    t81Var2.v.setLocalMatrix(t81Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, q28.d4, 31);
                                    canvas2.drawPath(t81Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    hpVar = hpVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    t81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    t81Var = t81Var2;
                                    canvas2 = canvas;
                                    canvas2.restore();
                                }
                            }
                            f13 = f7;
                            i3 = i2;
                            f14 = abs;
                            rectF6 = rectF3;
                            float centerX2 = rectF12.centerX();
                            float centerY2 = rectF5.centerY();
                            rectF12.width();
                            t81Var2.w.reset();
                            t81Var2.w.setTranslate(centerX2, centerY2);
                            t81Var2.v.setLocalMatrix(t81Var2.w);
                            canvas2.saveLayerAlpha(rectF12, q28.d4, 31);
                            canvas2.drawPath(t81Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f26 / 0.75f) - 0.75f) * f29;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            hpVar = hpVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            t81Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            t81Var = t81Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float f40 = t81Var.j.f(false, t81Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (f40 != f3) {
                            canvas2.save();
                            canvas2.scale(f40, f40, rectF7.centerX(), rectF7.centerY());
                        }
                        hpVar.C = (int) (f9 * 255.0f);
                        hpVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        hpVar.draw(canvas2);
                        if (f40 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = f19;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = V12;
                        f7 = Y1;
                        f8 = f21;
                        fArr = fArr2;
                        f10 = f22;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    V12 = f5;
                    f22 = f10;
                    rectF10 = rectF3;
                    f19 = f6;
                    Y1 = f7;
                    f21 = f8;
                    fArr2 = fArr;
                    rectF8 = rectF5;
                    rectF9 = rectF4;
                    c = 1;
                    f2 = 0.0f;
                    i = 0;
                }
                float f41 = f19;
                RectF rectF15 = rectF8;
                RectF rectF16 = rectF9;
                float f42 = V12;
                f4 = f;
                hp hpVar3 = this.R;
                hp hpVar4 = this.Q;
                z = this.d;
                if (z) {
                    float f43 = (f3 - f4) * (f3 - f41);
                    a(canvas2, hpVar4, rectF15.centerX(), rectF15.centerY() - an.O(5.0f), 1.0f, f43);
                    a(canvas, hpVar3, rectF15.centerX(), an.O(22.0f) + rectF15.centerY(), 1.0f, f43);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f44 = f3 - f41;
                        float centerX3 = rectF15.centerX() - an.V1(0.0f, an.O(4.0f), f4);
                        float centerY3 = rectF15.centerY() - an.V1(an.O(5.0f), 0.0f, f4);
                        float f45 = f3;
                        float V13 = an.V1(f45, 2.25f, f4);
                        float f46 = f44 * f4;
                        a(canvas, this.S, centerX3, centerY3, V13, f46);
                        float f47 = (f45 - f4) * f44;
                        a(canvas, hpVar4, centerX3, centerY3, V13, f47);
                        float V14 = an.V1(0.0f, an.O(26.0f), f4) + rectF15.centerX();
                        float V15 = an.V1(an.O(22.0f), -an.O(18.0f), f4) + rectF15.centerY();
                        float V16 = an.V1(1.0f, 1.4f, f4);
                        a(canvas, this.T, V14, V15, V16, f46);
                        a(canvas, hpVar3, V14, V15, V16, f47);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.U == null) {
                        ndb ndbVar = new ndb(25);
                        this.U = ndbVar;
                        ndbVar.N = 100;
                        ndbVar.L = z2;
                        ndbVar.G = z2;
                        ndbVar.J = false;
                        ndbVar.H = z2;
                        ndbVar.r = (byte) 18;
                        ndbVar.B = false;
                        ndbVar.j = an.M(80.0f);
                        ndb ndbVar2 = this.U;
                        ndbVar2.w = 0.85f;
                        ndbVar2.v = 0.85f;
                        ndbVar2.u = 0.85f;
                        ndbVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.I;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), an.M(150.0f)));
                    this.U.a.set(0.0f, 0.0f, min4, min4);
                    this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
                    this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.U.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
                    this.U.e(canvas, f4);
                    int i4 = (int) (f4 * 255.0f);
                    Paint paint4 = this.L;
                    paint4.setAlpha(i4);
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint4);
                    canvas.restore();
                    Paint paint5 = this.K;
                    paint5.setStrokeWidth(f42);
                    paint5.setAlpha(i4);
                    canvas.drawCircle(rectF15.centerX(), rectF15.centerY(), (rectF15.width() - f42) / 2.0f, paint5);
                    RectF rectF18 = this.I;
                    if (rectF18 == null || !rectF18.equals(rectF)) {
                        RectF rectF19 = this.I;
                        if (rectF19 == null) {
                            rectF19 = new RectF();
                            this.I = rectF19;
                        }
                        rectF19.set(rectF);
                        this.J.rewind();
                        if (!z) {
                            this.J.moveTo(rectF15.width() * 0.348f, rectF15.height() * 0.538f);
                            this.J.lineTo(rectF15.width() * 0.447f, rectF15.height() * 0.636f);
                            this.J.lineTo(rectF15.width() * 0.678f, rectF15.height() * 0.402f);
                        } else if (z == z2) {
                            this.J.moveTo(rectF15.width() * 0.2929f, rectF15.height() * 0.4369f);
                            this.J.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.J.lineTo(rectF15.width() * 0.4691f, rectF15.height() * 0.4369f);
                            this.J.moveTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.J.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.6548f);
                            this.J.moveTo(rectF15.width() * 0.5214f, rectF15.height() * 0.5821f);
                            this.J.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.J.lineTo(rectF15.width() * 0.6976f, rectF15.height() * 0.5821f);
                            this.J.moveTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.J.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.3643f);
                        }
                        this.J.offset(rectF15.left, rectF15.top);
                    }
                    if (!z) {
                        paint5.setStrokeWidth(an.O(10.0f));
                        canvas.drawPath(this.J, paint5);
                    }
                }
                if (this.W) {
                    return;
                }
                invalidate();
                return;
            }
        }
        c2 = c;
        i2 = i;
        while (true) {
            t81VarArr = this.w;
            if (i2 < t81VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            V12 = f5;
            f22 = f10;
            rectF10 = rectF3;
            f19 = f6;
            Y1 = f7;
            f21 = f8;
            fArr2 = fArr;
            rectF8 = rectF5;
            rectF9 = rectF4;
            c = 1;
            f2 = 0.0f;
            i = 0;
        }
        float f412 = f19;
        RectF rectF152 = rectF8;
        RectF rectF162 = rectF9;
        float f422 = V12;
        f4 = f;
        hp hpVar32 = this.R;
        hp hpVar42 = this.Q;
        z = this.d;
        if (z) {
        }
        if (f4 > 0.0f) {
        }
        if (this.W) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r1 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        if (r0 != false) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RectF rectF = this.b;
        float a = izg.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + an.M(14.0f)) {
            i = 0;
            while (true) {
                t81[] t81VarArr = this.w;
                if (i >= t81VarArr.length) {
                    break;
                }
                t81 t81Var = t81VarArr[i];
                float f = t81Var.c;
                float f2 = t81Var.d;
                if (atan2 >= f - f2 && atan2 <= f + f2) {
                    break;
                }
                i++;
            }
        }
        i = -1;
        if (motionEvent.getAction() == 0) {
            setSelected(i);
            if (i >= 0) {
                c(i, i != -1);
                if (getParent() != null && this.V) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        } else {
            if (motionEvent.getAction() != 2) {
                if (motionEvent.getAction() == 1) {
                    boolean z = i != -1;
                    setSelected(-1);
                    c(i, false);
                } else if (motionEvent.getAction() == 3) {
                    setSelected(-1);
                    c(i, false);
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            c(i, i != -1);
            setSelected(i);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, boolean z, u81... u81VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        t81 t81Var;
        float f4;
        t81[] t81VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        u81[] u81VarArr2 = u81VarArr;
        go goVar = this.n;
        go goVar2 = this.s;
        hp hpVar = this.T;
        hp hpVar2 = this.S;
        hp hpVar3 = this.R;
        hp hpVar4 = this.Q;
        t81[] t81VarArr2 = this.w;
        float f8 = 1.0f;
        if (u81VarArr2 == null || u81VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                goVar.f(true, 0.0f);
                goVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            hpVar2.t(hpVar4.i, false, z2);
            hpVar4.t("0", z, z2);
            hpVar2.t("0", z, z2);
            hpVar.t(hpVar3.i, false, z2);
            hpVar3.t("KB", z, z2);
            hpVar.t("KB", z, z2);
            for (t81 t81Var2 : t81VarArr2) {
                t81Var2.g = 0.0f;
                if (!z) {
                    t81Var2.h.f(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            goVar.f(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = u81VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < u81VarArr2.length) {
            if (u81VarArr2[i2] == null) {
                u81 u81Var = new u81();
                u81VarArr2[i2] = u81Var;
                j3 = j4;
                u81Var.c = 0L;
            } else {
                j3 = j4;
            }
            u81 u81Var2 = u81VarArr2[i2];
            u81Var2.a = i2;
            boolean z5 = u81Var2.b;
            if (z5) {
                j3 += u81Var2.c;
            }
            if (u81Var2.c <= 0 || !z5) {
                length--;
            }
            i2++;
            j4 = j3;
        }
        long j5 = j4;
        if (j5 <= 0) {
            this.h = false;
            this.r = j <= 0;
            if (z) {
                z4 = true;
            } else {
                z4 = true;
                goVar.f(true, 0.0f);
                goVar2.f(true, this.r ? 1.0f : 0.0f);
            }
            hpVar2.t(hpVar4.i, false, z4);
            hpVar4.t("0", z, z4);
            hpVar2.t("0", z, z4);
            hpVar.t(hpVar3.i, false, z4);
            hpVar3.t("KB", z, z4);
            hpVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < t81VarArr2.length) {
                t81 t81Var3 = t81VarArr2[i3];
                t81Var3.g = 0.0f;
                if (!z) {
                    t81Var3.h.f(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        t81[] t81VarArr3 = t81VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < u81VarArr2.length) {
            u81 u81Var3 = u81VarArr2[i4];
            if (u81Var3 == null || !u81Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = u81Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = t81VarArr3.length;
        int[] iArr = this.b0;
        if (iArr == null || iArr.length != u81VarArr2.length) {
            this.b0 = new int[u81VarArr2.length];
        }
        float[] fArr2 = this.c0;
        if (fArr2 == null || fArr2.length != u81VarArr2.length) {
            this.c0 = new float[u81VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = u81VarArr2.length;
            f = f9;
            fArr = this.c0;
            if (i6 >= length3) {
                break;
            }
            u81 u81Var4 = u81VarArr2[i6];
            int i7 = i6;
            if (u81Var4 != null) {
                t81VarArr = t81VarArr3;
                if (u81Var4.b) {
                    f5 = u81Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    t81VarArr3 = t81VarArr;
                }
            } else {
                t81VarArr = t81VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            t81VarArr3 = t81VarArr;
        }
        t81[] t81VarArr4 = t81VarArr3;
        an.f3(fArr, this.b0);
        if (!this.d) {
            Arrays.sort(u81VarArr2, new wa((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > u81VarArr2.length) {
                    break;
                }
                u81 u81Var5 = u81VarArr2[i8];
                if (u81Var5.a == u81VarArr2.length - 1) {
                    u81 u81Var6 = u81VarArr2[0];
                    u81VarArr2[0] = u81Var5;
                    u81VarArr2[i8] = u81Var6;
                    break;
                }
                i8++;
            }
        }
        if (length < 2) {
            length = 0;
        }
        float f10 = 360.0f - (length * 2.0f);
        int i9 = 0;
        int i10 = 0;
        float f11 = 0.0f;
        while (i9 < u81VarArr2.length) {
            u81 u81Var7 = u81VarArr2[i9];
            int i11 = u81Var7.a;
            int i12 = i9;
            float f12 = !u81Var7.b ? 0.0f : u81Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.b0[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            t81 t81Var4 = t81VarArr4[i11];
            hp hpVar5 = hpVar;
            hp hpVar6 = hpVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            t81Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.b0[i11] < 100) {
                    f3 = f8;
                    t81Var4.i = f3;
                    t81Var4.l = f8;
                    if (z) {
                        go goVar3 = t81Var4.h;
                        z3 = true;
                        goVar3.f(true, f14);
                        t81 t81Var5 = t81VarArr4[i11];
                        t81Var5.j.f(true, t81Var5.i);
                        t81 t81Var6 = t81VarArr4[i11];
                        t81Var6.m.f(true, t81Var6.l);
                    } else {
                        z3 = true;
                    }
                    t81Var = t81VarArr4[i11];
                    if (t81Var.g > 0.0f) {
                        t81Var.k.t(spannableStringBuilder, z, z3);
                    }
                    if (f2 < 0.02f || f2 <= 0.0f) {
                        f8 = 1.0f;
                        f4 = (1.0f - ((i5 * 0.02f) - f)) * f2;
                    } else {
                        f4 = 0.02f;
                        f8 = 1.0f;
                    }
                    float f15 = (i10 * 2.0f) + (f11 * f13);
                    float f16 = (f4 * f13) + f15;
                    if (f4 > 0.0f) {
                        t81 t81Var7 = t81VarArr4[i11];
                        t81Var7.c = (f15 + f16) / 2.0f;
                        t81Var7.d = Math.abs(f16 - f15) / 2.0f;
                        t81 t81Var8 = t81VarArr4[i11];
                        t81Var8.g = 0.0f;
                        if (!z) {
                            t81Var8.e.f(true, t81Var8.c);
                            t81 t81Var9 = t81VarArr4[i11];
                            t81Var9.f.f(true, t81Var9.d);
                            t81 t81Var10 = t81VarArr4[i11];
                            t81Var10.h.f(true, t81Var10.g);
                        }
                    } else {
                        t81 t81Var11 = t81VarArr4[i11];
                        t81Var11.c = (f15 + f16) / 2.0f;
                        t81Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            t81 t81Var12 = t81VarArr4[i11];
                            t81Var12.e.f(true, t81Var12.c);
                            t81 t81Var13 = t81VarArr4[i11];
                            t81Var13.f.f(true, t81Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    u81VarArr2 = u81VarArr;
                    hpVar2 = hpVar6;
                    hpVar = hpVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            t81Var4.i = f3;
            t81Var4.l = f8;
            if (z) {
            }
            t81Var = t81VarArr4[i11];
            if (t81Var.g > 0.0f) {
            }
            if (f2 < 0.02f) {
            }
            f8 = 1.0f;
            f4 = (1.0f - ((i5 * 0.02f) - f)) * f2;
            float f152 = (i10 * 2.0f) + (f11 * f13);
            float f162 = (f4 * f13) + f152;
            if (f4 > 0.0f) {
            }
            i9 = i12 + 1;
            u81VarArr2 = u81VarArr;
            hpVar2 = hpVar6;
            hpVar = hpVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        hp hpVar7 = hpVar;
        hp hpVar8 = hpVar2;
        String[] split = an.j0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        hpVar4.t(str, z, true);
        hpVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (goVar2.c > 0.0f) {
            hpVar8.t(hpVar4.i, z, true);
            hpVar7.t(hpVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            goVar2.f(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            t81[] t81VarArr = this.w;
            if (i >= t81VarArr.length) {
                return;
            }
            t81 t81Var = t81VarArr[i];
            if (t81Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    t81Var.b = dzb.d(iArr[i], an.M(16.0f), an.M(16.0f), -1);
                } else {
                    t81Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.W = false;
        while (true) {
            t81[] t81VarArr = this.w;
            if (i >= t81VarArr.length) {
                return;
            }
            Bitmap bitmap = t81VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                t81VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(b());
        int M2 = an.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.O;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.M.setLocalMatrix(matrix);
        Matrix matrix2 = this.P;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.N.setLocalMatrix(matrix2);
        ndb ndbVar = this.U;
        if (ndbVar != null) {
            ndbVar.a.set(0.0f, 0.0f, an.M(140.0f), an.M(140.0f));
            this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
            this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.U.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
    }

    public void setInterceptTouch(boolean z) {
        this.V = z;
    }

    public void setSelected(int i) {
        if (i == this.a0) {
            return;
        }
        int i2 = 0;
        while (true) {
            t81[] t81VarArr = this.w;
            if (i2 >= t81VarArr.length) {
                this.a0 = i;
                invalidate();
                return;
            }
            if (i == i2 && t81VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            t81VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.H.setColor(fqd.v0(null, fqd.c6, false));
            try {
                hp hpVar = this.Q;
                if (hpVar != null) {
                    hpVar.u(fqd.v0(null, fqd.A6, false));
                }
                hp hpVar2 = this.R;
                if (hpVar2 != null) {
                    hpVar2.u(fqd.v0(null, fqd.s6, false));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
