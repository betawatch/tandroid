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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vl9 extends View {
    public final float[] A0;
    public final hn B0;
    public final hn C0;
    public final hn D0;
    public float E0;
    public float F0;
    public float G0;
    public final RectF H;
    public float H0;
    public final RectF I;
    public final RectF I0;
    public final RectF J;
    public float[] J0;
    private final Path K;
    public final edb K0;
    public final RectF L;
    public final edb L0;
    public final RectF M;
    public final int[] M0;
    public final RectF N;
    public final float[][] N0;
    public int O;
    public final Paint O0;
    public byte[] P;
    public int P0;
    private final Path Q;
    public float[] Q0;
    public final hn R;
    public float[] R0;
    public final hn S;
    public int S0;
    public final RectF T;
    public byte[] T0;
    public float U;
    public long U0;
    public boolean V;
    public Bitmap V0;
    public boolean W;
    public int W0;
    public long X0;
    public nz1 Y0;
    public boolean Z0;
    public final f6c a;
    public boolean a0;
    public final Paint a1;
    public final Paint b;
    public boolean b0;
    public boolean b1;
    public final Paint c;
    public boolean c0;
    public boolean c1;
    public final Paint d;
    public boolean d0;
    public float d1;
    public final Paint e;
    public boolean e0;
    public boolean e1;
    public final zu8 f;
    public float f0;
    public boolean f1;
    public boolean g0;
    public int g1;
    public final jo h;
    public ul9 h0;
    public float h1;
    public final RectF i0;
    public boolean i1;
    public final RectF j0;
    public final RectF k0;
    public final Paint l0;
    public final Paint m0;
    public b0d n;
    public final Paint n0;
    public final Paint o0;
    public final hn p0;
    public final hn q0;
    public float r;
    public final hn r0;
    public float s;
    public boolean s0;
    public float t0;
    public float u0;
    public float v0;
    public float w;
    private final Path w0;
    public boolean x;
    private final Path x0;
    public final bb9 y;
    private Path y0;
    public final Paint z0;

    public vl9(Context context, f6c f6cVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.s = 0.0f;
        this.w = 1.0f;
        this.x = false;
        this.y = new bb9(this, (byte) 15);
        this.H = new RectF();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        this.L = new RectF();
        this.M = new RectF();
        this.N = new RectF();
        this.Q = new Path();
        i83 i83Var = i83.h;
        this.R = new hn(this, 0L, 340L, i83Var);
        this.S = new hn(this, 0L, 340L, i83Var);
        this.T = new RectF();
        this.U = -1.0f;
        this.V = true;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new hn(this, 0L, 340L, i83Var);
        this.q0 = new hn(this, 0L, 220L, i83Var);
        this.r0 = new hn(this, 0L, 260L, i83Var);
        this.v0 = 1.0f;
        this.w0 = new Path();
        this.x0 = new Path();
        this.z0 = new Paint(1);
        this.A0 = new float[8];
        this.B0 = new hn(this, 0L, 160L, i83.g);
        this.C0 = new hn(this, 0L, 260L, i83Var);
        this.D0 = new hn(this, 0L, 200L, i83Var);
        this.I0 = new RectF();
        new Paint(1);
        this.J0 = new float[0];
        this.K0 = new edb(2400);
        this.L0 = new edb(2200);
        this.M0 = new int[6];
        this.N0 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 6, 0);
        this.O0 = new Paint(1);
        this.P0 = 625341585;
        this.Q0 = new float[0];
        this.R0 = new float[0];
        this.S0 = -1;
        this.a1 = new Paint(2);
        this.g1 = -1;
        this.a = f6cVar;
        zu8 zu8Var = new zu8(12);
        this.f = zu8Var;
        zu8Var.f = this;
        zu8Var.setCallback(this);
        jo joVar = new jo(false, false, false);
        this.h = joVar;
        joVar.n(0.5f, 200L, i83Var);
        joVar.setCallback(this);
        joVar.w(cm.M(12.0f));
        joVar.x(cm.o());
        joVar.N = cm.q.x;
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
        jo joVar;
        zu8 zu8Var;
        Paint paint3;
        byte b;
        byte b2;
        Paint paint4;
        int i;
        byte b3;
        float i2;
        if (this.g0) {
            b(canvas, rectF, f);
            return;
        }
        int i3 = j6c.Vf;
        f6c f6cVar = this.a;
        int u0 = j6c.u0(i3, f6cVar);
        Paint paint5 = this.b;
        paint5.setColor(u0);
        int u02 = j6c.u0(j6c.Wf, f6cVar);
        Paint paint6 = this.c;
        paint6.setColor(u02);
        int i4 = j6c.Tf;
        int u03 = j6c.u0(i4, f6cVar);
        jo joVar2 = this.h;
        joVar2.u(u03);
        int u04 = j6c.u0(j6c.Rf, f6cVar);
        zu8 zu8Var2 = this.f;
        zu8Var2.a.setColor(u04);
        int u05 = j6c.u0(j6c.Sf, f6cVar);
        Paint paint7 = this.d;
        paint7.setColor(u05);
        int u06 = j6c.u0(i4, f6cVar);
        Paint paint8 = this.e;
        paint8.setColor(u06);
        int U1 = (int) cm.U1(rectF.left + cm.M(11.33f), rectF.right - cm.M(11.33f), Utilities.l(this.s));
        int U12 = (int) cm.U1(rectF.left + cm.M(11.33f), rectF.right - cm.M(11.33f), Utilities.l(this.w));
        int measuredWidth = getMeasuredWidth() - cm.M(27.0f);
        if (this.O == measuredWidth) {
            paint = paint6;
            paint2 = paint5;
            joVar = joVar2;
            zu8Var = zu8Var2;
            paint3 = paint8;
        } else {
            int M = measuredWidth / cm.M(3.0f);
            int M2 = cm.M(2.0f);
            int M3 = cm.M(12.0f);
            paint = paint6;
            byte b4 = Byte.MAX_VALUE;
            paint2 = paint5;
            byte b5 = Byte.MIN_VALUE;
            joVar = joVar2;
            int i5 = 0;
            while (true) {
                zu8Var = zu8Var2;
                if (i5 >= M) {
                    break;
                }
                byte[] bArr = this.P;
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
                zu8Var2 = zu8Var;
                paint8 = paint4;
            }
            paint3 = paint8;
            this.Q.rewind();
            int i6 = 0;
            while (i6 < M) {
                byte[] bArr2 = this.P;
                if (bArr2 == null) {
                    b = b4;
                    b2 = 0;
                } else {
                    b = b4;
                    b2 = bArr2[(int) ((i6 / M) * bArr2.length)];
                }
                float X1 = cm.X1(Utilities.l((b2 - b) / (b5 - b)), M2, M3);
                float M4 = cm.M(3.0f) * i6;
                RectF rectF2 = cm.P;
                rectF2.set(M4, (-X1) / 2.0f, cm.M(2.0f) + M4, X1 / 2.0f);
                this.Q.addRoundRect(rectF2, cm.M(1.0f), cm.M(1.0f), Path.Direction.CW);
                i6++;
                b4 = b;
                M2 = M2;
                M3 = M3;
            }
            this.O = measuredWidth;
        }
        canvas.save();
        this.K.rewind();
        this.K.addRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.K);
        Paint paint9 = paint;
        canvas.drawRect(rectF.left, rectF.top, U1 - cm.M(1.33f), rectF.bottom, paint9);
        canvas.drawRect(cm.M(1.33f) + U12, rectF.top, rectF.right, rectF.bottom, paint9);
        canvas.save();
        canvas.translate(rectF.left + cm.M(14.0f), rectF.centerY());
        int i7 = j6c.Sf;
        paint7.setColor(j6c.p1(0.3f, j6c.u0(i7, f6cVar)));
        canvas.drawPath(this.Q, paint7);
        canvas.restore();
        float f2 = U1;
        float f3 = U12;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint2);
        if (this.d0) {
            i2 = this.f0;
        } else {
            i2 = Utilities.i(this.n != null ? r3.S() / this.n.U() : 1.0f, this.w, this.s);
        }
        float i8 = Utilities.i(cm.U1(rectF.left + cm.M(13.0f), rectF.right - cm.M(14.0f), i2), f3, f2);
        if (i8 < f3) {
            canvas.save();
            canvas.clipRect(i8, rectF.top, f3, rectF.bottom);
            canvas.translate(rectF.left + cm.M(14.0f), rectF.centerY());
            if (!this.x || i2 >= this.s || this.d0) {
                paint7.setColor(j6c.u0(i7, f6cVar));
            } else {
                paint7.setColor(j6c.u0(j6c.Tf, f6cVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        if (i8 > f2) {
            canvas.save();
            canvas.clipRect(f2, rectF.top, i8, rectF.bottom);
            canvas.translate(rectF.left + cm.M(14.0f), rectF.centerY());
            if (g() || this.x || this.d0) {
                paint7.setColor(j6c.u0(j6c.Tf, f6cVar));
            } else {
                paint7.setColor(j6c.u0(i7, f6cVar));
            }
            canvas.drawPath(this.Q, paint7);
            canvas.restore();
        }
        float M5 = U1 - cm.M(7.0f);
        float centerY = rectF.centerY() - cm.M(5.33f);
        float M6 = U1 - cm.M(5.33f);
        float centerY2 = rectF.centerY() + cm.M(5.33f);
        RectF rectF3 = this.J;
        rectF3.set(M5, centerY, M6, centerY2);
        Paint paint10 = paint3;
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        rectF3.set(cm.M(5.33f) + U12, rectF.centerY() - cm.M(5.33f), cm.M(7.0f) + U12, rectF.centerY() + cm.M(5.33f));
        canvas.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.width() / 2.0f, paint10);
        this.M.set(U1 - cm.M(24.0f), 0.0f, cm.M(6.0f) + U1, getHeight());
        this.N.set(U12 - cm.M(6.0f), 0.0f, cm.M(24.0f) + U12, getHeight());
        float d = this.S.d(!this.d0);
        if (d > 0.0f) {
            float c = (int) (joVar.c() + cm.M(30.0f));
            float d2 = this.R.d(c <= ((float) ((U12 - U1) - cm.M(8.0f))));
            float U13 = cm.U1(cm.M(24.0f), c, d2);
            float f4 = U1 + U12;
            float f5 = (f4 - U13) / 2.0f;
            float M7 = cm.M(20.0f) / 2.0f;
            float centerY3 = rectF.centerY() - M7;
            float f6 = (f4 + U13) / 2.0f;
            float centerY4 = rectF.centerY() + M7;
            RectF rectF4 = this.I;
            rectF4.set(f5, centerY3, f6, centerY4);
            int alpha = paint9.getAlpha();
            paint9.setAlpha((int) (alpha * d));
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, rectF4.height() / 2.0f, paint9);
            paint9.setAlpha(alpha);
            RectF rectF5 = this.L;
            rectF5.set(rectF4);
            rectF5.inset(-cm.M(6.0f), -cm.M(6.0f));
            canvas.save();
            int M8 = cm.M(12.0f);
            canvas.translate(cm.U1(rectF4.centerX() - (M8 / 2.0f), rectF4.left + cm.M(6.0f), d2), rectF4.centerY());
            zu8 zu8Var3 = zu8Var;
            zu8Var3.setBounds(0, (-M8) / 2, M8, M8 / 2);
            zu8Var3.g = (int) (d * 255.0f);
            zu8Var3.draw(canvas);
            canvas.restore();
            if (d2 > 0.0f) {
                canvas.save();
                canvas.translate(rectF4.left + cm.M(21.66f), rectF4.centerY() - cm.M(1.0f));
                jo joVar3 = joVar;
                joVar3.setBounds(-1, -1, 1, 1);
                joVar3.C = (int) (d2 * 255.0f * d);
                joVar3.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x060f A[EDGE_INSN: B:131:0x060f->B:132:0x060f BREAK  A[LOOP:0: B:73:0x042c->B:120:0x05fc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0651 A[LOOP:2: B:133:0x064a->B:135:0x0651, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x065a A[EDGE_INSN: B:136:0x065a->B:137:0x065a BREAK  A[LOOP:2: B:133:0x064a->B:135:0x0651], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0437  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, RectF rectF, float f) {
        hn hnVar;
        float f2;
        float min;
        float f3;
        float f4;
        float f5;
        byte b;
        byte b2;
        int i;
        byte b3;
        RectF rectF2;
        int i2;
        float f6;
        float f7;
        float f8;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        edb edbVar;
        float pow;
        int i4;
        int[] iArr;
        float f9;
        int i5;
        Canvas canvas2;
        float f10;
        float f11;
        float f12;
        float f13;
        Paint paint;
        int i6;
        int i7;
        char c;
        int i8;
        int i9;
        float d;
        float[] fArr;
        float f14;
        float f15;
        Paint paint2;
        int i10;
        float f16;
        int i11;
        float f17;
        float f18;
        float[] fArr2;
        int i12;
        boolean z4;
        float f19;
        boolean z5;
        float f20;
        int i13;
        boolean z6;
        float f21;
        float f22;
        float max;
        float l;
        AnimatorSet animatorSet;
        if (this.Z0) {
            return;
        }
        if (this.V0 != null) {
            float uptimeMillis = (SystemClock.uptimeMillis() - this.X0) / 760.0f;
            int width = this.V0.getWidth();
            float l2 = 1.0f - Utilities.l(uptimeMillis / 0.45f);
            float f23 = 1.0f - (l2 * l2);
            if (!this.b1) {
                f23 = 1.0f - f23;
            }
            float f24 = f23 * width;
            canvas.save();
            if (this.b1) {
                canvas.clipRect(f24, 0.0f, width, getHeight());
            } else {
                canvas.clipRect(0.0f, 0.0f, f24, getHeight());
            }
            Paint paint3 = this.a1;
            paint3.setAlpha(v18.d4);
            canvas.drawBitmap(this.V0, 0.0f, 0.0f, paint3);
            canvas.restore();
            edb edbVar2 = this.L0;
            edbVar2.b(canvas, 1.0f);
            int i14 = this.W0;
            int min2 = i14 - Math.min(i14, edbVar2.E);
            int i15 = this.W0;
            float f25 = i15 == 0 ? 1.0f : min2 / i15;
            nz1 nz1Var = this.Y0;
            if (nz1Var != null) {
                ChatActivityEnterView chatActivityEnterView = nz1Var.a;
                chatActivityEnterView.K5 = f25;
                chatActivityEnterView.q();
                if (f25 >= 0.881f && !chatActivityEnterView.F5 && (animatorSet = chatActivityEnterView.E5) != null) {
                    chatActivityEnterView.F5 = true;
                    chatActivityEnterView.E5 = null;
                    animatorSet.start();
                }
                if (!chatActivityEnterView.F5 && f25 < 0.98f) {
                    float sin = (((float) Math.sin(Utilities.i((f25 - 0.55f) / 0.43f, 1.0f, 0.0f) * 3.141592653589793d)) * 0.14f) + 1.0f;
                    chatActivityEnterView.k1.setScaleX(sin);
                    chatActivityEnterView.k1.setScaleY(sin);
                }
            }
            if ((uptimeMillis <= 1.0f || edbVar2.E > 0) && uptimeMillis <= 1.6f) {
                postInvalidateOnAnimation();
                return;
            }
            edbVar2.a();
            this.V0.recycle();
            this.V0 = null;
            this.Y0 = null;
            this.Z0 = true;
            if (nz1Var != null) {
                cm.f3(new bb9(nz1Var, (byte) 14));
                return;
            }
            return;
        }
        int u0 = j6c.u0(j6c.Je, this.a);
        int argb = Color.argb(v18.d4, Math.max(0, Color.red(u0) - 17), Math.max(0, Color.green(u0) - 18), Math.max(0, Color.blue(u0) - 18));
        int f26 = lq2.f(0.46f, u0, -1);
        boolean z7 = this.s0;
        hn hnVar2 = this.p0;
        hnVar2.d(z7);
        float d2 = this.q0.d(this.c0);
        boolean z8 = true;
        float d3 = this.D0.d(this.s0);
        float l3 = Utilities.l(f);
        float f27 = 0.0f;
        float min3 = Math.min(rectF.height(), cm.M(32.0f));
        float f28 = rectF.left;
        float f29 = 0.55f;
        float f30 = min3 / 2.0f;
        float centerY = rectF.centerY() - f30;
        float f31 = 2.0f;
        float f32 = rectF.right;
        float centerY2 = rectF.centerY() + f30;
        RectF rectF3 = this.j0;
        rectF3.set(f28, centerY, f32, centerY2);
        float centerY3 = rectF3.centerY();
        float U1 = cm.U1(f30, Math.min(cm.M(9.0f), f30), Utilities.l((l3 - 0.4f) / 0.6f));
        float l4 = Utilities.l((l3 - 0.35f) / 0.65f) * this.v0;
        float M = cm.M(10.0f);
        this.G0 = rectF3.left + M + cm.M(4.0f);
        float M2 = (rectF3.right - M) - cm.M(4.0f);
        this.H0 = M2;
        float max2 = Math.max(1.0f, M2 - this.G0);
        float M3 = ((this.s * max2) + this.G0) - cm.M(4.0f);
        float M4 = cm.M(4.0f) + (this.w * max2) + this.G0;
        this.E0 = M3;
        this.F0 = M4;
        this.t0 = (M3 + M4) / 2.0f;
        this.u0 = rectF3.top;
        float f33 = M3 - M;
        float f34 = M4 + M;
        int p1 = j6c.p1(this.v0, u0);
        Paint paint4 = this.l0;
        paint4.setColor(p1);
        float f35 = rectF3.top;
        float f36 = rectF3.bottom;
        RectF rectF4 = this.k0;
        rectF4.set(f33, f35, f34, f36);
        canvas.drawRoundRect(rectF4, U1, U1, paint4);
        Paint paint5 = paint4;
        float f37 = d3;
        if (l4 <= 0.0f) {
            this.U0 = 0L;
            return;
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        long j = this.U0;
        if (j == 0) {
            hnVar = hnVar2;
            f2 = f34;
            min = 16.0f;
        } else {
            hnVar = hnVar2;
            f2 = f34;
            min = Math.min(64L, uptimeMillis2 - j);
        }
        this.U0 = uptimeMillis2;
        int max3 = Math.max(12, (int) (max2 / cm.M(4.0f)));
        int i16 = this.S0;
        float[][] fArr3 = this.N0;
        if (max3 == i16) {
            f3 = 0.5f;
            if (this.T0 == this.P) {
                f4 = U1;
                f5 = min;
                float f38 = max3;
                float f39 = max2 / f38;
                float min4 = Math.min(cm.M(2.0f), f39 * f3);
                float M5 = cm.M(2.0f);
                float M6 = cm.M(13.0f);
                if (this.d0) {
                    b0d b0dVar = this.n;
                    if (b0dVar == null || b0dVar.U() <= 0) {
                        rectF2 = rectF3;
                        i2 = argb;
                        f6 = this.s;
                    } else if (g() || this.x) {
                        rectF2 = rectF3;
                        i2 = argb;
                        f6 = Utilities.i(this.n.S() / this.n.U(), this.w, this.s);
                    } else {
                        f6 = this.s;
                    }
                    float f40 = f6;
                    float e = this.r0.e(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
                    jo joVar = this.h;
                    float M7 = cm.M(33.0f) + joVar.c();
                    float f41 = M4 - M3;
                    float d4 = this.C0.d(M7 <= f41 - ((float) cm.M(8.0f)));
                    float U12 = cm.U1(cm.M(24.0f), M7, d4);
                    float M8 = cm.M(22.0f);
                    float f42 = this.t0;
                    float f43 = U12 / 2.0f;
                    float f44 = M8 / 2.0f;
                    RectF rectF5 = this.I0;
                    rectF5.set(f42 - f43, centerY3 - f44, f42 + f43, centerY3 + f44);
                    canvas.save();
                    f7 = f5 / 250.0f;
                    f8 = f5 / 300.0f;
                    i3 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        z3 = z;
                        edbVar = this.K0;
                        if (i3 >= max3) {
                            break;
                        }
                        float f45 = f7;
                        float f46 = i3;
                        float f47 = (f46 + f3) / f38;
                        float f48 = (f47 < this.s || f47 > this.w) ? 1.0f : f27;
                        float f49 = f8;
                        float f50 = this.R0[i3];
                        if (f50 != f48) {
                            f20 = f48 > f50 ? Math.min(f48, f50 + f45) : Math.max(f48, f50 - f49);
                            f19 = f48;
                            this.R0[i3] = f20;
                            z5 = true;
                        } else {
                            f19 = f48;
                            z5 = z2;
                            f20 = f50;
                        }
                        if (f19 > f27) {
                            z3 = true;
                        }
                        if (f50 <= f27 && f20 > f27) {
                            d(i3);
                            if (f19 > f27) {
                                float U13 = cm.U1(M5, M6, this.Q0[i3]);
                                i13 = i3;
                                float f51 = (f39 / f31) + (f46 * f39) + this.G0;
                                float f52 = f47 < (this.s + this.w) / f31 ? -1.0f : 1.0f;
                                int round = Math.round((this.Q0[i13] * 44.0f) + 16.0f);
                                z6 = z5;
                                edbVar.e(f());
                                edbVar.b = edb.l(u0, f());
                                int i17 = 0;
                                while (i17 < round) {
                                    int i18 = round;
                                    float d5 = edbVar.d() - f3;
                                    float d6 = ((edbVar.d() - f3) * f39 * 1.1f) + f51;
                                    int i19 = i17;
                                    float y = y40.y(d5, U13, 1.05f, centerY3);
                                    float d7 = (edbVar.d() + 0.3f) * cm.M(13.0f) * f52;
                                    edb edbVar3 = this.K0;
                                    edbVar3.h(d6, y, ((edbVar3.d() * 0.8f) + 0.4f) * d7, (cm.M(8.0f) * d5) + ((-cm.M(5.0f)) - (edbVar.d() * cm.M(17.0f))), (edbVar.d() * 0.45f) + f29, edbVar.d() * 0.05f);
                                    i17 = i19 + 1;
                                    round = i18;
                                }
                                if (f20 >= 1.0f) {
                                    float U14 = cm.U1(M5, M6, this.Q0[i13]);
                                    float x = fr1.x(f39, min4, f31, (f46 * f39) + this.G0);
                                    int f53 = (f47 > f40 || f47 < this.s) ? f26 : lq2.f(e, f26, -1);
                                    if (f19 > f27) {
                                        float interpolation = i83.g.getInterpolation(f20);
                                        float f54 = f29;
                                        f21 = U14;
                                        float U15 = cm.U1(1.0f, f54, interpolation);
                                        float f55 = 1.0f - interpolation;
                                        l = f55 * f55;
                                        f22 = f27;
                                        max = U15;
                                    } else {
                                        f21 = U14;
                                        float f56 = 1.0f - f20;
                                        float f57 = f56 - 1.0f;
                                        f22 = f27;
                                        max = Math.max(f22, (1.4f * f57 * f57) + (2.4f * f57 * f57 * f57) + 1.0f);
                                        l = Utilities.l(f56 * 2.5f);
                                    }
                                    if (l > f22 && max > f22) {
                                        float max4 = Math.max(min4, max * f21);
                                        int p12 = j6c.p1(l * l4, f53);
                                        Paint paint6 = this.m0;
                                        paint6.setColor(p12);
                                        float f58 = max4 / 2.0f;
                                        rectF4.set(x, centerY3 - f58, x + min4, f58 + centerY3);
                                        float f59 = min4 / 2.0f;
                                        canvas.drawRoundRect(rectF4, f59, f59, paint6);
                                    }
                                }
                                i3 = i13 + 1;
                                z = z3;
                                f7 = f45;
                                f8 = f49;
                                z2 = z6;
                                f31 = 2.0f;
                                f27 = 0.0f;
                                f29 = 0.55f;
                            }
                        }
                        i13 = i3;
                        z6 = z5;
                        if (f20 >= 1.0f) {
                        }
                        i3 = i13 + 1;
                        z = z3;
                        f7 = f45;
                        f8 = f49;
                        z2 = z6;
                        f31 = 2.0f;
                        f27 = 0.0f;
                        f29 = 0.55f;
                    }
                    canvas.restore();
                    float f60 = f5 / 1000.0f;
                    boolean z9 = z2;
                    pow = (float) Math.pow(0.2d, f60);
                    float M9 = cm.M(70.0f);
                    float M10 = cm.M(9.0f);
                    float M11 = f30 - cm.M(1.2f);
                    float M12 = cm.M(1.7f);
                    i4 = 0;
                    while (true) {
                        iArr = this.M0;
                        f9 = pow;
                        if (i4 >= 6) {
                            break;
                        }
                        iArr[i4] = 0;
                        i4++;
                        pow = f9;
                    }
                    Paint.Cap cap = Paint.Cap.ROUND;
                    Paint paint7 = this.O0;
                    paint7.setStrokeCap(cap);
                    i5 = 0;
                    while (i5 < max3) {
                        float f61 = this.R0[i5];
                        if (f61 <= 0.0f) {
                            i10 = i5;
                            paint2 = paint7;
                            f16 = M9;
                            i11 = max3;
                            f17 = M5;
                        } else {
                            paint2 = paint7;
                            float f62 = i5;
                            float f63 = (f62 + f3) / f38;
                            i10 = i5;
                            boolean z10 = f63 >= this.s && f63 <= this.w;
                            float U16 = cm.U1(M5, M6, this.Q0[i10]);
                            float f64 = (f39 / 2.0f) + (f62 * f39) + this.G0;
                            float l5 = Utilities.l((f63 < (this.s + this.w) / 2.0f ? f33 - f64 : f64 - f2) / cm.M(52.0f));
                            f16 = M9;
                            float f65 = 1.0f - (l5 * 0.35f);
                            i11 = max3;
                            int max5 = Math.max(3, Math.min(18, Math.round((this.Q0[i10] * 13.0f * f65) + 5.0f)));
                            float interpolation2 = (z10 ? i83.j : i83.g).getInterpolation(f61);
                            boolean z11 = f61 >= 1.0f;
                            f17 = M5;
                            int i20 = 0;
                            while (i20 < max5) {
                                int i21 = ((i10 * 18) + i20) * 10;
                                int i22 = max5;
                                float[] fArr4 = this.J0;
                                int i23 = i21 + 4;
                                float f66 = fArr4[i23] + f60;
                                fArr4[i23] = f66;
                                int i24 = i21 + 5;
                                if (f66 >= fArr4[i24]) {
                                    int i25 = i21 + 6;
                                    boolean isNaN = Float.isNaN(fArr4[i25]);
                                    fArr2 = fArr4;
                                    i12 = i20;
                                    z4 = z11;
                                    fArr2[i25] = cyb.A(l5, cm.M(10.0f), min4 + cm.M(1.0f), h() - f3);
                                    int i26 = i21 + 7;
                                    fArr2[i26] = cyb.A(l5, 0.6f, 1.0f, (h() - f3) * U16);
                                    if (isNaN) {
                                        fArr2[i21] = (h() - f3) * min4;
                                        fArr2[i21 + 1] = fArr2[i21 + 9] * U16;
                                        f18 = l5;
                                    } else {
                                        fArr2[i21] = ((h() - f3) * cm.M(2.0f)) + fArr2[i25];
                                        f18 = l5;
                                        fArr2[i21 + 1] = ((h() - f3) * cm.M(2.0f)) + fArr2[i26];
                                    }
                                    fArr2[i21 + 2] = (h() - f3) * cm.M(6.0f);
                                    fArr2[i21 + 3] = (h() - f3) * cm.M(6.0f);
                                    fArr2[i24] = (h() * 1.3f) + 0.7f;
                                    fArr2[i23] = isNaN ? h() * fArr2[i24] * f3 : 0.0f;
                                    fArr2[i21 + 8] = ((h() * 0.45f) + 0.2f) * f65;
                                } else {
                                    f18 = l5;
                                    fArr2 = fArr4;
                                    i12 = i20;
                                    z4 = z11;
                                }
                                int i27 = i21 + 2;
                                fArr2[i27] = ((((fArr2[i21 + 6] - fArr2[i21]) * 3.2f) + ((h() - f3) * f16)) * f60) + fArr2[i27];
                                int i28 = i21 + 3;
                                int i29 = i21 + 1;
                                fArr2[i28] = ((((fArr2[i21 + 7] - fArr2[i29]) * 3.2f) + ((h() - f3) * f16)) * f60) + fArr2[i28];
                                float f67 = -M10;
                                fArr2[i27] = Utilities.i(fArr2[i27] * f9, M10, f67);
                                fArr2[i28] = Utilities.i(fArr2[i28] * f9, M10, f67);
                                fArr2[i21] = (fArr2[i27] * f60) + fArr2[i21];
                                fArr2[i29] = Utilities.i((fArr2[i28] * f60) + fArr2[i29], M11, -M11);
                                float f68 = M6;
                                float sin2 = fArr2[i21 + 8] * ((float) Math.sin(Utilities.l(fArr2[i23] / fArr2[i24]) * 3.141592653589793d));
                                float U17 = cm.U1(f64, fArr2[i21] + f64, interpolation2);
                                float U18 = cm.U1((fArr2[i21 + 9] * U16) + centerY3, fArr2[i29] + centerY3, interpolation2);
                                if (z4) {
                                    float f69 = sin2 * l4;
                                    if (f69 >= 0.02f) {
                                        int min5 = Math.min(5, (int) ((f69 * 6.0f) / 0.6f));
                                        int i30 = iArr[min5];
                                        float[] fArr5 = fArr3[min5];
                                        fArr5[i30] = U17;
                                        fArr5[i30 + 1] = U18;
                                        iArr[min5] = i30 + 2;
                                    }
                                }
                                i20 = i12 + 1;
                                M6 = f68;
                                max5 = i22;
                                l5 = f18;
                                z11 = z4;
                            }
                        }
                        i5 = i10 + 1;
                        M6 = M6;
                        paint7 = paint2;
                        M9 = f16;
                        M5 = f17;
                        max3 = i11;
                    }
                    Paint paint8 = paint7;
                    canvas.save();
                    RectF rectF6 = rectF2;
                    canvas.clipRect(rectF6);
                    if (Build.VERSION.SDK_INT >= 26) {
                        canvas.clipOutRect(f33 + cm.M(2.0f), rectF6.top, f2 - cm.M(2.0f), rectF6.bottom);
                        canvas2 = canvas;
                        f10 = M12;
                        f11 = l4;
                        f12 = f33;
                        f13 = f44;
                        paint = paint8;
                    } else {
                        canvas2 = canvas;
                        f10 = M12;
                        f11 = l4;
                        f12 = f33;
                        f13 = f44;
                        paint = paint8;
                        canvas2.clipRect(f33 + cm.M(2.0f), rectF6.top, f2 - cm.M(2.0f), rectF6.bottom, Region.Op.DIFFERENCE);
                    }
                    boolean f70 = f();
                    i6 = 0;
                    while (i6 < 6) {
                        if (iArr[i6] != 0) {
                            float f71 = ((i6 + f3) / 6.0f) * 0.6f;
                            if (f70) {
                                int[] l6 = edb.l(u0, z8);
                                paint.setColor(j6c.p1(Math.min(1.0f, f71 * 1.6f), l6[i6 % l6.length]));
                                paint.setStrokeWidth(f10 * 0.8f);
                            } else {
                                int[] l7 = edb.l(u0, false);
                                paint.setColor(j6c.p1(Math.min(1.0f, f71 * 1.6f), i6 >= 4 ? l7[6] : (i6 & 1) == 0 ? l7[1] : l7[3]));
                                paint.setStrokeWidth(Math.max(1.0f, cm.M(1.0f)));
                            }
                            canvas2.drawPoints(fArr3[i6], 0, iArr[i6], paint);
                        }
                        i6++;
                        z8 = true;
                    }
                    canvas2.restore();
                    canvas2.save();
                    i7 = Build.VERSION.SDK_INT;
                    float f72 = rectF6.top;
                    if (i7 >= 26) {
                        canvas2.clipOutRect(f12, f72 - cm.M(40.0f), f2, rectF6.bottom + cm.M(40.0f));
                        c = 4;
                    } else {
                        c = 4;
                        canvas2.clipRect(f12, f72 - cm.M(40.0f), f2, cm.M(40.0f) + rectF6.bottom, Region.Op.DIFFERENCE);
                    }
                    if (edbVar.b(canvas2, f11)) {
                        z9 = true;
                    }
                    canvas2.restore();
                    i8 = 2;
                    i9 = 0;
                    while (i9 < i8) {
                        float f73 = i9 == 0 ? f12 : M4;
                        float f74 = f73 + M;
                        int i31 = 0;
                        while (true) {
                            fArr = this.A0;
                            if (i31 >= 8) {
                                break;
                            }
                            fArr[i31] = 0.0f;
                            i31++;
                        }
                        if (i9 == 0) {
                            fArr[7] = f4;
                            fArr[6] = f4;
                            fArr[1] = f4;
                            fArr[0] = f4;
                        } else {
                            fArr[5] = f4;
                            fArr[c] = f4;
                            fArr[3] = f4;
                            fArr[2] = f4;
                        }
                        this.w0.rewind();
                        rectF4.set(f73, rectF6.top, f74, rectF6.bottom);
                        this.w0.addRoundRect(rectF4, fArr, Path.Direction.CW);
                        int i32 = i2;
                        Paint paint9 = paint5;
                        paint9.setColor(j6c.p1(f11, i32));
                        canvas2.drawPath(this.w0, paint9);
                        boolean z12 = this.s0 && this.g1 == i9;
                        float M13 = cm.M(10.0f);
                        if (z12) {
                            f14 = f37;
                            f15 = cm.U1(1.0f, 1.2f, f14);
                        } else {
                            f14 = f37;
                            f15 = 1.0f;
                        }
                        paint9.setColor(j6c.p1(f11 * 0.8f, -1));
                        float f75 = (f73 + f74) / 2.0f;
                        float f76 = (M13 * f15) / 2.0f;
                        rectF4.set(f75 - cm.M(0.8f), centerY3 - f76, f75 + cm.M(0.8f), f76 + centerY3);
                        canvas2.drawRoundRect(rectF4, cm.M(1.0f), cm.M(1.0f), paint9);
                        i9++;
                        i2 = i32;
                        f37 = f14;
                        paint5 = paint9;
                        i8 = 2;
                        c = 4;
                    }
                    Paint paint10 = paint5;
                    int i33 = i2;
                    d = this.B0.d(f41 >= ((float) (cm.M(6.0f) + cm.M(24.0f))));
                    if (d <= 0.01f) {
                        ul9 ul9Var = this.h0;
                        if (ul9Var != null && (hnVar.c > 0.0f || this.s0)) {
                            ChatActivityEnterView chatActivityEnterView2 = ((lz1) ul9Var).a;
                            l lVar = chatActivityEnterView2.G2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView2.invalidate();
                        }
                        if (z9 || z3) {
                            postInvalidateOnAnimation();
                            return;
                        } else {
                            this.U0 = 0L;
                            return;
                        }
                    }
                    hn hnVar3 = hnVar;
                    float f77 = f11 * d;
                    float U19 = cm.U1(f3, 1.0f, d) * (1.0f - (0.06f * d2));
                    canvas2.save();
                    canvas2.scale(U19, U19, rectF5.centerX(), rectF5.centerY());
                    paint10.setColor(j6c.p1(f77, i33));
                    float f78 = f13;
                    canvas2.drawRoundRect(rectF5, f78, f78, paint10);
                    int M14 = cm.M(12.0f);
                    canvas2.save();
                    float f79 = M14 / 2.0f;
                    canvas2.translate(cm.U1(rectF5.centerX() - f79, rectF5.left + cm.M(7.0f), d4), centerY3);
                    zu8 zu8Var = this.f;
                    zu8Var.a.setColor(-1);
                    zu8Var.setBounds(0, (-M14) / 2, M14, M14 / 2);
                    float f80 = f77 * 255.0f;
                    int i34 = (int) f80;
                    zu8Var.g = i34;
                    if (zu8Var.d > 0.0f || g()) {
                        zu8Var.draw(canvas2);
                    } else {
                        Path path = this.y0;
                        Paint paint11 = this.z0;
                        if (path == null) {
                            this.y0 = new Path();
                            float O = cm.O(9.6f);
                            float O2 = cm.O(11.0f);
                            float O3 = cm.O(1.0f) + (f79 - (O / 2.0f));
                            this.y0.moveTo(O3, (-O2) / 2.0f);
                            this.y0.lineTo(O + O3, 0.0f);
                            this.y0.lineTo(O3, O2 / 2.0f);
                            this.y0.close();
                            paint11.setPathEffect(new CornerPathEffect(cm.O(1.6f)));
                        }
                        paint11.setColor(-1);
                        paint11.setAlpha(i34);
                        canvas2.drawPath(this.y0, paint11);
                    }
                    canvas2.restore();
                    if (d4 > 0.0f) {
                        joVar.u(-1);
                        joVar.C = (int) (f80 * d4);
                        canvas2.save();
                        canvas2.translate(rectF5.left + cm.M(24.0f), centerY3 - cm.M(1.0f));
                        joVar.setBounds(-1, -1, 1, 1);
                        joVar.draw(canvas2);
                        canvas2.restore();
                    }
                    canvas2.restore();
                    ul9 ul9Var2 = this.h0;
                    if (ul9Var2 != null && (hnVar3.c > 0.0f || this.s0)) {
                        ChatActivityEnterView chatActivityEnterView3 = ((lz1) ul9Var2).a;
                        l lVar2 = chatActivityEnterView3.G2;
                        if (lVar2 != null) {
                            lVar2.invalidate();
                        }
                        chatActivityEnterView3.invalidate();
                    }
                    if (z9 || z3) {
                        postInvalidateOnAnimation();
                        return;
                    } else {
                        this.U0 = 0L;
                        return;
                    }
                }
                f6 = this.f0;
                rectF2 = rectF3;
                i2 = argb;
                float f402 = f6;
                float e2 = this.r0.e(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
                jo joVar2 = this.h;
                float M72 = cm.M(33.0f) + joVar2.c();
                float f412 = M4 - M3;
                float d42 = this.C0.d(M72 <= f412 - ((float) cm.M(8.0f)));
                float U122 = cm.U1(cm.M(24.0f), M72, d42);
                float M82 = cm.M(22.0f);
                float f422 = this.t0;
                float f432 = U122 / 2.0f;
                float f442 = M82 / 2.0f;
                RectF rectF52 = this.I0;
                rectF52.set(f422 - f432, centerY3 - f442, f422 + f432, centerY3 + f442);
                canvas.save();
                f7 = f5 / 250.0f;
                f8 = f5 / 300.0f;
                i3 = 0;
                z = false;
                z2 = false;
                while (true) {
                    z3 = z;
                    edbVar = this.K0;
                    if (i3 >= max3) {
                    }
                    i3 = i13 + 1;
                    z = z3;
                    f7 = f45;
                    f8 = f49;
                    z2 = z6;
                    f31 = 2.0f;
                    f27 = 0.0f;
                    f29 = 0.55f;
                }
                canvas.restore();
                float f602 = f5 / 1000.0f;
                boolean z92 = z2;
                pow = (float) Math.pow(0.2d, f602);
                float M92 = cm.M(70.0f);
                float M102 = cm.M(9.0f);
                float M112 = f30 - cm.M(1.2f);
                float M122 = cm.M(1.7f);
                i4 = 0;
                while (true) {
                    iArr = this.M0;
                    f9 = pow;
                    if (i4 >= 6) {
                    }
                    iArr[i4] = 0;
                    i4++;
                    pow = f9;
                }
                Paint.Cap cap2 = Paint.Cap.ROUND;
                Paint paint72 = this.O0;
                paint72.setStrokeCap(cap2);
                i5 = 0;
                while (i5 < max3) {
                }
                Paint paint82 = paint72;
                canvas.save();
                RectF rectF62 = rectF2;
                canvas.clipRect(rectF62);
                if (Build.VERSION.SDK_INT >= 26) {
                }
                boolean f702 = f();
                i6 = 0;
                while (i6 < 6) {
                }
                canvas2.restore();
                canvas2.save();
                i7 = Build.VERSION.SDK_INT;
                float f722 = rectF62.top;
                if (i7 >= 26) {
                }
                if (edbVar.b(canvas2, f11)) {
                }
                canvas2.restore();
                i8 = 2;
                i9 = 0;
                while (i9 < i8) {
                }
                Paint paint102 = paint5;
                int i332 = i2;
                d = this.B0.d(f412 >= ((float) (cm.M(6.0f) + cm.M(24.0f))));
                if (d <= 0.01f) {
                }
            }
        } else {
            f3 = 0.5f;
        }
        if (this.Q0.length < max3) {
            float[] fArr6 = new float[max3];
            float[] fArr7 = this.R0;
            f4 = U1;
            System.arraycopy(fArr7, 0, fArr6, 0, Math.min(fArr7.length, max3));
            this.R0 = fArr6;
            this.Q0 = new float[max3];
            this.J0 = new float[max3 * v18.J2];
            for (int i35 = 0; i35 < 6; i35++) {
                fArr3[i35] = new float[max3 * 36];
            }
            for (int i36 = 0; i36 < max3; i36++) {
                d(i36);
            }
        } else {
            f4 = U1;
        }
        byte[] bArr = this.P;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            b = Byte.MIN_VALUE;
            b2 = Byte.MAX_VALUE;
            int i37 = 0;
            while (true) {
                f5 = min;
                if (i37 >= length) {
                    break;
                }
                byte b4 = bArr[i37];
                b2 = (byte) Math.min((int) b2, (int) b4);
                b = (byte) Math.max((int) b, (int) b4);
                i37++;
                min = f5;
            }
        } else {
            f5 = min;
            b = 1;
            b2 = 0;
        }
        int i38 = 0;
        while (i38 < max3) {
            float f81 = (i38 + f3) / max3;
            byte[] bArr2 = this.P;
            byte b5 = b2;
            if (bArr2 == null || bArr2.length == 0) {
                i = i38;
                b3 = 0;
            } else {
                i = i38;
                b3 = bArr2[Math.min(bArr2.length - 1, (int) (bArr2.length * f81))];
            }
            float[] fArr8 = this.Q0;
            Typeface typeface = cm.a;
            fArr8[i] = Utilities.l((b3 - b5) / (b - b5));
            if (this.S0 != max3) {
                this.R0[i] = (f81 < this.s || f81 > this.w) ? 1.0f : 0.0f;
            }
            i38 = i + 1;
            b2 = b5;
        }
        this.S0 = max3;
        this.T0 = this.P;
        float f382 = max3;
        float f392 = max2 / f382;
        float min42 = Math.min(cm.M(2.0f), f392 * f3);
        float M52 = cm.M(2.0f);
        float M62 = cm.M(13.0f);
        if (this.d0) {
        }
        rectF2 = rectF3;
        i2 = argb;
        float f4022 = f6;
        float e22 = this.r0.e(false, (!g() || this.x || this.d0) ? 1.0f : 0.0f);
        jo joVar22 = this.h;
        float M722 = cm.M(33.0f) + joVar22.c();
        float f4122 = M4 - M3;
        float d422 = this.C0.d(M722 <= f4122 - ((float) cm.M(8.0f)));
        float U1222 = cm.U1(cm.M(24.0f), M722, d422);
        float M822 = cm.M(22.0f);
        float f4222 = this.t0;
        float f4322 = U1222 / 2.0f;
        float f4422 = M822 / 2.0f;
        RectF rectF522 = this.I0;
        rectF522.set(f4222 - f4322, centerY3 - f4422, f4222 + f4322, centerY3 + f4422);
        canvas.save();
        f7 = f5 / 250.0f;
        f8 = f5 / 300.0f;
        i3 = 0;
        z = false;
        z2 = false;
        while (true) {
            z3 = z;
            edbVar = this.K0;
            if (i3 >= max3) {
            }
            i3 = i13 + 1;
            z = z3;
            f7 = f45;
            f8 = f49;
            z2 = z6;
            f31 = 2.0f;
            f27 = 0.0f;
            f29 = 0.55f;
        }
        canvas.restore();
        float f6022 = f5 / 1000.0f;
        boolean z922 = z2;
        pow = (float) Math.pow(0.2d, f6022);
        float M922 = cm.M(70.0f);
        float M1022 = cm.M(9.0f);
        float M1122 = f30 - cm.M(1.2f);
        float M1222 = cm.M(1.7f);
        i4 = 0;
        while (true) {
            iArr = this.M0;
            f9 = pow;
            if (i4 >= 6) {
            }
            iArr[i4] = 0;
            i4++;
            pow = f9;
        }
        Paint.Cap cap22 = Paint.Cap.ROUND;
        Paint paint722 = this.O0;
        paint722.setStrokeCap(cap22);
        i5 = 0;
        while (i5 < max3) {
        }
        Paint paint822 = paint722;
        canvas.save();
        RectF rectF622 = rectF2;
        canvas.clipRect(rectF622);
        if (Build.VERSION.SDK_INT >= 26) {
        }
        boolean f7022 = f();
        i6 = 0;
        while (i6 < 6) {
        }
        canvas2.restore();
        canvas2.save();
        i7 = Build.VERSION.SDK_INT;
        float f7222 = rectF622.top;
        if (i7 >= 26) {
        }
        if (edbVar.b(canvas2, f11)) {
        }
        canvas2.restore();
        i8 = 2;
        i9 = 0;
        while (i9 < i8) {
        }
        Paint paint1022 = paint5;
        int i3322 = i2;
        d = this.B0.d(f4122 >= ((float) (cm.M(6.0f) + cm.M(24.0f))));
        if (d <= 0.01f) {
        }
    }

    public final void d(int i) {
        for (int i2 = 0; i2 < 18; i2++) {
            int i3 = ((18 * i) + i2) * 10;
            this.J0[i3 + 9] = h() - 0.5f;
            float[] fArr = this.J0;
            fArr[i3 + 5] = 0.0f;
            fArr[i3 + 4] = 1.0f;
            fArr[i3 + 6] = Float.NaN;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = this.g0;
        if (z && !this.V) {
            float f = this.U;
            if (f >= 0.0f) {
                a(canvas, this.T, f);
                return;
            }
        }
        if (this.V) {
            if (!z) {
                a(canvas, this.H, 1.0f);
                return;
            }
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.i0;
            rectF.set(0.0f, 0.0f, width, height);
            a(canvas, rectF, 1.0f);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b0d b0dVar;
        if (!this.g0) {
            boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF = this.M;
            boolean z = !contains && rectF.contains(motionEvent.getX(), motionEvent.getY());
            RectF rectF2 = this.N;
            boolean z2 = !contains && rectF2.contains(motionEvent.getX(), motionEvent.getY());
            boolean z3 = (contains || z || z2 || motionEvent.getX() <= rectF.right || motionEvent.getX() >= rectF2.left) ? false : true;
            if (motionEvent.getAction() == 0) {
                this.c0 = contains;
                this.a0 = z;
                this.b0 = z2;
                if (z || z2) {
                    this.e0 = g();
                    setPlaying(false);
                }
                this.d0 = z3;
                if (z3) {
                    this.e0 = g();
                    this.f0 = this.n != null ? r0.S() / this.n.U() : 1.0f;
                    setPlaying(false);
                }
                if (getParent() != null && (this.c0 || this.a0 || this.b0 || this.d0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else if (motionEvent.getAction() == 2) {
                boolean z4 = this.a0;
                RectF rectF3 = this.H;
                if (z4) {
                    this.s = Utilities.i(cm.A1(motionEvent.getX(), rectF3.left + cm.M(11.33f), rectF3.right - cm.M(11.33f)), Utilities.l(this.w - Math.max(1.0f / this.r, cm.M(30.0f) / (rectF3.width() - cm.M(22.66f)))), 0.0f);
                    invalidate();
                } else if (this.b0) {
                    this.w = Utilities.i(cm.A1(motionEvent.getX(), rectF3.left + cm.M(11.33f), rectF3.right - cm.M(11.33f)), 1.0f, Utilities.l(Math.max(1.0f / this.r, cm.M(30.0f) / (rectF3.width() - cm.M(22.66f))) + this.s));
                    invalidate();
                } else if (this.d0) {
                    b0d b0dVar2 = this.n;
                    if (b0dVar2 != null) {
                        float i = Utilities.i(cm.A1(motionEvent.getX(), rectF3.left + cm.M(11.33f), rectF3.right - cm.M(11.33f)), this.w, this.s);
                        this.f0 = i;
                        b0dVar2.p0((long) (i * this.n.U()), false);
                    }
                    invalidate();
                }
                this.h.t(cm.h0(Math.round(Math.max(1.0f, (this.w - this.s) * this.r)), false, false), false, true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c0) {
                    setPlaying(!g());
                } else if (this.a0 && this.x) {
                    b0d b0dVar3 = this.n;
                    if (b0dVar3 != null) {
                        b0dVar3.p0((long) (this.s * b0dVar3.U()), false);
                    }
                    setPlaying(true);
                } else if (this.b0 && this.x) {
                    b0d b0dVar4 = this.n;
                    if (b0dVar4 != null) {
                        b0dVar4.p0(Math.max((long) (this.s * b0dVar4.U()), ((long) (this.w * this.n.U())) - 1500), false);
                    }
                    setPlaying(true);
                } else if (this.d0 && !g()) {
                    setPlaying(true);
                }
                this.c0 = false;
                this.a0 = false;
                this.b0 = false;
                this.d0 = false;
            }
            return this.c0 || this.a0 || this.b0 || this.d0 || super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.V0 != null || this.Z0) {
            if (actionMasked != 0) {
                return this.e1;
            }
        } else if (actionMasked == 0) {
            RectF rectF4 = this.j0;
            if (y >= rectF4.top - cm.M(10.0f) && y <= rectF4.bottom + cm.M(10.0f) && x >= rectF4.left - cm.M(8.0f) && x <= rectF4.right + cm.M(8.0f)) {
                this.d1 = x;
                this.f1 = false;
                this.g1 = -1;
                float M = cm.M(10.0f) / 2.0f;
                float f = this.E0 - M;
                float f2 = this.F0 + M;
                float abs = Math.abs(x - f);
                float abs2 = Math.abs(x - f2);
                if (Math.min(abs, abs2) >= cm.M(22.0f) || this.I0.contains(x, y)) {
                    this.c0 = true;
                } else {
                    int i2 = abs <= abs2 ? 0 : 1;
                    this.g1 = i2;
                    this.h1 = x - (i2 == 0 ? this.E0 : this.F0);
                    this.s0 = true;
                    this.i1 = g();
                    setPlaying(false);
                    ul9 ul9Var = this.h0;
                    if (ul9Var != null) {
                        ((lz1) ul9Var).a(true);
                    }
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                this.e1 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 2) {
            if (this.e1) {
                float max = Math.max(1.0f, this.H0 - this.G0);
                if (this.s0) {
                    float max2 = Math.max(1.0f / Math.max(1.0f, this.r), cm.M(40.0f) / max);
                    float f3 = x - this.h1;
                    if (this.g1 == 0) {
                        this.s = Utilities.i(((f3 + cm.M(4.0f)) - this.G0) / max, this.w - max2, 0.0f);
                    } else {
                        this.w = Utilities.i(((f3 - cm.M(4.0f)) - this.G0) / max, 1.0f, this.s + max2);
                    }
                    i(true);
                    invalidate();
                    return true;
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                if (!this.f1 && Math.abs(x - this.d1) > scaledTouchSlop) {
                    this.c0 = false;
                    this.f1 = true;
                    this.d0 = true;
                    this.e0 = g();
                    b0d b0dVar5 = this.n;
                    if (b0dVar5 != null) {
                        b0dVar5.t0(false);
                    }
                }
                if (this.f1) {
                    this.f0 = Utilities.i((x - this.G0) / max, this.w, this.s);
                    b0d b0dVar6 = this.n;
                    if (b0dVar6 != null && b0dVar6.U() > 0) {
                        this.n.p0((long) (this.f0 * r13.U()), false);
                    }
                    this.x = true;
                    invalidate();
                    return true;
                }
            }
        } else {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.e1;
            }
            if (this.e1) {
                if (this.s0) {
                    this.s0 = false;
                    b0d b0dVar7 = this.n;
                    if (b0dVar7 != null && b0dVar7.U() > 0) {
                        this.n.p0((long) (this.s * r13.U()), false);
                    }
                    if (this.i1) {
                        setPlaying(true);
                    }
                    ul9 ul9Var2 = this.h0;
                    if (ul9Var2 != null) {
                        ((lz1) ul9Var2).a(false);
                    }
                } else if (this.f1) {
                    this.d0 = false;
                    if (this.e0 && (b0dVar = this.n) != null) {
                        b0dVar.t0(true);
                        bb9 bb9Var = this.y;
                        cm.r(bb9Var);
                        cm.g3(bb9Var, 16L);
                    }
                } else if (actionMasked == 1) {
                    setPlaying(!g());
                }
                i(true);
                this.e1 = false;
                this.f1 = false;
                this.c0 = false;
                invalidate();
                return true;
            }
        }
    }

    public final boolean e(int i) {
        int u0 = j6c.u0(j6c.Je, this.a);
        return (Color.blue(i) + ((Color.green(i) * 6) + (Color.red(i) * 3))) / 10 > ((Color.blue(u0) + ((Color.green(u0) * 6) + (Color.red(u0) * 3))) / 10) + 40;
    }

    public final boolean f() {
        return cm.B(j6c.u0(j6c.X5, this.a)) < 0.5f;
    }

    public final boolean g() {
        b0d b0dVar = this.n;
        return b0dVar != null && b0dVar.c0();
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
        b0d b0dVar = this.n;
        if (b0dVar == null) {
            return 0L;
        }
        return b0dVar.U();
    }

    public double getNewDuration() {
        return ((this.w - this.s) * getDuration()) / 1000.0d;
    }

    public String getTrimBubbleText() {
        return cm.h0((int) Math.floor(this.s * r0), false, false) + " - " + cm.h0(Math.round(this.r * this.w), false, false);
    }

    public float getTrimHandleX() {
        float M = cm.M(10.0f);
        if (this.g1 != 1) {
            return this.E0 - (M / 2.0f);
        }
        return (M / 2.0f) + this.F0;
    }

    public float getTrimProgress() {
        return this.p0.c;
    }

    public float getTrimWindowCenterX() {
        return this.t0;
    }

    public float getTrimWindowTop() {
        return this.u0;
    }

    public final float h() {
        int i = this.P0;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        this.P0 = i3 ^ (i3 << 5);
        return (r0 >>> 8) / 1.6777216E7f;
    }

    public final void i(boolean z) {
        int round;
        if (this.g0) {
            if (this.n == null || (!g() && (!this.x || this.f == null || this.n.S() <= (this.s * this.n.U()) + 30.0f || this.n.S() >= (this.w * this.n.U()) - 60.0f))) {
                round = Math.round(Math.max(1.0f, (this.w - this.s) * this.r));
            } else {
                round = (int) Math.floor(Math.max(0.0f, this.n.S() - (this.s * this.n.U())) / 1000.0f);
            }
            boolean z2 = false;
            String h0 = cm.h0(round, false, false);
            if (z && !on6.a0) {
                z2 = true;
            }
            this.h.t(h0, z2, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = cm.M(32.0f);
        this.H.set(0.0f, (getHeight() - M) / 2.0f, getWidth(), (getHeight() + M) / 2.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = cm.M(32.0f);
        this.H.set(0.0f, (getMeasuredHeight() - M) / 2.0f, getMeasuredWidth(), (getMeasuredHeight() + M) / 2.0f);
    }

    public void setAllowDraw(boolean z) {
        this.U = -1.0f;
        if (this.V != z) {
            this.V = z;
            invalidate();
        }
    }

    public void setNewContentAlpha(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidate();
        }
    }

    public void setNewStyle(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        if (z) {
            float M = cm.M(14.0f);
            jo joVar = this.h;
            joVar.w(M);
            joVar.x(cm.o());
            joVar.n(0.35f, 260L, i83.h);
            this.f.h = 260.0f;
        }
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.n0;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.M(2.0f));
        Paint paint2 = this.o0;
        paint2.setStyle(style);
        paint2.setStrokeWidth(cm.M(1.5f));
        paint2.setColor(-1);
        invalidate();
    }

    public void setNewStyleDelegate(ul9 ul9Var) {
        this.h0 = ul9Var;
    }

    public void setPlaying(boolean z) {
        if (this.W) {
            z = false;
        }
        if (this.n != null) {
            float S = r0.S() / this.n.U();
            if (S < this.s || S > this.w || (this.g0 && z && this.n.S() >= ((long) (this.w * this.n.U())) - 60)) {
                this.n.p0((long) (this.s * r0.U()), false);
            }
            this.n.t0(z);
        }
        this.f.a(z, true);
        if (this.g0) {
            if (z) {
                this.x = true;
            }
            i(true);
        }
        bb9 bb9Var = this.y;
        cm.r(bb9Var);
        if (z) {
            cm.g3(bb9Var, 16L);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.h == drawable || this.f == drawable || super.verifyDrawable(drawable);
    }
}
