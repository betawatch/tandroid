// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xzb extends View {
    public final Paint A0;
    public int A1;
    public final Paint B0;
    public final Paint C0;
    public final Paint D0;
    private final Path E;
    public final Paint E0;
    public boolean F;
    public final TextPaint F0;
    public String G;
    public final RectF G0;
    public boolean H;
    private final Path H0;
    public long I;
    public final Paint I0;
    public long J;
    public final wzb J0;
    public float K;
    public final Paint K0;
    public float L;
    public final Drawable L0;
    public float M;
    public final TextPaint M0;
    public vzb N;
    public StaticLayout N0;
    public boolean O;
    public float O0;
    public String P;
    public float P0;
    public boolean Q;
    public final TextPaint Q0;
    public long R;
    public StaticLayout R0;
    public long S;
    public float S0;
    public float T;
    public float T0;
    public float U;
    public final LinearGradient U0;
    public boolean V;
    public final Matrix V0;
    public float W;
    public final Paint W0;
    public final u1a X0;
    public boolean Y0;
    public final y3b Z0;
    public rzb a;
    public boolean a0;
    public long a1;
    public Runnable b;
    public qzb b0;
    public long b1;
    public int c;
    public int c0;
    public final um c1;
    public Runnable d;
    public final um d0;
    public long d1;
    public long e;
    public final um e0;
    public uxa e1;
    public long f;
    public final um f0;
    public long f1;
    public final um g0;
    public long g1;
    public szb h;
    public final um h0;
    public float h1;
    public final um i0;
    public int i1;
    public final um j0;
    public int j1;
    public boolean k0;
    public int k1;
    public final rm0 l0;
    public int l1;
    public final vm0 m0;
    public boolean m1;
    public int n;
    public final vm0 n0;
    public boolean n1;
    public final vm0 o0;
    public float o1;
    public final RectF p0;
    public boolean p1;
    private final Path q0;
    public VelocityTracker q1;
    public final ArrayList r;
    public final asb r0;
    public boolean r1;
    public final ArrayList s;
    public final Drawable s0;
    public boolean s1;
    public final wzb t0;
    public int t1;
    public final RectF u0;
    public final float[] u1;
    public final Paint v0;
    public int v1;
    public szb w;
    private final Path w0;
    public int w1;
    public final Paint x;
    private final Path x0;
    public int x1;
    private final Path y;
    public final RectF y0;
    public int y1;
    private final Path z0;
    public int z1;

    public xzb(Context context, ViewGroup viewGroup, oib oibVar, hvb hvbVar, rm0 rm0Var) {
        super(context);
        this.n = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = new Paint(3);
        this.y = new Path();
        this.E = new Path();
        this.c0 = 1;
        j63 j63Var = j63.h;
        this.d0 = new um(this, 0L, 360L, j63Var);
        this.e0 = new um(360L, this, j63Var);
        this.f0 = new um(this, 0L, 360L, j63Var);
        this.g0 = new um(360L, this, j63Var);
        this.h0 = new um(this, 0L, 360L, j63Var);
        this.i0 = new um(this, 0L, 360L, j63Var);
        this.j0 = new um(this, 0L, 320L, j63Var);
        this.k0 = true;
        this.p0 = new RectF();
        this.q0 = new Path();
        this.t0 = new wzb();
        this.u0 = new RectF();
        this.v0 = new Paint(3);
        this.w0 = new Path();
        this.x0 = new Path();
        this.y0 = new RectF();
        this.z0 = new Path();
        Paint paint = new Paint(1);
        this.A0 = paint;
        Paint paint2 = new Paint(1);
        this.B0 = paint2;
        Paint paint3 = new Paint(1);
        this.C0 = paint3;
        Paint paint4 = new Paint(1);
        this.D0 = paint4;
        Paint paint5 = new Paint(1);
        this.E0 = paint5;
        TextPaint textPaint = new TextPaint(1);
        this.F0 = textPaint;
        this.G0 = new RectF();
        this.H0 = new Path();
        Paint paint6 = new Paint(1);
        this.I0 = paint6;
        this.J0 = new wzb();
        Paint paint7 = new Paint(1);
        this.K0 = paint7;
        TextPaint textPaint2 = new TextPaint(1);
        this.M0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.Q0 = textPaint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 16.0f, 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.U0 = linearGradient;
        this.V0 = new Matrix();
        Paint paint8 = new Paint(1);
        this.W0 = paint8;
        this.X0 = new u1a(getContext(), null);
        this.a1 = -1L;
        this.b1 = -1L;
        this.c1 = new um(0.0f, this, 0L, 340L, j63Var);
        this.d1 = -1L;
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.o1 = 1.0f;
        this.r1 = true;
        this.s1 = false;
        this.u1 = new float[8];
        paint7.setColor(ConnectionsManager.DEFAULT_DATACENTER_ID);
        textPaint2.setTextSize(pl.M(12.0f));
        textPaint2.setTypeface(pl.o());
        textPaint2.setColor(-1);
        textPaint3.setTextSize(pl.M(12.0f));
        textPaint3.setColor(-1);
        paint6.setColor(1090519039);
        paint8.setShader(linearGradient);
        paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(1.0f), 436207616);
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pl.M(2.0f), 0.0f, pl.M(2.0f), TLObject.FLAG_30);
        textPaint.setTypeface(pl.o());
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-16777216);
        paint5.setColor(-1);
        paint4.setColor(637534208);
        this.r0 = new asb(ag6.M0(2131744051, null), 12.0f, pl.o());
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.timeline).mutate();
        this.s0 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.filled_widget_music).mutate();
        this.L0 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.l0 = rm0Var;
        this.m0 = new vm0(rm0Var, this, 0, false);
        this.n0 = new vm0(rm0Var, this, 3, false);
        this.o0 = new vm0(rm0Var, this, 4, false);
        this.Z0 = new y3b((Object) this, (Object) viewGroup, (Object) hvbVar, (Object) rm0Var, (Object) oibVar, (byte) 7);
    }

    private float getAudioHeight() {
        return pl.W1(this.g0.d(this.Q), pl.M(28.0f), pl.M(38.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getBaseDuration() {
        szb szbVar = this.h;
        if (szbVar != null) {
            return Math.max(1L, szbVar.e);
        }
        szb szbVar2 = this.w;
        return szbVar2 != null ? Math.max(1L, szbVar2.e) : this.F ? Math.max(1L, this.I) : Math.max(1L, this.S);
    }

    private float getCollageHeight() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i = 0; i < arrayList.size(); i++) {
            if (f > 0.0f) {
                f += pl.M(4.0f);
            }
            f += pl.W1(((szb) arrayList.get(i)).k.c, pl.M(28.0f), pl.M(38.0f));
        }
        return f;
    }

    private float getRoundHeight() {
        if (this.F) {
            return pl.W1(this.e0.d(this.H), pl.M(28.0f), pl.M(38.0f));
        }
        return 0.0f;
    }

    private float getVideoHeight() {
        if (this.h == null) {
            return 0.0f;
        }
        return pl.W1(r2.k.c, pl.M(28.0f), pl.M(38.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x013c A[LOOP:0: B:38:0x013c->B:42:0x01e9, LOOP_START, PHI: r5
      0x013c: PHI (r5v34 int) = (r5v7 int), (r5v35 int) binds: [B:37:0x013a, B:42:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03c2 A[PHI: r21
      0x03c2: PHI (r21v2 int) = (r21v1 int), (r21v1 int), (r21v3 int) binds: [B:89:0x0236, B:91:0x0240, B:77:0x03c0] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(MotionEvent motionEvent) {
        boolean z;
        int i;
        szb szbVar;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(this.e, getBaseDuration(), 0L);
        szb szbVar2 = this.w;
        float f = min;
        float f2 = (this.v1 * (((k + (szbVar2 != null ? (szbVar2.g * szbVar2.e) + szbVar2.f : this.h == null ? this.R : 0L)) - this.f) / f)) + this.z1 + this.y1;
        if (!this.Y0 && x >= f2 - pl.M(12.0f) && x <= f2 + pl.M(12.0f)) {
            return 0;
        }
        boolean z2 = this.h != null && y > (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) pl.M(2.0f));
        ArrayList arrayList = this.s;
        boolean z3 = !arrayList.isEmpty() && y > ((((((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) pl.M(4.0f))) - getCollageHeight()) - ((float) pl.M(4.0f))) - ((float) pl.M(2.0f)) && y < (((float) (this.x1 - this.A1)) - getVideoHeight()) - ((float) pl.M(2.0f));
        if (this.F) {
            if (y > (((((((this.x1 - this.A1) - getVideoHeight()) - pl.M(4.0f)) - getCollageHeight()) - pl.M(arrayList.isEmpty() ? 0.0f : 4.0f)) - getRoundHeight()) - pl.M(4.0f)) - pl.M(2.0f)) {
                if (y < ((((this.x1 - this.A1) - getVideoHeight()) - pl.M(2.0f)) - getCollageHeight()) - pl.M(arrayList.isEmpty() ? 0.0f : 4.0f)) {
                    z = true;
                    if (z3) {
                        i = 1;
                        if (z2) {
                            float f3 = this.z1 + this.y1;
                            szb szbVar3 = this.h;
                            float f4 = szbVar3.g;
                            float f5 = szbVar3.e;
                            float f6 = this.f;
                            float f7 = this.v1;
                            float f8 = ((((f4 * f5) - f6) / f) * f7) + f3;
                            float f9 = ((((szbVar3.h * f5) - f6) / f) * f7) + f3;
                            if (this.Y0) {
                                if (getBaseDuration() < getMaxScrollDuration()) {
                                    return 4;
                                }
                                if (x < f8 - pl.M(15.0f) || x > f9 + pl.M(15.0f)) {
                                    return i;
                                }
                                return 4;
                            }
                            if (x >= f8 - pl.M(15.0f) && x <= pl.M(5.0f) + f8) {
                                return 2;
                            }
                            if (x >= f9 - pl.M(5.0f) && x <= pl.M(15.0f) + f9) {
                                return 3;
                            }
                            if (x >= f8 && x <= f9) {
                                szb szbVar4 = this.h;
                                if (szbVar4.g > 0.01f || szbVar4.h < 0.99f) {
                                    return 4;
                                }
                            }
                        } else if (z) {
                            float f10 = this.z1 + this.y1;
                            float f11 = this.J;
                            float f12 = this.K;
                            float f13 = this.I;
                            float f14 = this.f;
                            float f15 = this.v1;
                            float f16 = (((((f12 * f13) + f11) - f14) / f) * f15) + f10;
                            float f17 = (((((this.L * f13) + f11) - f14) / f) * f15) + f10;
                            if (this.H || this.h == null) {
                                if (x >= f16 - pl.M(15.0f) && x <= pl.M(5.0f) + f16) {
                                    return 10;
                                }
                                if (x >= f17 - pl.M(5.0f) && x <= pl.M(15.0f) + f17) {
                                    return 11;
                                }
                                if (x >= f16 && x <= f17) {
                                    return this.h == null ? 12 : 9;
                                }
                                float f18 = this.z1 + this.y1;
                                long j = this.J;
                                long j2 = this.f;
                                float f19 = this.v1;
                                float f20 = (((j - j2) / f) * f19) + f18;
                                f17 = a10.B((j + this.I) - j2, f, f19, f18);
                                f16 = f20;
                            }
                            if (x >= f16 && x <= f17) {
                                return 9;
                            }
                        } else if (this.O) {
                            float f21 = this.z1 + this.y1;
                            float f22 = this.R;
                            float f23 = this.T;
                            float f24 = this.S;
                            float f25 = this.f;
                            float f26 = this.v1;
                            float f27 = (((((f23 * f24) + f22) - f25) / f) * f26) + f21;
                            float f28 = (((((this.U * f24) + f22) - f25) / f) * f26) + f21;
                            if (this.Q || (this.h == null && !this.F)) {
                                if (x >= f27 - pl.M(15.0f) && x <= pl.M(5.0f) + f27) {
                                    return 6;
                                }
                                if (x >= f28 - pl.M(5.0f) && x <= pl.M(15.0f) + f28) {
                                    return 7;
                                }
                                if (x >= f27 && x <= f28) {
                                    return this.h == null ? 8 : 5;
                                }
                                float f29 = this.z1 + this.y1;
                                long j3 = this.R;
                                long j4 = this.f;
                                float f30 = this.v1;
                                float f31 = (((j3 - j4) / f) * f30) + f29;
                                f28 = a10.B((j3 + this.S) - j4, f, f30, f29);
                                f27 = f31;
                            }
                            if (x >= f27 && x <= f28) {
                                return 5;
                            }
                        }
                    } else {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            szb szbVar5 = (szb) arrayList.get(i2);
                            RectF rectF = pl.P;
                            rectF.set(szbVar5.j);
                            rectF.inset(-pl.M(2.0f), -pl.M(2.0f));
                            if (rectF.contains(x, y)) {
                                float f32 = this.z1 + this.y1;
                                float f33 = szbVar5.f;
                                float f34 = this.v1;
                                float f35 = ((f33 / f) * f34) + f32;
                                float f36 = szbVar5.g;
                                float f37 = szbVar5.e;
                                float f38 = ((((f36 * f37) + f33) / f) * f34) + f32;
                                float f39 = ((((szbVar5.h * f37) + f33) / f) * f34) + f32;
                                float B = a10.B(r6 + r11, f, f34, f32);
                                this.j1 = i2;
                                if (x >= f38 - pl.M(15.0f) && x <= pl.M(5.0f) + f38) {
                                    return 13;
                                }
                                if (x >= f39 - pl.M(5.0f) && x <= pl.M(15.0f) + f39) {
                                    return 14;
                                }
                                if (x < f38 || x > f39 || (szbVar5.g <= 0.01f && szbVar5.h >= 0.99f)) {
                                    return (x < f35 || x > B) ? -1 : 16;
                                }
                                return 15;
                            }
                        }
                        i = 1;
                    }
                    szbVar = this.h;
                    if (szbVar != null || szbVar.e <= getMaxScrollDuration() || !z2) {
                        return -1;
                    }
                }
            }
        }
        z = false;
        if (z3) {
        }
        szbVar = this.h;
        return szbVar != null ? -1 : -1;
    }

    public final void c(float f, float f2, float f3, long j, Canvas canvas) {
        float f4;
        if (this.Y0) {
            return;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float k = Utilities.k(j, getBaseDuration(), 0L);
        szb szbVar = this.w;
        if (szbVar != null) {
            f4 = (szbVar.g * szbVar.e) + szbVar.f;
        } else {
            f4 = this.h == null ? this.R : 0L;
        }
        float f5 = (this.v1 * (((k + f4) - this.f) / min)) + this.z1 + this.y1;
        float f6 = (1.0f - f3) * (((f2 - f) / 2.0f) / 2.0f);
        float f7 = f + f6;
        float f8 = f2 - f6;
        Paint paint = this.D0;
        paint.setAlpha((int) (38.0f * f3));
        Paint paint2 = this.E0;
        paint2.setAlpha((int) (f3 * 255.0f));
        RectF rectF = pl.P;
        rectF.set(f5 - pl.O(1.5f), f7, pl.O(1.5f) + f5, f8);
        rectF.inset(-pl.O(0.66f), -pl.O(0.66f));
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        rectF.set(f5 - pl.O(1.5f), f7, pl.O(1.5f) + f5, f8);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint2);
    }

    @Override // android.view.View
    public final void computeScroll() {
        u1a u1aVar = this.X0;
        if (!u1aVar.b()) {
            if (this.s1) {
                this.s1 = false;
                rzb rzbVar = this.a;
                if (rzbVar != null) {
                    rzbVar.u0(false);
                    return;
                }
                return;
            }
            return;
        }
        int i = u1aVar.j;
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        if (this.r1) {
            this.f = (long) Math.max(0.0f, (((i - this.z1) - this.y1) / this.v1) * min);
        } else {
            if (!this.Q) {
                u1aVar.a();
                return;
            }
            int i2 = this.z1;
            int i3 = this.y1;
            float f = this.v1;
            float f2 = min;
            h(((((i - i2) - i3) / f) * f2) - ((((this.t1 - i2) - i3) / f) * f2));
        }
        invalidate();
        this.t1 = i;
    }

    public final void d(Canvas canvas, Paint paint, float f, float f2, float f3, float f4, float f5) {
        if (f5 <= 0.0f) {
            return;
        }
        RectF rectF = pl.P;
        rectF.set(f3 - pl.M(10.0f), f, pl.M(10.0f) + f4, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.w1, this.x1, rt7.d4, 31);
        int i = (int) (255.0f * f5);
        Paint paint2 = this.A0;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint2);
        rectF.inset(pl.M(this.Y0 ? 2.5f : 10.0f), pl.M(2.0f));
        boolean z = this.Y0;
        Paint paint3 = this.B0;
        if (z) {
            canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), paint3);
        } else {
            canvas.drawRect(rectF, paint3);
        }
        float M = pl.M(2.0f);
        float M2 = pl.M(10.0f);
        Paint paint4 = this.C0;
        Paint paint5 = paint != null ? paint : paint4;
        paint4.setAlpha(rt7.d4);
        paint5.setAlpha(i);
        float f6 = f + f2;
        float f7 = (f6 - M2) / 2.0f;
        float f8 = (f6 + M2) / 2.0f;
        rectF.set(tg4.y(pl.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f7, zt2.A(pl.M(this.Y0 ? 2.0f : 10.0f), M, 2.0f, f3), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint5);
            if (paint != null && !this.Y0) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint4);
            }
        }
        rectF.set(cq1.y(pl.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f7, tg4.e(pl.M(this.Y0 ? 2.5f : 10.0f), M, 2.0f, f4), f8);
        if (!this.Y0) {
            canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint5);
            if (paint != null) {
                paint4.setAlpha((int) (f5 * 48.0f));
                canvas.drawRoundRect(rectF, pl.M(1.0f), pl.M(1.0f), paint4);
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0c4b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0f75  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x1073  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x10b6  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0e1e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        int i2;
        long k;
        szb szbVar;
        szb szbVar2;
        int i3;
        float f3;
        float max;
        float f4;
        Canvas canvas2;
        boolean z2;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        Paint paint;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        double d;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        Canvas canvas3;
        int i4;
        xzb xzbVar;
        float e;
        float f29;
        float f30;
        float f31;
        szb szbVar3;
        long j;
        float f32;
        float T1;
        float z3;
        long j2;
        float f33;
        boolean z4;
        float f34;
        rm0 rm0Var;
        float B;
        float f35;
        float f36;
        float f37;
        int i5;
        int i6;
        float f38;
        boolean z5;
        int i7;
        boolean z6;
        int i8;
        Paint paint2;
        float f39;
        float B2;
        float f40;
        float f41;
        float f42;
        Paint paint3;
        long j3;
        float f43;
        float f44;
        float f45;
        int i9;
        boolean z7;
        boolean z8;
        int i10;
        int i11;
        int i12;
        float f46;
        float f47;
        float f48;
        float f49;
        int i13;
        int i14;
        float f50;
        float f51;
        rm0 rm0Var2;
        xzb xzbVar2 = this;
        Paint c = xzbVar2.m0.c(1.0f);
        float d2 = xzbVar2.j0.d(xzbVar2.k0);
        long min = Math.min(xzbVar2.getBaseDuration(), xzbVar2.getMaxScrollDuration());
        if (d2 < 1.0f) {
            f2 = 1.0f;
            xzbVar2.p0.set(xzbVar2.z1, (xzbVar2.x1 - xzbVar2.A1) - pl.M(28.0f), xzbVar2.w1 - xzbVar2.z1, xzbVar2.x1 - xzbVar2.A1);
            xzbVar2.q0.rewind();
            xzbVar2.q0.addRoundRect(xzbVar2.p0, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
            canvas.saveLayerAlpha(xzbVar2.p0, (int) ((1.0f - d2) * 255.0f), 31);
            canvas.clipPath(xzbVar2.q0);
            if (xzbVar2.l0.c()) {
                xzbVar2.m0.a(canvas);
                canvas.drawColor(855638016);
            } else if (c == null) {
                canvas.drawColor(TLObject.FLAG_30);
            } else {
                canvas.drawRect(xzbVar2.p0, c);
                canvas.drawColor(855638016);
            }
            if (!xzbVar2.r.isEmpty() && (rm0Var2 = xzbVar2.l0) != null && rm0Var2.c()) {
                float e2 = xzbVar2.i0.e(false, wzb.c(xzbVar2.r));
                wzb wzbVar = xzbVar2.t0;
                RectF rectF = xzbVar2.p0;
                wzbVar.a((((xzbVar2.R - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1, rectF.left, rectF.right, pl.M(28.0f), e2, xzbVar2.p0.bottom, xzbVar2.r);
                canvas.saveLayerAlpha(xzbVar2.p0, rt7.m1, 31);
                canvas.clipPath(xzbVar2.t0);
                xzbVar2.o0.a(canvas);
                canvas.restore();
            } else if (!xzbVar2.r.isEmpty()) {
                Paint c2 = xzbVar2.o0.c(0.4f);
                if (c2 == null) {
                    c2 = xzbVar2.I0;
                    c2.setAlpha(64);
                }
                float e3 = xzbVar2.i0.e(false, wzb.c(xzbVar2.r));
                f = d2;
                wzb wzbVar2 = xzbVar2.t0;
                RectF rectF2 = xzbVar2.p0;
                wzbVar2.a((((xzbVar2.R - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1, rectF2.left, rectF2.right, pl.M(28.0f), e3, xzbVar2.p0.bottom, xzbVar2.r);
                canvas.drawPath(xzbVar2.t0, c2);
                float M = ((xzbVar2.r0.c + pl.M(3.66f)) + xzbVar2.s0.getIntrinsicWidth()) / 2.0f;
                int centerX = (int) (xzbVar2.p0.centerX() - M);
                int centerY = (int) xzbVar2.p0.centerY();
                Drawable drawable = xzbVar2.s0;
                drawable.setBounds(centerX, cq1.z(2, centerY, drawable), xzbVar2.s0.getIntrinsicWidth() + centerX, cq1.j(2, centerY, xzbVar2.s0));
                xzbVar2.s0.setAlpha(rt7.U2);
                xzbVar2.s0.draw(canvas);
                z = false;
                xzbVar2.r0.c(pl.M(3.66f) + (xzbVar2.p0.centerX() - M) + xzbVar2.s0.getIntrinsicWidth(), centerY, 0.75f, -1, canvas);
                canvas.restore();
            }
            f = d2;
            float M2 = ((xzbVar2.r0.c + pl.M(3.66f)) + xzbVar2.s0.getIntrinsicWidth()) / 2.0f;
            int centerX2 = (int) (xzbVar2.p0.centerX() - M2);
            int centerY2 = (int) xzbVar2.p0.centerY();
            Drawable drawable2 = xzbVar2.s0;
            drawable2.setBounds(centerX2, cq1.z(2, centerY2, drawable2), xzbVar2.s0.getIntrinsicWidth() + centerX2, cq1.j(2, centerY2, xzbVar2.s0));
            xzbVar2.s0.setAlpha(rt7.U2);
            xzbVar2.s0.draw(canvas);
            z = false;
            xzbVar2.r0.c(pl.M(3.66f) + (xzbVar2.p0.centerX() - M2) + xzbVar2.s0.getIntrinsicWidth(), centerY2, 0.75f, -1, canvas);
            canvas.restore();
        } else {
            f = d2;
            f2 = 1.0f;
            z = false;
        }
        if (f > 0.0f) {
            if (d2 < 1.0f) {
                f4 = 0.0f;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, xzbVar2.getWidth(), xzbVar2.getHeight(), (int) (f * 255.0f), 31);
                z2 = true;
            } else {
                f4 = 0.0f;
                canvas2 = canvas;
                z2 = z;
            }
            szb szbVar4 = xzbVar2.h;
            float f52 = szbVar4 != null ? f2 : f4;
            float d3 = szbVar4 != null ? szbVar4.k.d((xzbVar2.Q || xzbVar2.H) ? z : true) : f4;
            float f53 = xzbVar2.x1 - xzbVar2.A1;
            float M3 = pl.M(4.0f);
            if (xzbVar2.h != null) {
                canvas2.save();
                float videoHeight = xzbVar2.getVideoHeight();
                szb szbVar5 = xzbVar2.h;
                float f54 = szbVar5.g;
                long j4 = szbVar5.e;
                float f55 = j4;
                f10 = a10.x(f54, f55, d3, f4);
                float x = a10.x(szbVar5.h, f55, d3, f4);
                if (j4 <= 0) {
                    f5 = d3;
                    f6 = f52;
                    f46 = f4;
                    f8 = f46;
                } else {
                    f8 = f4;
                    f5 = d3;
                    f6 = f52;
                    f46 = (xzbVar2.z1 + xzbVar2.y1) - ((xzbVar2.f / min) * xzbVar2.v1);
                }
                float f56 = xzbVar2.y1;
                float f57 = f46 - f56;
                if (j4 <= 0) {
                    f7 = M3;
                    f11 = x;
                    f47 = f8;
                } else {
                    f7 = M3;
                    f11 = x;
                    f47 = xzbVar2.z1 + r3 + (((j4 - xzbVar2.f) / min) * xzbVar2.v1);
                }
                xzbVar2.u0.set(f57, f53 - videoHeight, f47 + f56, f53);
                float f58 = f53 - ((f7 * f6) + videoHeight);
                RectF rectF3 = xzbVar2.u0;
                float f59 = (rectF3.top * f5) + f8;
                float f60 = (rectF3.bottom * f5) + f8;
                xzbVar2.w0.rewind();
                xzbVar2.w0.addRoundRect(xzbVar2.u0, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(xzbVar2.w0);
                vzb vzbVar = xzbVar2.h.c;
                if (vzbVar != null) {
                    int i15 = vzbVar.f;
                    float f61 = i15;
                    int max2 = (int) Math.max(0.0d, Math.floor((f57 - xzbVar2.z1) / f61));
                    int min2 = (int) Math.min(xzbVar2.h.c.c, Math.ceil(((r3 - f57) - xzbVar2.z1) / f61) + 1.0d);
                    int i16 = (int) xzbVar2.u0.top;
                    boolean z9 = xzbVar2.h.c.d.size() >= min2;
                    boolean z10 = (i15 == 0 || !z9 || xzbVar2.h.b) ? false : true;
                    f48 = f58;
                    if (z10) {
                        int i17 = max2;
                        while (true) {
                            if (i17 >= Math.min(xzbVar2.h.c.d.size(), min2)) {
                                break;
                            }
                            if (((uzb) xzbVar2.h.c.d.get(i17)).a == null) {
                                z10 = false;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (!z10) {
                        if (xzbVar2.l0.c()) {
                            xzbVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (c == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(xzbVar2.u0, c);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i15 != 0) {
                        float f62 = f57;
                        int i18 = max2;
                        while (i18 < Math.min(xzbVar2.h.c.d.size(), min2)) {
                            uzb uzbVar = (uzb) xzbVar2.h.c.d.get(i18);
                            int i19 = min2;
                            if (uzbVar.a != null) {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                                xzbVar2.v0.setAlpha((int) (uzbVar.b.e(false, f2) * 255.0f));
                                canvas2.drawBitmap(uzbVar.a, f62, i16 - ((int) ((r2.getHeight() - videoHeight) / 2.0f)), xzbVar2.v0);
                            } else {
                                i14 = i18;
                                f50 = f60;
                                f51 = f59;
                            }
                            f62 += f61;
                            i18 = i14 + 1;
                            min2 = i19;
                            f60 = f50;
                            f59 = f51;
                            f2 = 1.0f;
                        }
                    }
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                    if (!z9) {
                        xzbVar2.h.c.b();
                    }
                } else {
                    f48 = f58;
                    f13 = f60;
                    f14 = f59;
                    f9 = 2.0f;
                }
                xzbVar2.x0.rewind();
                if (!xzbVar2.Y0) {
                    RectF rectF4 = pl.P;
                    int i20 = xzbVar2.z1;
                    int i21 = xzbVar2.y1;
                    float f63 = i20 + i21;
                    szb szbVar6 = xzbVar2.h;
                    float f64 = szbVar6.g;
                    float f65 = szbVar6.e;
                    int i22 = i21;
                    float f66 = xzbVar2.f;
                    float f67 = (f64 * f65) - f66;
                    float f68 = min;
                    float f69 = xzbVar2.v1;
                    float f70 = ((f67 / f68) * f69) + f63;
                    if (f64 <= f8) {
                        f49 = f69;
                        i13 = i22;
                    } else {
                        f49 = f69;
                        i13 = 0;
                    }
                    float f71 = f70 - i13;
                    float f72 = xzbVar2.x1 - xzbVar2.A1;
                    float f73 = f72 - videoHeight;
                    float f74 = szbVar6.h;
                    float f75 = ((((f65 * f74) - f66) / f68) * f49) + f63;
                    if (f74 < 1.0f) {
                        i22 = 0;
                    }
                    rectF4.set(f71, f73, f75 + i22, f72);
                    xzbVar2.x0.addRoundRect(rectF4, xzbVar2.u1, Path.Direction.CW);
                    canvas2.clipPath(xzbVar2.x0, Region.Op.DIFFERENCE);
                    canvas2.drawColor(1342177280);
                }
                canvas2.restore();
                f12 = videoHeight;
                f53 = f48;
            } else {
                f5 = d3;
                f6 = f52;
                f7 = M3;
                f8 = f4;
                f9 = 2.0f;
                f10 = f8;
                f11 = f10;
                f12 = f11;
                f13 = f12;
                f14 = f13;
            }
            if (xzbVar2.s.isEmpty()) {
                f15 = f7;
                f16 = 0.0f;
            } else {
                xzbVar2.getCollageHeight();
                int i23 = 0;
                while (i23 < xzbVar2.s.size()) {
                    szb szbVar7 = (szb) xzbVar2.s.get(i23);
                    float d4 = szbVar7.k.d((xzbVar2.Q || xzbVar2.H || xzbVar2.n != i23) ? false : true);
                    szb szbVar8 = xzbVar2.w;
                    int i24 = xzbVar2.z1;
                    int i25 = xzbVar2.y1;
                    if (szbVar7 != szbVar8) {
                        i8 = i23;
                        float f76 = min;
                        float T12 = ((((pl.T1(szbVar7.g, f8, d4) * szbVar7.e) + (szbVar7.f - xzbVar2.f)) / f76) * xzbVar2.v1) + i24 + i25;
                        paint2 = c;
                        B2 = (a10.z(pl.T1(szbVar7.h, 1.0f, d4), szbVar7.e, szbVar7.f - xzbVar2.f, f76) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1;
                        f39 = f7;
                        f40 = T12;
                    } else {
                        i8 = i23;
                        float f77 = f7;
                        paint2 = c;
                        float f78 = i24 + i25;
                        long j5 = szbVar7.f - xzbVar2.f;
                        float f79 = min;
                        f39 = f77;
                        float f80 = xzbVar2.v1;
                        float f81 = ((j5 / f79) * f80) + f78;
                        B2 = a10.B(j5 + szbVar7.e, f79, f80, f78);
                        f40 = f81;
                    }
                    canvas2.save();
                    float W1 = pl.W1(d4, pl.M(28.0f), pl.M(38.0f));
                    RectF rectF5 = szbVar7.j;
                    float f82 = xzbVar2.y1;
                    rectF5.set(f40 - f82, f53 - W1, B2 + f82, f53);
                    RectF rectF6 = szbVar7.j;
                    f14 = (rectF6.top * d4) + f14;
                    f13 = (rectF6.bottom * d4) + f13;
                    float f83 = szbVar7.f;
                    float f84 = szbVar7.g;
                    float f85 = szbVar7.e;
                    float h = cq1.h(f84, f85, f83, d4, f10);
                    f11 = cq1.h(szbVar7.h, f85, f83, d4, f11);
                    xzbVar2.y.rewind();
                    xzbVar2.y.addRoundRect(szbVar7.j, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
                    canvas2.clipPath(xzbVar2.y);
                    vzb vzbVar2 = szbVar7.c;
                    if (vzbVar2 != null) {
                        long j6 = szbVar7.e;
                        if (j6 <= 0) {
                            f41 = f53;
                            j3 = j6;
                            f43 = 0.0f;
                        } else {
                            f41 = f53;
                            j3 = j6;
                            f43 = (((szbVar7.f - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1;
                        }
                        float f86 = f43 - xzbVar2.y1;
                        if (j6 <= 0) {
                            f44 = f86;
                            f45 = 0.0f;
                        } else {
                            f44 = f86;
                            f45 = ((((szbVar7.f + j3) - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + r5;
                        }
                        int i26 = vzbVar2.f;
                        float f87 = i26;
                        int max3 = (int) Math.max(0.0d, Math.floor((f44 - ((((szbVar7.f - xzbVar2.f) / min) * xzbVar2.v1) + (xzbVar2.z1 + xzbVar2.y1))) / f87));
                        f42 = h;
                        int min3 = (int) Math.min(szbVar7.c.c, Math.ceil(((f45 + r6) - f44) / f87) + 1.0d);
                        int i27 = (int) szbVar7.j.top;
                        boolean z11 = szbVar7.c.d.size() >= min3;
                        if (z11) {
                            int i28 = max3;
                            i9 = i28;
                            while (i28 < Math.min(szbVar7.c.d.size(), min3)) {
                                if (((uzb) szbVar7.c.d.get(i28)).a == null) {
                                    z7 = false;
                                    break;
                                }
                                i28++;
                            }
                        } else {
                            i9 = max3;
                        }
                        z7 = z11;
                        if (!z7) {
                            if (xzbVar2.l0.c()) {
                                xzbVar2.m0.a(canvas2);
                                canvas2.drawColor(855638016);
                            } else if (paint2 == null) {
                                canvas2.drawColor(TLObject.FLAG_30);
                            } else {
                                z8 = z11;
                                paint3 = paint2;
                                canvas2.drawRect(szbVar7.j, paint3);
                                canvas2.drawColor(855638016);
                                if (i26 != 0) {
                                    int i29 = i9;
                                    while (i29 < Math.min(szbVar7.c.d.size(), min3)) {
                                        uzb uzbVar2 = (uzb) szbVar7.c.d.get(i29);
                                        if (uzbVar2.a != null) {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                            xzbVar2.x.setAlpha((int) (uzbVar2.b.e(false, 1.0f) * 255.0f));
                                            canvas2.drawBitmap(uzbVar2.a, f44, i12 - ((int) ((r3.getHeight() - W1) / f9)), xzbVar2.x);
                                        } else {
                                            i10 = i29;
                                            i11 = min3;
                                            i12 = i27;
                                        }
                                        f44 += f87;
                                        i29 = i10 + 1;
                                        min3 = i11;
                                        i27 = i12;
                                    }
                                }
                                if (!z8) {
                                    szbVar7.c.b();
                                }
                            }
                        }
                        z8 = z11;
                        paint3 = paint2;
                        if (i26 != 0) {
                        }
                        if (!z8) {
                        }
                    } else {
                        f41 = f53;
                        f42 = h;
                        paint3 = paint2;
                    }
                    xzbVar2.E.rewind();
                    if (!xzbVar2.Y0) {
                        RectF rectF7 = pl.P;
                        int i30 = xzbVar2.z1;
                        int i31 = xzbVar2.y1;
                        float f88 = i30 + i31;
                        float f89 = szbVar7.g;
                        int i32 = i31;
                        float f90 = szbVar7.e;
                        float f91 = f89 * f90;
                        float f92 = xzbVar2.f;
                        float f93 = f91 - f92;
                        float f94 = szbVar7.f;
                        float f95 = f93 + f94;
                        float f96 = min;
                        float f97 = f95 / f96;
                        float f98 = xzbVar2.v1;
                        float f99 = ((f97 * f98) + f88) - (f89 <= 0.0f ? i32 : 0);
                        RectF rectF8 = szbVar7.j;
                        float f100 = rectF8.top;
                        float f101 = szbVar7.h;
                        float f102 = (((((f90 * f101) - f92) + f94) / f96) * f98) + f88;
                        if (f101 < 1.0f) {
                            i32 = 0;
                        }
                        rectF7.set(f99, f100, f102 + i32, rectF8.bottom);
                        xzbVar2.E.addRoundRect(rectF7, xzbVar2.u1, Path.Direction.CW);
                        canvas2.clipPath(xzbVar2.E, Region.Op.DIFFERENCE);
                        canvas2.drawColor(1342177280);
                    }
                    canvas2.restore();
                    f53 = f41 - ((f39 * 1.0f) + W1);
                    i23 = i8 + 1;
                    c = paint3;
                    f7 = f39;
                    f10 = f42;
                    f8 = 0.0f;
                }
                f15 = f7;
                f16 = 1.0f;
            }
            Paint paint4 = c;
            float d5 = xzbVar2.d0.d(xzbVar2.F);
            float d6 = xzbVar2.e0.d(xzbVar2.F && xzbVar2.H);
            float roundHeight = xzbVar2.getRoundHeight() * d5;
            float f103 = ((xzbVar2.h == null && !xzbVar2.O && xzbVar2.s.isEmpty()) ? 1.0f : d6) * d5;
            if (d5 > 0.0f) {
                long j7 = xzbVar2.J;
                float f104 = j7;
                float f105 = xzbVar2.K;
                f18 = f16;
                float f106 = xzbVar2.I;
                float h2 = cq1.h(f105, f106, f104, f103, f10);
                f11 = cq1.h(xzbVar2.L, f106, f104, f103, f11);
                szb szbVar9 = xzbVar2.h;
                int i33 = xzbVar2.z1;
                int i34 = xzbVar2.y1;
                if (szbVar9 != null) {
                    float f107 = min;
                    float T13 = ((((pl.T1(f105, 0.0f, d6) * xzbVar2.I) + (j7 - xzbVar2.f)) / f107) * xzbVar2.v1) + i33 + i34;
                    f17 = d6;
                    B = (a10.z(pl.T1(xzbVar2.L, 1.0f, d6), xzbVar2.I, xzbVar2.J - xzbVar2.f, f107) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1;
                    f35 = T13;
                } else {
                    f17 = d6;
                    float f108 = i33 + i34;
                    long j8 = j7 - xzbVar2.f;
                    float f109 = min;
                    float f110 = xzbVar2.v1;
                    float f111 = ((j8 / f109) * f110) + f108;
                    B = a10.B(j8 + r12, f109, f110, f108);
                    f35 = f111;
                }
                RectF rectF9 = xzbVar2.y0;
                float f112 = xzbVar2.y1;
                rectF9.set(f35 - f112, f53 - roundHeight, B + f112, f53);
                float f113 = f53 - ((f15 * d5) + roundHeight);
                RectF rectF10 = xzbVar2.y0;
                f14 = (rectF10.top * f103) + f14;
                f13 = (rectF10.bottom * f103) + f13;
                xzbVar2.z0.rewind();
                xzbVar2.z0.addRoundRect(xzbVar2.y0, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(xzbVar2.z0);
                vzb vzbVar3 = xzbVar2.N;
                if (vzbVar3 != null) {
                    int i35 = (xzbVar2.I > 0L ? 1 : (xzbVar2.I == 0L ? 0 : -1));
                    if (i35 <= 0) {
                        i6 = i35;
                        f36 = f113;
                        f38 = 0.0f;
                    } else {
                        i6 = i35;
                        f36 = f113;
                        f38 = (((xzbVar2.J - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1;
                    }
                    float f114 = xzbVar2.y1;
                    float f115 = f38 - f114;
                    float f116 = (i6 <= 0 ? 0.0f : xzbVar2.z1 + r4 + ((((xzbVar2.J + r7) - xzbVar2.f) / min) * xzbVar2.v1)) + f114;
                    int i36 = vzbVar3.f;
                    float f117 = f115 - (xzbVar2.h != null ? (((xzbVar2.J - xzbVar2.f) / min) * xzbVar2.v1) + (r7 + xzbVar2.y1) : xzbVar2.z1);
                    float f118 = i36;
                    int max4 = (int) Math.max(0.0d, Math.floor(f117 / f118));
                    int min4 = (int) Math.min(xzbVar2.N.c, Math.ceil((f116 - f115) / f118) + 1.0d);
                    int i37 = (int) xzbVar2.y0.top;
                    boolean z12 = xzbVar2.N.d.size() >= min4;
                    if (z12) {
                        for (int i38 = max4; i38 < Math.min(xzbVar2.N.d.size(), min4); i38++) {
                            if (((uzb) xzbVar2.N.d.get(i38)).a == null) {
                                z5 = false;
                                break;
                            }
                        }
                    }
                    z5 = z12;
                    if (!z5) {
                        if (xzbVar2.l0.c()) {
                            xzbVar2.m0.a(canvas2);
                            canvas2.drawColor(855638016);
                        } else if (paint4 == null) {
                            canvas2.drawColor(TLObject.FLAG_30);
                        } else {
                            canvas2.drawRect(xzbVar2.y0, paint4);
                            canvas2.drawColor(855638016);
                        }
                    }
                    if (i36 != 0) {
                        float f119 = f115;
                        while (max4 < Math.min(xzbVar2.N.d.size(), min4)) {
                            uzb uzbVar3 = (uzb) xzbVar2.N.d.get(max4);
                            if (uzbVar3.a != null) {
                                i7 = min4;
                                z6 = z12;
                                xzbVar2.v0.setAlpha((int) (uzbVar3.b.e(false, 1.0f) * 255.0f));
                                canvas2.drawBitmap(uzbVar3.a, f119, i37 - ((int) ((r2.getHeight() - roundHeight) / f9)), xzbVar2.v0);
                            } else {
                                i7 = min4;
                                z6 = z12;
                            }
                            f119 += f118;
                            max4++;
                            min4 = i7;
                            z12 = z6;
                        }
                    }
                    if (!z12) {
                        xzbVar2.N.b();
                    }
                } else {
                    f36 = f113;
                }
                xzbVar2.x0.rewind();
                RectF rectF11 = pl.P;
                int i39 = xzbVar2.z1;
                int i40 = xzbVar2.y1;
                float f120 = i39 + i40;
                float f121 = xzbVar2.K;
                float f122 = xzbVar2.I;
                float f123 = xzbVar2.f;
                float f124 = xzbVar2.J;
                float f125 = ((f121 * f122) - f123) + f124;
                float f126 = min;
                float f127 = xzbVar2.v1;
                float f128 = ((f125 / f126) * f127) + f120;
                if (f121 <= 0.0f) {
                    f37 = f127;
                    i5 = i40;
                } else {
                    f37 = f127;
                    i5 = 0;
                }
                float f129 = (1.0f - f17) * i40;
                float f130 = (f128 - i5) - f129;
                RectF rectF12 = xzbVar2.y0;
                float f131 = rectF12.top;
                float f132 = xzbVar2.L;
                rectF11.set(f130, f131, (((((f122 * f132) - f123) + f124) / f126) * f37) + f120 + (f132 >= 1.0f ? i40 : 0) + f129, rectF12.bottom);
                xzbVar2.x0.addRoundRect(rectF11, xzbVar2.u1, Path.Direction.CW);
                canvas2.clipPath(xzbVar2.x0, Region.Op.DIFFERENCE);
                canvas2.drawColor(1342177280);
                canvas2.restore();
                f53 = f36;
                f10 = h2;
            } else {
                f17 = d6;
                f18 = f16;
            }
            float d7 = xzbVar2.f0.d(xzbVar2.O);
            float d8 = xzbVar2.g0.d(xzbVar2.O && xzbVar2.Q);
            float audioHeight = xzbVar2.getAudioHeight() * d7;
            float f133 = ((xzbVar2.h == null && !xzbVar2.F && xzbVar2.s.isEmpty()) ? 1.0f : d8) * d7;
            if (d7 > 0.0f) {
                float f134 = xzbVar2.R;
                float f135 = xzbVar2.T;
                float f136 = xzbVar2.S;
                float h3 = cq1.h(f135, f136, f134, f133, f10);
                float h4 = cq1.h(xzbVar2.U, f136, f134, f133, f11);
                Paint c3 = xzbVar2.n0.c(d7);
                canvas2.save();
                if (xzbVar2.h == null && !xzbVar2.F && xzbVar2.s.isEmpty()) {
                    float f137 = xzbVar2.z1 + xzbVar2.y1;
                    paint = paint4;
                    long j9 = xzbVar2.R - xzbVar2.f;
                    float f138 = min;
                    float f139 = xzbVar2.v1;
                    z3 = a10.B(j9 + xzbVar2.S, f138, f139, f137);
                    T1 = ((j9 / f138) * f139) + f137;
                    f32 = d8;
                } else {
                    paint = paint4;
                    float f140 = min;
                    f32 = d8;
                    T1 = xzbVar2.z1 + xzbVar2.y1 + ((((pl.T1(xzbVar2.T, 0.0f, d8) * xzbVar2.S) + (xzbVar2.R - xzbVar2.f)) / f140) * xzbVar2.v1);
                    z3 = (a10.z(pl.T1(xzbVar2.U, 1.0f, d8), xzbVar2.S, xzbVar2.R - xzbVar2.f, f140) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1;
                }
                RectF rectF13 = xzbVar2.G0;
                float f141 = xzbVar2.y1;
                rectF13.set(T1 - f141, f53 - audioHeight, f141 + z3, f53);
                RectF rectF14 = xzbVar2.G0;
                f14 = (rectF14.top * f133) + f14;
                f13 = (rectF14.bottom * f133) + f13;
                xzbVar2.H0.rewind();
                xzbVar2.H0.addRoundRect(xzbVar2.G0, pl.M(8.0f), pl.M(8.0f), Path.Direction.CW);
                canvas2.clipPath(xzbVar2.H0);
                rm0 rm0Var3 = xzbVar2.l0;
                if (rm0Var3 != null && rm0Var3.c()) {
                    xzbVar2.m0.a(canvas2);
                    canvas2.drawColor(lvb.p1(d7, 855638016));
                } else if (c3 == null) {
                    canvas2.drawColor(lvb.p1(d7, TLObject.FLAG_30));
                } else {
                    canvas2.drawRect(xzbVar2.G0, c3);
                    canvas2.drawColor(lvb.p1(d7, 855638016));
                }
                if (xzbVar2.b0 == null || (rm0Var = xzbVar2.l0) == null || !rm0Var.c()) {
                    j2 = min;
                    f33 = f32;
                    z4 = true;
                    if (xzbVar2.b0 != null && c3 != null) {
                        Paint c4 = xzbVar2.o0.c(d7 * 0.4f);
                        if (c4 == null) {
                            c4 = xzbVar2.I0;
                            c4.setAlpha((int) (64.0f * d7));
                        }
                        float e4 = xzbVar2.h0.e(!xzbVar2.V, xzbVar2.b0.e);
                        qzb qzbVar = xzbVar2.b0;
                        xzbVar2.V = qzbVar.c > 0;
                        xzbVar2.J0.b((((xzbVar2.R - xzbVar2.f) / j2) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1, T1, z3, f33, j2, audioHeight, e4, xzbVar2.G0.bottom, qzbVar);
                        min = j2;
                        canvas2.drawPath(xzbVar2.J0, c4);
                        if (f33 >= 1.0f) {
                            int i41 = xzbVar2.z1;
                            float f142 = xzbVar2.y1 + i41;
                            float f143 = xzbVar2.R - xzbVar2.f;
                            float f144 = xzbVar2.T;
                            float f145 = xzbVar2.S;
                            float f146 = min;
                            float f147 = xzbVar2.v1;
                            float f148 = ((((f144 * f145) + f143) / f146) * f147) + f142;
                            float f149 = ((((xzbVar2.U * f145) + f143) / f146) * f147) + f142;
                            float min5 = (Math.min(xzbVar2.w1 - xzbVar2.z1, f149) + Math.max(i41, f148)) / f9;
                            float centerY3 = xzbVar2.G0.centerY();
                            float max5 = Math.max(0.0f, (Math.min(xzbVar2.w1 - xzbVar2.z1, f149) - Math.max(xzbVar2.z1, f148)) - pl.M(24.0f));
                            float O = pl.O(13.0f) + ((xzbVar2.N0 == null && xzbVar2.R0 == null) ? 0.0f : xzbVar2.S0 + pl.O(9.66f) + pl.O(3.11f) + xzbVar2.O0);
                            boolean z13 = O < max5 ? z4 : false;
                            float min6 = min5 - (Math.min(O, max5) / f9);
                            xzbVar2.L0.setBounds((int) min6, (int) (centerY3 - (pl.M(13.0f) / f9)), (int) (pl.M(13.0f) + min6), (int) ((pl.M(13.0f) / f9) + centerY3));
                            float f150 = 1.0f - f33;
                            float f151 = f150 * 255.0f;
                            xzbVar2.L0.setAlpha((int) f151);
                            xzbVar2.L0.draw(canvas2);
                            float O2 = pl.O(16.11f) + min6;
                            f19 = d7;
                            boolean z14 = z13;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                            f20 = f33;
                            f21 = f6;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, xzbVar2.w1, xzbVar2.x1, rt7.d4, 31);
                            float min7 = Math.min(f149, xzbVar2.w1) - pl.M(12.0f);
                            canvas2.clipRect(O2, 0.0f, min7, xzbVar2.x1);
                            if (xzbVar2.N0 != null) {
                                canvas2.save();
                                io9.m(xzbVar2.N0.getHeight(), 2.0f, centerY3, O2 - xzbVar2.P0, canvas2);
                                xzbVar2.M0.setAlpha((int) (f151 * f19));
                                xzbVar2.N0.draw(canvas2);
                                canvas2.restore();
                                f34 = xzbVar2.O0 + O2;
                            } else {
                                f34 = O2;
                            }
                            if (xzbVar2.N0 != null && xzbVar2.R0 != null) {
                                float O3 = pl.O(3.66f) + f34;
                                int alpha = xzbVar2.K0.getAlpha();
                                xzbVar2.K0.setAlpha((int) (alpha * f150));
                                canvas2.drawCircle(pl.M(1.0f) + O3, centerY3, pl.M(1.0f), xzbVar2.K0);
                                xzbVar2.K0.setAlpha(alpha);
                                f34 = pl.O(2.0f) + O3 + pl.O(4.0f);
                            }
                            if (xzbVar2.R0 != null) {
                                canvas2.save();
                                io9.m(xzbVar2.R0.getHeight(), 2.0f, centerY3, f34 - xzbVar2.T0, canvas2);
                                xzbVar2.Q0.setAlpha((int) (f151 * f19));
                                xzbVar2.R0.draw(canvas2);
                                canvas2.restore();
                            }
                            if (!z14) {
                                xzbVar2.V0.reset();
                                xzbVar2.V0.postScale(pl.O(8.0f) / 16.0f, 1.0f);
                                xzbVar2.V0.postTranslate(min7 - pl.M(8.0f), 0.0f);
                                xzbVar2.U0.setLocalMatrix(xzbVar2.V0);
                                RectF rectF15 = xzbVar2.G0;
                                canvas2.drawRect(min7 - pl.M(8.0f), rectF15.top, min7, rectF15.bottom, xzbVar2.W0);
                            }
                            canvas.restore();
                        } else {
                            f19 = d7;
                            f20 = f33;
                            f21 = f6;
                            f22 = f5;
                            f23 = 0.0f;
                            d = 0.0d;
                        }
                        canvas.restore();
                        f10 = h3;
                        f11 = h4;
                    }
                } else {
                    z4 = true;
                    float e5 = xzbVar2.h0.e(!xzbVar2.V, xzbVar2.b0.e);
                    qzb qzbVar2 = xzbVar2.b0;
                    xzbVar2.V = qzbVar2.c > 0;
                    f33 = f32;
                    xzbVar2.J0.b((((xzbVar2.R - xzbVar2.f) / min) * xzbVar2.v1) + xzbVar2.z1 + xzbVar2.y1, T1, z3, f33, min, audioHeight, e5, xzbVar2.G0.bottom, qzbVar2);
                    j2 = min;
                    canvas2.saveLayerAlpha(xzbVar2.G0, rt7.m1, 31);
                    canvas2.clipPath(xzbVar2.J0);
                    xzbVar2.o0.a(canvas2);
                    canvas2.restore();
                }
                min = j2;
                if (f33 >= 1.0f) {
                }
                canvas.restore();
                f10 = h3;
                f11 = h4;
            } else {
                paint = paint4;
                f19 = d7;
                f20 = d8;
                f21 = f6;
                f22 = f5;
                f23 = 0.0f;
                d = 0.0d;
            }
            float f152 = f13;
            float f153 = f14;
            float f154 = xzbVar2.z1 + xzbVar2.y1;
            float f155 = xzbVar2.f;
            float f156 = min;
            float f157 = xzbVar2.v1;
            float f158 = (((f10 - f155) / f156) * f157) + f154;
            float f159 = (((f11 - f155) / f156) * f157) + f154;
            if (!xzbVar2.s.isEmpty()) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
                f19 = f18;
            } else if (xzbVar2.O && xzbVar2.h == null) {
                f25 = f23;
                f26 = d5;
                f24 = f19;
            } else {
                float f160 = f19;
                f19 = Math.max(f21, d5);
                f24 = f160;
                f25 = f23;
                f26 = d5;
            }
            if (f24 > d || f26 > d || f21 > d || f18 > d) {
                if (xzbVar2.h == null && !xzbVar2.F && xzbVar2.s.isEmpty()) {
                    f27 = f20;
                    f28 = f24 * pl.T1(0.6f, 1.0f, f27);
                } else {
                    f27 = f20;
                    f28 = 1.0f;
                }
                Paint paint5 = paint;
                xzbVar2.d(canvas, paint5, f153, f152, f158, f159, f28 * f19);
                szb szbVar10 = xzbVar2.h;
                if (szbVar10 != null && ((xzbVar2.O || xzbVar2.F) && (f27 > f25 || f17 > f25))) {
                    float f161 = xzbVar2.x1 - xzbVar2.A1;
                    float f162 = xzbVar2.y1 + xzbVar2.z1;
                    float f163 = szbVar10.g;
                    float f164 = szbVar10.e;
                    float f165 = xzbVar2.f;
                    float f166 = xzbVar2.v1;
                    float f167 = ((((szbVar10.h * f164) - f165) / f156) * f166) + f162;
                    canvas3 = canvas;
                    xzbVar2.d(canvas3, paint5, f161 - f12, f161, ((((f163 * f164) - f165) / f156) * f166) + f162, f167, 0.8f);
                } else if (xzbVar2.w != null) {
                    i4 = 1;
                    if (xzbVar2.s.size() > 1) {
                        szb szbVar11 = xzbVar2.w;
                        RectF rectF16 = szbVar11.j;
                        float f168 = rectF16.top;
                        float f169 = rectF16.bottom;
                        float f170 = xzbVar2.y1 + xzbVar2.z1;
                        float f171 = szbVar11.f;
                        float f172 = szbVar11.g;
                        float f173 = szbVar11.e;
                        float f174 = xzbVar2.f;
                        float f175 = xzbVar2.v1;
                        float f176 = (((((f172 * f173) + f171) - f174) / f156) * f175) + f170;
                        float f177 = (((((szbVar11.h * f173) + f171) - f174) / f156) * f175) + f170;
                        canvas3 = canvas;
                        xzbVar2.d(canvas3, paint5, f168, f169, f176, f177, 0.8f);
                    } else {
                        canvas3 = canvas;
                    }
                    xzbVar = xzbVar2;
                    if (xzbVar.c0 > i4 && (szbVar3 = xzbVar.h) != null) {
                        float f178 = szbVar3.e;
                        float f179 = szbVar3.h;
                        float f180 = szbVar3.g;
                        j = (long) ((f179 - f180) * f178);
                        if (j > 68999) {
                            float f181 = xzbVar.z1 + xzbVar.y1;
                            i = i4;
                            float f182 = xzbVar.f;
                            float f183 = xzbVar.v1;
                            float f184 = ((((f180 * f178) - f182) / f156) * f183) + f181;
                            float f185 = ((((f179 * f178) - f182) / f156) * f183) + f181;
                            canvas3.save();
                            float f186 = xzbVar.x1 - xzbVar.A1;
                            canvas3.clipRect(f184, f186 - f12, f185, f186);
                            xzbVar.A0.setAlpha((int) (pl.T1(0.8f, 1.0f, f22) * 255.0f));
                            long j10 = 59000;
                            int min8 = (int) Math.min(xzbVar.c0 - 1, j / 59000);
                            int i42 = i;
                            while (i42 <= min8) {
                                if (Math.min(j10, j - (i42 * j10)) < 1000) {
                                    break;
                                }
                                float f187 = xzbVar.z1 + xzbVar.y1;
                                szb szbVar12 = xzbVar.h;
                                float f188 = ((((((long) (szbVar12.e * szbVar12.g)) + r2) - xzbVar.f) / f156) * xzbVar.v1) + f187;
                                Canvas canvas4 = canvas3;
                                canvas4.drawRect(f188, (xzbVar.x1 - xzbVar.A1) - f12, pl.M(1.0f) + f188, xzbVar.x1 - xzbVar.A1, xzbVar.A0);
                                canvas3 = canvas4;
                                StringBuilder sb = new StringBuilder("#");
                                i42++;
                                sb.append(i42);
                                canvas3.drawText(sb.toString(), f188 + pl.M(2.0f), ((xzbVar.x1 - xzbVar.A1) - f12) + pl.M(14.0f), xzbVar.F0);
                                j10 = 59000;
                            }
                            canvas3.restore();
                            e = xzbVar.c1.e(false, f25);
                            float contentHeight = ((xzbVar.x1 - xzbVar.getContentHeight()) + xzbVar.A1) - pl.O(2.3f);
                            float O4 = (xzbVar.x1 - xzbVar.A1) + pl.O(4.3f);
                            if (e > 0.0f) {
                                long j11 = xzbVar.d1;
                                if (j11 == -1) {
                                    szb szbVar13 = xzbVar.h;
                                    if (szbVar13 != null) {
                                        j11 = (long) (szbVar13.e * szbVar13.h);
                                    } else {
                                        szb szbVar14 = xzbVar.w;
                                        if (szbVar14 != null) {
                                            j11 = (long) ((szbVar14.h - szbVar14.g) * szbVar14.e);
                                        } else {
                                            if (xzbVar.F) {
                                                f30 = xzbVar.I;
                                                f31 = xzbVar.L;
                                            } else {
                                                f30 = xzbVar.S;
                                                f31 = xzbVar.U;
                                            }
                                            j11 = (long) (f30 * f31);
                                        }
                                    }
                                }
                                Canvas canvas5 = canvas3;
                                f29 = contentHeight;
                                xzbVar2 = xzbVar;
                                xzbVar2.c(f29, O4, e * f19, j11, canvas5);
                            } else {
                                f29 = contentHeight;
                                xzbVar2 = xzbVar;
                            }
                            xzbVar2.c(f29, O4, (1.0f - e) * f19, xzbVar2.e, canvas);
                        }
                    }
                    i = i4;
                    e = xzbVar.c1.e(false, f25);
                    float contentHeight2 = ((xzbVar.x1 - xzbVar.getContentHeight()) + xzbVar.A1) - pl.O(2.3f);
                    float O42 = (xzbVar.x1 - xzbVar.A1) + pl.O(4.3f);
                    if (e > 0.0f) {
                    }
                    xzbVar2.c(f29, O42, (1.0f - e) * f19, xzbVar2.e, canvas);
                } else {
                    canvas3 = canvas;
                }
                xzbVar = xzbVar2;
                i4 = 1;
                if (xzbVar.c0 > i4) {
                    float f1782 = szbVar3.e;
                    float f1792 = szbVar3.h;
                    float f1802 = szbVar3.g;
                    j = (long) ((f1792 - f1802) * f1782);
                    if (j > 68999) {
                    }
                }
                i = i4;
                e = xzbVar.c1.e(false, f25);
                float contentHeight22 = ((xzbVar.x1 - xzbVar.getContentHeight()) + xzbVar.A1) - pl.O(2.3f);
                float O422 = (xzbVar.x1 - xzbVar.A1) + pl.O(4.3f);
                if (e > 0.0f) {
                }
                xzbVar2.c(f29, O422, (1.0f - e) * f19, xzbVar2.e, canvas);
            } else {
                i = 1;
            }
            if (z2) {
                canvas.restore();
            }
        } else {
            i = 1;
        }
        if (xzbVar2.n1) {
            float f189 = 1.0f / (1000.0f / pl.r);
            float f190 = xzbVar2.o1;
            long M4 = (long) ((pl.M(32.0f) / xzbVar2.v1) * min * f189 * f190);
            if (xzbVar2.Y0) {
                xzbVar2.o1 = (f189 * 0.25f) + f190;
            }
            int i43 = xzbVar2.i1;
            if (i43 == 4 && (szbVar2 = xzbVar2.h) != null) {
                float f191 = szbVar2.g;
                long j12 = xzbVar2.f;
                long j13 = szbVar2.e;
                float f192 = j13;
                if (f191 < j12 / f192) {
                    i3 = -1;
                } else if (szbVar2.h > (j12 + min) / f192) {
                    i3 = i;
                } else {
                    xzbVar2.o1 = 1.0f;
                    i3 = 0;
                }
                long j14 = i3 * M4;
                xzbVar2.f = Utilities.k(j12 + j14, j13 - min, 0L);
                xzbVar2.e += j14;
                szb szbVar15 = xzbVar2.h;
                float f193 = (r3 - j12) / szbVar15.e;
                if (f193 > 0.0f) {
                    f3 = 1.0f;
                    max = Math.min(1.0f - szbVar15.h, f193);
                } else {
                    f3 = 1.0f;
                    max = Math.max(0.0f - szbVar15.g, f193);
                }
                szb szbVar16 = xzbVar2.h;
                szbVar16.g = Utilities.i(szbVar16.g + max, f3, 0.0f);
                szb szbVar17 = xzbVar2.h;
                szbVar17.h = Utilities.i(szbVar17.h + max, f3, 0.0f);
                rzb rzbVar = xzbVar2.a;
                if (rzbVar != null) {
                    rzbVar.X(false, xzbVar2.h.g);
                    xzbVar2.a.Q1(xzbVar2.h.h);
                }
                xzbVar2.invalidate();
            } else if (i43 == 8) {
                float f194 = xzbVar2.T;
                long j15 = xzbVar2.R;
                float f195 = (-j15) + 100;
                long j16 = xzbVar2.S;
                float f196 = j16;
                if (f194 < f195 / f196) {
                    i2 = -1;
                } else if (xzbVar2.U >= ((r8 + min) - 100) / f196) {
                    i2 = i;
                } else {
                    xzbVar2.o1 = 1.0f;
                    i2 = 0;
                }
                if (i2 != 0) {
                    if (xzbVar2.Q && (szbVar = xzbVar2.h) != null) {
                        long j17 = j15 - (i2 * M4);
                        float f197 = szbVar.h;
                        float f198 = szbVar.e;
                        k = Utilities.k(j17, (long) ((f197 * f198) - (f194 * f196)), (long) ((szbVar.g * f198) - (xzbVar2.U * f196)));
                        xzbVar2.R = k;
                    } else if (xzbVar2.H && xzbVar2.F) {
                        long j18 = j15 - (i2 * M4);
                        float f199 = xzbVar2.L;
                        float f200 = xzbVar2.I;
                        k = Utilities.k(j18, (long) ((f199 * f200) - (f194 * f196)), (long) ((xzbVar2.K * f200) - (xzbVar2.U * f196)));
                        xzbVar2.R = k;
                    } else {
                        k = Utilities.k(j15 - (i2 * M4), 0L, -(j16 - Math.min(xzbVar2.getBaseDuration(), xzbVar2.getMaxScrollDuration())));
                        xzbVar2.R = k;
                    }
                    float f201 = (-(k - j15)) / xzbVar2.S;
                    float min9 = f201 > 0.0f ? Math.min(1.0f - xzbVar2.U, f201) : Math.max(0.0f - xzbVar2.T, f201);
                    if (xzbVar2.h == null) {
                        float f202 = xzbVar2.e;
                        float f203 = xzbVar2.S;
                        xzbVar2.e = (long) Utilities.i((min9 * f203) + f202, f203, 0.0f);
                    }
                    xzbVar2.T = Utilities.i(xzbVar2.T + min9, 1.0f, 0.0f);
                    xzbVar2.U = Utilities.i(xzbVar2.U + min9, 1.0f, 0.0f);
                    rzb rzbVar2 = xzbVar2.a;
                    if (rzbVar2 != null) {
                        rzbVar2.F1(xzbVar2.T);
                        xzbVar2.a.t1(xzbVar2.U);
                        xzbVar2.a.C(xzbVar2.e, false);
                    }
                    xzbVar2.invalidate();
                } else {
                    xzbVar2.o1 = 1.0f;
                }
            } else {
                xzbVar2.o1 = 1.0f;
            }
        } else {
            xzbVar2.o1 = 1.0f;
        }
        int contentHeight3 = xzbVar2.getContentHeight();
        if (xzbVar2.c != contentHeight3) {
            xzbVar2.c = contentHeight3;
            Runnable runnable = xzbVar2.d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void e(ViewGroup viewGroup, hvb hvbVar, rm0 rm0Var, oib oibVar) {
        int i;
        int i2 = this.k1;
        final byte b = 0;
        final byte b2 = 2;
        try {
            if (i2 == 2 && this.O) {
                jua juaVar = new jua(getContext(), 0);
                juaVar.b = 0.0f;
                juaVar.c = 1.5f;
                juaVar.c(this.W);
                juaVar.h = new fkc(this) { // from class: pzb
                    public final /* synthetic */ xzb b;

                    {
                        this.b = this;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        xzb xzbVar = this.b;
                        Float f = (Float) obj;
                        switch (b3) {
                            case 0:
                                xzbVar.getClass();
                                xzbVar.W = f.floatValue();
                                rzb rzbVar = xzbVar.a;
                                if (rzbVar != null) {
                                    rzbVar.y(f.floatValue());
                                    break;
                                }
                                break;
                            case 1:
                                xzbVar.getClass();
                                xzbVar.M = f.floatValue();
                                rzb rzbVar2 = xzbVar.a;
                                if (rzbVar2 != null) {
                                    rzbVar2.i(f.floatValue());
                                    break;
                                }
                                break;
                            default:
                                xzbVar.h.i = f.floatValue();
                                rzb rzbVar3 = xzbVar.a;
                                if (rzbVar3 != null) {
                                    rzbVar3.I0(f.floatValue());
                                    break;
                                }
                                break;
                        }
                    }
                };
                long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                int i3 = this.w1;
                int i4 = this.z1;
                int i5 = this.y1;
                float min2 = Math.min((i3 - i4) - i5, ((((pl.T1(this.U, 1.0f, this.g0.c) * this.S) + (this.R - this.f)) / min) * this.v1) + i4 + i5);
                ny5 I = ny5.I(viewGroup, hvbVar, this);
                I.q(juaVar);
                I.o(true);
                I.b(R.drawable.msg_delete, ag6.M0(2131744318, null), new ozb(this, (byte) 1), false);
                I.Y(5);
                I.k0 = true;
                I.d0((-(this.w1 - min2)) + pl.M(18.0f), this.G0.top);
                I.c0();
                I.U(rm0Var, -oibVar.getX(), -oibVar.getY());
                performHapticFeedback(0, 1);
            } else {
                final byte b3 = 1;
                if (i2 == 1 && this.F) {
                    jua juaVar2 = new jua(getContext(), 0);
                    juaVar2.b = 0.0f;
                    juaVar2.c = 1.5f;
                    juaVar2.c(this.M);
                    juaVar2.h = new fkc(this) { // from class: pzb
                        public final /* synthetic */ xzb b;

                        {
                            this.b = this;
                        }

                        @Override // fkc
                        public final void a(Object obj) {
                            byte b32 = b3;
                            xzb xzbVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    xzbVar.getClass();
                                    xzbVar.W = f.floatValue();
                                    rzb rzbVar = xzbVar.a;
                                    if (rzbVar != null) {
                                        rzbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    xzbVar.getClass();
                                    xzbVar.M = f.floatValue();
                                    rzb rzbVar2 = xzbVar.a;
                                    if (rzbVar2 != null) {
                                        rzbVar2.i(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    xzbVar.h.i = f.floatValue();
                                    rzb rzbVar3 = xzbVar.a;
                                    if (rzbVar3 != null) {
                                        rzbVar3.I0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    long min3 = Math.min(getBaseDuration(), getMaxScrollDuration());
                    int i6 = this.w1;
                    int i7 = this.z1;
                    int i8 = this.y1;
                    float min4 = Math.min((i6 - i7) - i8, ((((pl.T1(this.L, 1.0f, this.e0.c) * this.I) + (this.J - this.f)) / min3) * this.v1) + i7 + i8);
                    ny5 I2 = ny5.I(viewGroup, hvbVar, this);
                    I2.q(juaVar2);
                    I2.o(true);
                    I2.b(R.drawable.msg_delete, ag6.M0(2131744082, null), new ozb(this, b2), false);
                    I2.Y(5);
                    I2.k0 = true;
                    I2.d0((-(this.w1 - min4)) + pl.M(18.0f), this.y0.top);
                    I2.c0();
                    I2.U(rm0Var, -oibVar.getX(), -oibVar.getY());
                    performHapticFeedback(0, 1);
                } else if (i2 == 0 && this.h != null) {
                    jua juaVar3 = new jua(getContext(), 0);
                    juaVar3.b = 0.0f;
                    juaVar3.c = 1.5f;
                    juaVar3.c(this.h.i);
                    juaVar3.h = new fkc(this) { // from class: pzb
                        public final /* synthetic */ xzb b;

                        {
                            this.b = this;
                        }

                        @Override // fkc
                        public final void a(Object obj) {
                            byte b32 = b2;
                            xzb xzbVar = this.b;
                            Float f = (Float) obj;
                            switch (b32) {
                                case 0:
                                    xzbVar.getClass();
                                    xzbVar.W = f.floatValue();
                                    rzb rzbVar = xzbVar.a;
                                    if (rzbVar != null) {
                                        rzbVar.y(f.floatValue());
                                        break;
                                    }
                                    break;
                                case 1:
                                    xzbVar.getClass();
                                    xzbVar.M = f.floatValue();
                                    rzb rzbVar2 = xzbVar.a;
                                    if (rzbVar2 != null) {
                                        rzbVar2.i(f.floatValue());
                                        break;
                                    }
                                    break;
                                default:
                                    xzbVar.h.i = f.floatValue();
                                    rzb rzbVar3 = xzbVar.a;
                                    if (rzbVar3 != null) {
                                        rzbVar3.I0(f.floatValue());
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ny5 I3 = ny5.I(viewGroup, hvbVar, this);
                    I3.q(juaVar3);
                    I3.Y(5);
                    I3.k0 = true;
                    I3.d0(pl.M(18.0f), this.u0.top);
                    I3.c0();
                    I3.U(rm0Var, -oibVar.getX(), -oibVar.getY());
                    performHapticFeedback(0, 1);
                } else {
                    if (i2 != 3 || (i = this.l1) < 0) {
                        return;
                    }
                    ArrayList arrayList = this.s;
                    if (i >= arrayList.size()) {
                        return;
                    }
                    szb szbVar = (szb) arrayList.get(this.l1);
                    jua juaVar4 = new jua(getContext(), 0);
                    juaVar4.b = 0.0f;
                    juaVar4.c = 1.5f;
                    juaVar4.c(szbVar.i);
                    juaVar4.h = new xx9(this, szbVar, (byte) 19);
                    ny5 I4 = ny5.I(viewGroup, hvbVar, this);
                    I4.q(juaVar4);
                    I4.Y(5);
                    I4.k0 = true;
                    I4.d0(pl.M(18.0f), szbVar.j.top);
                    I4.c0();
                    I4.U(rm0Var, -oibVar.getX(), -oibVar.getY());
                    performHapticFeedback(0, 1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final long f() {
        return this.c0 * 59000;
    }

    public final long g() {
        return (long) Math.max(1000.0f, Math.min(getBaseDuration(), 59000L) * 0.15f);
    }

    public int getContentHeight() {
        return (int) (this.A1 + (this.h != null ? getVideoHeight() + pl.M(4.0f) : 0.0f) + (this.s.isEmpty() ? 0.0f : getCollageHeight() + pl.M(4.0f)) + (this.F ? getRoundHeight() + pl.M(4.0f) : 0.0f) + (this.O ? pl.M(4.0f) + getAudioHeight() : 0.0f) + this.A1);
    }

    public int getMaxCount() {
        return this.c0;
    }

    public long getMaxScrollDuration() {
        if (this.s.isEmpty()) {
            return Math.max(120000L, (long) (f() * 1.5f));
        }
        return 70000L;
    }

    public int getTimelineHeight() {
        return pl.W1(this.j0.c, pl.M(28.0f) + this.A1 + this.A1, getContentHeight());
    }

    public final void h(float f) {
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        long k2;
        szb szbVar = this.h;
        if (szbVar == null && !this.F) {
            long j5 = this.R;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.R = k3;
            float f5 = k3 - j5;
            this.T = Utilities.i(this.T - (f5 / this.S), 1.0f, 0.0f);
            this.U = Utilities.i(this.U - (f5 / this.S), 1.0f, 0.0f);
            rzb rzbVar = this.a;
            if (rzbVar != null) {
                rzbVar.F1(this.T);
                this.a.t1(this.U);
            }
        } else if (this.Q) {
            if (szbVar != null) {
                float f6 = szbVar.g;
                long j6 = szbVar.e;
                f2 = j6 * f6;
                float f7 = szbVar.h;
                f3 = j6 * f7;
                f4 = (f7 - f6) * j6;
            } else {
                float f8 = this.K;
                long j7 = this.I;
                f2 = f8 * j7;
                float f9 = this.L;
                f3 = j7 * f9;
                f4 = j7 * (f9 - f8);
            }
            float f10 = this.U;
            float f11 = this.S;
            long j8 = (long) (f3 - (f10 * f11));
            float f12 = this.T;
            long j9 = (long) (f2 - (f12 * f11));
            float min = Math.min(f10 - f12, f4 / f11);
            long j10 = this.R;
            long j11 = (long) f;
            long j12 = j10 + j11;
            if (j12 > j8) {
                float i = Utilities.i(((f3 - j10) - j11) / this.S, 1.0f, min);
                this.U = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.T = i2;
                float f13 = this.U;
                float f14 = this.S;
                long j13 = (long) (f3 - (f13 * f14));
                long j14 = (long) (f2 - (i2 * f14));
                if (j13 < j14) {
                    j4 = j14;
                    j3 = j13;
                } else {
                    j3 = j14;
                    j4 = j13;
                }
                this.R = Utilities.k(this.R + j11, j4, j3);
                rzb rzbVar2 = this.a;
                if (rzbVar2 != null) {
                    rzbVar2.F1(this.T);
                    this.a.t1(this.U);
                }
            } else if (j12 < j9) {
                float i3 = Utilities.i(((f2 - j10) - j11) / this.S, 1.0f - min, 0.0f);
                this.T = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.U = i4;
                float f15 = this.S;
                long j15 = (long) (f3 - (i4 * f15));
                long j16 = (long) (f2 - (this.T * f15));
                if (j15 < j16) {
                    j2 = j16;
                    j = j15;
                } else {
                    j = j16;
                    j2 = j15;
                }
                this.R = Utilities.k(this.R + j11, j2, j);
                rzb rzbVar3 = this.a;
                if (rzbVar3 != null) {
                    rzbVar3.F1(this.T);
                    this.a.t1(this.U);
                }
            } else {
                this.R = j12;
            }
        } else {
            long j17 = this.R + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.S;
            this.R = Utilities.k(j17, (long) (baseDuration - (this.U * f16)), (long) ((-this.T) * f16));
        }
        invalidate();
        rzb rzbVar4 = this.a;
        if (rzbVar4 != null) {
            rzbVar4.i2(this.R + ((long) (this.T * this.S)));
        }
        if (!this.n1) {
            rzb rzbVar5 = this.a;
            if (rzbVar5 != null) {
                rzbVar5.u0(true);
                szb szbVar2 = this.h;
                if (szbVar2 != null) {
                    long j18 = this.R + ((long) (this.T * this.S));
                    float f17 = szbVar2.h;
                    float f18 = szbVar2.e;
                    k2 = Utilities.k(j18, (long) (f17 * f18), (long) (szbVar2.g * f18));
                } else if (this.F) {
                    long j19 = this.R + ((long) (this.T * this.S));
                    float f19 = this.L;
                    float f20 = this.I;
                    k2 = Utilities.k(j19, (long) (f19 * f20), (long) (this.K * f20));
                } else {
                    float f21 = this.T;
                    long j20 = this.S;
                    k2 = Utilities.k((long) (f21 * j20), j20, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                rzb rzbVar6 = this.a;
                this.e = k2;
                rzbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        szb szbVar3 = this.h;
        if (szbVar3 != null) {
            long j21 = this.R + ((long) (this.T * this.S));
            float f22 = szbVar3.h;
            float f23 = szbVar3.e;
            k = Utilities.k(j21, (long) (f22 * f23), (long) (szbVar3.g * f23));
            this.e = k;
        } else if (!this.F || szbVar3 == null) {
            float f24 = this.T;
            long j22 = this.S;
            k = Utilities.k((long) (f24 * j22), j22, 0L);
            this.e = k;
        } else {
            long j23 = this.R + ((long) (this.T * this.S));
            float f25 = this.L;
            float f26 = szbVar3.e;
            k = Utilities.k(j23, (long) (f25 * f26), (long) (this.K * f26));
            this.e = k;
        }
        rzb rzbVar7 = this.a;
        if (rzbVar7 != null) {
            rzbVar7.C(k, false);
        }
    }

    public final void i(szb szbVar, float f) {
        long k;
        long k2;
        long j;
        long j2;
        long j3;
        long j4;
        if (szbVar != null) {
            szb szbVar2 = this.w;
            if (szbVar2 != szbVar && szbVar2 != null) {
                if (this.n == this.s.indexOf(szbVar)) {
                    szb szbVar3 = this.w;
                    float f2 = szbVar3.e;
                    float f3 = szbVar.h;
                    float f4 = szbVar.e;
                    long j5 = (long) ((f2 * 1.0f) - (f3 * f4));
                    float f5 = szbVar.g;
                    long j6 = (long) ((f2 * 0.0f) - (f5 * f4));
                    float min = Math.min(f3 - f5, ((szbVar3.h - szbVar3.g) * f2) / f4);
                    long j7 = szbVar.f;
                    long j8 = (long) f;
                    long j9 = j7 + j8;
                    if (j9 > j5) {
                        float i = Utilities.i((((this.w.h * r2.e) - j7) - j8) / szbVar.e, 1.0f, min);
                        szbVar.h = i;
                        float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                        szbVar.g = i2;
                        szb szbVar4 = this.w;
                        float f6 = szbVar4.h;
                        float f7 = szbVar4.e;
                        float f8 = szbVar.h;
                        float f9 = szbVar.e;
                        long j10 = (long) ((f6 * f7) - (f8 * f9));
                        long j11 = (long) ((szbVar4.g * f7) - (i2 * f9));
                        if (j10 < j11) {
                            j4 = j11;
                            j3 = j10;
                        } else {
                            j3 = j11;
                            j4 = j10;
                        }
                        szbVar.f = Utilities.k(szbVar.f + j8, j4, j3);
                        rzb rzbVar = this.a;
                        if (rzbVar != null) {
                            rzbVar.q1(szbVar.g, szbVar.a);
                            this.a.P1(szbVar.h, szbVar.a);
                        }
                    } else if (j9 < j6) {
                        float i3 = Utilities.i((((this.w.g * r2.e) - j7) - j8) / szbVar.e, 1.0f - min, 0.0f);
                        szbVar.g = i3;
                        float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                        szbVar.h = i4;
                        szb szbVar5 = this.w;
                        float f10 = szbVar5.h;
                        float f11 = szbVar5.e;
                        float f12 = szbVar.e;
                        long j12 = (long) ((f10 * f11) - (i4 * f12));
                        long j13 = (long) ((szbVar5.g * f11) - (szbVar.g * f12));
                        if (j12 < j13) {
                            j2 = j13;
                            j = j12;
                        } else {
                            j = j13;
                            j2 = j12;
                        }
                        szbVar.f = Utilities.k(szbVar.f + j8, j2, j);
                        rzb rzbVar2 = this.a;
                        if (rzbVar2 != null) {
                            rzbVar2.q1(szbVar.g, szbVar.a);
                            this.a.P1(szbVar.h, szbVar.a);
                        }
                    } else {
                        szbVar.f = j9;
                    }
                } else {
                    long j14 = szbVar.f + ((long) f);
                    float baseDuration = getBaseDuration();
                    float f13 = szbVar.e;
                    szbVar.f = Utilities.k(j14, (long) (baseDuration - (szbVar.h * f13)), (long) ((-szbVar.g) * f13));
                }
            }
            invalidate();
            rzb rzbVar3 = this.a;
            if (rzbVar3 != null) {
                rzbVar3.c2(szbVar.a, szbVar.f);
            }
            if (!this.n1) {
                rzb rzbVar4 = this.a;
                if (rzbVar4 != null) {
                    rzbVar4.u0(true);
                    szb szbVar6 = this.w;
                    if (szbVar6 == szbVar || szbVar6 == null) {
                        float f14 = szbVar.g;
                        long j15 = szbVar.e;
                        k2 = Utilities.k((long) (f14 * j15), j15, 0L);
                    } else {
                        long j16 = szbVar.f + ((long) (szbVar.g * szbVar.e));
                        float f15 = szbVar6.h;
                        float f16 = szbVar6.e;
                        k2 = Utilities.k(j16, (long) (f15 * f16), (long) (szbVar6.g * f16));
                    }
                    szb szbVar7 = this.w;
                    if (szbVar7 != szbVar && szbVar7 != null && Math.abs(this.e - k2) > 400) {
                        this.d1 = this.e;
                        this.c1.e(true, 1.0f);
                    }
                    rzb rzbVar5 = this.a;
                    this.e = k2;
                    rzbVar5.C(k2, false);
                    return;
                }
                if (!this.s1) {
                    return;
                }
            }
            szb szbVar8 = this.w;
            if (szbVar8 == szbVar || szbVar8 == null) {
                float f17 = szbVar.g;
                long j17 = szbVar.e;
                k = Utilities.k((long) (f17 * j17), j17, 0L);
                this.e = k;
            } else {
                long j18 = szbVar.f + ((long) (szbVar.g * szbVar.e));
                float f18 = szbVar8.h;
                float f19 = szbVar8.e;
                k = Utilities.k(j18, (long) (f18 * f19), (long) (szbVar8.g * f19));
                this.e = k;
            }
            rzb rzbVar6 = this.a;
            if (rzbVar6 != null) {
                rzbVar6.C(k, false);
            }
        }
    }

    public final void j(float f) {
        long j;
        long j2;
        long j3;
        long j4;
        long k;
        long k2;
        szb szbVar = this.h;
        if (szbVar == null) {
            long j5 = this.J;
            long k3 = Utilities.k(j5 + ((long) f), 0L, -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration())));
            this.J = k3;
            float f2 = k3 - j5;
            this.K = Utilities.i(this.K - (f2 / this.I), 1.0f, 0.0f);
            this.L = Utilities.i(this.L - (f2 / this.I), 1.0f, 0.0f);
            rzb rzbVar = this.a;
            if (rzbVar != null) {
                rzbVar.m0(this.K);
                this.a.a2(this.L);
            }
        } else if (this.H) {
            float f3 = szbVar.h;
            float f4 = szbVar.e;
            float f5 = this.L;
            float f6 = this.I;
            long j6 = (long) ((f3 * f4) - (f5 * f6));
            float f7 = szbVar.g;
            float f8 = this.K;
            long j7 = (long) ((f7 * f4) - (f8 * f6));
            float min = Math.min(f5 - f8, ((f3 - f7) * f4) / f6);
            long j8 = this.J;
            long j9 = (long) f;
            long j10 = j8 + j9;
            if (j10 > j6) {
                float i = Utilities.i((((this.h.h * r1.e) - j8) - j9) / this.I, 1.0f, min);
                this.L = i;
                float i2 = Utilities.i(i - min, 1.0f, 0.0f);
                this.K = i2;
                szb szbVar2 = this.h;
                float f9 = szbVar2.h;
                float f10 = szbVar2.e;
                float f11 = this.L;
                float f12 = this.I;
                long j11 = (long) ((f9 * f10) - (f11 * f12));
                long j12 = (long) ((szbVar2.g * f10) - (i2 * f12));
                if (j11 < j12) {
                    j4 = j12;
                    j3 = j11;
                } else {
                    j3 = j12;
                    j4 = j11;
                }
                this.J = Utilities.k(this.J + j9, j4, j3);
                rzb rzbVar2 = this.a;
                if (rzbVar2 != null) {
                    rzbVar2.m0(this.K);
                    this.a.a2(this.L);
                }
            } else if (j10 < j7) {
                float i3 = Utilities.i((((this.h.g * r1.e) - j8) - j9) / this.I, 1.0f - min, 0.0f);
                this.K = i3;
                float i4 = Utilities.i(i3 + min, 1.0f, 0.0f);
                this.L = i4;
                szb szbVar3 = this.h;
                float f13 = szbVar3.h;
                float f14 = szbVar3.e;
                float f15 = this.I;
                long j13 = (long) ((f13 * f14) - (i4 * f15));
                long j14 = (long) ((szbVar3.g * f14) - (this.K * f15));
                if (j13 < j14) {
                    j2 = j14;
                    j = j13;
                } else {
                    j = j14;
                    j2 = j13;
                }
                this.J = Utilities.k(this.J + j9, j2, j);
                rzb rzbVar3 = this.a;
                if (rzbVar3 != null) {
                    rzbVar3.m0(this.K);
                    this.a.a2(this.L);
                }
            } else {
                this.J = j10;
            }
        } else {
            long j15 = this.J + ((long) f);
            float baseDuration = getBaseDuration();
            float f16 = this.I;
            this.J = Utilities.k(j15, (long) (baseDuration - (this.L * f16)), (long) ((-this.K) * f16));
        }
        invalidate();
        rzb rzbVar4 = this.a;
        if (rzbVar4 != null) {
            rzbVar4.d1(this.J + ((long) (this.K * this.I)));
        }
        if (!this.n1) {
            rzb rzbVar5 = this.a;
            if (rzbVar5 != null) {
                rzbVar5.u0(true);
                szb szbVar4 = this.h;
                if (szbVar4 != null) {
                    long j16 = this.J + ((long) (this.K * this.I));
                    float f17 = szbVar4.h;
                    float f18 = szbVar4.e;
                    k2 = Utilities.k(j16, (long) (f17 * f18), (long) (szbVar4.g * f18));
                } else {
                    float f19 = this.K;
                    long j17 = this.I;
                    k2 = Utilities.k((long) (f19 * j17), j17, 0L);
                }
                if (this.h != null && Math.abs(this.e - k2) > 400) {
                    this.d1 = this.e;
                    this.c1.e(true, 1.0f);
                }
                rzb rzbVar6 = this.a;
                this.e = k2;
                rzbVar6.C(k2, false);
                return;
            }
            if (!this.s1) {
                return;
            }
        }
        szb szbVar5 = this.h;
        if (szbVar5 != null) {
            long j18 = this.J + ((long) (this.K * this.I));
            float f20 = szbVar5.h;
            float f21 = szbVar5.e;
            k = Utilities.k(j18, (long) (f20 * f21), (long) (szbVar5.g * f21));
            this.e = k;
        } else {
            float f22 = this.K;
            long j19 = this.I;
            k = Utilities.k((long) (f22 * j19), j19, 0L);
            this.e = k;
        }
        rzb rzbVar7 = this.a;
        if (rzbVar7 != null) {
            rzbVar7.C(k, false);
        }
    }

    public final void k() {
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        szb szbVar = this.h;
        float f = (szbVar.h + szbVar.g) / 2.0f;
        long j = szbVar.e;
        this.f = Utilities.k((long) ((f * j) - (min / 2.0f)), j - min, 0L);
        invalidate();
    }

    public final void l(boolean z) {
        if (z && this.F) {
            this.H = true;
            this.Q = false;
        } else {
            this.H = false;
            this.Q = this.O && this.h == null;
        }
        invalidate();
    }

    public final boolean m(boolean z, float f) {
        szb szbVar = this.h;
        ArrayList arrayList = this.s;
        if (szbVar == null && !this.O && arrayList.isEmpty()) {
            return false;
        }
        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
        float f2 = ((f - this.z1) - this.y1) / this.v1;
        szb szbVar2 = this.w;
        long j = szbVar2 != null ? (long) ((szbVar2.g * szbVar2.e) + szbVar2.f) : 0L;
        float f3 = f2 * min;
        if (szbVar2 == null) {
            j = this.h == null ? this.R : 0L;
        }
        long i = (long) Utilities.i((f3 - j) + this.f, getBaseDuration(), 0.0f);
        szb szbVar3 = this.h;
        if (szbVar3 != null) {
            float f4 = i / szbVar3.e;
            if (f4 < szbVar3.g || f4 > szbVar3.h) {
                return false;
            }
        }
        szb szbVar4 = this.w;
        if (szbVar4 != null && (i < 0 || i >= ((long) ((szbVar4.h - szbVar4.g) * szbVar4.e)))) {
            return false;
        }
        if (this.O && szbVar3 == null && arrayList.isEmpty()) {
            float f5 = i / this.S;
            if (f5 < this.T || f5 > this.U) {
                return false;
            }
        }
        this.e = i;
        invalidate();
        rzb rzbVar = this.a;
        if (rzbVar != null) {
            rzbVar.C(i, z);
        }
        uxa uxaVar = this.e1;
        if (uxaVar != null) {
            pl.r(uxaVar);
            this.e1 = null;
        }
        if (!z) {
            return true;
        }
        uxa uxaVar2 = new uxa(this, i, (byte) 7);
        this.e1 = uxaVar2;
        pl.f3(uxaVar2, 150L);
        return true;
    }

    public final void n(String str, long j, long j2, float f, float f2, float f3, boolean z) {
        boolean z2;
        long j3;
        boolean z3;
        szb szbVar;
        if (TextUtils.equals(this.G, str)) {
            return;
        }
        vzb vzbVar = this.N;
        if (vzbVar != null) {
            vzbVar.a();
            this.N = null;
        }
        long j4 = this.I;
        byte b = 0;
        if (str != null) {
            this.G = str;
            this.I = j;
            this.J = j2 - ((long) (j * f));
            this.K = f;
            this.L = f2;
            this.M = f3;
            if (getMeasuredWidth() <= 0 || this.N != null || ((szbVar = this.h) != null && szbVar.e < 1)) {
                z2 = false;
                j3 = j4;
                z3 = true;
            } else {
                String str2 = this.G;
                int i = this.w1;
                int i2 = this.z1;
                int i3 = (i - i2) - i2;
                int M = pl.M(38.0f);
                long j5 = this.I;
                Long valueOf = j5 > 2 ? Long.valueOf(j5) : null;
                szb szbVar2 = this.h;
                j3 = j4;
                z2 = false;
                z3 = true;
                this.N = new vzb(this, false, str2, i3, M, valueOf, szbVar2 != null ? szbVar2.e : getMaxScrollDuration(), -1L, -1L, new ozb(this, b));
            }
            if (this.h == null) {
                this.Q = z2;
                this.H = z3;
            }
        } else {
            z2 = false;
            j3 = j4;
            z3 = true;
            this.G = null;
            this.I = 1L;
            this.H = false;
        }
        this.F = this.G != null ? z3 : z2;
        if (j3 != j && this.h == null && this.b0 != null) {
            this.a0 = z3;
            p();
        }
        if (this.O && this.F && this.h == null) {
            this.T = 0.0f;
            this.U = Utilities.i(j / this.S, 1.0f, 0.0f);
        }
        if (!z) {
            this.e0.f(this.H, z3);
            this.g0.f(this.Q, z3);
            this.d0.f(this.F, z3);
        }
        invalidate();
    }

    public final void o(boolean z, String str, long j, float f) {
        szb szbVar = this.h;
        if (TextUtils.equals(szbVar == null ? null : szbVar.d, str)) {
            return;
        }
        szb szbVar2 = this.h;
        if (szbVar2 != null) {
            vzb vzbVar = szbVar2.c;
            if (vzbVar != null) {
                vzbVar.a();
                this.h.c = null;
            }
            this.h = null;
        }
        if (str != null) {
            this.f = 0L;
            szb szbVar3 = new szb(this);
            this.h = szbVar3;
            szbVar3.b = z;
            szbVar3.d = str;
            szbVar3.e = j;
            szbVar3.i = f;
            szbVar3.a(false);
        } else {
            this.h = null;
            this.f = 0L;
        }
        if (!this.F) {
            this.H = false;
        }
        this.e = 0L;
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.M0.setTextSize(pl.M(12.0f));
        this.Q0.setTextSize(pl.M(12.0f));
        int M = pl.M(12.0f);
        this.z1 = M;
        int M2 = pl.M(5.0f);
        this.A1 = M2;
        setPadding(M, M2, pl.M(12.0f), pl.M(5.0f));
        int size = View.MeasureSpec.getSize(i);
        this.w1 = size;
        int M3 = pl.M(388.0f);
        this.x1 = M3;
        setMeasuredDimension(size, M3);
        int M4 = pl.M(10.0f);
        this.y1 = M4;
        this.v1 = (this.w1 - (M4 << 1)) - (this.z1 << 1);
        szb szbVar = this.h;
        if (szbVar != null && szbVar.d != null && szbVar.c == null) {
            szbVar.a(false);
        }
        ArrayList arrayList = this.s;
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                szb szbVar2 = (szb) obj;
                if (szbVar2.d != null && szbVar2.c == null) {
                    szbVar2.a(false);
                    szbVar2.b();
                }
            }
        }
        if (this.P == null || this.b0 != null) {
            return;
        }
        p();
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0d6c  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0d96  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        uxa uxaVar;
        boolean z2;
        VelocityTracker velocityTracker;
        rzb rzbVar;
        VelocityTracker velocityTracker2;
        long j;
        long j2;
        VelocityTracker velocityTracker3;
        long j3;
        long j4;
        VelocityTracker velocityTracker4;
        VelocityTracker velocityTracker5;
        Runnable runnable;
        VelocityTracker velocityTracker6;
        float A;
        float w;
        float A2;
        boolean z3;
        float w2;
        boolean z4;
        rzb rzbVar2;
        int i;
        float f;
        float f2;
        boolean z5;
        float f3;
        float i2;
        rzb rzbVar3;
        rzb rzbVar4;
        float f4;
        float f5;
        szb szbVar = this.h;
        ArrayList arrayList = this.s;
        if (szbVar != null || !arrayList.isEmpty() || this.O || this.F) {
            float timelineHeight = this.x1 - getTimelineHeight();
            if (motionEvent.getAction() != 0 || motionEvent.getY() >= timelineHeight) {
                long currentTimeMillis = System.currentTimeMillis();
                int action = motionEvent.getAction();
                u1a u1aVar = this.X0;
                y3b y3bVar = this.Z0;
                if (action == 0) {
                    uxa uxaVar2 = this.e1;
                    if (uxaVar2 != null) {
                        pl.r(uxaVar2);
                        this.e1 = null;
                    }
                    u1aVar.a();
                    this.j1 = -1;
                    this.i1 = b(motionEvent);
                    this.k1 = -1;
                    this.l1 = -1;
                    int i3 = this.x1 - this.A1;
                    if (!this.k0) {
                        if (this.p0.contains(motionEvent.getX(), motionEvent.getY())) {
                            this.k1 = 10;
                            this.i1 = -1;
                        }
                    }
                    float f6 = 2.0f;
                    if (this.k1 != -1 || this.h == null) {
                        f4 = 4.0f;
                    } else {
                        float f7 = i3;
                        if (motionEvent.getY() < f7) {
                            f4 = 4.0f;
                            if (motionEvent.getY() > (f7 - getVideoHeight()) - pl.M(2.0f)) {
                                this.k1 = 0;
                            }
                        } else {
                            f4 = 4.0f;
                        }
                        i3 = (int) (f7 - (getVideoHeight() + pl.M(f4)));
                    }
                    if (this.k1 == -1 && !arrayList.isEmpty()) {
                        int i4 = 0;
                        while (i4 < arrayList.size()) {
                            f5 = f6;
                            float W1 = pl.W1(((szb) arrayList.get(i4)).k.c, pl.M(28.0f), pl.M(38.0f));
                            float f8 = i3;
                            if (motionEvent.getY() < f8 && motionEvent.getY() > (f8 - W1) - pl.M(f5)) {
                                this.k1 = 3;
                                this.l1 = i4;
                                break;
                            }
                            i3 = (int) (f8 - (W1 + pl.M(f4)));
                            i4++;
                            f6 = f5;
                        }
                    }
                    f5 = f6;
                    if (this.k1 == -1 && this.F) {
                        float f9 = i3;
                        if (motionEvent.getY() < f9 && motionEvent.getY() > (f9 - getRoundHeight()) - pl.M(f5)) {
                            this.k1 = 1;
                        }
                        i3 = (int) (f9 - (getRoundHeight() + pl.M(f4)));
                    }
                    if (this.k1 == -1 && this.O) {
                        float f10 = i3;
                        if (motionEvent.getY() < f10 && motionEvent.getY() > (f10 - getAudioHeight()) - pl.M(f5)) {
                            this.k1 = 2;
                        }
                        getAudioHeight();
                        Typeface typeface = pl.a;
                    }
                    this.g1 = System.currentTimeMillis();
                    int i5 = this.i1;
                    this.m1 = i5 == 0 || i5 == -1 || i5 == 1;
                    this.p1 = false;
                    if (i5 == 1 || i5 == 5 || i5 == 8) {
                        this.q1 = VelocityTracker.obtain();
                    } else {
                        VelocityTracker velocityTracker7 = this.q1;
                        if (velocityTracker7 != null) {
                            velocityTracker7.recycle();
                            this.q1 = null;
                        }
                    }
                    this.o1 = 1.0f;
                    this.n1 = false;
                    this.h1 = motionEvent.getX();
                    if (!this.Y0) {
                        pl.r(y3bVar);
                        pl.f3(y3bVar, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    float x = motionEvent.getX() - this.h1;
                    if (this.k0 && (this.n1 || Math.abs(x) > pl.e)) {
                        long min = Math.min(getBaseDuration(), getMaxScrollDuration());
                        szb szbVar2 = this.h;
                        if (szbVar2 != null) {
                            int i6 = this.i1;
                            if (i6 == 1) {
                                this.f = (long) Utilities.i(this.f - ((x / this.v1) * min), szbVar2.e - min, 0.0f);
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            } else if (i6 == 2 || i6 == 3 || i6 == 4) {
                                float f11 = szbVar2.e;
                                float f12 = (min / f11) * (x / this.v1);
                                if (i6 == 2) {
                                    szbVar2.g = Utilities.i(szbVar2.g + f12, szbVar2.h - (1000.0f / f11), 0.0f);
                                    rzb rzbVar5 = this.a;
                                    if (rzbVar5 != null) {
                                        rzbVar5.X(false, this.h.g);
                                    }
                                    szb szbVar3 = this.h;
                                    float f13 = szbVar3.h - szbVar3.g;
                                    float f14 = f();
                                    szb szbVar4 = this.h;
                                    if (f13 > f14 / szbVar4.e) {
                                        szbVar4.h = wx6.A(f(), this.h.e, szbVar4.g, 1.0f);
                                        rzb rzbVar6 = this.a;
                                        if (rzbVar6 != null) {
                                            rzbVar6.Q1(this.h.h);
                                        }
                                    }
                                } else if (i6 == 3) {
                                    szbVar2.h = Utilities.i(szbVar2.h + f12, 1.0f, (1000.0f / f11) + szbVar2.g);
                                    rzb rzbVar7 = this.a;
                                    if (rzbVar7 != null) {
                                        rzbVar7.Q1(this.h.h);
                                    }
                                    szb szbVar5 = this.h;
                                    float f15 = szbVar5.h - szbVar5.g;
                                    float f16 = f();
                                    szb szbVar6 = this.h;
                                    if (f15 > f16 / szbVar6.e) {
                                        szbVar6.g = cq1.w(f(), this.h.e, szbVar6.h, 0.0f);
                                        rzb rzbVar8 = this.a;
                                        if (rzbVar8 != null) {
                                            rzbVar8.X(false, this.h.g);
                                        }
                                    }
                                } else if (i6 == 4) {
                                    float min2 = f12 > 0.0f ? Math.min(1.0f - szbVar2.h, f12) : Math.max(-szbVar2.g, f12);
                                    szb szbVar7 = this.h;
                                    float f17 = szbVar7.g + min2;
                                    szbVar7.g = f17;
                                    szbVar7.h += min2;
                                    rzb rzbVar9 = this.a;
                                    if (rzbVar9 != null) {
                                        rzbVar9.X(false, f17);
                                        this.a.Q1(this.h.h);
                                    }
                                }
                                float f18 = this.e;
                                szb szbVar8 = this.h;
                                float f19 = szbVar8.e;
                                float f20 = f18 / f19;
                                float f21 = szbVar8.g;
                                if (f20 < f21 || f20 > szbVar8.h) {
                                    long j5 = (long) (f21 * f19);
                                    this.e = j5;
                                    rzb rzbVar10 = this.a;
                                    if (rzbVar10 != null) {
                                        rzbVar10.C(j5, false);
                                    }
                                }
                                invalidate();
                                if (!this.n1) {
                                    this.o1 = 1.0f;
                                }
                                this.n1 = true;
                                this.m1 = false;
                            }
                            this.h1 = motionEvent.getX();
                        }
                        int i7 = this.i1;
                        if (i7 == 6 || i7 == 7 || i7 == 8) {
                            float f22 = (min / this.S) * (x / this.v1);
                            if (i7 == 6) {
                                float g = this.U - (g() / this.S);
                                float max = Math.max(0L, this.f - this.R);
                                float f23 = this.S;
                                float f24 = max / f23;
                                szb szbVar9 = this.h;
                                if (szbVar9 != null) {
                                    w = zt2.B((szbVar9.g * szbVar9.e) + this.f, this.R, f23, f24);
                                } else {
                                    szb szbVar10 = this.w;
                                    if (szbVar10 != null) {
                                        w = zt2.B((szbVar10.g * szbVar10.e) + this.f, this.R, f23, f24);
                                    } else if (this.F) {
                                        w = zt2.B((this.K * this.I) + this.f, this.R, f23, f24);
                                    } else {
                                        w = cq1.w(f(), this.S, this.U, f24);
                                        if (!this.p1 && f22 < 0.0f && this.T <= this.U - (f() / this.S)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f25 = this.T;
                                float i8 = Utilities.i(f25 + f22, g, w);
                                this.T = i8;
                                if (Math.abs(f25 - i8) > 0.01f) {
                                    this.p1 = true;
                                }
                                rzb rzbVar11 = this.a;
                                if (rzbVar11 != null) {
                                    rzbVar11.i2(this.R + ((long) (this.T * this.S)));
                                }
                                rzb rzbVar12 = this.a;
                                if (rzbVar12 != null) {
                                    rzbVar12.F1(this.T);
                                }
                            } else if (i7 == 7) {
                                float min3 = Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S);
                                float f26 = this.T;
                                float g2 = g();
                                float f27 = this.S;
                                float f28 = (g2 / f27) + f26;
                                szb szbVar11 = this.h;
                                if (szbVar11 != null) {
                                    A = Math.min(min3, (((szbVar11.h * szbVar11.e) + this.f) - this.R) / f27);
                                } else {
                                    szb szbVar12 = this.w;
                                    if (szbVar12 != null) {
                                        A = Math.min(min3, (((szbVar12.h * szbVar12.e) + this.f) - this.R) / f27);
                                    } else if (this.F) {
                                        A = Math.min(min3, (((this.L * this.I) + this.f) - this.R) / f27);
                                    } else {
                                        A = wx6.A(f(), this.S, this.T, min3);
                                        if (!this.p1 && f22 > 0.0f) {
                                            if (this.U >= (f() / this.S) + this.T) {
                                                this.i1 = 8;
                                            }
                                        }
                                    }
                                }
                                float f29 = this.U;
                                float i9 = Utilities.i(f29 + f22, A, f28);
                                this.U = i9;
                                if (Math.abs(f29 - i9) > 0.01f) {
                                    this.p1 = true;
                                }
                                rzb rzbVar13 = this.a;
                                if (rzbVar13 != null) {
                                    rzbVar13.t1(this.U);
                                }
                            }
                            if (this.i1 == 8) {
                                float min4 = f22 > 0.0f ? Math.min(Math.max(0.0f, Math.min(1.0f, Math.max(0L, (this.f - this.R) + min) / this.S) - this.U), f22) : Math.max(Math.min(0.0f, (Math.max(0L, this.f - this.R) / this.S) - this.T), f22);
                                float f30 = this.T + min4;
                                this.T = f30;
                                this.U += min4;
                                rzb rzbVar14 = this.a;
                                if (rzbVar14 != null) {
                                    rzbVar14.F1(f30);
                                    this.a.i2(this.R + ((long) (this.T * this.S)));
                                    this.a.t1(this.U);
                                }
                                rzb rzbVar15 = this.a;
                                if (rzbVar15 != null) {
                                    rzbVar15.u0(true);
                                }
                            }
                            if (this.h == null && !this.F) {
                                this.e = (long) (this.T * this.S);
                                rzb rzbVar16 = this.a;
                                if (rzbVar16 != null) {
                                    rzbVar16.u0(true);
                                    this.a.C(this.e, false);
                                }
                            }
                            invalidate();
                            if (!this.n1) {
                                this.o1 = 1.0f;
                            }
                            this.n1 = true;
                            this.m1 = false;
                        } else if (i7 == 10 || i7 == 11 || i7 == 12) {
                            float f31 = (min / this.I) * (x / this.v1);
                            if (i7 == 10) {
                                float g3 = this.L - (g() / this.I);
                                float max2 = Math.max(0L, this.f - this.J);
                                float f32 = this.I;
                                float f33 = max2 / f32;
                                szb szbVar13 = this.h;
                                if (szbVar13 != null) {
                                    w2 = zt2.B((szbVar13.g * szbVar13.e) + this.f, this.J, f32, f33);
                                } else {
                                    szb szbVar14 = this.w;
                                    if (szbVar14 != null) {
                                        w2 = zt2.B((szbVar14.g * szbVar14.e) + this.f, this.J, f32, f33);
                                    } else {
                                        w2 = cq1.w(f(), this.I, this.L, f33);
                                        if (!this.p1 && f31 < 0.0f && this.K <= this.L - (f() / this.I)) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f34 = this.K;
                                float i10 = Utilities.i(f34 + f31, g3, w2);
                                this.K = i10;
                                if (Math.abs(f34 - i10) > 0.01f) {
                                    this.p1 = true;
                                }
                                rzb rzbVar17 = this.a;
                                if (rzbVar17 != null) {
                                    rzbVar17.d1(this.J + ((long) (this.K * this.I)));
                                }
                                rzb rzbVar18 = this.a;
                                if (rzbVar18 != null) {
                                    rzbVar18.m0(this.K);
                                }
                            } else if (i7 == 11) {
                                float min5 = Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I);
                                float f35 = this.K;
                                float g4 = g();
                                float f36 = this.I;
                                float f37 = (g4 / f36) + f35;
                                szb szbVar15 = this.h;
                                if (szbVar15 != null) {
                                    min5 = Math.min(min5, (((szbVar15.h * szbVar15.e) + this.f) - this.J) / f36);
                                }
                                szb szbVar16 = this.w;
                                if (szbVar16 != null) {
                                    A2 = Math.min(min5, (((szbVar16.h * szbVar16.e) + this.f) - this.J) / this.I);
                                } else {
                                    A2 = wx6.A(f(), this.I, this.K, min5);
                                    if (!this.p1 && f31 > 0.0f) {
                                        if (this.L >= (f() / this.I) + this.K) {
                                            this.i1 = 8;
                                        }
                                    }
                                }
                                float f38 = this.L;
                                float i11 = Utilities.i(f38 + f31, A2, f37);
                                this.L = i11;
                                if (Math.abs(f38 - i11) > 0.01f) {
                                    this.p1 = true;
                                }
                                rzb rzbVar19 = this.a;
                                if (rzbVar19 != null) {
                                    rzbVar19.a2(this.L);
                                }
                            }
                            if (this.i1 == 12) {
                                float min6 = f31 > 0.0f ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - this.J) + min) / this.I) - this.L, f31) : Math.max((Math.max(0L, this.f - this.J) / this.I) - this.K, f31);
                                float f39 = this.K + min6;
                                this.K = f39;
                                this.L += min6;
                                rzb rzbVar20 = this.a;
                                if (rzbVar20 != null) {
                                    rzbVar20.m0(f39);
                                    this.a.d1(this.J + ((long) (this.K * this.I)));
                                    this.a.a2(this.L);
                                }
                                rzb rzbVar21 = this.a;
                                if (rzbVar21 != null) {
                                    rzbVar21.u0(true);
                                }
                            }
                            if (this.h == null) {
                                this.e = (long) (this.K * this.I);
                                rzb rzbVar22 = this.a;
                                if (rzbVar22 != null) {
                                    rzbVar22.u0(true);
                                    z3 = false;
                                    this.a.C(this.e, false);
                                    invalidate();
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = z3;
                                }
                            }
                            z3 = false;
                            invalidate();
                            if (!this.n1) {
                            }
                            this.n1 = true;
                            this.m1 = z3;
                        } else {
                            int i12 = this.j1;
                            if (i12 < 0 || i12 >= arrayList.size() || !((i = this.i1) == 13 || i == 14 || i == 15)) {
                                int i13 = this.i1;
                                if (i13 == 5) {
                                    h((x / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else if (i13 == 9) {
                                    j((x / this.v1) * min);
                                    if (!this.n1) {
                                        this.o1 = 1.0f;
                                    }
                                    this.n1 = true;
                                    this.m1 = false;
                                } else {
                                    int i14 = this.j1;
                                    if (i14 >= 0 && i14 < arrayList.size() && this.i1 == 16) {
                                        i((szb) arrayList.get(this.j1), (x / this.v1) * min);
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = true;
                                        this.m1 = false;
                                    } else if (this.m1) {
                                        m(currentTimeMillis - this.f1 < 350, motionEvent.getX());
                                        if (this.n1 || (rzbVar2 = this.a) == null) {
                                            z4 = true;
                                        } else {
                                            z4 = true;
                                            rzbVar2.u0(true);
                                        }
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z4;
                                    }
                                }
                            } else {
                                szb szbVar17 = (szb) arrayList.get(this.j1);
                                float f40 = (min / szbVar17.e) * (x / this.v1);
                                int i15 = this.i1;
                                if (i15 == 13) {
                                    float g5 = szbVar17.h - (g() / szbVar17.e);
                                    float max3 = Math.max(0L, this.f - szbVar17.f) / szbVar17.e;
                                    if (szbVar17 == this.w) {
                                        f = f40;
                                        max3 = cq1.w(f(), szbVar17.e, szbVar17.h, max3);
                                        if (!this.p1 && f < 0.0f) {
                                            f2 = 0.0f;
                                            if (szbVar17.g <= szbVar17.h - (f() / szbVar17.e)) {
                                                this.i1 = 15;
                                            }
                                            f3 = szbVar17.g;
                                            i2 = Utilities.i(f3 + f, g5, max3);
                                            szbVar17.g = i2;
                                            if (Math.abs(f3 - i2) > 0.01f) {
                                                this.p1 = true;
                                            }
                                            rzbVar3 = this.a;
                                            if (rzbVar3 != null) {
                                                rzbVar3.c2(szbVar17.a, szbVar17.f);
                                            }
                                            rzbVar4 = this.a;
                                            if (rzbVar4 != null) {
                                                rzbVar4.q1(szbVar17.g, szbVar17.a);
                                            }
                                        }
                                    } else {
                                        f = f40;
                                    }
                                    f2 = 0.0f;
                                    f3 = szbVar17.g;
                                    i2 = Utilities.i(f3 + f, g5, max3);
                                    szbVar17.g = i2;
                                    if (Math.abs(f3 - i2) > 0.01f) {
                                    }
                                    rzbVar3 = this.a;
                                    if (rzbVar3 != null) {
                                    }
                                    rzbVar4 = this.a;
                                    if (rzbVar4 != null) {
                                    }
                                } else {
                                    f = f40;
                                    f2 = 0.0f;
                                    if (i15 == 14) {
                                        float min7 = Math.min(1.0f, Math.max(0L, (this.f - szbVar17.f) + min) / szbVar17.e);
                                        float g6 = (g() / szbVar17.e) + szbVar17.g;
                                        if (szbVar17 == this.w) {
                                            min7 = wx6.A(f(), szbVar17.e, szbVar17.g, min7);
                                            if (!this.p1 && f > 0.0f) {
                                                if (szbVar17.h >= (f() / szbVar17.e) + szbVar17.g) {
                                                    this.i1 = 15;
                                                }
                                            }
                                        }
                                        float f41 = szbVar17.h;
                                        float i16 = Utilities.i(f41 + f, min7, g6);
                                        szbVar17.h = i16;
                                        if (Math.abs(f41 - i16) > 0.01f) {
                                            this.p1 = true;
                                        }
                                        rzb rzbVar23 = this.a;
                                        if (rzbVar23 != null) {
                                            rzbVar23.P1(szbVar17.h, szbVar17.a);
                                        }
                                    }
                                }
                                if (this.i1 == 15) {
                                    float min8 = f > f2 ? Math.min(Math.min(1.0f, Math.max(0L, (this.f - szbVar17.f) + min) / szbVar17.e) - szbVar17.h, f) : Math.max((Math.max(0L, this.f - szbVar17.f) / szbVar17.e) - szbVar17.g, f);
                                    float f42 = szbVar17.g + min8;
                                    szbVar17.g = f42;
                                    szbVar17.h += min8;
                                    rzb rzbVar24 = this.a;
                                    if (rzbVar24 != null) {
                                        rzbVar24.q1(f42, szbVar17.a);
                                        this.a.c2(szbVar17.a, szbVar17.f);
                                        this.a.P1(szbVar17.h, szbVar17.a);
                                    }
                                    rzb rzbVar25 = this.a;
                                    if (rzbVar25 != null) {
                                        z5 = true;
                                        rzbVar25.u0(true);
                                        invalidate();
                                        if (!this.n1) {
                                            this.o1 = 1.0f;
                                        }
                                        this.n1 = z5;
                                        this.m1 = false;
                                    }
                                }
                                z5 = true;
                                invalidate();
                                if (!this.n1) {
                                }
                                this.n1 = z5;
                                this.m1 = false;
                            }
                        }
                        this.h1 = motionEvent.getX();
                    }
                    if (this.n1) {
                        pl.r(y3bVar);
                    }
                    int i17 = this.i1;
                    if ((i17 == 1 || i17 == 5 || i17 == 8) && (velocityTracker6 = this.q1) != null) {
                        velocityTracker6.addMovement(motionEvent);
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pl.r(y3bVar);
                    u1aVar.a();
                    if (motionEvent.getAction() == 1) {
                        if ((System.currentTimeMillis() - this.g1 > ViewConfiguration.getTapTimeout() || this.n1) && this.k0) {
                            int i18 = this.i1;
                            if (i18 == 16 && (velocityTracker5 = this.q1) != null) {
                                velocityTracker5.computeCurrentVelocity(1000);
                                int xVelocity = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity) > pl.M(100.0f)) {
                                    long min9 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i19 = this.z1;
                                    float f43 = i19;
                                    float f44 = min9;
                                    float f45 = this.v1;
                                    int i20 = (int) (((this.f / f44) * f45) + f43);
                                    int B = (int) a10.B(this.h.e - min9, f44, f45, f43);
                                    this.s1 = true;
                                    this.t1 = i20;
                                    this.X0.c(i20, 0, -xVelocity, 0, i19, B, 0, 0);
                                    z = false;
                                }
                            } else if (i18 == 1 && (velocityTracker4 = this.q1) != null) {
                                velocityTracker4.computeCurrentVelocity(1000);
                                int xVelocity2 = (int) this.q1.getXVelocity();
                                this.r1 = true;
                                if (this.h != null && Math.abs(xVelocity2) > pl.M(100.0f)) {
                                    long min10 = Math.min(this.h.e, getMaxScrollDuration());
                                    int i21 = this.z1;
                                    float f46 = i21;
                                    float f47 = min10;
                                    float f48 = this.v1;
                                    int i22 = (int) (((this.f / f47) * f48) + f46);
                                    int B2 = (int) a10.B(this.h.e - min10, f47, f48, f46);
                                    this.s1 = true;
                                    this.t1 = i22;
                                    this.X0.c(i22, 0, -xVelocity2, 0, i21, B2, 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 5 || (i18 == 8 && !this.n1)) && this.Q && (velocityTracker2 = this.q1) != null) {
                                velocityTracker2.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity3 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity3) > pl.M(100.0f)) {
                                    float min11 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i23 = (int) (((this.R / min11) * this.v1) + this.z1 + this.y1);
                                    szb szbVar18 = this.h;
                                    if (szbVar18 != null) {
                                        float f49 = szbVar18.h;
                                        float f50 = szbVar18.e;
                                        j = (long) ((szbVar18.g * f50) - this.S);
                                        j2 = (long) ((f49 * f50) - 0.0f);
                                    } else if (this.F) {
                                        float f51 = this.L;
                                        float f52 = this.I;
                                        j2 = (long) ((f51 * f52) - 0.0f);
                                        j = (long) ((this.K * f52) - this.S);
                                    } else {
                                        j = -(this.S - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j2 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i23;
                                    float f53 = this.z1 + this.y1;
                                    float f54 = this.v1;
                                    this.X0.c(i23, 0, xVelocity3, 0, (int) (((j / min11) * f54) + f53), (int) a10.B(j2, min11, f54, f53), 0, 0);
                                    z = false;
                                }
                            } else if ((i18 == 9 || (i18 == 12 && !this.n1)) && this.H && (velocityTracker3 = this.q1) != null) {
                                velocityTracker3.computeCurrentVelocity(this.h == null ? 1500 : 1000);
                                int xVelocity4 = (int) this.q1.getXVelocity();
                                this.r1 = false;
                                if (Math.abs(xVelocity4) > pl.M(100.0f)) {
                                    float min12 = Math.min(getBaseDuration(), getMaxScrollDuration());
                                    int i24 = (int) (((this.J / min12) * this.v1) + this.z1 + this.y1);
                                    szb szbVar19 = this.h;
                                    if (szbVar19 != null) {
                                        float f55 = szbVar19.h;
                                        float f56 = szbVar19.e;
                                        j3 = (long) ((szbVar19.g * f56) - this.I);
                                        j4 = (long) ((f55 * f56) - 0.0f);
                                    } else {
                                        j3 = -(this.I - Math.min(getBaseDuration(), getMaxScrollDuration()));
                                        j4 = 0;
                                    }
                                    this.s1 = true;
                                    this.t1 = i24;
                                    float f57 = this.z1 + this.y1;
                                    float f58 = this.v1;
                                    this.X0.c(i24, 0, xVelocity4, 0, (int) (((j3 / min12) * f58) + f57), (int) a10.B(j4, min12, f58, f57), 0, 0);
                                    z = false;
                                }
                            }
                            uxaVar = this.e1;
                            if (uxaVar != null) {
                                pl.r(uxaVar);
                                this.e1 = null;
                            }
                            if (this.n1 || !z || (rzbVar = this.a) == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                                rzbVar.u0(false);
                            }
                            this.o1 = 1.0f;
                            this.n1 = z2;
                            this.m1 = z2;
                            this.g1 = -1L;
                            this.i1 = -1;
                            velocityTracker = this.q1;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.q1 = null;
                            }
                        } else if (this.k0) {
                            if (!this.Y0 || this.h == null) {
                                int i25 = this.k1;
                                if (i25 == 3) {
                                    int i26 = (this.Q || this.H) ? -1 : this.n;
                                    int i27 = this.l1;
                                    if (i26 != i27) {
                                        this.Q = false;
                                        this.H = false;
                                        this.n = i27;
                                        if (this.a != null && i27 >= 0 && i27 < arrayList.size()) {
                                            this.a.f(((szb) arrayList.get(this.l1)).a);
                                        }
                                        invalidate();
                                    }
                                }
                                if (i25 == 2 && !this.Q) {
                                    this.Q = true;
                                    this.H = false;
                                    rzb rzbVar26 = this.a;
                                    if (rzbVar26 != null) {
                                        rzbVar26.f1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 && !this.H) {
                                    this.Q = false;
                                    this.H = true;
                                    rzb rzbVar27 = this.a;
                                    if (rzbVar27 != null) {
                                        rzbVar27.f1(true);
                                    }
                                    invalidate();
                                } else if (i25 != 2 && this.Q) {
                                    this.Q = false;
                                    this.H = false;
                                    rzb rzbVar28 = this.a;
                                    if (rzbVar28 != null) {
                                        rzbVar28.f1(false);
                                    }
                                    invalidate();
                                } else if (i25 == 1 || !this.H) {
                                    long j6 = this.e;
                                    if (m(false, motionEvent.getX()) && Math.abs(this.e - j6) > 400) {
                                        this.d1 = j6;
                                        this.c1.e(true, 1.0f);
                                        invalidate();
                                    }
                                } else {
                                    this.Q = false;
                                    this.H = false;
                                    rzb rzbVar29 = this.a;
                                    if (rzbVar29 != null) {
                                        rzbVar29.f1(false);
                                    }
                                    invalidate();
                                }
                            } else {
                                long i28 = (long) Utilities.i(((((motionEvent.getX() - this.z1) - this.y1) / this.v1) * Math.min(getBaseDuration(), getMaxScrollDuration())) + this.f, getBaseDuration(), 0.0f);
                                szb szbVar20 = this.h;
                                float f59 = szbVar20.h - szbVar20.g;
                                szbVar20.g = (1.0f - f59) * (i28 / getBaseDuration());
                                szb szbVar21 = this.h;
                                float f60 = szbVar21.g;
                                szbVar21.h = f59 + f60;
                                rzb rzbVar30 = this.a;
                                if (rzbVar30 != null) {
                                    rzbVar30.X(true, f60);
                                    this.a.Q1(this.h.h);
                                }
                                invalidate();
                            }
                        } else if (this.k1 == 10 && (runnable = this.b) != null) {
                            runnable.run();
                        }
                    }
                    z = true;
                    uxaVar = this.e1;
                    if (uxaVar != null) {
                    }
                    if (this.n1) {
                    }
                    z2 = false;
                    this.o1 = 1.0f;
                    this.n1 = z2;
                    this.m1 = z2;
                    this.g1 = -1L;
                    this.i1 = -1;
                    velocityTracker = this.q1;
                    if (velocityTracker != null) {
                    }
                }
                this.f1 = System.currentTimeMillis();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (getMeasuredWidth() > 0) {
            if (this.b0 == null || this.a0) {
                this.b0 = new qzb(this, this.P, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                this.V = false;
                this.h0.e(true, 1.0f);
            }
        }
    }

    public final void q() {
        kua kuaVar = new kua((byte) 10);
        ArrayList arrayList = this.s;
        Collections.sort(arrayList, kuaVar);
        szb szbVar = arrayList.isEmpty() ? null : (szb) arrayList.get(0);
        this.w = szbVar;
        if (szbVar != null) {
            long j = szbVar.f;
        }
    }

    public void setCollage(ArrayList<lfb> arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        vzb vzbVar;
        int i = 0;
        while (true) {
            arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            szb szbVar = (szb) arrayList2.get(i);
            if (szbVar != null && (vzbVar = szbVar.c) != null) {
                vzbVar.a();
            }
            i++;
        }
        arrayList2.clear();
        int i2 = 0;
        while (true) {
            arrayList3 = this.r;
            if (i2 >= arrayList3.size()) {
                break;
            }
            qzb qzbVar = (qzb) arrayList3.get(i2);
            if (qzbVar != null) {
                qzbVar.a();
            }
            i2++;
        }
        arrayList3.clear();
        this.i0.e(true, 1.0f);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList3.add(null);
                lfb lfbVar = arrayList.get(i3);
                if (lfbVar.K) {
                    szb szbVar2 = new szb(this);
                    szbVar2.a = i3;
                    szbVar2.b = false;
                    szbVar2.d = lfbVar.L.getAbsolutePath();
                    szbVar2.e = lfbVar.h0;
                    szbVar2.f = lfbVar.X;
                    szbVar2.i = lfbVar.P;
                    szbVar2.g = lfbVar.V;
                    szbVar2.h = lfbVar.W;
                    szbVar2.a(false);
                    szbVar2.b();
                    arrayList2.add(szbVar2);
                }
            }
        }
        q();
        this.n = 0;
    }

    public void setDelegate(rzb rzbVar) {
        this.a = rzbVar;
    }

    public void setMaxCount(int i) {
        this.c0 = i;
    }

    public void setOnHeightChange(Runnable runnable) {
        this.d = runnable;
    }

    public void setOnTimelineClick(Runnable runnable) {
        this.b = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if ((r4 + 240) >= (r7 * r9.U)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if ((r4 + 240) >= (r6 * r9.U)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r4 + 240) >= (r7 * r0.h)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0069, code lost:
    
        r9.d1 = -1;
        r9.c1.e(true, 1.0f);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(long j) {
        szb szbVar = this.h;
        if (szbVar != null) {
            if (j < this.e) {
                float f = j;
                float f2 = szbVar.e;
                if (f <= (szbVar.g * f2) + 240.0f) {
                }
            }
        }
        if (this.O && !this.F && szbVar == null) {
            if (j < this.e) {
                float f3 = j;
                float f4 = this.S;
                if (f3 <= (this.T * f4) + 240.0f) {
                }
            }
        }
        if (this.F && szbVar == null) {
            if (j < this.e) {
                float f5 = j;
                float f6 = this.I;
                if (f5 <= (this.T * f6) + 240.0f) {
                }
            }
        }
        this.e = j;
        invalidate();
    }

    public void setRoundNull(boolean z) {
        n(null, 0L, 0L, 0.0f, 0.0f, 0.0f, z);
    }

    public void setVideoLeft(float f) {
        szb szbVar = this.h;
        if (szbVar == null) {
            return;
        }
        szbVar.g = f;
        invalidate();
    }

    public void setVideoRight(float f) {
        szb szbVar = this.h;
        if (szbVar == null) {
            return;
        }
        szbVar.h = f;
        invalidate();
    }
}
