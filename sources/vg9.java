// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Array;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vg9 extends View {
    public final gn A0;
    public float B0;
    public float C0;
    public float D0;
    public final RectF E;
    public float E0;
    public final RectF F;
    public final RectF F0;
    public final RectF G;
    public float[] G0;
    private final Path H;
    public final e7b H0;
    public final RectF I;
    public final e7b I0;
    public final RectF J;
    public final int[] J0;
    public final RectF K;
    public final float[][] K0;
    public int L;
    public final Paint L0;
    public byte[] M;
    public int M0;
    private final Path N;
    public float[] N0;
    public final gn O;
    public float[] O0;
    public final gn P;
    public int P0;
    public final RectF Q;
    public byte[] Q0;
    public float R;
    public long R0;
    public boolean S;
    public Bitmap S0;
    public boolean T;
    public int T0;
    public boolean U;
    public long U0;
    public boolean V;
    public iy1 V0;
    public boolean W;
    public boolean W0;
    public final Paint X0;
    public boolean Y0;
    public boolean Z0;
    public final k0c a;
    public boolean a0;
    public float a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public float c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public int d1;
    public final Paint e;
    public ug9 e0;
    public float e1;
    public final zp8 f;
    public final RectF f0;
    public boolean f1;
    public final RectF g0;
    public final io h;
    public final RectF h0;
    public final Paint i0;
    public final Paint j0;
    public final Paint k0;
    public final Paint l0;
    public final gn m0;
    public ctc n;
    public final gn n0;
    public final gn o0;
    public boolean p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    private final Path t0;
    private final Path u0;
    private Path v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final float[] x0;
    public final j69 y;
    public final gn y0;
    public final gn z0;

    public vg9(Context context, k0c k0cVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new j69(this, (byte) 13);
        this.E = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Path();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new RectF();
        this.N = new Path();
        a73 a73Var = a73.h;
        this.O = new gn(this, 0L, 340L, a73Var);
        this.P = new gn(this, 0L, 340L, a73Var);
        this.Q = new RectF();
        this.R = -1.0f;
        this.S = true;
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Paint(1);
        this.j0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new gn(this, 0L, 340L, a73Var);
        this.n0 = new gn(this, 0L, 220L, a73Var);
        this.o0 = new gn(this, 0L, 260L, a73Var);
        this.s0 = 1.0f;
        this.t0 = new Path();
        this.u0 = new Path();
        this.w0 = new Paint(1);
        this.x0 = new float[8];
        this.y0 = new gn(this, 0L, 160L, a73.g);
        this.z0 = new gn(this, 0L, 260L, a73Var);
        this.A0 = new gn(this, 0L, 200L, a73Var);
        this.F0 = new RectF();
        new Paint(1);
        this.G0 = new float[0];
        this.H0 = new e7b(2400);
        this.I0 = new e7b(2200);
        this.J0 = new int[6];
        this.K0 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 0);
        this.L0 = new Paint(1);
        this.M0 = 625341585;
        this.N0 = new float[0];
        this.O0 = new float[0];
        this.P0 = -1;
        this.X0 = new Paint(2);
        this.d1 = -1;
        this.a = k0cVar;
        zp8 zp8Var = new zp8(12);
        this.f = zp8Var;
        zp8Var.f = this;
        zp8Var.setCallback(this);
        io ioVar = new io(false, false, false);
        this.h = ioVar;
        ioVar.n(0.5f, 200L, a73Var);
        ioVar.setCallback(this);
        ioVar.w(bm.M(12.0f));
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
    }

    public static float c(int i) {
        int i2 = i * (-1640531535);
        int i3 = (i2 ^ (i2 >>> 15)) * (-2048144777);
        int i4 = (i3 ^ (i3 >>> 13)) * (-1028477379);
        return ((i4 ^ (i4 >>> 16)) >>> 8) / 1.6777216E7f;
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        Paint paint;
        Paint paint2;
        io ioVar;
        zp8 zp8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float i2;
        if (this.d0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = p0c.Vf;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i3, k0cVar);
        Paint paint5 = this.b;
        paint5.setColor(u0);
        int u02 = p0c.u0(p0c.Wf, k0cVar);
        Paint paint6 = this.c;
        paint6.setColor(u02);
        int i4 = p0c.Tf;
        int u03 = p0c.u0(i4, k0cVar);
        io ioVar2 = this.h;
        ioVar2.u(u03);
        int u04 = p0c.u0(p0c.Rf, k0cVar);
        zp8 zp8Var2 = this.f;
        zp8Var2.a.setColor(u04);
        int u05 = p0c.u0(p0c.Sf, k0cVar);
        Paint paint7 = this.d;
        paint7.setColor(u05);
        int u06 = p0c.u0(i4, k0cVar);
        Paint paint8 = this.e;
        paint8.setColor(u06);
        int V1 = (int) bm.V1(rectF.left + bm.M(11.33f), rectF.right - bm.M(11.33f), Utilities.l(this.s));
        int V12 = (int) bm.V1(rectF.left + bm.M(11.33f), rectF.right - bm.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - bm.M(27.0f);
        if (this.L == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            ioVar = ioVar2;
            zp8Var = zp8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / bm.M(3.0f);
            int M2 = bm.M(2.0f);
            int M3 = bm.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            ioVar = ioVar2;
            int i5 = 0;
            while (true) {
                zp8Var = zp8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.M;
                if (bArr == null) {
                    i = i5;
                    paint4 = paint8;
                    b3 = 0;
                } else {
                    paint4 = paint8;
                    i = i5;
                    b3 = bArr[(int) ((i5 / M) * bArr.length)];
                }
                b4 = (byte) Math.min((int) b4, (int) b3);
                b5 = (byte) Math.max((int) b5, (int) b3);
                i5 = i + 1;
                zp8Var2 = zp8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.N.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.M;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float Y1 = bm.Y1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = bm.M(3.0f) * i6;
                RectF rectF2 = bm.P;
                rectF2.set(M4, (-Y1) / 2.0f, bm.M(2.0f) + M4, Y1 / 2.0f);
                this.N.addRoundRect(rectF2, bm.M(1.0f), bm.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.L = measuredWidth;
        }
        canvas.save();
        this.H.rewind();
        this.H.addRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.H);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, V1 - bm.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(bm.M(1.33f) + V12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + bm.M(14.0f), rectF.centerY());
        int i7 = p0c.Sf;
        paint7.setColor(p0c.p1(0.3f, p0c.u0(i7, k0cVar)));
        canvas.drawPath(this.N, paint7);
        canvas.restore();
        float f2 = V1;
        float f3 = V12;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint2);
        if (this.a0) {
            i2 = this.c0;
        } else {
            i2 = Utilities.i(this.n != null ? r3.S() / this.n.U() : 1.0f, this.w, this.s);
        }
        float i8 = Utilities.i(bm.V1(rectF.left + bm.M(13.0f), rectF.right - bm.M(14.0f), i2), f3, f2);
        if (i8 < f3) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f3, rectF.bottom);
            canvas.translate(rectF.left + bm.M(14.0f), rectF.centerY());
            if (!this.x || i2 >= this.s || this.a0) {
                paint7.setColor(p0c.u0(i7, k0cVar));
            } else {
                paint7.setColor(p0c.u0(p0c.Tf, k0cVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        if (i8 > f2) {
            canvas.save();
            canvas.clipRect(f2, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + bm.M(14.0f), rectF.centerY());
            if (g() || this.x || this.a0) {
                paint7.setColor(p0c.u0(p0c.Tf, k0cVar));
            } else {
                paint7.setColor(p0c.u0(i7, k0cVar));
            }
            canvas.drawPath(this.N, paint7);
            canvas.restore();
        }
        float M5 = V1 - bm.M(7.0f);
        float centerY = rectF.centerY() - bm.M(5.33f);
        float M6 = V1 - bm.M(5.33f);
        float centerY2 = rectF.centerY() + bm.M(5.33f);
        RectF rectF3 = this.G;
        rectF3.set(M5, centerY, M6, centerY2);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(bm.M(5.33f) + V12, rectF.centerY() - bm.M(5.33f), bm.M(7.0f) + V12, rectF.centerY() + bm.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.J.set(V1 - bm.M(24.0f), 0.0f, bm.M(6.0f) + V1, getHeight());
        this.K.set(V12 - bm.M(6.0f), 0.0f, bm.M(24.0f) + V12, getHeight());
        float e = this.P.e(!this.a0);
        if (e > 0.0f) {
            float c = (int) (ioVar.c() + bm.M(30.0f));
            float e2 = this.O.e(c <= ((float) ((V12 - V1) - bm.M(8.0f))));
            float V13 = bm.V1(bm.M(24.0f), c, e2);
            float f4 = V1 + V12;
            float f5 = (f4 - V13) / 2.0f;
            float M7 = bm.M(20.0f) / 2.0f;
            float centerY3 = rectF.centerY() - M7;
            float f6 = (f4 + V13) / 2.0f;
            float centerY4 = rectF.centerY() + M7;
            RectF rectF4 = this.F;
            rectF4.set(f5, centerY3, f6, centerY4);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * e));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.I;
            rectF5.set(rectF4);
            rectF5.inset(-bm.M(6.0f), -bm.M(6.0f));
            canvas.save();
            int M8 = bm.M(12.0f);
            canvas.translate(bm.V1(rectF4.centerX() - (M8 / 2.0f), rectF4.left + bm.M(6.0f), e2), rectF4.centerY());
            zp8 zp8Var3 = zp8Var;
            zp8Var3.setBounds(0, (-M8) / 2, M8, M8 / 2);
            zp8Var3.g = (int) (e * 255.0f);
            zp8Var3.draw(canvas);
            canvas.restore();
            if (e2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + bm.M(21.66f), rectF4.centerY() - bm.M(1.0f));
                io ioVar3 = ioVar;
                ioVar3.setBounds(-1, -1, 1, 1);
                ioVar3.C = (int) (e2 * 255.0f * e);
                ioVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0606 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0619 A[EDGE_INSN: B:131:0x0619->B:132:0x0619 BREAK  A[LOOP:0: B:73:0x0430->B:120:0x0606], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x065d A[LOOP:2: B:133:0x0654->B:135:0x065d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0664 A[EDGE_INSN: B:136:0x0664->B:137:0x0664 BREAK  A[LOOP:2: B:133:0x0654->B:135:0x065d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09c3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ae0  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0b0d  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x043b  */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, RectF rectF, float f) {
        int i;
        float f2;
        float min;
        float f3;
        float f4;
        float f5;
        byte b;
        byte b2;
        int i2;
        byte b3;
        float[][] fArr;
        float f6;
        float f7;
        RectF rectF2;
        float f8;
        float f9;
        int i3;
        boolean z;
        boolean z2;
        e7b e7bVar;
        float pow;
        int i4;
        int[] iArr;
        float f10;
        int i5;
        RectF rectF3;
        boolean z3;
        float f11;
        float f12;
        Paint paint;
        Canvas canvas2;
        int i6;
        int i7;
        float f13;
        char c;
        int i8;
        int i9;
        float e;
        float[] fArr2;
        float f14;
        float f15;
        Paint paint2;
        int i10;
        float f16;
        float f17;
        int i11;
        float f18;
        float[] fArr3;
        int i12;
        float f19;
        float f20;
        float f21;
        int i13;
        float f22;
        int i14;
        float f23;
        float f24;
        float max;
        float l;
        AnimatorSet animatorSet;
        if (this.W0) {
            return;
        }
        byte b4 = 12;
        if (this.S0 != null) {
            float uptimeMillis = (SystemClock.uptimeMillis() - this.U0) / 760.0f;
            int width = this.S0.getWidth();
            float l2 = 1.0f - Utilities.l(uptimeMillis / 0.45f);
            float f25 = 1.0f - (l2 * l2);
            if (!this.Y0) {
                f25 = 1.0f - f25;
            }
            float f26 = f25 * width;
            canvas.save();
            if (this.Y0) {
                canvas.clipRect(f26, 0.0f, width, getHeight());
            } else {
                canvas.clipRect(0.0f, 0.0f, f26, getHeight());
            }
            Paint paint3 = this.X0;
            paint3.setAlpha(xw7.d4);
            canvas.drawBitmap(this.S0, 0.0f, 0.0f, paint3);
            canvas.restore();
            e7b e7bVar2 = this.I0;
            e7bVar2.b(canvas, 1.0f);
            int i15 = this.T0;
            int min2 = i15 - Math.min(i15, e7bVar2.E);
            int i16 = this.T0;
            float f27 = i16 == 0 ? 1.0f : min2 / i16;
            iy1 iy1Var = this.V0;
            if (iy1Var != null) {
                ChatActivityEnterView chatActivityEnterView = iy1Var.a;
                chatActivityEnterView.H5 = f27;
                chatActivityEnterView.q();
                if (f27 >= 0.881f && !chatActivityEnterView.C5 && (animatorSet = chatActivityEnterView.B5) != null) {
                    chatActivityEnterView.C5 = true;
                    chatActivityEnterView.B5 = null;
                    animatorSet.start();
                }
                if (!chatActivityEnterView.C5 && f27 < 0.98f) {
                    float sin = (((float) Math.sin(Utilities.i((f27 - 0.55f) / 0.43f, 1.0f, 0.0f) * 3.141592653589793d)) * 0.14f) + 1.0f;
                    chatActivityEnterView.h1.setScaleX(sin);
                    chatActivityEnterView.h1.setScaleY(sin);
                }
            }
            if ((uptimeMillis <= 1.0f || e7bVar2.E > 0) && uptimeMillis <= 1.6f) {
                postInvalidateOnAnimation();
                return;
            }
            e7bVar2.a();
            this.S0.recycle();
            this.S0 = null;
            this.V0 = null;
            this.W0 = true;
            if (iy1Var != null) {
                bm.g3(new j69(iy1Var, b4));
                return;
            }
            return;
        }
        int u0 = p0c.u0(p0c.Je, this.a);
        int argb = Color.argb(xw7.d4, Math.max(0, Color.red(u0) - 17), Math.max(0, Color.green(u0) - 18), Math.max(0, Color.blue(u0) - 18));
        int f28 = fp2.f(0.46f, u0, -1);
        boolean z4 = this.p0;
        gn gnVar = this.m0;
        gnVar.e(z4);
        boolean z5 = true;
        float e2 = this.n0.e(this.W);
        float e3 = this.A0.e(this.p0);
        float l3 = Utilities.l(f);
        float f29 = 0.0f;
        float f30 = 0.55f;
        float min3 = Math.min(rectF.height(), bm.M(32.0f));
        float f31 = rectF.left;
        float f32 = min3 / 2.0f;
        float f33 = 2.0f;
        float centerY = rectF.centerY() - f32;
        float f34 = rectF.right;
        float centerY2 = rectF.centerY() + f32;
        RectF rectF4 = this.g0;
        rectF4.set(f31, centerY, f34, centerY2);
        float centerY3 = rectF4.centerY();
        float V1 = bm.V1(f32, Math.min(bm.M(9.0f), f32), Utilities.l((l3 - 0.4f) / 0.6f));
        float l4 = Utilities.l((l3 - 0.35f) / 0.65f) * this.s0;
        float M = bm.M(10.0f);
        this.D0 = rectF4.left + M + bm.M(4.0f);
        float M2 = (rectF4.right - M) - bm.M(4.0f);
        this.E0 = M2;
        float max2 = Math.max(1.0f, M2 - this.D0);
        float M3 = ((this.s * max2) + this.D0) - bm.M(4.0f);
        float M4 = bm.M(4.0f) + (this.w * max2) + this.D0;
        this.B0 = M3;
        this.C0 = M4;
        this.q0 = (M3 + M4) / 2.0f;
        this.r0 = rectF4.top;
        float f35 = M3 - M;
        float f36 = M4 + M;
        int p1 = p0c.p1(this.s0, u0);
        Paint paint4 = this.i0;
        paint4.setColor(p1);
        float f37 = rectF4.top;
        float f38 = rectF4.bottom;
        RectF rectF5 = this.h0;
        rectF5.set(f35, f37, f36, f38);
        canvas.drawRoundRect(rectF5, V1, V1, paint4);
        Paint paint5 = paint4;
        if (l4 <= 0.0f) {
            this.R0 = 0L;
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.R0;
        if (j == 0) {
            i = argb;
            f2 = f36;
            min = 16.0f;
        } else {
            i = argb;
            f2 = f36;
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.R0 = uptimeMillis2;
        int max3 = Math.max(12, (int) (max2 / bm.M(4.0f)));
        int i17 = this.P0;
        float[][] fArr4 = this.K0;
        if (max3 == i17) {
            f3 = 0.5f;
            if (this.Q0 == this.M) {
                f4 = V1;
                f5 = min;
                float f39 = max3;
                float f40 = max2 / f39;
                float min4 = Math.min(bm.M(2.0f), f40 * f3);
                float M5 = bm.M(2.0f);
                float M6 = bm.M(13.0f);
                if (this.a0) {
                    ctc ctcVar = this.n;
                    if (ctcVar == null || ctcVar.U() <= 0) {
                        fArr = fArr4;
                        f6 = e3;
                        f7 = this.s;
                    } else if (g() || this.x) {
                        fArr = fArr4;
                        f6 = e3;
                        f7 = Utilities.i(this.n.S() / this.n.U(), this.w, this.s);
                    } else {
                        f7 = this.s;
                    }
                    float f41 = f7;
                    float f42 = this.o0.f(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                    io ioVar = this.h;
                    float M7 = bm.M(33.0f) + ioVar.c();
                    float f43 = M4 - M3;
                    float e4 = this.z0.e(M7 <= f43 - ((float) bm.M(8.0f)));
                    float V12 = bm.V1(bm.M(24.0f), M7, e4);
                    float M8 = bm.M(22.0f);
                    float f44 = this.q0;
                    float f45 = V12 / 2.0f;
                    float f46 = M8 / 2.0f;
                    rectF2 = this.F0;
                    rectF2.set(f44 - f45, centerY3 - f46, f44 + f45, centerY3 + f46);
                    canvas.save();
                    f8 = f5 / 250.0f;
                    f9 = f5 / 300.0f;
                    i3 = 0;
                    z = false;
                    boolean z6 = false;
                    while (true) {
                        z2 = z;
                        e7bVar = this.H0;
                        if (i3 >= max3) {
                            break;
                        }
                        RectF rectF6 = rectF2;
                        float f47 = i3;
                        float f48 = (f47 + f3) / f39;
                        float f49 = (f48 < this.s || f48 > this.w) ? 1.0f : f29;
                        float f50 = f8;
                        float f51 = this.O0[i3];
                        if (f51 != f49) {
                            f21 = f51;
                            f51 = f49 > f51 ? Math.min(f49, f21 + f50) : Math.max(f49, f21 - f9);
                            f20 = f49;
                            this.O0[i3] = f51;
                            z6 = true;
                        } else {
                            f20 = f49;
                            f21 = f51;
                        }
                        int i18 = (f20 > f29 ? 1 : (f20 == f29 ? 0 : -1));
                        if (i18 > 0) {
                            z2 = true;
                        }
                        if (f21 <= f29 && f51 > f29) {
                            d(i3);
                            if (i18 > 0) {
                                i13 = i18;
                                float V13 = bm.V1(M5, M6, this.N0[i3]);
                                f22 = f9;
                                float f52 = (f40 / f33) + (f47 * f40) + this.D0;
                                float f53 = f48 < (this.s + this.w) / f33 ? -1.0f : 1.0f;
                                int round = Math.round((this.N0[i3] * 44.0f) + 16.0f);
                                i14 = i3;
                                e7bVar.e(f());
                                e7bVar.b = e7b.l(u0, f());
                                int i19 = 0;
                                while (i19 < round) {
                                    int i20 = round;
                                    float d = e7bVar.d() - f3;
                                    float d2 = ((e7bVar.d() - f3) * f40 * 1.1f) + f52;
                                    int i21 = i19;
                                    float y = o40.y(d, V13, 1.05f, centerY3);
                                    float d3 = (e7bVar.d() + 0.3f) * bm.M(13.0f) * f53;
                                    e7b e7bVar3 = this.H0;
                                    e7bVar3.h(d2, y, ((e7bVar3.d() * 0.8f) + 0.4f) * d3, (d * bm.M(8.0f)) + ((-bm.M(5.0f)) - (e7bVar.d() * bm.M(17.0f))), (e7bVar.d() * 0.45f) + f30, e7bVar.d() * 0.05f);
                                    i19 = i21 + 1;
                                    round = i20;
                                    V13 = V13;
                                }
                                if (f51 >= 1.0f) {
                                    float V14 = bm.V1(M5, M6, this.N0[i14]);
                                    float y2 = xr1.y(f40, min4, f33, (f47 * f40) + this.D0);
                                    int f54 = (f48 > f41 || f48 < this.s) ? f28 : fp2.f(f42, f28, -1);
                                    if (i13 > 0) {
                                        float interpolation = a73.g.getInterpolation(f51);
                                        float f55 = f30;
                                        f23 = V14;
                                        float V15 = bm.V1(1.0f, f55, interpolation);
                                        float f56 = 1.0f - interpolation;
                                        l = f56 * f56;
                                        f24 = f29;
                                        max = V15;
                                    } else {
                                        f23 = V14;
                                        float f57 = 1.0f - f51;
                                        float f58 = f57 - 1.0f;
                                        f24 = f29;
                                        max = Math.max(f24, (1.4f * f58 * f58) + (2.4f * f58 * f58 * f58) + 1.0f);
                                        l = Utilities.l(f57 * 2.5f);
                                    }
                                    if (l > f24 && max > f24) {
                                        float max4 = Math.max(min4, max * f23);
                                        int p12 = p0c.p1(l * l4, f54);
                                        Paint paint6 = this.j0;
                                        paint6.setColor(p12);
                                        float f59 = max4 / 2.0f;
                                        rectF5.set(y2, centerY3 - f59, y2 + min4, f59 + centerY3);
                                        float f60 = min4 / 2.0f;
                                        canvas.drawRoundRect(rectF5, f60, f60, paint6);
                                    }
                                }
                                i3 = i14 + 1;
                                z = z2;
                                rectF2 = rectF6;
                                f8 = f50;
                                f9 = f22;
                                f33 = 2.0f;
                                f29 = 0.0f;
                                f30 = 0.55f;
                            }
                        }
                        i13 = i18;
                        f22 = f9;
                        i14 = i3;
                        if (f51 >= 1.0f) {
                        }
                        i3 = i14 + 1;
                        z = z2;
                        rectF2 = rectF6;
                        f8 = f50;
                        f9 = f22;
                        f33 = 2.0f;
                        f29 = 0.0f;
                        f30 = 0.55f;
                    }
                    RectF rectF7 = rectF2;
                    canvas.restore();
                    float f61 = f5 / 1000.0f;
                    pow = (float) Math.pow(0.2d, f61);
                    float M9 = bm.M(70.0f);
                    float M10 = bm.M(9.0f);
                    float f62 = 1.2f;
                    float M11 = f32 - bm.M(1.2f);
                    float M12 = bm.M(1.7f);
                    i4 = 0;
                    while (true) {
                        iArr = this.J0;
                        f10 = pow;
                        if (i4 >= 6) {
                            break;
                        }
                        iArr[i4] = 0;
                        i4++;
                        pow = f10;
                    }
                    Paint.Cap cap = Paint.Cap.ROUND;
                    Paint paint7 = this.L0;
                    paint7.setStrokeCap(cap);
                    i5 = 0;
                    while (i5 < max3) {
                        float f63 = this.O0[i5];
                        if (f63 <= 0.0f) {
                            i10 = i5;
                            paint2 = paint7;
                            f16 = M9;
                            f17 = min4;
                            i11 = max3;
                        } else {
                            paint2 = paint7;
                            float f64 = i5;
                            float f65 = (f64 + f3) / f39;
                            i10 = i5;
                            boolean z7 = f65 >= this.s && f65 <= this.w;
                            float V16 = bm.V1(M5, M6, this.N0[i10]);
                            float f66 = (f40 / 2.0f) + (f64 * f40) + this.D0;
                            float l5 = Utilities.l((f65 < (this.s + this.w) / 2.0f ? f35 - f66 : f66 - f2) / bm.M(52.0f));
                            f16 = M9;
                            float f67 = 1.0f - (l5 * 0.35f);
                            f17 = min4;
                            int max5 = Math.max(3, Math.min(18, Math.round((this.N0[i10] * 13.0f * f67) + 5.0f)));
                            float interpolation2 = (z7 ? a73.j : a73.g).getInterpolation(f63);
                            boolean z8 = f63 >= 1.0f;
                            i11 = max3;
                            int i22 = 0;
                            while (i22 < max5) {
                                int i23 = ((i10 * 18) + i22) * 10;
                                int i24 = max5;
                                float[] fArr5 = this.G0;
                                int i25 = i23 + 4;
                                float f68 = fArr5[i25] + f61;
                                fArr5[i25] = f68;
                                int i26 = i23 + 5;
                                if (f68 >= fArr5[i26]) {
                                    int i27 = i23 + 6;
                                    boolean isNaN = Float.isNaN(fArr5[i27]);
                                    fArr3 = fArr5;
                                    i12 = i22;
                                    f19 = M5;
                                    fArr3[i27] = m0c.z(l5, bm.M(10.0f), f17 + bm.M(1.0f), h() - f3);
                                    int i28 = i23 + 7;
                                    fArr3[i28] = m0c.z(l5, 0.6f, 1.0f, (h() - f3) * V16);
                                    if (isNaN) {
                                        fArr3[i23] = (h() - f3) * f17;
                                        fArr3[i23 + 1] = fArr3[i23 + 9] * V16;
                                        f18 = l5;
                                    } else {
                                        fArr3[i23] = ((h() - f3) * bm.M(2.0f)) + fArr3[i27];
                                        f18 = l5;
                                        fArr3[i23 + 1] = ((h() - f3) * bm.M(2.0f)) + fArr3[i28];
                                    }
                                    fArr3[i23 + 2] = (h() - f3) * bm.M(6.0f);
                                    fArr3[i23 + 3] = (h() - f3) * bm.M(6.0f);
                                    fArr3[i26] = (h() * 1.3f) + 0.7f;
                                    fArr3[i25] = isNaN ? h() * fArr3[i26] * f3 : 0.0f;
                                    fArr3[i23 + 8] = ((h() * 0.45f) + 0.2f) * f67;
                                } else {
                                    f18 = l5;
                                    fArr3 = fArr5;
                                    i12 = i22;
                                    f19 = M5;
                                }
                                int i29 = i23 + 2;
                                fArr3[i29] = ((((fArr3[i23 + 6] - fArr3[i23]) * 3.2f) + ((h() - f3) * f16)) * f61) + fArr3[i29];
                                int i30 = i23 + 3;
                                int i31 = i23 + 1;
                                fArr3[i30] = ((((fArr3[i23 + 7] - fArr3[i31]) * 3.2f) + ((h() - f3) * f16)) * f61) + fArr3[i30];
                                float f69 = -M10;
                                fArr3[i29] = Utilities.i(fArr3[i29] * f10, M10, f69);
                                fArr3[i30] = Utilities.i(fArr3[i30] * f10, M10, f69);
                                fArr3[i23] = (fArr3[i29] * f61) + fArr3[i23];
                                fArr3[i31] = Utilities.i((fArr3[i30] * f61) + fArr3[i31], M11, -M11);
                                float sin2 = fArr3[i23 + 8] * ((float) Math.sin(Utilities.l(fArr3[i25] / fArr3[i26]) * 3.141592653589793d));
                                float V17 = bm.V1(f66, fArr3[i23] + f66, interpolation2);
                                float V18 = bm.V1((fArr3[i23 + 9] * V16) + centerY3, fArr3[i31] + centerY3, interpolation2);
                                if (z8) {
                                    float f70 = sin2 * l4;
                                    if (f70 >= 0.02f) {
                                        int min5 = Math.min(5, (int) ((f70 * 6.0f) / 0.6f));
                                        int i32 = iArr[min5];
                                        float[] fArr6 = fArr[min5];
                                        fArr6[i32] = V17;
                                        fArr6[i32 + 1] = V18;
                                        iArr[min5] = i32 + 2;
                                    }
                                }
                                i22 = i12 + 1;
                                max5 = i24;
                                l5 = f18;
                                M5 = f19;
                            }
                        }
                        i5 = i10 + 1;
                        paint7 = paint2;
                        M9 = f16;
                        max3 = i11;
                        min4 = f17;
                        M5 = M5;
                    }
                    Paint paint8 = paint7;
                    canvas.save();
                    canvas.clipRect(rectF4);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas.clipOutRect(f35 + bm.M(2.0f), rectF4.top, f2 - bm.M(2.0f), rectF4.bottom);
                        rectF3 = rectF4;
                        canvas2 = canvas;
                        z3 = false;
                        f11 = l4;
                        f12 = f35;
                        paint = paint8;
                    } else {
                        rectF3 = rectF4;
                        z3 = false;
                        f11 = l4;
                        f12 = f35;
                        paint = paint8;
                        canvas2 = canvas;
                        canvas2.clipRect(f35 + bm.M(2.0f), rectF4.top, f2 - bm.M(2.0f), rectF4.bottom, Region.Op.DIFFERENCE);
                    }
                    boolean f71 = f();
                    i6 = z3 ? 1 : 0;
                    while (i6 < 6) {
                        if (iArr[i6] != 0) {
                            float f72 = ((i6 + f3) / 6.0f) * 0.6f;
                            if (f71) {
                                int[] l6 = e7b.l(u0, z5);
                                paint.setColor(p0c.p1(Math.min(1.0f, f72 * 1.6f), l6[i6 % l6.length]));
                                paint.setStrokeWidth(M12 * 0.8f);
                            } else {
                                int[] l7 = e7b.l(u0, z3);
                                paint.setColor(p0c.p1(Math.min(1.0f, f72 * 1.6f), i6 >= 4 ? l7[6] : (i6 & 1) == 0 ? l7[1] : l7[3]));
                                paint.setStrokeWidth(Math.max(1.0f, bm.M(1.0f)));
                            }
                            canvas2.drawPoints(fArr[i6], z3 ? 1 : 0, iArr[i6], paint);
                        }
                        i6++;
                        z5 = true;
                    }
                    canvas2.restore();
                    canvas2.save();
                    i7 = Build.VERSION.SDK_INT;
                    float f73 = rectF3.top;
                    if (i7 >= 26) {
                        canvas2.clipOutRect(f12, f73 - bm.M(40.0f), f2, rectF3.bottom + bm.M(40.0f));
                        f13 = f12;
                        c = 4;
                    } else {
                        f13 = f12;
                        c = 4;
                        canvas2.clipRect(f13, f73 - bm.M(40.0f), f2, bm.M(40.0f) + rectF3.bottom, Region.Op.DIFFERENCE);
                    }
                    if (e7bVar.b(canvas2, f11)) {
                        z6 = true;
                    }
                    canvas2.restore();
                    i8 = z3 ? 1 : 0;
                    i9 = 2;
                    ?? r8 = z3;
                    while (i8 < i9) {
                        float f74 = i8 == 0 ? f13 : M4;
                        float f75 = f74 + M;
                        int i33 = r8;
                        while (true) {
                            fArr2 = this.x0;
                            if (i33 >= 8) {
                                break;
                            }
                            fArr2[i33] = 0.0f;
                            i33++;
                        }
                        if (i8 == 0) {
                            fArr2[7] = f4;
                            fArr2[6] = f4;
                            fArr2[1] = f4;
                            fArr2[r8] = f4;
                        } else {
                            fArr2[5] = f4;
                            fArr2[c] = f4;
                            fArr2[3] = f4;
                            fArr2[2] = f4;
                        }
                        this.t0.rewind();
                        rectF5.set(f74, rectF3.top, f75, rectF3.bottom);
                        this.t0.addRoundRect(rectF5, fArr2, Path.Direction.CW);
                        int i34 = i;
                        Paint paint9 = paint5;
                        paint9.setColor(p0c.p1(f11, i34));
                        canvas2.drawPath(this.t0, paint9);
                        boolean z9 = (this.p0 && this.d1 == i8) ? true : r8;
                        float M13 = bm.M(10.0f);
                        if (z9) {
                            f14 = f6;
                            f15 = bm.V1(1.0f, f62, f14);
                        } else {
                            f14 = f6;
                            f15 = 1.0f;
                        }
                        paint9.setColor(p0c.p1(f11 * 0.8f, -1));
                        float f76 = (f74 + f75) / 2.0f;
                        float f77 = (M13 * f15) / 2.0f;
                        rectF5.set(f76 - bm.M(0.8f), centerY3 - f77, f76 + bm.M(0.8f), f77 + centerY3);
                        canvas2.drawRoundRect(rectF5, bm.M(1.0f), bm.M(1.0f), paint9);
                        i8++;
                        i = i34;
                        f6 = f14;
                        paint5 = paint9;
                        f62 = 1.2f;
                        i9 = 2;
                        r8 = 0;
                        c = 4;
                    }
                    Paint paint10 = paint5;
                    int i35 = i;
                    e = this.y0.e(f43 >= ((float) (bm.M(6.0f) + bm.M(24.0f))));
                    if (e <= 0.01f) {
                        ug9 ug9Var = this.e0;
                        if (ug9Var != null && (gnVar.c > 0.0f || this.p0)) {
                            ChatActivityEnterView chatActivityEnterView2 = ((gy1) ug9Var).a;
                            l lVar = chatActivityEnterView2.D2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView2.invalidate();
                        }
                        if (z6 || z2) {
                            postInvalidateOnAnimation();
                            return;
                        } else {
                            this.R0 = 0L;
                            return;
                        }
                    }
                    float f78 = f11 * e;
                    float V19 = bm.V1(f3, 1.0f, e) * (1.0f - (e2 * 0.06f));
                    canvas2.save();
                    canvas2.scale(V19, V19, rectF7.centerX(), rectF7.centerY());
                    paint10.setColor(p0c.p1(f78, i35));
                    canvas2.drawRoundRect(rectF7, f46, f46, paint10);
                    int M14 = bm.M(12.0f);
                    canvas2.save();
                    float f79 = M14 / 2.0f;
                    canvas2.translate(bm.V1(rectF7.centerX() - f79, rectF7.left + bm.M(7.0f), e4), centerY3);
                    zp8 zp8Var = this.f;
                    zp8Var.a.setColor(-1);
                    zp8Var.setBounds(0, (-M14) / 2, M14, M14 / 2);
                    float f80 = f78 * 255.0f;
                    int i36 = (int) f80;
                    zp8Var.g = i36;
                    if (zp8Var.d > 0.0f || g()) {
                        zp8Var.draw(canvas2);
                    } else {
                        Path path = this.v0;
                        Paint paint11 = this.w0;
                        if (path == null) {
                            this.v0 = new Path();
                            float O = bm.O(9.6f);
                            float O2 = bm.O(11.0f);
                            float O3 = bm.O(1.0f) + (f79 - (O / 2.0f));
                            this.v0.moveTo(O3, (-O2) / 2.0f);
                            this.v0.lineTo(O + O3, 0.0f);
                            this.v0.lineTo(O3, O2 / 2.0f);
                            this.v0.close();
                            paint11.setPathEffect(new CornerPathEffect(bm.O(1.6f)));
                        }
                        paint11.setColor(-1);
                        paint11.setAlpha(i36);
                        canvas2.drawPath(this.v0, paint11);
                    }
                    canvas2.restore();
                    if (e4 > 0.0f) {
                        ioVar.u(-1);
                        ioVar.C = (int) (f80 * e4);
                        canvas2.save();
                        canvas2.translate(rectF7.left + bm.M(24.0f), centerY3 - bm.M(1.0f));
                        ioVar.setBounds(-1, -1, 1, 1);
                        ioVar.draw(canvas2);
                        canvas2.restore();
                    }
                    canvas2.restore();
                    ug9 ug9Var2 = this.e0;
                    if (ug9Var2 != null && (gnVar.c > 0.0f || this.p0)) {
                        ChatActivityEnterView chatActivityEnterView3 = ((gy1) ug9Var2).a;
                        l lVar2 = chatActivityEnterView3.D2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        chatActivityEnterView3.invalidate();
                    }
                    if (z6 || z2) {
                        postInvalidateOnAnimation();
                        return;
                    } else {
                        this.R0 = 0L;
                        return;
                    }
                }
                f7 = this.c0;
                fArr = fArr4;
                f6 = e3;
                float f412 = f7;
                float f422 = this.o0.f(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
                io ioVar2 = this.h;
                float M72 = bm.M(33.0f) + ioVar2.c();
                float f432 = M4 - M3;
                float e42 = this.z0.e(M72 <= f432 - ((float) bm.M(8.0f)));
                float V122 = bm.V1(bm.M(24.0f), M72, e42);
                float M82 = bm.M(22.0f);
                float f442 = this.q0;
                float f452 = V122 / 2.0f;
                float f462 = M82 / 2.0f;
                rectF2 = this.F0;
                rectF2.set(f442 - f452, centerY3 - f462, f442 + f452, centerY3 + f462);
                canvas.save();
                f8 = f5 / 250.0f;
                f9 = f5 / 300.0f;
                i3 = 0;
                z = false;
                boolean z62 = false;
                while (true) {
                    z2 = z;
                    e7bVar = this.H0;
                    if (i3 >= max3) {
                    }
                    i3 = i14 + 1;
                    z = z2;
                    rectF2 = rectF6;
                    f8 = f50;
                    f9 = f22;
                    f33 = 2.0f;
                    f29 = 0.0f;
                    f30 = 0.55f;
                }
                RectF rectF72 = rectF2;
                canvas.restore();
                float f612 = f5 / 1000.0f;
                pow = (float) Math.pow(0.2d, f612);
                float M92 = bm.M(70.0f);
                float M102 = bm.M(9.0f);
                float f622 = 1.2f;
                float M112 = f32 - bm.M(1.2f);
                float M122 = bm.M(1.7f);
                i4 = 0;
                while (true) {
                    iArr = this.J0;
                    f10 = pow;
                    if (i4 >= 6) {
                    }
                    iArr[i4] = 0;
                    i4++;
                    pow = f10;
                }
                Paint.Cap cap2 = Paint.Cap.ROUND;
                Paint paint72 = this.L0;
                paint72.setStrokeCap(cap2);
                i5 = 0;
                while (i5 < max3) {
                }
                Paint paint82 = paint72;
                canvas.save();
                canvas.clipRect(rectF4);
                if (Build.VERSION.SDK_INT >= 26) {
                }
                boolean f712 = f();
                i6 = z3 ? 1 : 0;
                while (i6 < 6) {
                }
                canvas2.restore();
                canvas2.save();
                i7 = Build.VERSION.SDK_INT;
                float f732 = rectF3.top;
                if (i7 >= 26) {
                }
                if (e7bVar.b(canvas2, f11)) {
                }
                canvas2.restore();
                i8 = z3 ? 1 : 0;
                i9 = 2;
                ?? r82 = z3;
                while (i8 < i9) {
                }
                Paint paint102 = paint5;
                int i352 = i;
                e = this.y0.e(f432 >= ((float) (bm.M(6.0f) + bm.M(24.0f))));
                if (e <= 0.01f) {
                }
            }
        } else {
            f3 = 0.5f;
        }
        if (this.N0.length < max3) {
            float[] fArr7 = new float[max3];
            float[] fArr8 = this.O0;
            f4 = V1;
            System.arraycopy(fArr8, 0, fArr7, 0, Math.min(fArr8.length, max3));
            this.O0 = fArr7;
            this.N0 = new float[max3];
            this.G0 = new float[max3 * xw7.J2];
            for (int i37 = 0; i37 < 6; i37++) {
                fArr4[i37] = new float[max3 * 36];
            }
            for (int i38 = 0; i38 < max3; i38++) {
                d(i38);
            }
        } else {
            f4 = V1;
        }
        byte[] bArr = this.M;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            b = Byte.MIN_VALUE;
            b2 = Byte.MAX_VALUE;
            int i39 = 0;
            while (true) {
                f5 = min;
                if (i39 >= length) {
                    break;
                }
                byte b5 = bArr[i39];
                b2 = (byte) Math.min((int) b2, (int) b5);
                b = (byte) Math.max((int) b, (int) b5);
                i39++;
                min = f5;
            }
        } else {
            f5 = min;
            b = 1;
            b2 = 0;
        }
        int i40 = 0;
        while (i40 < max3) {
            float f81 = (i40 + f3) / max3;
            byte[] bArr2 = this.M;
            byte b6 = b2;
            if (bArr2 == null || bArr2.length == 0) {
                i2 = i40;
                b3 = 0;
            } else {
                i2 = i40;
                b3 = bArr2[Math.min(bArr2.length - 1, (int) (bArr2.length * f81))];
            }
            float[] fArr9 = this.N0;
            Typeface typeface = bm.a;
            fArr9[i2] = Utilities.l((b3 - b6) / (b - b6));
            if (this.P0 != max3) {
                this.O0[i2] = (f81 < this.s || f81 > this.w) ? 1.0f : 0.0f;
            }
            i40 = i2 + 1;
            b2 = b6;
        }
        this.P0 = max3;
        this.Q0 = this.M;
        float f392 = max3;
        float f402 = max2 / f392;
        float min42 = Math.min(bm.M(2.0f), f402 * f3);
        float M52 = bm.M(2.0f);
        float M62 = bm.M(13.0f);
        if (this.a0) {
        }
        fArr = fArr4;
        f6 = e3;
        float f4122 = f7;
        float f4222 = this.o0.f(false, (!g() || this.x || this.a0) ? 1.0f : 0.0f);
        io ioVar22 = this.h;
        float M722 = bm.M(33.0f) + ioVar22.c();
        float f4322 = M4 - M3;
        float e422 = this.z0.e(M722 <= f4322 - ((float) bm.M(8.0f)));
        float V1222 = bm.V1(bm.M(24.0f), M722, e422);
        float M822 = bm.M(22.0f);
        float f4422 = this.q0;
        float f4522 = V1222 / 2.0f;
        float f4622 = M822 / 2.0f;
        rectF2 = this.F0;
        rectF2.set(f4422 - f4522, centerY3 - f4622, f4422 + f4522, centerY3 + f4622);
        canvas.save();
        f8 = f5 / 250.0f;
        f9 = f5 / 300.0f;
        i3 = 0;
        z = false;
        boolean z622 = false;
        while (true) {
            z2 = z;
            e7bVar = this.H0;
            if (i3 >= max3) {
            }
            i3 = i14 + 1;
            z = z2;
            rectF2 = rectF6;
            f8 = f50;
            f9 = f22;
            f33 = 2.0f;
            f29 = 0.0f;
            f30 = 0.55f;
        }
        RectF rectF722 = rectF2;
        canvas.restore();
        float f6122 = f5 / 1000.0f;
        pow = (float) Math.pow(0.2d, f6122);
        float M922 = bm.M(70.0f);
        float M1022 = bm.M(9.0f);
        float f6222 = 1.2f;
        float M1122 = f32 - bm.M(1.2f);
        float M1222 = bm.M(1.7f);
        i4 = 0;
        while (true) {
            iArr = this.J0;
            f10 = pow;
            if (i4 >= 6) {
            }
            iArr[i4] = 0;
            i4++;
            pow = f10;
        }
        Paint.Cap cap22 = Paint.Cap.ROUND;
        Paint paint722 = this.L0;
        paint722.setStrokeCap(cap22);
        i5 = 0;
        while (i5 < max3) {
        }
        Paint paint822 = paint722;
        canvas.save();
        canvas.clipRect(rectF4);
        if (Build.VERSION.SDK_INT >= 26) {
        }
        boolean f7122 = f();
        i6 = z3 ? 1 : 0;
        while (i6 < 6) {
        }
        canvas2.restore();
        canvas2.save();
        i7 = Build.VERSION.SDK_INT;
        float f7322 = rectF3.top;
        if (i7 >= 26) {
        }
        if (e7bVar.b(canvas2, f11)) {
        }
        canvas2.restore();
        i8 = z3 ? 1 : 0;
        i9 = 2;
        ?? r822 = z3;
        while (i8 < i9) {
        }
        Paint paint1022 = paint5;
        int i3522 = i;
        e = this.y0.e(f4322 >= ((float) (bm.M(6.0f) + bm.M(24.0f))));
        if (e <= 0.01f) {
        }
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.G0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.G0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.d0;
        if (z && !this.S) {
            float f = this.R;
            if (f >= 0.0f) {
                a(canvas, this.Q, f);
                return;
            }
        }
        if (this.S) {
            if (!z) {
                a(canvas, this.E, 1.0f);
                return;
            }
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.f0;
            rectF.set(0.0f, 0.0f, width, height);
            a(canvas, rectF, 1.0f);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ctc ctcVar;
        if (!this.d0) {
            boolean contains = this.I.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF = this.J;
            boolean z = !contains && rectF.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF2 = this.K;
            boolean z2 = !contains && rectF2.contains(motionEvent.getX(), motionEvent.getY());
            boolean z3 = (contains || z || z2 || motionEvent.getX() <= rectF.right || motionEvent.getX() >= rectF2.left) ? false : true;
            if (motionEvent.getAction() == 0) {
                this.W = contains;
                this.U = z;
                this.V = z2;
                if (z || z2) {
                    this.b0 = g();
                    setPlaying(false);
                }
                this.a0 = z3;
                if (z3) {
                    this.b0 = g();
                    this.c0 = this.n != null ? r0.S() / this.n.U() : 1.0f;
                    setPlaying(false);
                }
                if (getParent() != null && (this.W || this.U || this.V || this.a0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z4 = this.U;
                RectF rectF3 = this.E;
                if (z4) {
                    this.s = Utilities.i(bm.B1(motionEvent.getX(), rectF3.left + bm.M(11.33f), rectF3.right - bm.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, bm.M(30.0f) / (rectF3.width() - bm.M(22.66f)))), 0.0f);
                    invalidate();
                } else if (this.V) {
                    this.w = Utilities.i(bm.B1(motionEvent.getX(), rectF3.left + bm.M(11.33f), rectF3.right - bm.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, bm.M(30.0f) / (rectF3.width() - bm.M(22.66f))) + this.s));
                    invalidate();
                } else if (this.a0) {
                    ctc ctcVar2 = this.n;
                    if (ctcVar2 != null) {
                        float i = Utilities.i(bm.B1(motionEvent.getX(), rectF3.left + bm.M(11.33f), rectF3.right - bm.M(11.33f)), this.w, this.s);
                        this.c0 = i;
                        ctcVar2.p0((long) (i * this.n.U()), false);
                    }
                    invalidate();
                }
                this.h.t(bm.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W) {
                    setPlaying(!g());
                } else if (this.U && this.x) {
                    ctc ctcVar3 = this.n;
                    if (ctcVar3 != null) {
                        ctcVar3.p0((long) (this.s * ctcVar3.U()), false);
                    }
                    setPlaying(true);
                } else if (this.V && this.x) {
                    ctc ctcVar4 = this.n;
                    if (ctcVar4 != null) {
                        ctcVar4.p0(Math.max((long) (this.s * ctcVar4.U()), ((long) (this.w * this.n.U())) - 1500), false);
                    }
                    setPlaying(true);
                } else if (this.a0 && !g()) {
                    setPlaying(true);
                }
                this.W = false;
                this.U = false;
                this.V = false;
                this.a0 = false;
            }
            return this.W || this.U || this.V || this.a0 || super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.S0 != null || this.W0) {
            if (actionMasked != 0) {
                return this.b1;
            }
        } else if (actionMasked == 0) {
            RectF rectF4 = this.g0;
            if (y >= rectF4.top - bm.M(10.0f) && y <= rectF4.bottom + bm.M(10.0f) && x >= rectF4.left - bm.M(8.0f) && x <= rectF4.right + bm.M(8.0f)) {
                this.a1 = x;
                this.c1 = false;
                this.d1 = -1;
                float M = bm.M(10.0f) / 2.0f;
                float f = this.B0 - M;
                float f2 = this.C0 + M;
                float abs = Math.abs(x - f);
                float abs2 = Math.abs(x - f2);
                if (Math.min(abs, abs2) >= bm.M(22.0f) || this.F0.contains(x, y)) {
                    this.W = true;
                } else {
                    int i2 = abs <= abs2 ? 0 : 1;
                    this.d1 = i2;
                    this.e1 = x - (i2 == 0 ? this.B0 : this.C0);
                    this.p0 = true;
                    this.f1 = g();
                    setPlaying(false);
                    ug9 ug9Var = this.e0;
                    if (ug9Var != null) {
                        ((gy1) ug9Var).a(true);
                    }
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.b1 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 2) {
            if (this.b1) {
                float max = Math.max(1.0f, this.E0 - this.D0);
                if (this.p0) {
                    float max2 = Math.max(1.0f / Math.max(1.0f, this.r), bm.M(40.0f) / max);
                    float f3 = x - this.e1;
                    if (this.d1 == 0) {
                        this.s = Utilities.i(((f3 + bm.M(4.0f)) - this.D0) / max, this.w - max2, 0.0f);
                    } else {
                        this.w = Utilities.i(((f3 - bm.M(4.0f)) - this.D0) / max, 1.0f, this.s + max2);
                    }
                    i(true);
                    invalidate();
                    return true;
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (!this.c1 && Math.abs(x - this.a1) > scaledTouchSlop) {
                    this.W = false;
                    this.c1 = true;
                    this.a0 = true;
                    this.b0 = g();
                    ctc ctcVar5 = this.n;
                    if (ctcVar5 != null) {
                        ctcVar5.t0(false);
                    }
                }
                if (this.c1) {
                    this.c0 = Utilities.i((x - this.D0) / max, this.w, this.s);
                    ctc ctcVar6 = this.n;
                    if (ctcVar6 != null && ctcVar6.U() > 0) {
                        this.n.p0((long) (this.c0 * r13.U()), false);
                    }
                    this.x = true;
                    invalidate();
                    return true;
                }
            }
        } else {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.b1;
            }
            if (this.b1) {
                if (this.p0) {
                    this.p0 = false;
                    ctc ctcVar7 = this.n;
                    if (ctcVar7 != null && ctcVar7.U() > 0) {
                        this.n.p0((long) (this.s * r13.U()), false);
                    }
                    if (this.f1) {
                        setPlaying(true);
                    }
                    ug9 ug9Var2 = this.e0;
                    if (ug9Var2 != null) {
                        ((gy1) ug9Var2).a(false);
                    }
                } else if (this.c1) {
                    this.a0 = false;
                    if (this.b0 && (ctcVar = this.n) != null) {
                        ctcVar.t0(true);
                        j69 j69Var = this.y;
                        bm.r(j69Var);
                        bm.h3(j69Var, 16L);
                    }
                } else if (actionMasked == 1) {
                    setPlaying(!g());
                }
                i(true);
                this.b1 = false;
                this.c1 = false;
                this.W = false;
                invalidate();
                return true;
            }
        }
    }

    public final boolean e(int i) {
        int u0 = p0c.u0(p0c.Je, this.a);
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10 > ((Color.blue(u0) + ((Color.green(u0) * 6) + (Color.red(u0) * 3))) / 10) + 40;
    }

    public final boolean f() {
        return bm.B(p0c.u0(p0c.X5, this.a)) < 0.5f;
    }

    public final boolean g() {
        ctc ctcVar = this.n;
        return ctcVar != null && ctcVar.c0();
    }

    public float getAudioLeft() {
        return this.s;
    }

    public long getAudioLeftMs() {
        return (long) (this.s * getDuration());
    }

    public float getAudioRight() {
        return this.w;
    }

    public long getAudioRightMs() {
        return (long) (this.w * getDuration());
    }

    public long getDuration() {
        ctc ctcVar = this.n;
        if (ctcVar == null) {
            return 0L;
        }
        return ctcVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * getDuration()) / 1000.0d;
    }

    public String getTrimBubbleText() {
        return bm.h0((int) Math.floor(this.s * r0), false, false) + " - " + bm.h0(Math.round(this.r * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = bm.M(10.0f);
        if (this.d1 != 1) {
            return this.B0 - (M / 2.0f);
        }
        return (M / 2.0f) + this.C0;
    }

    public float getTrimProgress() {
        return this.m0.c;
    }

    public float getTrimWindowCenterX() {
        return this.q0;
    }

    public float getTrimWindowTop() {
        return this.r0;
    }

    public final float h() {
        int i = this.M0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        this.M0 = i3 ^ (i3 << 5);
        return (r0 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (this.d0) {
            if (this.n == null || (!g() && (!this.x || this.f == null || this.n.S() <= (this.s * this.n.U()) + 30.0f || this.n.S() >= (this.w * this.n.U()) - 60.0f))) {
                round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
            } else {
                round = (int) Math.floor(Math.max(0.0f, this.n.S() - (this.s * this.n.U())) / 1000.0f);
            }
            boolean z2 = false;
            String h0 = bm.h0(round, false, false);
            if (z && !wi6.a0) {
                z2 = true;
            }
            this.h.t(h0, z2, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = bm.M(32.0f);
        this.E.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = bm.M(32.0f);
        this.E.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.R = -1.0f;
        if (this.S != z) {
            this.S = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        if (z) {
            float M = bm.M(14.0f);
            io ioVar = this.h;
            ioVar.w(M);
            ioVar.x(bm.o());
            ioVar.n(0.35f, 260L, a73.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.k0;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        Paint paint2 = this.l0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(ug9 ug9Var) {
        this.e0 = ug9Var;
    }

    public void setPlaying(boolean z) {
        if (this.T) {
            z = false;
        }
        if (this.n != null) {
            float S = r0.S() / this.n.U();
            if (S < this.s || S > this.w || (this.d0 && z && this.n.S() >= ((long) (this.w * this.n.U())) - 60)) {
                this.n.p0((long) (this.s * r0.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.d0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        j69 j69Var = this.y;
        bm.r(j69Var);
        if (z) {
            bm.h3(j69Var, 16L);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }
}
