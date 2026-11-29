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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class z61 extends View implements tqb {
    public static final int[] a0;
    public static final int[] b0;
    public static long c0;
    public static Long d0;
    public static Long e0;
    public final Paint E;
    public RectF F;
    private Path G;
    public final Paint H;
    public final Paint I;
    public final LinearGradient J;
    public final LinearGradient K;
    public final Matrix L;
    public final Matrix M;
    public final io N;
    public final io O;
    public final io P;
    public final io Q;
    public yxa R;
    public boolean S;
    public boolean T;
    public int U;
    public int[] V;
    public float[] W;
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final mn n;
    public boolean r;
    public final mn s;
    public final x61[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = brb.ck;
        int i2 = brb.Yj;
        int i3 = brb.Zj;
        int i4 = brb.gk;
        int i5 = brb.dk;
        int i6 = brb.ak;
        int i7 = brb.ek;
        int i8 = brb.hk;
        int i9 = brb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{R.raw.cache_photos, R.raw.cache_videos, R.raw.cache_documents, R.raw.cache_music, R.raw.cache_videos, R.raw.cache_music, R.raw.cache_stickers, R.raw.cache_profile_photos, R.raw.cache_other, R.raw.cache_other, R.raw.cache_documents};
        c0 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        r53 r53Var = r53.h;
        this.n = new mn(750L, this, r53Var);
        this.r = false;
        this.s = new mn(650L, this, r53Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        io ioVar = new io(false, true, true);
        this.N = ioVar;
        io ioVar2 = new io(false, true, true);
        this.O = ioVar2;
        io ioVar3 = new io(false, true, true);
        this.P = ioVar3;
        io ioVar4 = new io(false, true, true);
        this.Q = ioVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new x61[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(brb.w0(null, brb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        ioVar.n(0.2f, 450L, r53Var);
        ioVar.B = 0.6f;
        ioVar.u(brb.w0(null, brb.G6, false));
        ioVar.x(hm.o());
        ioVar.w(hm.L(32.0f));
        ioVar.b = 17;
        ioVar2.n(0.6f, 450L, r53Var);
        ioVar2.B = 0.6f;
        ioVar2.u(brb.w0(null, brb.y6, false));
        ioVar2.w(hm.L(12.0f));
        ioVar2.b = 17;
        ioVar3.n(0.2f, 450L, r53Var);
        ioVar3.B = 0.6f;
        ioVar3.a.setShader(linearGradient2);
        ioVar3.x(hm.o());
        ioVar3.w(hm.L(32.0f));
        ioVar3.b = 17;
        ioVar4.n(0.6f, 450L, r53Var);
        ioVar4.B = 0.6f;
        ioVar4.a.setShader(linearGradient2);
        ioVar4.x(hm.o());
        ioVar4.w(hm.L(12.0f));
        ioVar4.b = 17;
        int i3 = 0;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i3 >= x61VarArr.length) {
                return;
            }
            x61 x61Var = new x61(this);
            x61VarArr[i3] = x61Var;
            int v = brb.v(brb.w0(null, iArr[i3], false), ConnectionsManager.FileTypeAudio);
            int v2 = brb.v(brb.w0(null, iArr[i3], false), 822083583);
            Typeface typeface = hm.a;
            RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
            x61Var.v = radialGradient;
            Matrix matrix = new Matrix();
            x61Var.w = matrix;
            radialGradient.setLocalMatrix(matrix);
            x61Var.q.setShader(x61Var.v);
            i3++;
        }
    }

    public static void a(Canvas canvas, io ioVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        ioVar.C = (int) (f4 * 255.0f);
        ioVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        ioVar.draw(canvas);
        canvas.restore();
        ioVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return op7.d3;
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
        x61[] x61VarArr;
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
        io ioVar;
        float f17;
        float f18;
        RectF rectF7;
        x61 x61Var;
        Canvas canvas2 = canvas;
        float e = this.n.e(false, this.h ? 1.0f : 0.0f);
        float e2 = this.s.e(false, this.r ? 1.0f : 0.0f);
        RectF rectF8 = this.b;
        RectF rectF9 = this.a;
        rectF8.set(rectF9);
        float R1 = hm.R1(0.0f, hm.N(d()), e2);
        rectF8.inset(R1, R1);
        RectF rectF10 = this.c;
        rectF10.set(rectF8);
        float R12 = hm.R1(hm.N(38.0f), hm.N(10.0f), Math.max(e, e2));
        rectF10.inset(R12, R12);
        float U1 = hm.U1(e, 0, hm.L(60.0f));
        if (d0 == null) {
            d0 = Long.valueOf(System.currentTimeMillis());
        }
        boolean z3 = this.h;
        Long l = e0;
        if (z3) {
            if (l != null) {
                e0 = null;
            }
        } else if (l == null) {
            e0 = Long.valueOf(System.currentTimeMillis());
        }
        float currentTimeMillis = ((e0 == null ? System.currentTimeMillis() : r9.longValue()) - d0.longValue()) * 0.6f;
        float[] fArr2 = this.x;
        kj2.a(currentTimeMillis % 5400.0f, fArr2);
        float f19 = fArr2[0];
        float f20 = fArr2[1];
        if (e > 0.0f) {
            c = 1;
            Paint paint = this.E;
            paint.setStrokeWidth(R12);
            f3 = 1.0f;
            int alpha = paint.getAlpha();
            f2 = 0.0f;
            paint.setAlpha((int) (alpha * e));
            i = 0;
            f = e2;
            canvas2.drawCircle(rectF8.centerX(), rectF8.centerY(), (rectF8.width() - R12) / 2.0f, paint);
            paint.setAlpha(alpha);
        } else {
            f = e2;
            c = 1;
            f2 = 0.0f;
            i = 0;
            f3 = 1.0f;
            if (f <= 0.0f) {
                c2 = 0;
                i2 = i;
                while (true) {
                    x61VarArr = this.w;
                    if (i2 < x61VarArr.length) {
                        break;
                    }
                    x61 x61Var2 = x61VarArr[i2];
                    kj2.a((currentTimeMillis + (i2 * 80)) % 5400.0f, fArr2);
                    float min = Math.min(Math.max(fArr2[i], f19), f20);
                    float min2 = Math.min(Math.max(fArr2[c], f19), f20);
                    if (e < f3 || min < min2) {
                        char c4 = c2;
                        float f21 = (min + min2) / 2.0f;
                        float abs = Math.abs(min2 - min) / 2.0f;
                        if (e <= f2) {
                            boolean z4 = i;
                            float e3 = x61Var2.e.e(z4, x61Var2.c);
                            abs = x61Var2.f.e(z4, x61Var2.d);
                            rectF2 = rectF9;
                            rectF3 = rectF10;
                            f21 = e3;
                        } else {
                            boolean z5 = i;
                            rectF2 = rectF9;
                            if (e < f3) {
                                rectF3 = rectF10;
                                f21 = hm.R1((((float) Math.floor(f20 / 360.0f)) * 360.0f) + x61Var2.e.e(z5, x61Var2.c), f21, e);
                                abs = hm.R1(x61Var2.f.e(z5, x61Var2.d), abs, e);
                            } else {
                                rectF3 = rectF10;
                            }
                        }
                        char c5 = (x61Var2.e.i || x61Var2.f.i || c4 != 0) ? c : (char) 0;
                        float f22 = f3 - f;
                        float f23 = f3 - e;
                        f5 = R12;
                        io ioVar2 = x61Var2.k;
                        f6 = e;
                        Paint paint2 = x61Var2.s;
                        Paint paint3 = x61Var2.q;
                        RectF rectF11 = x61Var2.E.y;
                        RectF rectF12 = x61Var2.u;
                        f7 = U1;
                        f8 = f19;
                        float e4 = x61Var2.o.e(false, x61Var2.n ? f3 : f2);
                        rectF12.set(rectF8);
                        rectF12.inset((-hm.L(9.0f)) * e4, e4 * (-hm.L(9.0f)));
                        float width = (float) ((((rectF3.width() + rectF12.width()) * Math.cos(f(f21))) / 4.0d) + rectF12.centerX());
                        RectF rectF13 = rectF8;
                        float width2 = (float) ((((rectF3.width() + rectF12.width()) * Math.sin(f(f21))) / 4.0d) + rectF12.centerY());
                        float e5 = x61Var2.h.e(false, x61Var2.g) * f22 * f23;
                        float e6 = x61Var2.m.e(false, x61Var2.l);
                        paint3.setAlpha((int) (f22 * 255.0f));
                        if (abs * 2.0f >= 359.0f) {
                            canvas2.saveLayerAlpha(rectF12, op7.d4, 31);
                            canvas2.drawCircle(rectF12.centerX(), rectF12.centerY(), rectF12.width() / 2.0f, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            f9 = e5;
                            RectF rectF14 = rectF2;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            x61Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), width, width2, 0.0f, 359.0f, rectF3.width() / 2.0f, rectF12.width() / 2.0f, f9, Math.max(f2, (f23 / 0.75f) - 0.75f) * e6);
                            x61Var = x61Var2;
                            canvas2 = canvas;
                            canvas2.drawCircle(rectF3.centerX(), rectF3.centerY(), rectF3.width() / 2.0f, x61Var.t);
                            canvas2.restore();
                            f17 = width;
                            i3 = i2;
                            rectF4 = rectF14;
                            c3 = c5;
                            f16 = f;
                            rectF7 = rectF11;
                            ioVar = ioVar2;
                            f18 = width2;
                            f15 = 0.0f;
                        } else {
                            rectF4 = rectF2;
                            f9 = e5;
                            f10 = f20;
                            rectF5 = rectF13;
                            fArr = fArr2;
                            float min3 = Math.min(Math.min(f7, (rectF12.width() - rectF3.width()) / 4.0f), (float) ((rectF3.width() / 2.0f) * (abs / 180.0f) * 3.141592653589793d));
                            float width3 = (rectF12.width() - rectF3.width()) / 2.0f;
                            if (x61Var2.x == f21 && x61Var2.y == abs && x61Var2.z == min3 && x61Var2.A == width3 && x61Var2.B == rectF12.width() && x61Var2.C == rectF12.centerX() && x61Var2.D == rectF12.centerY()) {
                                f11 = f21;
                            } else {
                                x61Var2.x = f21;
                                x61Var2.y = abs;
                                x61Var2.z = min3;
                                x61Var2.A = width3;
                                x61Var2.B = rectF12.width();
                                x61Var2.C = rectF12.centerX();
                                x61Var2.D = rectF12.centerY();
                                float f24 = f21 - abs;
                                float f25 = f21 + abs;
                                boolean z6 = min3 > 0.0f;
                                float f26 = min3 * 2.0f;
                                f11 = f21;
                                float width4 = (min3 / ((float) ((rectF12.width() - f26) * 3.141592653589793d))) * 360.0f;
                                float width5 = ((abs > 175.0f ? 0 : 1) * 0.5f) + ((min3 / ((float) ((rectF3.width() + f26) * 3.141592653589793d))) * 360.0f);
                                float width6 = (rectF12.width() / 2.0f) - min3;
                                float width7 = (rectF3.width() / 2.0f) + min3;
                                x61Var2.p.rewind();
                                float f27 = f25 - f24;
                                if (f27 >= 0.5f) {
                                    if (z6) {
                                        f12 = f25;
                                        f13 = f7;
                                        double d = width6;
                                        double d2 = um8.d(f(r3), d, rectF12.centerX());
                                        i3 = i2;
                                        f14 = abs;
                                        double sin = (Math.sin(f(r3)) * d) + rectF12.centerY();
                                        float f28 = (float) d2;
                                        float f29 = (float) sin;
                                        rectF11.set(f28 - min3, f29 - min3, f28 + min3, f29 + min3);
                                        x61Var2.p.arcTo(rectF11, (f24 + width4) - 90.0f, 90.0f);
                                    } else {
                                        f12 = f25;
                                        f13 = f7;
                                        i3 = i2;
                                        f14 = abs;
                                    }
                                    x61Var2.p.arcTo(rectF12, f24 + width4, f27 - (width4 * 2.0f));
                                    if (z6) {
                                        double d3 = width6;
                                        float f30 = f12 - width4;
                                        float d4 = (float) um8.d(f(f30), d3, rectF12.centerX());
                                        float sin2 = (float) ((Math.sin(f(f30)) * d3) + rectF12.centerY());
                                        rectF11.set(d4 - min3, sin2 - min3, d4 + min3, sin2 + min3);
                                        x61Var2.p.arcTo(rectF11, f30, 90.0f);
                                        double d5 = width7;
                                        float d6 = (float) um8.d(f(r3), d5, rectF3.centerX());
                                        float sin3 = (float) ((Math.sin(f(r3)) * d5) + rectF3.centerY());
                                        rectF11.set(d6 - min3, sin3 - min3, d6 + min3, sin3 + min3);
                                        x61Var2.p.arcTo(rectF11, (f12 - width5) + 90.0f, 90.0f);
                                    }
                                    rectF6 = rectF3;
                                    x61Var2.p.arcTo(rectF6, f12 - width5, -(f27 - (width5 * 2.0f)));
                                    if (z6) {
                                        double d7 = width7;
                                        float f31 = f24 + width5;
                                        double d8 = um8.d(f(f31), d7, rectF6.centerX());
                                        double sin4 = (Math.sin(f(f31)) * d7) + rectF6.centerY();
                                        float f32 = (float) d8;
                                        float f33 = (float) sin4;
                                        rectF11.set(f32 - min3, f33 - min3, f32 + min3, f33 + min3);
                                        x61Var2.p.arcTo(rectF11, f31 + 180.0f, 90.0f);
                                    }
                                    x61Var2.p.close();
                                    x61Var2.p.computeBounds(x61Var2.r, false);
                                    float centerX = rectF12.centerX();
                                    float centerY = rectF5.centerY();
                                    rectF12.width();
                                    x61Var2.w.reset();
                                    x61Var2.w.setTranslate(centerX, centerY);
                                    x61Var2.v.setLocalMatrix(x61Var2.w);
                                    canvas2.saveLayerAlpha(rectF12, op7.d4, 31);
                                    canvas2.drawPath(x61Var2.p, paint2);
                                    canvas2.drawRect(rectF12, paint3);
                                    float width8 = rectF6.width() / 2.0f;
                                    float width9 = rectF12.width() / 2.0f;
                                    float max = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                                    rectF3 = rectF6;
                                    f15 = 0.0f;
                                    c3 = c5;
                                    f16 = f;
                                    ioVar = ioVar2;
                                    f17 = width;
                                    f18 = width2;
                                    f7 = f13;
                                    rectF7 = rectF11;
                                    x61Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width8, width9, f9, max);
                                    x61Var = x61Var2;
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
                            x61Var2.w.reset();
                            x61Var2.w.setTranslate(centerX2, centerY2);
                            x61Var2.v.setLocalMatrix(x61Var2.w);
                            canvas2.saveLayerAlpha(rectF12, op7.d4, 31);
                            canvas2.drawPath(x61Var2.p, paint2);
                            canvas2.drawRect(rectF12, paint3);
                            float width82 = rectF6.width() / 2.0f;
                            float width92 = rectF12.width() / 2.0f;
                            float max2 = Math.max(0.0f, (f23 / 0.75f) - 0.75f) * e6;
                            rectF3 = rectF6;
                            f15 = 0.0f;
                            c3 = c5;
                            f16 = f;
                            ioVar = ioVar2;
                            f17 = width;
                            f18 = width2;
                            f7 = f13;
                            rectF7 = rectF11;
                            x61Var2.a(canvas, rectF12.centerX(), rectF12.centerY(), f17, f18, f11 - f14, f11 + f14, width82, width92, f9, max2);
                            x61Var = x61Var2;
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        float e7 = x61Var.j.e(false, x61Var.i);
                        rectF7.set(f17 - f15, f18 - f15, f17 + f15, f18 + f15);
                        if (e7 != f3) {
                            canvas2.save();
                            canvas2.scale(e7, e7, rectF7.centerX(), rectF7.centerY());
                        }
                        ioVar.C = (int) (f9 * 255.0f);
                        ioVar.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                        ioVar.draw(canvas2);
                        if (e7 != f3) {
                            canvas2.restore();
                        }
                        c2 = c3;
                    } else {
                        f6 = e;
                        rectF5 = rectF8;
                        rectF4 = rectF9;
                        rectF3 = rectF10;
                        f5 = R12;
                        f7 = U1;
                        f8 = f19;
                        fArr = fArr2;
                        f10 = f20;
                        i3 = i2;
                        f16 = f;
                    }
                    i2 = i3 + 1;
                    f = f16;
                    R12 = f5;
                    f20 = f10;
                    rectF10 = rectF3;
                    e = f6;
                    U1 = f7;
                    f19 = f8;
                    fArr2 = fArr;
                    rectF8 = rectF5;
                    rectF9 = rectF4;
                    c = 1;
                    f2 = 0.0f;
                    i = 0;
                }
                float f34 = e;
                RectF rectF15 = rectF8;
                RectF rectF16 = rectF9;
                float f35 = R12;
                f4 = f;
                io ioVar3 = this.O;
                io ioVar4 = this.N;
                z = this.d;
                if (z) {
                    float f36 = (f3 - f4) * (f3 - f34);
                    a(canvas2, ioVar4, rectF15.centerX(), rectF15.centerY() - hm.N(5.0f), 1.0f, f36);
                    a(canvas, ioVar3, rectF15.centerX(), hm.N(22.0f) + rectF15.centerY(), 1.0f, f36);
                    z2 = true;
                } else {
                    z2 = true;
                    if (z) {
                        float f37 = f3 - f34;
                        float centerX3 = rectF15.centerX() - hm.R1(0.0f, hm.N(4.0f), f4);
                        float centerY3 = rectF15.centerY() - hm.R1(hm.N(5.0f), 0.0f, f4);
                        float f38 = f3;
                        float R13 = hm.R1(f38, 2.25f, f4);
                        float f39 = f37 * f4;
                        a(canvas, this.P, centerX3, centerY3, R13, f39);
                        float f40 = (f38 - f4) * f37;
                        a(canvas, ioVar4, centerX3, centerY3, R13, f40);
                        float R14 = hm.R1(0.0f, hm.N(26.0f), f4) + rectF15.centerX();
                        float R15 = hm.R1(hm.N(22.0f), -hm.N(18.0f), f4) + rectF15.centerY();
                        float R16 = hm.R1(1.0f, 1.4f, f4);
                        a(canvas, this.Q, R14, R15, R16, f39);
                        a(canvas, ioVar3, R14, R15, R16, f40);
                    }
                }
                if (f4 > 0.0f) {
                    if (this.R == null) {
                        yxa yxaVar = new yxa(25);
                        this.R = yxaVar;
                        yxaVar.N = 100;
                        yxaVar.L = z2;
                        yxaVar.G = z2;
                        yxaVar.J = false;
                        yxaVar.H = z2;
                        yxaVar.r = (byte) 18;
                        yxaVar.B = false;
                        yxaVar.j = hm.L(80.0f);
                        yxa yxaVar2 = this.R;
                        yxaVar2.w = 0.85f;
                        yxaVar2.v = 0.85f;
                        yxaVar2.u = 0.85f;
                        yxaVar2.c();
                        rectF = rectF16;
                    } else {
                        RectF rectF17 = this.F;
                        rectF = rectF16;
                        if (rectF17 != null) {
                        }
                    }
                    float min4 = Math.min(getMeasuredHeight(), Math.min(getMeasuredWidth(), hm.L(150.0f)));
                    this.R.a.set(0.0f, 0.0f, min4, min4);
                    this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
                    this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    this.R.f();
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
                    this.R.e(canvas, f4);
                    int i4 = (int) (f4 * 255.0f);
                    Paint paint4 = this.I;
                    paint4.setAlpha(i4);
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint4);
                    canvas.restore();
                    Paint paint5 = this.H;
                    paint5.setStrokeWidth(f35);
                    paint5.setAlpha(i4);
                    canvas.drawCircle(rectF15.centerX(), rectF15.centerY(), (rectF15.width() - f35) / 2.0f, paint5);
                    RectF rectF18 = this.F;
                    if (rectF18 == null || !rectF18.equals(rectF)) {
                        RectF rectF19 = this.F;
                        if (rectF19 == null) {
                            rectF19 = new RectF();
                            this.F = rectF19;
                        }
                        rectF19.set(rectF);
                        this.G.rewind();
                        if (!z) {
                            this.G.moveTo(rectF15.width() * 0.348f, rectF15.height() * 0.538f);
                            this.G.lineTo(rectF15.width() * 0.447f, rectF15.height() * 0.636f);
                            this.G.lineTo(rectF15.width() * 0.678f, rectF15.height() * 0.402f);
                        } else if (z == z2) {
                            this.G.moveTo(rectF15.width() * 0.2929f, rectF15.height() * 0.4369f);
                            this.G.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.G.lineTo(rectF15.width() * 0.4691f, rectF15.height() * 0.4369f);
                            this.G.moveTo(rectF15.width() * 0.381f, rectF15.height() * 0.35f);
                            this.G.lineTo(rectF15.width() * 0.381f, rectF15.height() * 0.6548f);
                            this.G.moveTo(rectF15.width() * 0.5214f, rectF15.height() * 0.5821f);
                            this.G.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.G.lineTo(rectF15.width() * 0.6976f, rectF15.height() * 0.5821f);
                            this.G.moveTo(rectF15.width() * 0.6095f, rectF15.height() * 0.669f);
                            this.G.lineTo(rectF15.width() * 0.6095f, rectF15.height() * 0.3643f);
                        }
                        this.G.offset(rectF15.left, rectF15.top);
                    }
                    if (!z) {
                        paint5.setStrokeWidth(hm.N(10.0f));
                        canvas.drawPath(this.G, paint5);
                    }
                }
                if (this.T) {
                    return;
                }
                invalidate();
                return;
            }
        }
        c2 = c;
        i2 = i;
        while (true) {
            x61VarArr = this.w;
            if (i2 < x61VarArr.length) {
            }
            i2 = i3 + 1;
            f = f16;
            R12 = f5;
            f20 = f10;
            rectF10 = rectF3;
            e = f6;
            U1 = f7;
            f19 = f8;
            fArr2 = fArr;
            rectF8 = rectF5;
            rectF9 = rectF4;
            c = 1;
            f2 = 0.0f;
            i = 0;
        }
        float f342 = e;
        RectF rectF152 = rectF8;
        RectF rectF162 = rectF9;
        float f352 = R12;
        f4 = f;
        io ioVar32 = this.O;
        io ioVar42 = this.N;
        z = this.d;
        if (z) {
        }
        if (f4 > 0.0f) {
        }
        if (this.T) {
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
        float a = nwe.a(rectF.centerX(), rectF.centerY(), x, y);
        float atan2 = (float) ((Math.atan2(y - rectF.centerY(), x - rectF.centerX()) / 3.141592653589793d) * 180.0d);
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        }
        if (a > this.c.width() / 2.0f && a < (rectF.width() / 2.0f) + hm.L(14.0f)) {
            i = 0;
            while (true) {
                x61[] x61VarArr = this.w;
                if (i >= x61VarArr.length) {
                    break;
                }
                x61 x61Var = x61VarArr[i];
                float f = x61Var.c;
                float f2 = x61Var.d;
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
                if (getParent() != null && this.S) {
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
    public final void e(long j, boolean z, y61... y61VarArr) {
        boolean z2;
        float f;
        float[] fArr;
        float f2;
        float f3;
        boolean z3;
        x61 x61Var;
        float f4;
        x61[] x61VarArr;
        float f5;
        int i;
        long j2;
        float f6;
        float f7;
        boolean z4;
        long j3;
        y61[] y61VarArr2 = y61VarArr;
        mn mnVar = this.n;
        mn mnVar2 = this.s;
        io ioVar = this.Q;
        io ioVar2 = this.P;
        io ioVar3 = this.O;
        io ioVar4 = this.N;
        x61[] x61VarArr2 = this.w;
        float f8 = 1.0f;
        if (y61VarArr2 == null || y61VarArr2.length == 0) {
            this.h = false;
            this.r = j == 0;
            if (z) {
                z2 = true;
            } else {
                z2 = true;
                mnVar.e(true, 0.0f);
                mnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            ioVar2.t(ioVar4.i, false, z2);
            ioVar4.t("0", z, z2);
            ioVar2.t("0", z, z2);
            ioVar.t(ioVar3.i, false, z2);
            ioVar3.t("KB", z, z2);
            ioVar.t("KB", z, z2);
            for (x61 x61Var2 : x61VarArr2) {
                x61Var2.g = 0.0f;
                if (!z) {
                    x61Var2.h.e(z2, 0.0f);
                }
            }
            invalidate();
            return;
        }
        this.h = false;
        if (!z) {
            mnVar.e(true, 0.0f);
        }
        SpannableString spannableString = new SpannableString("%");
        int length = y61VarArr2.length;
        SpannableString spannableString2 = spannableString;
        int i2 = 0;
        long j4 = 0;
        while (i2 < y61VarArr2.length) {
            if (y61VarArr2[i2] == null) {
                y61 y61Var = new y61();
                y61VarArr2[i2] = y61Var;
                j3 = j4;
                y61Var.c = 0L;
            } else {
                j3 = j4;
            }
            y61 y61Var2 = y61VarArr2[i2];
            y61Var2.a = i2;
            boolean z5 = y61Var2.b;
            if (z5) {
                j3 += y61Var2.c;
            }
            if (y61Var2.c <= 0 || !z5) {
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
                mnVar.e(true, 0.0f);
                mnVar2.e(true, this.r ? 1.0f : 0.0f);
            }
            ioVar2.t(ioVar4.i, false, z4);
            ioVar4.t("0", z, z4);
            ioVar2.t("0", z, z4);
            ioVar.t(ioVar3.i, false, z4);
            ioVar3.t("KB", z, z4);
            ioVar.t("KB", z, z4);
            int i3 = 0;
            while (i3 < x61VarArr2.length) {
                x61 x61Var3 = x61VarArr2[i3];
                x61Var3.g = 0.0f;
                if (!z) {
                    x61Var3.h.e(z4, 0.0f);
                }
                i3++;
                z4 = true;
            }
            invalidate();
            return;
        }
        x61[] x61VarArr3 = x61VarArr2;
        int i4 = 0;
        int i5 = 0;
        float f9 = 0.0f;
        while (i4 < y61VarArr2.length) {
            y61 y61Var3 = y61VarArr2[i4];
            if (y61Var3 == null || !y61Var3.b) {
                i = i4;
                j2 = j5;
                f6 = 0.02f;
                f7 = 0.0f;
            } else {
                f6 = 0.02f;
                i = i4;
                j2 = j5;
                f7 = y61Var3.c / j2;
            }
            if (f7 > 0.0f && f7 < f6) {
                i5++;
                f9 += f7;
            }
            i4 = i + 1;
            j5 = j2;
        }
        long j6 = j5;
        int length2 = x61VarArr3.length;
        int[] iArr = this.V;
        if (iArr == null || iArr.length != y61VarArr2.length) {
            this.V = new int[y61VarArr2.length];
        }
        float[] fArr2 = this.W;
        if (fArr2 == null || fArr2.length != y61VarArr2.length) {
            this.W = new float[y61VarArr2.length];
        }
        int i6 = 0;
        while (true) {
            int length3 = y61VarArr2.length;
            f = f9;
            fArr = this.W;
            if (i6 >= length3) {
                break;
            }
            y61 y61Var4 = y61VarArr2[i6];
            int i7 = i6;
            if (y61Var4 != null) {
                x61VarArr = x61VarArr3;
                if (y61Var4.b) {
                    f5 = y61Var4.c / j6;
                    fArr[i7] = f5;
                    i6 = i7 + 1;
                    f9 = f;
                    x61VarArr3 = x61VarArr;
                }
            } else {
                x61VarArr = x61VarArr3;
            }
            f5 = 0.0f;
            fArr[i7] = f5;
            i6 = i7 + 1;
            f9 = f;
            x61VarArr3 = x61VarArr;
        }
        x61[] x61VarArr4 = x61VarArr3;
        hm.a3(fArr, this.V);
        if (!this.d) {
            Arrays.sort(y61VarArr2, new ta((byte) 11));
            int i8 = 0;
            while (true) {
                if (i8 > y61VarArr2.length) {
                    break;
                }
                y61 y61Var5 = y61VarArr2[i8];
                if (y61Var5.a == y61VarArr2.length - 1) {
                    y61 y61Var6 = y61VarArr2[0];
                    y61VarArr2[0] = y61Var5;
                    y61VarArr2[i8] = y61Var6;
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
        while (i9 < y61VarArr2.length) {
            y61 y61Var7 = y61VarArr2[i9];
            int i11 = y61Var7.a;
            int i12 = i9;
            float f12 = !y61Var7.b ? 0.0f : y61Var7.c / j6;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            float f13 = f10;
            spannableStringBuilder.append((CharSequence) String.format("%d", Integer.valueOf(this.V[i11])));
            SpannableString spannableString3 = spannableString2;
            spannableStringBuilder.append((CharSequence) spannableString3);
            x61 x61Var4 = x61VarArr4[i11];
            io ioVar5 = ioVar;
            io ioVar6 = ioVar2;
            float f14 = (((double) f12) <= 0.05d || f12 >= f8) ? 0.0f : f8;
            x61Var4.g = f14;
            if (f12 >= 0.08f) {
                f2 = f12;
                if (this.V[i11] < 100) {
                    f3 = f8;
                    x61Var4.i = f3;
                    x61Var4.l = f8;
                    if (z) {
                        mn mnVar3 = x61Var4.h;
                        z3 = true;
                        mnVar3.e(true, f14);
                        x61 x61Var5 = x61VarArr4[i11];
                        x61Var5.j.e(true, x61Var5.i);
                        x61 x61Var6 = x61VarArr4[i11];
                        x61Var6.m.e(true, x61Var6.l);
                    } else {
                        z3 = true;
                    }
                    x61Var = x61VarArr4[i11];
                    if (x61Var.g > 0.0f) {
                        x61Var.k.t(spannableStringBuilder, z, z3);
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
                        x61 x61Var7 = x61VarArr4[i11];
                        x61Var7.c = (f15 + f16) / 2.0f;
                        x61Var7.d = Math.abs(f16 - f15) / 2.0f;
                        x61 x61Var8 = x61VarArr4[i11];
                        x61Var8.g = 0.0f;
                        if (!z) {
                            x61Var8.e.e(true, x61Var8.c);
                            x61 x61Var9 = x61VarArr4[i11];
                            x61Var9.f.e(true, x61Var9.d);
                            x61 x61Var10 = x61VarArr4[i11];
                            x61Var10.h.e(true, x61Var10.g);
                        }
                    } else {
                        x61 x61Var11 = x61VarArr4[i11];
                        x61Var11.c = (f15 + f16) / 2.0f;
                        x61Var11.d = Math.abs(f16 - f15) / 2.0f;
                        if (!z) {
                            x61 x61Var12 = x61VarArr4[i11];
                            x61Var12.e.e(true, x61Var12.c);
                            x61 x61Var13 = x61VarArr4[i11];
                            x61Var13.f.e(true, x61Var13.d);
                        }
                        f11 += f4;
                        i10++;
                    }
                    i9 = i12 + 1;
                    y61VarArr2 = y61VarArr;
                    ioVar2 = ioVar6;
                    ioVar = ioVar5;
                    f10 = f13;
                    spannableString2 = spannableString3;
                }
            } else {
                f2 = f12;
            }
            f3 = 0.85f;
            x61Var4.i = f3;
            x61Var4.l = f8;
            if (z) {
            }
            x61Var = x61VarArr4[i11];
            if (x61Var.g > 0.0f) {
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
            y61VarArr2 = y61VarArr;
            ioVar2 = ioVar6;
            ioVar = ioVar5;
            f10 = f13;
            spannableString2 = spannableString3;
        }
        io ioVar7 = ioVar;
        io ioVar8 = ioVar2;
        String[] split = hm.i0(j6, true, true).split(" ");
        String str = split.length > 0 ? split[0] : "";
        if (str.length() >= 4 && j6 < 1073741824) {
            str = str.split("\\.")[0];
        }
        ioVar4.t(str, z, true);
        ioVar3.t(split.length > 1 ? split[1] : "", z, true);
        if (mnVar2.c > 0.0f) {
            ioVar8.t(ioVar4.i, z, true);
            ioVar7.t(ioVar3.i, z, true);
        }
        this.r = false;
        if (!z) {
            mnVar2.e(true, 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i >= x61VarArr.length) {
                return;
            }
            x61 x61Var = x61VarArr[i];
            if (x61Var.b == null) {
                boolean z = this.e;
                int[] iArr = this.f;
                if (z) {
                    x61Var.b = hjb.d(iArr[i], hm.L(16.0f), hm.L(16.0f), -1);
                } else {
                    x61Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
        this.T = false;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i >= x61VarArr.length) {
                return;
            }
            Bitmap bitmap = x61VarArr[i].b;
            if (bitmap != null) {
                bitmap.recycle();
                x61VarArr[i].b = null;
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(b());
        int L2 = hm.L(172.0f);
        RectF rectF = this.a;
        rectF.set((size - L2) / 2.0f, (L - L2) / 2.0f, (size + L2) / 2.0f, (L2 + L) / 2.0f);
        Matrix matrix = this.L;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.J.setLocalMatrix(matrix);
        Matrix matrix2 = this.M;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.K.setLocalMatrix(matrix2);
        yxa yxaVar = this.R;
        if (yxaVar != null) {
            yxaVar.a.set(0.0f, 0.0f, hm.L(140.0f), hm.L(140.0f));
            this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
            this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.R.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30));
    }

    public void setInterceptTouch(boolean z) {
        this.S = z;
    }

    public void setSelected(int i) {
        if (i == this.U) {
            return;
        }
        int i2 = 0;
        while (true) {
            x61[] x61VarArr = this.w;
            if (i2 >= x61VarArr.length) {
                this.U = i;
                invalidate();
                return;
            }
            if (i == i2 && x61VarArr[i2].d <= 0.0f) {
                i = -1;
            }
            x61VarArr[i2].n = i == i2;
            i2++;
        }
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.E.setColor(brb.w0(null, brb.i6, false));
            try {
                io ioVar = this.N;
                if (ioVar != null) {
                    ioVar.u(brb.w0(null, brb.G6, false));
                }
                io ioVar2 = this.O;
                if (ioVar2 != null) {
                    ioVar2.u(brb.w0(null, brb.y6, false));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
