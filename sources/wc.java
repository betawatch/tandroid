// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import java.util.Random;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_setEffort;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wc extends View {
    public static final int[] r0 = {-9648385, -13660938, -8758017};
    public static final int[] s0 = {-6650113, -11127568, -9815041};
    public static final k93 t0 = new k93(0.23d, 1.0d, 0.32d, 1.0d);
    public static final k93 u0 = new k93(0.4d, 0.0d, 0.2d, 1.0d);
    public static final k93 v0 = new k93(0.42d, 0.0d, 0.58d, 1.0d);
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public int L;
    public final int M;
    public final float[] N;
    public final float[] O;
    public final float[] P;
    public final float[] Q;
    public final float[] R;
    public final long S;
    public long T;
    public float U;
    public float V;
    public float W;
    public final z6c a;
    public float a0;
    public final byte b;
    public float b0;
    public final int c;
    public float c0;
    public sc d;
    public final Paint d0;
    public float e;
    public final Paint e0;
    public float f;
    public final Paint f0;
    public final RectF g0;
    public float h;
    private final Path h0;
    private final Path i0;
    public final PathMeasure j0;
    public final float[] k0;
    public vc l0;
    public LinearGradient m0;
    public float n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r;
    public ValueAnimator s;
    public ValueAnimator w;
    public ValueAnimator x;
    public ValueAnimator y;

    public wc(Context context, z6c z6cVar) {
        super(context);
        this.c = cn.M(14.0f);
        this.N = new float[64];
        this.O = new float[64];
        this.P = new float[64];
        this.Q = new float[64];
        this.R = new float[64];
        this.S = System.nanoTime();
        this.a0 = -1.0f;
        this.d0 = new Paint(1);
        this.e0 = new Paint(1);
        Paint paint = new Paint(1);
        this.f0 = paint;
        this.g0 = new RectF();
        this.h0 = new Path();
        this.i0 = new Path();
        this.j0 = new PathMeasure();
        this.k0 = new float[2];
        this.b = (byte) 4;
        this.a = z6cVar;
        this.M = ViewConfiguration.get(context).getScaledTouchSlop();
        paint.setDither(true);
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(BlendMode.PLUS);
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        }
        Random random = new Random(27L);
        for (int i = 0; i < 64; i++) {
            this.N[i] = random.nextFloat();
            this.O[i] = (random.nextFloat() * 2.0f) - 1.0f;
            this.P[i] = random.nextFloat() + 0.5f;
            this.Q[i] = k09.f(random, 0.8f, 0.6f);
            this.R[i] = random.nextFloat() * 3.1415927f * 2.0f;
            random.nextFloat();
        }
    }

    public static int b(int i, int i2, float f, int i3) {
        float i4 = Utilities.i(f, 1.0f, 0.0f);
        return i4 < 0.5f ? g(i4 * 2.0f, i, i2) : g((i4 - 0.5f) * 2.0f, i2, i3);
    }

    public static int g(float f, int i, int i2) {
        return mr2.f(Utilities.i(f, 1.0f, 0.0f), i, i2);
    }

    private void setPos(float f) {
        this.e = f;
        boolean z = f > ((float) this.b) - 1.5f;
        if (z != this.r) {
            this.r = z;
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new rc(this, (byte) 3));
            this.y.setDuration(420L);
            this.y.setInterpolator(u0);
            this.y.start();
        }
        invalidate();
    }

    public final void a(int i) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.e;
        float f2 = i;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new rc(this, (byte) 1));
        this.s.setDuration(Math.max(180L, (long) (Math.abs(f2 - f) * 220.0f)));
        this.s.setInterpolator(t0);
        this.s.start();
    }

    public final void c(boolean z) {
        try {
            int i = Build.VERSION.SDK_INT;
            if (z) {
                performHapticFeedback(i >= 30 ? 16 : 0, 1);
            } else {
                performHapticFeedback(i >= 27 ? 9 : 3, 1);
            }
        } catch (Exception unused) {
        }
    }

    public final void d(boolean z) {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f, z ? 1.0f : 0.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new rc(this, (byte) 0));
        this.w.setDuration(z ? 220L : 300L);
        this.w.setInterpolator(z ? t0 : new OvershootInterpolator(1.3f));
        this.w.start();
    }

    public final float e(float f) {
        float M = cn.M(40.0f);
        float M2 = cn.M(3.0f);
        return (((((getWidth() - (this.c << 1)) - (M2 * 2.0f)) - M) * f) / (this.b - 1)) + (M / 2.0f) + M2;
    }

    public final /* synthetic */ void f(ValueAnimator valueAnimator) {
        setPos(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getStop() {
        return Math.round(this.e);
    }

    public final void h(int i) {
        float f = this.e;
        int i2 = this.b - 1;
        boolean z = i == i2 && f < ((float) i2) - 0.001f;
        a(i);
        if (z || i == i2) {
            c(true);
            this.V = 0.0f;
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new rc(this, (byte) 2));
            this.x.addListener(new g0(this, (byte) 7));
            this.x.setDuration(460L);
            this.x.start();
        } else {
            c(false);
        }
        sc scVar = this.d;
        if (scVar != null) {
            bd bdVar = (bd) ((l0) scVar).b;
            bdVar.b(i, true);
            fd fdVar = bdVar.w;
            String str = qc.i[i];
            qc qcVar = fdVar.y;
            if (TextUtils.equals(qcVar.b(), str)) {
                return;
            }
            TL_agent.settings settingsVar = qcVar.d;
            if (settingsVar != null) {
                settingsVar.effort = str;
                qcVar.i();
            }
            TLMethod_agent_setEffort tLMethod_agent_setEffort = new TLMethod_agent_setEffort();
            tLMethod_agent_setEffort.effort = str;
            ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_setEffort, new oc((byte) 0), new pc(qcVar, (byte) 4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0409 A[EDGE_INSN: B:162:0x0409->B:64:0x0409 BREAK  A[LOOP:0: B:38:0x0282->B:46:0x03f6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0543  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        float f3;
        int i6;
        float f4;
        float f5;
        int i7;
        byte b;
        int i8;
        int i9;
        int i10;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i11;
        float f11;
        float f12;
        float f13;
        int i12;
        int i13;
        int i14;
        byte b2;
        int i15;
        float f14;
        Canvas canvas2;
        float f15;
        float f16;
        float f17;
        Paint paint;
        float f18;
        int i16;
        int q1;
        RadialGradient radialGradient;
        float f19;
        float f20;
        int i17;
        float f21;
        float f22;
        PathMeasure pathMeasure;
        float f23;
        int i18;
        float f24;
        float f25;
        float f26;
        float[] fArr;
        float f27;
        int[] iArr;
        int i19;
        int i20;
        Paint paint2;
        float f28;
        float f29;
        float f30;
        int i21;
        float f31;
        float f32;
        RadialGradient radialGradient2;
        int i22;
        int i23;
        int q12;
        float f33;
        float f34;
        int i24;
        float f35;
        float f36;
        float f37;
        float f38;
        float f39;
        float A;
        float f40;
        Canvas canvas3;
        Canvas canvas4 = canvas;
        long nanoTime = System.nanoTime();
        float min = this.T == 0 ? 0.0f : Math.min(0.05f, (nanoTime - r4) / 1.0E9f);
        this.T = nanoTime;
        float f41 = (nanoTime - this.S) / 1.0E9f;
        int width = getWidth();
        int i25 = this.c;
        int i26 = i25 << 1;
        float f42 = width - i26;
        float height = getHeight() - i26;
        float f43 = height / 2.0f;
        canvas4.save();
        float f44 = i25;
        canvas4.translate(f44, f44);
        float O = cn.O(1.0f);
        float M = cn.M(40.0f);
        z6c z6cVar = this.a;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        int u02 = d7c.u0(d7c.y8, z6cVar);
        int u03 = d7c.u0(d7c.xi, z6cVar);
        float f45 = this.e;
        byte b3 = this.b;
        float f46 = 2.0f;
        float i27 = Utilities.i(f45 - (b3 - 2), 1.0f, 0.0f);
        float f47 = f45 / (b3 - 1);
        float f48 = this.n;
        int[] iArr2 = r0;
        int i28 = iArr2[0];
        int[] iArr3 = s0;
        float f49 = min;
        int g = g(f48, i28, iArr3[0]);
        int g2 = g(f48, iArr2[1], iArr3[1]);
        int g3 = g(f48, iArr2[2], iArr3[2]);
        RectF rectF = this.g0;
        if (f48 > 0.01f) {
            f2 = i27;
            Paint paint3 = this.e0;
            paint3.setColor(16777216);
            f = f47;
            i3 = g3;
            i2 = g2;
            i = g;
            paint3.setShadowLayer(12.0f * O, 0.0f, 0.0f, Color.argb((int) ((a ? 0.55f : 0.42f) * 255.0f * f48), v28.G1, 92, v28.d4));
            rectF.set(0.0f, 0.0f, f42, height);
            canvas4.drawRoundRect(rectF, f43, f43, paint3);
        } else {
            i = g;
            i2 = g2;
            f = f47;
            f2 = i27;
            i3 = g3;
        }
        Paint paint4 = this.d0;
        paint4.setShader(null);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(a ? d7c.q1(0.1f, g(0.45f, u02, u03)) : d7c.q1(0.07f, u02));
        rectF.set(0.0f, 0.0f, f42, height);
        canvas4.drawRoundRect(rectF, f43, f43, paint4);
        float e = e(f45);
        float f50 = this.a0;
        float e2 = f50 >= 0.0f ? (e(1.0f) - e(0.0f)) * Math.abs(f45 - f50) : 0.0f;
        this.a0 = f45;
        float min2 = (((this.H ? Math.min(10.0f * O, e2 * 0.9f) : 0.0f) - this.W) * (this.H ? 0.25f : 0.4f)) + this.W;
        this.W = min2;
        float f51 = this.f;
        float f52 = O * 8.0f;
        float i29 = yw2.i(f52, f51, M, min2);
        float f53 = O * 2.0f;
        float i30 = (Utilities.i(f51, 1.0f, 0.0f) * f53) + (22.0f * O);
        float f54 = (height - i30) / 2.0f;
        float f55 = i29 / 2.0f;
        float i31 = Utilities.i(e, (f42 - f54) - f55, f54 + f55);
        float f56 = f54 + i31 + f55;
        float max = Math.max(1.0f, f56);
        if (this.m0 == null || this.n0 != ((int) f42)) {
            i4 = i3;
            i5 = i;
            f3 = M;
        } else {
            i5 = i;
            if (this.o0 == i5) {
                f3 = M;
                i6 = i2;
                if (this.p0 == i6) {
                    i4 = i3;
                    if (this.q0 == i4) {
                        i8 = i6;
                        i9 = i5;
                        i10 = u02;
                        f4 = f52;
                        i7 = i4;
                        b = b3;
                        f5 = O;
                        f6 = max;
                        f7 = e;
                        paint4.setColor(-1);
                        paint4.setShader(this.m0);
                        rectF.set(0.0f, 0.0f, f56, height);
                        canvas4.drawRoundRect(rectF, f43, f43, paint4);
                        paint4.setShader(null);
                        float f57 = f;
                        f8 = f2;
                        this.U = ((((3.0f - (f8 * 2.0f)) * bxb.C(f5, 120.0f, f8, f8)) + (62.0f * f5 * ((float) Math.pow(f57, 1.5d))) + f4) * f49) + this.U;
                        this.h0.rewind();
                        this.h0.addRoundRect(rectF, f43, f43, Path.Direction.CW);
                        canvas4.save();
                        canvas4.clipPath(this.h0);
                        f9 = (f57 * 40.0f) + 8.0f;
                        f10 = (20.0f * f5) + f42;
                        i11 = 0;
                        while (true) {
                            f11 = 0.75f;
                            if (i11 >= 64) {
                                break;
                            }
                            float f58 = i11;
                            if (f58 >= f9 + 1.0f) {
                                break;
                            }
                            float f59 = this.N[i11] * f10;
                            float f60 = f9;
                            float f61 = this.U;
                            float f62 = this.Q[i11];
                            float f63 = (((f61 * f62) + f59) % f10) + ((-10.0f) * f5);
                            if (f63 > f56) {
                                f37 = f56;
                                f38 = f7;
                                f33 = f8;
                                f34 = f10;
                                i24 = i11;
                                f40 = f5;
                                f36 = height;
                                canvas3 = canvas4;
                            } else {
                                float[] fArr2 = this.O;
                                float f64 = ((f43 - (6.0f * f5)) * fArr2[i11]) + f43;
                                float f65 = f41 * 0.9f * f62;
                                f33 = f8;
                                float[] fArr3 = this.R;
                                f34 = f10;
                                float f66 = f46;
                                float y = y50.y((float) Math.sin(f65 + fArr3[i11]), f66, f5, f64);
                                float f67 = f3 / f66;
                                float f68 = f7 - f67;
                                i24 = i11;
                                float i32 = Utilities.i((f68 - f63) / f4, 1.0f, 0.0f);
                                float i33 = (((1.0f - i32) * f33) + i32) * Utilities.i(f63 / (14.0f * f5), 1.0f, 0.0f);
                                if (f33 > 0.01f) {
                                    float f69 = f5 * 40.0f;
                                    float f70 = f68 - f69;
                                    if (f63 > f70) {
                                        float min3 = Math.min(1.0f, (f63 - f70) / (f69 + f67));
                                        float f71 = fArr2[i24] >= 0.0f ? 1.0f : -1.0f;
                                        f39 = f58;
                                        f37 = f56;
                                        float V1 = cn.V1(f69 * 0.75f, f5 * 9.0f, min3);
                                        f35 = f5;
                                        double d = (f71 * min3 * 3.1415927f * 1.7f) + 3.1415927f;
                                        float y2 = y50.y((float) Math.cos(d), V1, 1.15f, f7);
                                        f36 = height;
                                        float y3 = y50.y((float) Math.sin(d), V1, 0.42f, f43);
                                        float f72 = f33 * min3 * min3;
                                        f38 = f7;
                                        float B = bxb.B(min3, 2.0f, 3.0f, f72);
                                        f63 = pl4.z(y2, f63, B, f63);
                                        y = pl4.z(y3, y, B, y);
                                        i33 = bxb.B(f72, min3, 1.0f, i33);
                                        A = bxb.A(f57, 0.2f, 0.45f, Math.min(1.0f, f60 - f39) * bxb.A((float) Math.sin((fArr3[i24] * 3.0f) + (f41 * 1.6f * r9[i24])), 0.4f, 0.6f, i33));
                                        if (A > 0.01f) {
                                            canvas3 = canvas;
                                            f40 = f35;
                                        } else {
                                            paint4.setColor(d7c.q1(Math.min(1.0f, A), -1));
                                            f40 = f35;
                                            canvas3 = canvas;
                                            canvas3.drawCircle(f63, y, bxb.A(this.P[i24], 0.3f, 0.35f, f40), paint4);
                                        }
                                    }
                                }
                                f35 = f5;
                                f36 = height;
                                f37 = f56;
                                f38 = f7;
                                f39 = f58;
                                A = bxb.A(f57, 0.2f, 0.45f, Math.min(1.0f, f60 - f39) * bxb.A((float) Math.sin((fArr3[i24] * 3.0f) + (f41 * 1.6f * r9[i24])), 0.4f, 0.6f, i33));
                                if (A > 0.01f) {
                                }
                            }
                            i11 = i24 + 1;
                            canvas4 = canvas3;
                            f5 = f40;
                            height = f36;
                            f9 = f60;
                            f8 = f33;
                            f10 = f34;
                            f56 = f37;
                            f7 = f38;
                            f46 = 2.0f;
                        }
                        f12 = f56;
                        float f73 = f7;
                        f13 = f8;
                        float f74 = f5;
                        float f75 = height;
                        Canvas canvas5 = canvas4;
                        if (f13 > 0.01f) {
                            float f76 = this.V + f49;
                            this.V = f76;
                            float f77 = (f76 % 2.6f) / 1.3f;
                            if (f77 < 1.0f) {
                                float g4 = bs1.g(f74, 80.0f, f6, v0.getInterpolation(f77), f74 * (-40.0f));
                                float f78 = g4 / f42;
                                i12 = i9;
                                int i34 = i8;
                                i14 = i7;
                                i13 = i34;
                                int q13 = d7c.q1(0.95f * f13 * ((float) Math.sin(f77 * 3.141592653589793d)), g(0.55f, b(i12, i34, f78, i14), -1));
                                float f79 = 1.4f * f74;
                                paint4.setStyle(Paint.Style.STROKE);
                                paint4.setStrokeWidth(f79);
                                paint4.setColor(-1);
                                float f80 = 36.0f * f74;
                                paint4.setShader(new LinearGradient(g4 - f80, 0.0f, g4 + f80, 0.0f, new int[]{0, q13, 0}, (float[]) null, Shader.TileMode.CLAMP));
                                float f81 = f79 / 2.0f;
                                rectF.set(f81, f81, f12 - f81, f75 - f81);
                                float f82 = f43 - f81;
                                canvas5.drawRoundRect(rectF, f82, f82, paint4);
                                paint4.setShader(null);
                                paint4.setStyle(Paint.Style.FILL);
                                canvas5.restore();
                                b2 = b;
                                i15 = 0;
                                while (i15 < b2) {
                                    float e3 = e(i15);
                                    if (Math.abs(e3 - f73) < (f3 / 2.0f) + f53) {
                                        i22 = i13;
                                        i23 = i10;
                                    } else {
                                        if (e3 < f73) {
                                            float f83 = e3 / f42;
                                            i22 = i13;
                                            float[] fArr4 = new float[3];
                                            mr2.j(b(i12, i22, f83, i14) | (-16777216), fArr4);
                                            fArr4[1] = Math.min(1.0f, (fArr4[1] * 1.25f) + 0.15f);
                                            fArr4[2] = 0.82f;
                                            q12 = mr2.a(fArr4);
                                            i23 = i10;
                                        } else {
                                            i22 = i13;
                                            i23 = i10;
                                            q12 = d7c.q1(a ? 0.35f : 0.25f, i23);
                                        }
                                        paint4.setColor(q12);
                                        canvas5.drawCircle(e3, f43, 2.5f * f74, paint4);
                                    }
                                    i15++;
                                    i10 = i23;
                                    i13 = i22;
                                }
                                int i35 = i13;
                                float f84 = (f75 - 0.0f) / 2.0f;
                                f14 = f84 * 2.0f;
                                if (f12 - 0.0f > f14) {
                                    this.i0.rewind();
                                    this.i0.moveTo(0.0f, f43);
                                    float f85 = f14 + 0.0f;
                                    rectF.set(0.0f, 0.0f, f85, f75);
                                    this.i0.arcTo(rectF, 180.0f, 90.0f, false);
                                    this.i0.lineTo(f12 - f84, 0.0f);
                                    float f86 = f12 - f14;
                                    float f87 = f12;
                                    rectF.set(f86, 0.0f, f87, f75);
                                    this.i0.arcTo(rectF, 270.0f, 180.0f, false);
                                    this.i0.lineTo(f84 + 0.0f, f75);
                                    rectF.set(0.0f, 0.0f, f85, f75);
                                    this.i0.arcTo(rectF, 90.0f, 90.0f, false);
                                    Path path = this.i0;
                                    PathMeasure pathMeasure2 = this.j0;
                                    pathMeasure2.setPath(path, false);
                                    float length = pathMeasure2.getLength();
                                    if (length > 0.0f) {
                                        this.b0 = ((((cn.V1(61.0f, 100.0f, f48) * f49) * f74) / length) + this.b0) % 1.0f;
                                        this.c0 = this.c0 + f49;
                                        float f88 = 0.5f;
                                        float sin = (((float) Math.sin(((r1 * 2.0f) * 3.141592653589793d) / 2.4000000953674316d)) * 0.03f) + 0.5f;
                                        float f89 = f74 * 46.0f;
                                        float f90 = f73 - (f3 / 2.0f);
                                        vc vcVar = this.l0;
                                        if (vcVar == null || vcVar.a != f74) {
                                            this.l0 = new vc(f74);
                                        }
                                        canvas5.save();
                                        canvas5.clipPath(this.h0);
                                        int i36 = 0;
                                        while (true) {
                                            paint = this.f0;
                                            if (i36 >= 2) {
                                                break;
                                            }
                                            float f91 = this.b0;
                                            if (i36 != 0) {
                                                f91 += sin;
                                            }
                                            float f92 = f88;
                                            float[] fArr5 = this.k0;
                                            int i37 = i36;
                                            pathMeasure2.getPosTan((((f91 * length) % length) + length) % length, fArr5, null);
                                            float f93 = fArr5[0];
                                            float f94 = fArr5[1];
                                            float f95 = f90 - (f74 * 6.0f);
                                            float i38 = Utilities.i((f93 - f95) / (((4.0f * f74) + f90) - f95), 1.0f, 0.0f);
                                            float f96 = 1.0f - (((3.0f - (i38 * 2.0f)) * (i38 * i38)) * 0.6f);
                                            float[] fArr6 = new float[3];
                                            mr2.j(b(i12, i35, f93 / f42, i14), fArr6);
                                            fArr6[1] = 1.0f;
                                            int i39 = 2;
                                            fArr6[2] = 0.6f;
                                            fArr6[0] = (fArr6[0] + 6.0f) % 360.0f;
                                            int a2 = mr2.a(fArr6);
                                            float f97 = f89 / 2.0f;
                                            float f98 = f93 - f97;
                                            float f99 = f93 + f97;
                                            PathMeasure pathMeasure3 = pathMeasure2;
                                            int i40 = 0;
                                            while (i40 < i39) {
                                                if (i40 == 0) {
                                                    f18 = f74;
                                                    q1 = d7c.q1(f96 * f92, a2);
                                                    i16 = i12;
                                                } else {
                                                    f18 = f74;
                                                    float f100 = f11;
                                                    i16 = i12;
                                                    q1 = d7c.q1(f96 * 0.55f, g(f100, a2, -1));
                                                }
                                                RadialGradient radialGradient3 = new RadialGradient(f93, f94, f97, new int[]{q1, q1, q1 & 16777215}, new float[]{0.0f, 0.34f, 1.0f}, Shader.TileMode.CLAMP);
                                                vc vcVar2 = this.l0;
                                                uc ucVar = i40 == 0 ? vcVar2.b : vcVar2.c;
                                                int[] iArr4 = ucVar.a;
                                                float[] fArr7 = ucVar.b;
                                                int i41 = a2;
                                                float max2 = Math.max(f43, f98);
                                                int i42 = i40;
                                                float f101 = f87 - f43;
                                                float min4 = Math.min(f101, f99);
                                                float f102 = f99;
                                                if (min4 > max2) {
                                                    this.l0.getClass();
                                                    int length2 = fArr7.length;
                                                    int i43 = length2 << 1;
                                                    int i44 = i43 + 2;
                                                    float[] fArr8 = new float[i44];
                                                    int[] iArr5 = new int[i44];
                                                    for (int i45 = 0; i45 < length2; i45++) {
                                                        fArr8[i45] = fArr7[i45] / f75;
                                                        iArr5[i45] = iArr4[i45];
                                                    }
                                                    int i46 = length2 - 1;
                                                    float f103 = f92;
                                                    float f104 = f98;
                                                    fArr8[length2] = jz6.A(fArr7[i46], f75, 1.0E-4f, f103);
                                                    iArr5[length2] = 16777215;
                                                    int i47 = length2 + 1;
                                                    fArr8[i47] = Math.max(f103, (1.0f - (fArr7[i46] / f75)) - 1.0E-4f);
                                                    iArr5[i47] = 16777215;
                                                    for (int i48 = 0; i48 < length2; i48++) {
                                                        int i49 = (i43 + 1) - i48;
                                                        fArr8[i49] = 1.0f - (fArr7[i48] / f75);
                                                        iArr5[i49] = iArr4[i48];
                                                    }
                                                    f25 = 1.0f;
                                                    f21 = f101;
                                                    pathMeasure = pathMeasure3;
                                                    float f105 = f75;
                                                    i17 = i14;
                                                    i19 = i42;
                                                    f26 = 0.75f;
                                                    paint.setShader(new ComposeShader(new LinearGradient(0.0f, 0.0f, 0.0f, f105, iArr5, fArr8, Shader.TileMode.CLAMP), radialGradient3, PorterDuff.Mode.MULTIPLY));
                                                    f23 = f103;
                                                    radialGradient = radialGradient3;
                                                    f27 = f43;
                                                    f20 = f87;
                                                    f19 = f105;
                                                    f22 = f104;
                                                    i18 = i16;
                                                    f24 = f102;
                                                    fArr = fArr7;
                                                    paint2 = paint;
                                                    iArr = iArr4;
                                                    i20 = 2;
                                                    canvas.drawRect(max2, 0.0f, min4, f19, paint2);
                                                } else {
                                                    radialGradient = radialGradient3;
                                                    f19 = f75;
                                                    f20 = f87;
                                                    i17 = i14;
                                                    f21 = f101;
                                                    f22 = f98;
                                                    pathMeasure = pathMeasure3;
                                                    f23 = f92;
                                                    i18 = i16;
                                                    f24 = f102;
                                                    f25 = 1.0f;
                                                    f26 = 0.75f;
                                                    fArr = fArr7;
                                                    f27 = f43;
                                                    iArr = iArr4;
                                                    i19 = i42;
                                                    i20 = 2;
                                                    paint2 = paint;
                                                }
                                                int i50 = 0;
                                                while (i50 < i20) {
                                                    if (i50 == 0) {
                                                        f28 = f27;
                                                        f30 = f28;
                                                        f29 = 0.0f;
                                                    } else {
                                                        f28 = f21;
                                                        f29 = f28;
                                                        f30 = f20;
                                                    }
                                                    if (Math.min(f30, f24) <= Math.max(f29, f22)) {
                                                        i21 = i50;
                                                        f31 = f22;
                                                        f32 = f24;
                                                        radialGradient2 = radialGradient;
                                                    } else {
                                                        i21 = i50;
                                                        this.l0.getClass();
                                                        int length3 = fArr.length;
                                                        float f106 = f28;
                                                        int i51 = length3 + 1;
                                                        float f107 = f29;
                                                        float[] fArr9 = new float[i51];
                                                        int[] iArr6 = new int[i51];
                                                        fArr9[0] = 0.0f;
                                                        iArr6[0] = 16777215;
                                                        int i52 = 0;
                                                        while (i52 < length3) {
                                                            int i53 = length3 - i52;
                                                            int i54 = i52;
                                                            float[] fArr10 = fArr9;
                                                            fArr10[i53] = Utilities.i(f25 - (fArr[i52] / f27), f25, 1.0E-4f);
                                                            iArr6[i53] = iArr[i54];
                                                            i52 = i54 + 1;
                                                            length3 = length3;
                                                            fArr9 = fArr10;
                                                            f25 = 1.0f;
                                                        }
                                                        f31 = f22;
                                                        f32 = f24;
                                                        radialGradient2 = radialGradient;
                                                        paint2.setShader(new ComposeShader(new RadialGradient(f106, f27, f27, iArr6, fArr9, Shader.TileMode.CLAMP), radialGradient2, PorterDuff.Mode.MULTIPLY));
                                                        canvas.drawRect(f107, 0.0f, f30, f19, paint2);
                                                    }
                                                    i50 = i21 + 1;
                                                    radialGradient = radialGradient2;
                                                    f22 = f31;
                                                    f24 = f32;
                                                    i20 = 2;
                                                    f25 = 1.0f;
                                                }
                                                float f108 = f22;
                                                float f109 = f24;
                                                i40 = i19 + 1;
                                                paint = paint2;
                                                i14 = i17;
                                                f43 = f27;
                                                i12 = i18;
                                                a2 = i41;
                                                f11 = f26;
                                                f98 = f108;
                                                f99 = f109;
                                                pathMeasure3 = pathMeasure;
                                                f87 = f20;
                                                i39 = 2;
                                                f75 = f19;
                                                f92 = f23;
                                                f74 = f18;
                                            }
                                            canvas5 = canvas;
                                            i36 = i37 + 1;
                                            f88 = f92;
                                            pathMeasure2 = pathMeasure3;
                                            f75 = f75;
                                            f74 = f74;
                                        }
                                        canvas2 = canvas5;
                                        f15 = f74;
                                        f16 = f43;
                                        f17 = 0.6f;
                                        paint.setShader(null);
                                        canvas2.restore();
                                        float exp = this.h > 0.0f ? (((float) (Math.exp((-r2) * 2.5d) * Math.sin(Math.min(1.0f, 2.2f * r2) * 3.141592653589793d))) * 0.08f) + 1.0f : 1.0f;
                                        float f110 = (i29 * exp) / 2.0f;
                                        float f111 = (i30 * exp) / 2.0f;
                                        rectF.set(i31 - f110, f16 - f111, i31 + f110, f16 + f111);
                                        paint4.setColor(-1);
                                        canvas2.drawRoundRect(rectF, f111, f111, paint4);
                                        paint4.setStyle(Paint.Style.STROKE);
                                        paint4.setStrokeWidth(Math.max(1.0f, f15 * f17));
                                        paint4.setColor(251658240);
                                        canvas2.drawRoundRect(rectF, f111, f111, paint4);
                                        paint4.setStyle(Paint.Style.FILL);
                                        canvas2.restore();
                                        if (!isAttachedToWindow() || getAlpha() <= 0.0f) {
                                            return;
                                        }
                                        invalidate();
                                        return;
                                    }
                                }
                                canvas2 = canvas5;
                                f15 = f74;
                                f16 = f43;
                                f17 = 0.6f;
                                if (this.h > 0.0f) {
                                }
                                float f1102 = (i29 * exp) / 2.0f;
                                float f1112 = (i30 * exp) / 2.0f;
                                rectF.set(i31 - f1102, f16 - f1112, i31 + f1102, f16 + f1112);
                                paint4.setColor(-1);
                                canvas2.drawRoundRect(rectF, f1112, f1112, paint4);
                                paint4.setStyle(Paint.Style.STROKE);
                                paint4.setStrokeWidth(Math.max(1.0f, f15 * f17));
                                paint4.setColor(251658240);
                                canvas2.drawRoundRect(rectF, f1112, f1112, paint4);
                                paint4.setStyle(Paint.Style.FILL);
                                canvas2.restore();
                                if (isAttachedToWindow()) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        i12 = i9;
                        i13 = i8;
                        i14 = i7;
                        canvas5.restore();
                        b2 = b;
                        i15 = 0;
                        while (i15 < b2) {
                        }
                        int i352 = i13;
                        float f842 = (f75 - 0.0f) / 2.0f;
                        f14 = f842 * 2.0f;
                        if (f12 - 0.0f > f14) {
                        }
                        canvas2 = canvas5;
                        f15 = f74;
                        f16 = f43;
                        f17 = 0.6f;
                        if (this.h > 0.0f) {
                        }
                        float f11022 = (i29 * exp) / 2.0f;
                        float f11122 = (i30 * exp) / 2.0f;
                        rectF.set(i31 - f11022, f16 - f11122, i31 + f11022, f16 + f11122);
                        paint4.setColor(-1);
                        canvas2.drawRoundRect(rectF, f11122, f11122, paint4);
                        paint4.setStyle(Paint.Style.STROKE);
                        paint4.setStrokeWidth(Math.max(1.0f, f15 * f17));
                        paint4.setColor(251658240);
                        canvas2.drawRoundRect(rectF, f11122, f11122, paint4);
                        paint4.setStyle(Paint.Style.FILL);
                        canvas2.restore();
                        if (isAttachedToWindow()) {
                        }
                    }
                } else {
                    i4 = i3;
                }
                this.n0 = (int) f42;
                this.o0 = i5;
                this.p0 = i6;
                this.q0 = i4;
                f4 = f52;
                f5 = O;
                i7 = i4;
                b = b3;
                i8 = i6;
                i9 = i5;
                i10 = u02;
                f6 = max;
                f7 = e;
                this.m0 = new LinearGradient(0.0f, 0.0f, f42, 0.0f, new int[]{i5, i6, i4}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                paint4.setColor(-1);
                paint4.setShader(this.m0);
                rectF.set(0.0f, 0.0f, f56, height);
                canvas4.drawRoundRect(rectF, f43, f43, paint4);
                paint4.setShader(null);
                float f572 = f;
                f8 = f2;
                this.U = ((((3.0f - (f8 * 2.0f)) * bxb.C(f5, 120.0f, f8, f8)) + (62.0f * f5 * ((float) Math.pow(f572, 1.5d))) + f4) * f49) + this.U;
                this.h0.rewind();
                this.h0.addRoundRect(rectF, f43, f43, Path.Direction.CW);
                canvas4.save();
                canvas4.clipPath(this.h0);
                f9 = (f572 * 40.0f) + 8.0f;
                f10 = (20.0f * f5) + f42;
                i11 = 0;
                while (true) {
                    f11 = 0.75f;
                    if (i11 >= 64) {
                    }
                    i11 = i24 + 1;
                    canvas4 = canvas3;
                    f5 = f40;
                    height = f36;
                    f9 = f60;
                    f8 = f33;
                    f10 = f34;
                    f56 = f37;
                    f7 = f38;
                    f46 = 2.0f;
                }
                f12 = f56;
                float f732 = f7;
                f13 = f8;
                float f742 = f5;
                float f752 = height;
                Canvas canvas52 = canvas4;
                if (f13 > 0.01f) {
                }
                i12 = i9;
                i13 = i8;
                i14 = i7;
                canvas52.restore();
                b2 = b;
                i15 = 0;
                while (i15 < b2) {
                }
                int i3522 = i13;
                float f8422 = (f752 - 0.0f) / 2.0f;
                f14 = f8422 * 2.0f;
                if (f12 - 0.0f > f14) {
                }
                canvas2 = canvas52;
                f15 = f742;
                f16 = f43;
                f17 = 0.6f;
                if (this.h > 0.0f) {
                }
                float f110222 = (i29 * exp) / 2.0f;
                float f111222 = (i30 * exp) / 2.0f;
                rectF.set(i31 - f110222, f16 - f111222, i31 + f110222, f16 + f111222);
                paint4.setColor(-1);
                canvas2.drawRoundRect(rectF, f111222, f111222, paint4);
                paint4.setStyle(Paint.Style.STROKE);
                paint4.setStrokeWidth(Math.max(1.0f, f15 * f17));
                paint4.setColor(251658240);
                canvas2.drawRoundRect(rectF, f111222, f111222, paint4);
                paint4.setStyle(Paint.Style.FILL);
                canvas2.restore();
                if (isAttachedToWindow()) {
                }
            } else {
                f3 = M;
                i4 = i3;
            }
        }
        i6 = i2;
        this.n0 = (int) f42;
        this.o0 = i5;
        this.p0 = i6;
        this.q0 = i4;
        f4 = f52;
        f5 = O;
        i7 = i4;
        b = b3;
        i8 = i6;
        i9 = i5;
        i10 = u02;
        f6 = max;
        f7 = e;
        this.m0 = new LinearGradient(0.0f, 0.0f, f42, 0.0f, new int[]{i5, i6, i4}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        paint4.setColor(-1);
        paint4.setShader(this.m0);
        rectF.set(0.0f, 0.0f, f56, height);
        canvas4.drawRoundRect(rectF, f43, f43, paint4);
        paint4.setShader(null);
        float f5722 = f;
        f8 = f2;
        this.U = ((((3.0f - (f8 * 2.0f)) * bxb.C(f5, 120.0f, f8, f8)) + (62.0f * f5 * ((float) Math.pow(f5722, 1.5d))) + f4) * f49) + this.U;
        this.h0.rewind();
        this.h0.addRoundRect(rectF, f43, f43, Path.Direction.CW);
        canvas4.save();
        canvas4.clipPath(this.h0);
        f9 = (f5722 * 40.0f) + 8.0f;
        f10 = (20.0f * f5) + f42;
        i11 = 0;
        while (true) {
            f11 = 0.75f;
            if (i11 >= 64) {
            }
            i11 = i24 + 1;
            canvas4 = canvas3;
            f5 = f40;
            height = f36;
            f9 = f60;
            f8 = f33;
            f10 = f34;
            f56 = f37;
            f7 = f38;
            f46 = 2.0f;
        }
        f12 = f56;
        float f7322 = f7;
        f13 = f8;
        float f7422 = f5;
        float f7522 = height;
        Canvas canvas522 = canvas4;
        if (f13 > 0.01f) {
        }
        i12 = i9;
        i13 = i8;
        i14 = i7;
        canvas522.restore();
        b2 = b;
        i15 = 0;
        while (i15 < b2) {
        }
        int i35222 = i13;
        float f84222 = (f7522 - 0.0f) / 2.0f;
        f14 = f84222 * 2.0f;
        if (f12 - 0.0f > f14) {
        }
        canvas2 = canvas522;
        f15 = f7422;
        f16 = f43;
        f17 = 0.6f;
        if (this.h > 0.0f) {
        }
        float f1102222 = (i29 * exp) / 2.0f;
        float f1112222 = (i30 * exp) / 2.0f;
        rectF.set(i31 - f1102222, f16 - f1112222, i31 + f1102222, f16 + f1112222);
        paint4.setColor(-1);
        canvas2.drawRoundRect(rectF, f1112222, f1112222, paint4);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(Math.max(1.0f, f15 * f17));
        paint4.setColor(251658240);
        canvas2.drawRoundRect(rectF, f1112222, f1112222, paint4);
        paint4.setStyle(Paint.Style.FILL);
        canvas2.restore();
        if (isAttachedToWindow()) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(28.0f) + (this.c << 1), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int i = this.c;
        if (actionMasked != 0) {
            byte b = this.b;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x = (motionEvent.getX() - i) - this.J;
                    if (!this.I && Math.abs(x) > this.M) {
                        this.I = true;
                        this.H = true;
                    }
                    if (this.I) {
                        float f = b - 1;
                        float i2 = Utilities.i(((x / Math.max(1.0f, e(f) - e(0.0f))) * f) + this.K, f, 0.0f);
                        setPos(i2);
                        int round = Math.round(i2);
                        if (round != this.L && Math.abs(i2 - round) < 0.12f) {
                            this.L = round;
                            c(false);
                            return true;
                        }
                    }
                } else if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            }
            d(false);
            boolean z = this.I;
            this.H = false;
            this.I = false;
            if (z) {
                h(Math.round(this.e));
                return true;
            }
            if (motionEvent.getActionMasked() == 1) {
                float f2 = this.J;
                float M = cn.M(40.0f);
                float M2 = cn.M(3.0f);
                float max = ((f2 - M2) - (M / 2.0f)) / Math.max(1.0f, ((getWidth() - (i << 1)) - (M2 * 2.0f)) - M);
                float f3 = b - 1;
                h(Math.round(Utilities.i(max * f3, f3, 0.0f)));
                return true;
            }
        } else {
            d(true);
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float x2 = motionEvent.getX() - i;
            this.J = x2;
            float f4 = this.e;
            this.K = f4;
            boolean z2 = Math.abs(x2 - e(f4)) < ((float) cn.M(40.0f));
            this.I = z2;
            this.H = z2;
            this.L = Math.round(this.K);
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }

    public void setListener(sc scVar) {
        this.d = scVar;
    }
}
