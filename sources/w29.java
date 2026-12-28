// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.function.IntSupplier;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w29 extends View implements uv7 {
    public static final float[] H0 = new float[128];
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public float E0;
    public VelocityTracker F0;
    public u29 G0;
    public float H;
    public float I;
    public float J;
    public float K;
    public final sn L;
    public float M;
    public f5b N;
    public final ArrayList O;
    public final ArrayList P;
    public final HashSet Q;
    public int R;
    public final DecelerateInterpolator S;
    public final LinearInterpolator T;
    public final ArrayList U;
    public boolean V;
    public final u19 W;
    public boolean a;
    public final float[] a0;
    public boolean b;
    public long b0;
    public final int c;
    public float c0;
    public final long d;
    public float d0;
    public final sx5 e;
    public final l39 e0;
    public final yy8 f;
    public boolean f0;
    public IntSupplier g0;
    public boolean h;
    public double h0;
    public double i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public cu8 n;
    public float n0;
    public float o0;
    public Object p0;
    public final float[] q0;
    public float r;
    public final float[] r0;
    public float s;
    public int s0;
    public v29 t0;
    public j15 u0;
    public j15 v0;
    public boolean w;
    public float w0;
    public float x;
    public float x0;
    public float y;
    public float y0;
    public float z0;

    public w29(Context context, int i, long j, sx5 sx5Var, yy8 yy8Var) {
        super(context);
        this.a = Build.VERSION.SDK_INT >= 33 && fna.o() >= 2;
        this.h = true;
        this.L = new sn(this, 0L, 350L, h63.h);
        this.M = 1.0f;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new HashSet();
        this.S = new DecelerateInterpolator();
        this.T = new LinearInterpolator();
        this.U = new ArrayList();
        this.W = new u19();
        this.a0 = new float[2];
        this.e0 = l39.x;
        this.l0 = 1.0f;
        this.q0 = new float[yv7.w1];
        this.r0 = new float[yv7.w1];
        this.c = i;
        this.d = j;
        this.e = sx5Var;
        this.f = yy8Var;
    }

    private void setAvatarBeat(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            yy8 yy8Var = this.f;
            yy8Var.setPivotX(f == 1.0f ? 0.0f : yy8Var.getWidth() / 2.0f);
            yy8Var.setPivotY(f != 1.0f ? yy8Var.getHeight() / 2.0f : 0.0f);
            yy8Var.setScaleX(f);
            yy8Var.setScaleY(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, boolean z) {
        j15 j15Var;
        float f;
        j15 j15Var2;
        int i;
        boolean z2;
        float f2;
        int i2;
        boolean z3;
        float f3;
        float f4;
        int i3;
        j15 j15Var3;
        float f5;
        u29 u29Var;
        float f6;
        float f7;
        float f8;
        float B;
        float f9;
        Canvas canvas2;
        double d;
        double d2;
        w19 w19Var;
        Bitmap a;
        float f10;
        float f11;
        Canvas canvas3 = canvas;
        boolean z4 = z;
        if (!this.V) {
            return;
        }
        int i4 = 33;
        boolean z5 = true;
        if (this.t0 == null || !canvas3.isHardwareAccelerated() || Build.VERSION.SDK_INT < 33) {
            j15Var = null;
        } else {
            sx5 sx5Var = this.e;
            j15 j15Var4 = z4 ? this.v0 : this.u0;
            if (j15Var4 == null) {
                j15Var4 = new j15();
                if (z4) {
                    this.v0 = j15Var4;
                } else {
                    this.u0 = j15Var4;
                }
            }
            Canvas a2 = j15Var4.a(getWidth(), getHeight());
            ProfileActivity profileActivity = ((nx8) this.t0).b;
            RectF rectF = ProfileActivity.o7;
            float[] fArr = profileActivity.v6;
            if (profileActivity.g1 != null) {
                profileActivity.p2(fArr);
                a2.save();
                a2.translate(profileActivity.g1.getX() - fArr[0], profileActivity.g1.getY() - fArr[1]);
                v09 v09Var = profileActivity.g1;
                v09Var.T = true;
                v09Var.draw(a2);
                v09Var.T = false;
                a2.restore();
            }
            if (z4 && sx5Var.getVisibility() == 0 && sx5Var.getAlpha() > 0.0f) {
                a2.save();
                a2.translate(sx5Var.getLeft(), sx5Var.getTop());
                a2.concat(sx5Var.getMatrix());
                sx5Var.draw(a2);
                a2.restore();
            }
            j15Var4.b();
            j15Var = j15Var4;
        }
        canvas3.save();
        canvas3.clipRect(0.0f, 0.0f, getWidth(), this.J);
        float f12 = 0.001f;
        float f13 = 1.0f;
        if (canvas3.isHardwareAccelerated() && Build.VERSION.SDK_INT >= 33) {
            if (z4) {
                float l = Utilities.l((this.r - 0.0f) / 0.1f);
                float f14 = (1.0f - this.x) * (1.0f - ((3.0f - (l * 2.0f)) * (l * l)));
                if (this.s0 != 0 && f14 > 0.01f && this.o0 > 1.0f) {
                    if (this.p0 == null) {
                        q15 a3 = q15.a();
                        this.p0 = a3;
                        if (a3 == null) {
                            this.p0 = Boolean.FALSE;
                        }
                    }
                    Object obj = this.p0;
                    q15 q15Var = obj instanceof q15 ? (q15) obj : null;
                    if (q15Var != null) {
                        q15Var.d(this.m0, this.n0, this.o0, f14, this.s0, this.r0);
                        float f15 = nm.p;
                        float f16 = (this.o0 * 1.04f) + 4.0f;
                        canvas3.save();
                        canvas3.scale(f15, f15);
                        float f17 = this.m0;
                        float f18 = this.n0;
                        canvas3.drawRect(f17 - f16, f18 - f16, f17 + f16, f18 + f16, q15Var.b);
                        canvas3.restore();
                    }
                }
            } else if (this.k0 > 0.001f) {
                if (this.p0 == null) {
                    q15 a4 = q15.a();
                    this.p0 = a4;
                    if (a4 == null) {
                        this.p0 = Boolean.FALSE;
                    }
                }
                Object obj2 = this.p0;
                q15 q15Var2 = obj2 instanceof q15 ? (q15) obj2 : null;
                if (q15Var2 != null) {
                    int s = aje.s(this.g0.getAsInt(), 1308622847);
                    boolean e = crh.e(131072);
                    l39 l39Var = this.e0;
                    float f19 = (float) l39Var.t;
                    float f20 = this.m0;
                    float f21 = this.n0;
                    float f22 = this.o0;
                    float f23 = this.k0;
                    if (e) {
                        j39 j39Var = l39Var.u;
                        f = 0.0f;
                        j15Var2 = j15Var;
                        float f24 = ((float) j39Var.a) * f19;
                        f11 = ((float) j39Var.b) * f19;
                        f10 = f24;
                    } else {
                        f = 0.0f;
                        j15Var2 = j15Var;
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    q15Var2.c(f20, f21, f22, f23, f10, f11, s, this.q0, this.s0);
                    q15Var2.b(canvas3, getWidth(), this.J, nm.p);
                    i = 0;
                    while (i < this.U.size()) {
                        u29 u29Var2 = (u29) this.U.get(i);
                        if ((u29Var2.t >= f ? z5 : false) == z4) {
                            w29 w29Var = u29Var2.z;
                            if (u29Var2.u > f) {
                                float f25 = u29Var2.r;
                                if (f25 >= 0.5f) {
                                    float f26 = nm.p;
                                    f3 = f12;
                                    float f27 = f25 * f26;
                                    RectF rectF2 = u29Var2.n;
                                    float f28 = u29Var2.p;
                                    f2 = f13;
                                    float f29 = u29Var2.q;
                                    rectF2.set(f28 - f27, f29 - f27, f28 + f27, f29 + f27);
                                    boolean z6 = (u29Var2.k == null || !canvas3.isHardwareAccelerated()) ? false : z5;
                                    if (!z6 || Build.VERSION.SDK_INT < i4) {
                                        f5 = f25;
                                        i2 = i;
                                        z3 = z5;
                                        u29Var = u29Var2;
                                        f6 = f26;
                                        j15Var3 = j15Var2;
                                        f7 = 0.5f;
                                        canvas3.save();
                                        canvas3.translate(u29Var.p, u29Var.q);
                                        float f30 = f5 / 21.0f;
                                        canvas3.scale(f30, f30);
                                        Paint paint = u29Var.j;
                                        if (paint != null) {
                                            paint.setAlpha((int) (u29Var.u * 255.0f));
                                            f4 = 0.0f;
                                            canvas3.drawCircle(0.0f, 0.0f, nm.M(10.0f) + nm.M(21.0f), u29Var.j);
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        u29Var.g.d();
                                        u29Var.g.b(canvas3, aje.q1(0.9f, -1), u29Var.u);
                                        canvas3.restore();
                                    } else {
                                        t19 t19Var = u29Var2.v;
                                        float f31 = t19Var == null ? f : (float) t19Var.m;
                                        if (!u29Var2.y && (w19Var = u29Var2.x) != null && (a = w19Var.a()) != null) {
                                            u29Var2.k.d(a);
                                            u29Var2.y = z5;
                                        }
                                        k15 k15Var = u29Var2.k;
                                        float[] fArr2 = H0;
                                        v19 v19Var = u29Var2.w;
                                        i2 = i;
                                        double d3 = f25;
                                        z3 = z5;
                                        double d4 = w29Var.c0;
                                        f5 = f25;
                                        double d5 = f31;
                                        double d6 = w29Var.W.l;
                                        float f32 = f31;
                                        boolean[] zArr = v19Var.l;
                                        double min = Math.min(Math.max(d5, 0.0d), 1.0d);
                                        double d7 = 1.0d;
                                        int i5 = 0;
                                        int i6 = 0;
                                        while (i5 < 16) {
                                            double d8 = zArr[i5] ? d7 : d7 - min;
                                            if (d8 < 0.02d) {
                                                d = d3;
                                            } else {
                                                double d9 = d8;
                                                d = d3;
                                                double min2 = Math.min(((Math.sin((v19Var.i[i5] * d4) + v19Var.f[i5]) * 0.5d) + 0.5d) * d9 * ((d6 * 0.8d) + d7), d7);
                                                double d10 = ((0.2d * min2) + 0.8d) * v19Var.e[i5] * d;
                                                if (zArr[i5]) {
                                                    d7 = 1.0d;
                                                    d2 = (2.0d * min) + 1.0d;
                                                } else {
                                                    d7 = 1.0d;
                                                    d2 = 1.0d;
                                                }
                                                double d11 = d10 * d2 * ((0.45d * d6) + d7);
                                                double d12 = ((0.1d * d6) + d7) * d;
                                                double d13 = -((v19Var.h[i5] * d4) + v19Var.g[i5]);
                                                int i7 = i6 << 3;
                                                fArr2[i7] = (float) (v19Var.a[i5] * d12);
                                                fArr2[i7 + 1] = (float) (v19Var.b[i5] * d12);
                                                fArr2[i7 + 2] = (float) d11;
                                                fArr2[i7 + 3] = (float) Math.cos(d13);
                                                fArr2[i7 + 4] = (float) Math.sin(d13);
                                                fArr2[i7 + 5] = (float) (((0.55d * min2) + 0.35d) * d9);
                                                fArr2[i7 + 6] = (float) (0.4d * min2);
                                                fArr2[i7 + 7] = v19Var.k[i5] ? f2 : f;
                                                i6++;
                                            }
                                            i5++;
                                            d3 = d;
                                        }
                                        k15Var.e(i6, fArr2);
                                        u29Var = u29Var2;
                                        float l2 = Utilities.l((-u29Var.s) / 100.0f) * 0.08f;
                                        float l3 = (f2 - (Utilities.l(f32) * 0.45f)) * 1.05f * (t19Var == null ? f2 : (float) t19Var.J);
                                        float min3 = (float) Math.min(t19Var == null ? 0.0d : t19Var.I, 1.4d);
                                        float f33 = w29Var.k0;
                                        float A = (f33 * 0.25f) + emb.A(f33, 1.3f, f2, min3);
                                        k15 k15Var2 = u29Var.k;
                                        float f34 = w29Var.c0;
                                        float f35 = w29Var.d0;
                                        if (t19Var != null) {
                                            k15Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, f32 + f2, (float) t19Var.p, (float) t19Var.q, (float) t19Var.y, (float) t19Var.z, u29Var.u);
                                            f2 = 1.0f;
                                        } else {
                                            f2 = f2;
                                            k15Var2.c(f5, f2 / f26, f34, f35, l3, l2, A, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, u29Var.u);
                                        }
                                        if (j15Var2 != null) {
                                            k15 k15Var3 = u29Var.k;
                                            j15Var3 = j15Var2;
                                            RenderNode renderNode = j15Var3.a;
                                            float f36 = u29Var.p;
                                            float f37 = u29Var.q;
                                            if (w29Var.k0 <= f3) {
                                                B = f;
                                                f7 = 0.5f;
                                                canvas2 = canvas;
                                                f6 = f26;
                                                f9 = f5;
                                            } else {
                                                if (crh.e(131072)) {
                                                    l39 l39Var2 = w29Var.e0;
                                                    f8 = (float) (l39Var2.t * l39Var2.u.b);
                                                } else {
                                                    f8 = f;
                                                }
                                                f7 = 0.5f;
                                                B = emb.B(f8, 0.14f, 0.5f, w29Var.k0);
                                                f6 = f26;
                                                f9 = f5;
                                                canvas2 = canvas;
                                            }
                                            k15Var3.b(canvas2, renderNode, f36, f37, f9, f6, B);
                                            canvas3 = canvas2;
                                            f5 = f9;
                                        } else {
                                            canvas3 = canvas;
                                            f6 = f26;
                                            j15Var3 = j15Var2;
                                            f7 = 0.5f;
                                        }
                                        canvas3.save();
                                        canvas3.translate(u29Var.p, u29Var.q);
                                        canvas3.scale(f6, f6);
                                        k15 k15Var4 = u29Var.k;
                                        float f38 = f;
                                        canvas3.drawCircle(f38, f38, k15Var4.a + k15Var4.b, k15Var4.c);
                                        canvas3.restore();
                                        f4 = 0.0f;
                                    }
                                    if (u29Var.l != null) {
                                        canvas3.save();
                                        canvas3.translate(u29Var.p, u29Var.q);
                                        int i8 = (int) ((26.0f * f27) / 21.0f);
                                        if (z6) {
                                            float f39 = w29Var.c0;
                                            canvas3.translate(0.07f * f27 * ((float) Math.sin(0.43f * f39)), emb.A((float) Math.sin(f39 * 1.1f), 0.03f, ((float) Math.sin((0.61f * f39) + f2)) * 0.06f, f27));
                                            canvas3.rotate(((float) Math.sin(f39 * f7)) * 5.0f);
                                        }
                                        int i9 = (-i8) / 2;
                                        int i10 = i8 / 2;
                                        u29Var.l.setBounds(i9, i9, i10, i10);
                                        u29Var.l.setAlpha((int) (u29Var.u * 255.0f));
                                        u29Var.l.draw(canvas3);
                                        canvas3.restore();
                                    }
                                    if (z6) {
                                        i3 = 33;
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            canvas3.save();
                                            canvas3.translate(u29Var.p, u29Var.q);
                                            canvas3.scale(f6, f6);
                                            float f40 = f5 * 1.1f;
                                            float f41 = -f40;
                                            canvas3.drawRect(f41, f41, f40, f40, u29Var.k.d);
                                            canvas.restore();
                                        }
                                    } else {
                                        i3 = 33;
                                    }
                                    z4 = z;
                                    f = f4;
                                    j15Var2 = j15Var3;
                                    i4 = i3;
                                    f12 = f3;
                                    f13 = f2;
                                    z5 = z3;
                                    i = i2 + 1;
                                    canvas3 = canvas;
                                }
                            }
                        }
                        f2 = f13;
                        i2 = i;
                        z3 = z5;
                        f3 = f12;
                        f4 = f;
                        i3 = i4;
                        j15Var3 = j15Var2;
                        z4 = z;
                        f = f4;
                        j15Var2 = j15Var3;
                        i4 = i3;
                        f12 = f3;
                        f13 = f2;
                        z5 = z3;
                        i = i2 + 1;
                        canvas3 = canvas;
                    }
                    boolean z7 = z5;
                    canvas.restore();
                    if (z) {
                        if (!crh.e(131072)) {
                            u19 u19Var = this.W;
                            if (u19Var.n == 0) {
                                double d14 = u19Var.h;
                                ArrayList arrayList = u19Var.m;
                                if (d14 != 0.0d) {
                                    z2 = !arrayList.isEmpty();
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        Object obj3 = arrayList.get(i11);
                                        i11++;
                                        t19 t19Var2 = (t19) obj3;
                                        if (Math.abs(t19Var2.f) <= 0.001d) {
                                            if (Math.abs(t19Var2.i) + Math.abs(t19Var2.h) + Math.abs(t19Var2.g) <= 0.05d) {
                                                if (Math.abs(t19Var2.l) + Math.abs(t19Var2.k) + Math.abs(t19Var2.j) <= 0.5d && Math.abs(t19Var2.m) <= 0.001d && Math.abs(t19Var2.n) <= 0.01d && Math.abs(t19Var2.L - (!t19Var2.N ? 1 : 0)) <= 0.001d && Math.abs(t19Var2.M) <= 0.01d && Math.hypot(t19Var2.p, t19Var2.q) <= 0.05d && Math.hypot(t19Var2.r, t19Var2.s) <= 0.5d && Double.isNaN(t19Var2.o) && Math.hypot(t19Var2.y, t19Var2.z) <= 0.001d && Math.abs(t19Var2.G) <= 0.001d) {
                                                }
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                                if (!z2) {
                                    l39 l39Var3 = this.e0;
                                    if (l39Var3.t <= 0.001d && ((l39Var3.b <= 0 || !l39Var3.w) && this.h0 == 0.0d && this.i0 == 0.0d)) {
                                        return;
                                    }
                                }
                            }
                            z2 = z7;
                            if (!z2) {
                            }
                        }
                        postInvalidateOnAnimation();
                        return;
                    }
                    return;
                }
            }
        }
        f = 0.0f;
        j15Var2 = j15Var;
        i = 0;
        while (i < this.U.size()) {
        }
        boolean z72 = z5;
        canvas.restore();
        if (z) {
        }
    }

    public final boolean b(float f, float f2) {
        return this.a && this.h && this.V && getVisibility() == 0 && getAlpha() >= 1.0f && this.r <= 0.0f && this.s >= 1.0f && f2 <= this.J && Math.abs(f - this.w0) <= this.y0 && Math.abs(f2 - this.x0) <= this.z0;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021e A[LOOP:4: B:84:0x021a->B:86:0x021e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        TLRPC.EmojiStatus emojiStatus;
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        u29 u29Var;
        u29 u29Var2;
        if (!gj7.w1(this.c).r4.b2.f) {
            return;
        }
        this.R = gj7.w1(this.c).r4.Z1.f();
        this.O.clear();
        this.O.addAll(this.P);
        this.P.clear();
        this.Q.clear();
        long j = this.d;
        int i6 = this.c;
        if (j >= 0) {
            qzc b2 = gj7.w1(i6).b2(Long.valueOf(this.d));
            if (b2 != null) {
                emojiStatus = b2.emoji_status;
            }
            emojiStatus = null;
        } else {
            qzc b22 = gj7.w1(i6).b2(Long.valueOf(-this.d));
            if (b22 != null) {
                emojiStatus = b22.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.Q.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        int i7 = 0;
        f5b D = o5b.v(this.c, false).D(this.d, true);
        this.N = D;
        if (D != null) {
            for (int i8 = 0; i8 < this.N.l.size(); i8++) {
                dmc dmcVar = (dmc) this.N.l.get(i8);
                if (!dmcVar.unsaved && dmcVar.pinned_to_top) {
                    TL_stars.StarGift starGift = dmcVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        u29 u29Var3 = new u29(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.Q.contains(Long.valueOf(u29Var3.a))) {
                            this.P.add(u29Var3);
                            this.Q.add(Long.valueOf(u29Var3.a));
                        }
                    }
                }
            }
        }
        if (this.P.size() == this.O.size()) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                u29 u29Var4 = (u29) this.P.get(i9);
                u29 u29Var5 = (u29) this.O.get(i9);
                if (u29Var5 == null) {
                    u29Var4.getClass();
                } else if (u29Var5.a == u29Var4.a) {
                }
            }
            z = false;
            for (i = 0; i < this.P.size(); i++) {
                u29 u29Var6 = (u29) this.P.get(i);
                int i10 = 0;
                while (true) {
                    if (i10 >= this.O.size()) {
                        u29Var2 = null;
                        break;
                    } else {
                        if (((u29) this.O.get(i10)).a == u29Var6.a) {
                            u29Var2 = (u29) this.O.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (u29Var2 != null) {
                    u29Var6.getClass();
                    u29Var6.i = u29Var2.i;
                    u29Var6.l = u29Var2.l;
                    u29Var6.j = u29Var2.j;
                    u29Var6.k = u29Var2.k;
                    u29Var6.w = u29Var2.w;
                    u29Var6.x = u29Var2.x;
                    u29Var6.y = u29Var2.y;
                    u29Var6.m = u29Var2.m;
                    u29Var6.g = u29Var2.g;
                    u29Var6.h = u29Var2.h;
                } else {
                    float M = nm.M(22.5f);
                    int i11 = u29Var6.d;
                    u29Var6.i = new RadialGradient(0.0f, 0.0f, M, new int[]{i11, aje.q1(0.0f, i11)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    u29Var6.j = paint;
                    paint.setShader(u29Var6.i);
                    if (this.a && Build.VERSION.SDK_INT >= 33) {
                        u29Var6.k = k15.a(u29Var6.d);
                        u29Var6.w = new v19(u29Var6.a);
                        TLRPC.Document document = u29Var6.f;
                        if (document != null) {
                            u29Var6.x = new w19(this.c, document);
                            if (isAttachedToWindow()) {
                                u29Var6.x.a.b(this);
                            }
                        }
                    }
                    TLRPC.Document document2 = u29Var6.b;
                    int i12 = this.c;
                    if (document2 != null) {
                        u29Var6.l = cn.l(i12, 0, document2);
                    } else {
                        u29Var6.l = cn.m(i12, u29Var6.c, null, 0);
                    }
                    sn snVar = new sn(this, 0L, 320L, (Interpolator) null);
                    u29Var6.m = snVar;
                    snVar.f(true, 0.0f);
                    if (isAttachedToWindow()) {
                        u29Var6.l.b(this);
                    }
                }
            }
            arrayList = new ArrayList();
            for (i2 = 0; i2 < this.R; i2 = ss6.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < this.O.size(); i3++) {
                u29 u29Var7 = (u29) this.O.get(i3);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.P.size()) {
                        u29Var = null;
                        break;
                    } else {
                        if (((u29) this.P.get(i13)).a == u29Var7.a) {
                            u29Var = (u29) this.P.get(i13);
                            break;
                        }
                        i13++;
                    }
                }
                if (u29Var == null) {
                    u29Var7.l.o(this);
                    u29Var7.l = null;
                    u29Var7.i = null;
                    w19 w19Var = u29Var7.x;
                    if (w19Var != null) {
                        w19Var.a.o(this);
                        u29Var7.x = null;
                    }
                } else {
                    arrayList.remove(Integer.valueOf(u29Var7.h));
                }
            }
            if (!arrayList.isEmpty()) {
                fg0 fg0Var = new fg0(arrayList);
                for (int i14 = 0; i14 < this.P.size(); i14++) {
                    u29 u29Var8 = (u29) this.P.get(i14);
                    if (u29Var8.h == -1) {
                        u29Var8.h = ((Integer) fg0Var.e()).intValue();
                    }
                }
            }
            if (this.a) {
                int size = this.P.size();
                long[] jArr = new long[size];
                for (int i15 = 0; i15 < size; i15++) {
                    jArr[i15] = ((u29) this.P.get(i15)).a;
                }
                u19 u19Var = this.W;
                ArrayList arrayList2 = u19Var.m;
                HashMap hashMap = new HashMap();
                for (int i16 = 0; i16 < size; i16++) {
                    if (!hashMap.containsKey(Long.valueOf(jArr[i16]))) {
                        hashMap.put(Long.valueOf(jArr[i16]), Integer.valueOf(i16));
                    }
                }
                int size2 = arrayList2.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj = arrayList2.get(i17);
                    i17++;
                    t19 t19Var = (t19) obj;
                    Integer num = (Integer) hashMap.get(Long.valueOf(t19Var.a));
                    if (num != null) {
                        t19Var.b = num.intValue();
                        t19Var.N = false;
                    } else {
                        t19Var.N = true;
                    }
                }
                int size3 = arrayList2.size();
                t19 t19Var2 = null;
                int i18 = 0;
                while (i18 < size3) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    t19 t19Var3 = (t19) obj2;
                    if (!t19Var3.N && (t19Var2 == null || t19Var3.b == 0)) {
                        t19Var2 = t19Var3;
                    }
                }
                double d = t19Var2 != null ? t19Var2.e : 0.6d;
                int i19 = 0;
                while (i19 < size) {
                    if (((Integer) hashMap.get(Long.valueOf(jArr[i19]))).intValue() == i19 && u19Var.c(jArr[i19]) == null) {
                        double d2 = ((i19 % 3) * 2.0943951023931953d) + d;
                        int size4 = arrayList2.size();
                        int i20 = i7;
                        while (true) {
                            if (i20 >= size4) {
                                i4 = size;
                                break;
                            }
                            Object obj3 = arrayList2.get(i20);
                            i20++;
                            t19 t19Var4 = (t19) obj3;
                            if (!t19Var4.N) {
                                i4 = size;
                                if (t19Var4.b == i19 - 3) {
                                    d2 = 3.141592653589793d + t19Var4.e;
                                    break;
                                }
                            } else {
                                i4 = size;
                            }
                            size = i4;
                        }
                        i5 = i19;
                        arrayList2.add(new t19(jArr[i19], i5, d2, u19Var.h * u19Var.i));
                    } else {
                        i4 = size;
                        i5 = i19;
                    }
                    i19 = i5 + 1;
                    size = i4;
                    i7 = 0;
                }
                t19 t19Var5 = u19Var.o;
                if (t19Var5 != null && t19Var5.N) {
                    u19Var.o = null;
                    u19Var.n = (byte) 0;
                }
                Collections.sort(arrayList2, new yk7((byte) 14));
            }
            if (z) {
                return;
            }
            invalidate();
            return;
        }
        z = true;
        while (i < this.P.size()) {
        }
        arrayList = new ArrayList();
        while (i2 < this.R) {
        }
        while (i3 < this.O.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (this.a) {
        }
        if (z) {
        }
    }

    public final void d() {
        boolean z = this.a && isAttachedToWindow();
        if (this.f0 != z) {
            this.f0 = z;
            l39 l39Var = this.e0;
            if (z) {
                l39Var.b++;
                return;
            }
            l39Var.b = Math.max(0, l39Var.b - 1);
            if (l39Var.b == 0) {
                l39Var.t = 0.0d;
                j39 j39Var = l39Var.u;
                j39Var.c = 0.0d;
                j39Var.b = 0.0d;
                j39Var.a = 0.0d;
                j39Var.f = 0;
            }
            setAvatarBeat(1.0f);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.M3 && ((Long) objArr[0]).longValue() == this.d) {
            c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bc A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float M;
        int M2;
        float f;
        float f2;
        float l;
        float f3;
        float f4;
        float f5;
        u29 u29Var;
        float f6;
        float f7;
        float f8;
        double d;
        double d2;
        double d3;
        int i;
        u29 u29Var2;
        double d4;
        float l2;
        v19 v19Var;
        double d5;
        int i2;
        int i3;
        double d6;
        double min;
        boolean z;
        double exp;
        double d7;
        double d8;
        double d9;
        w29 w29Var = this;
        if (!w29Var.a) {
            float f9 = 0.5f;
            if (w29Var.P.isEmpty() || w29Var.r >= 1.0f || w29Var.s <= 0.0f) {
                return;
            }
            float x = w29Var.e.getX();
            float y = w29Var.e.getY();
            float scaleX = w29Var.e.getScaleX() * w29Var.e.getWidth();
            float scaleY = w29Var.e.getScaleY() * w29Var.e.getHeight();
            float O = nm.O(96.0f);
            float min2 = Math.min(x, (w29Var.getWidth() - O) / 2.0f);
            float C = du2.C(w29Var.K, O, 2.0f, y);
            float max = Math.max(scaleX, O);
            float max2 = Math.max(scaleY, O);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, w29Var.getWidth(), w29Var.J);
            float f10 = (max / 2.0f) + min2;
            float f11 = (max2 / 2.0f) + C;
            float f12 = (scaleX / 2.0f) + x;
            float f13 = (scaleY / 2.0f) + y;
            float f14 = w29Var.J;
            float f15 = f14 / w29Var.K;
            float l3 = Utilities.l((f14 - (a.getCurrentActionBarHeight() + nm.m)) / nm.M(50.0f));
            int i4 = 0;
            while (i4 < w29Var.P.size()) {
                u29 u29Var3 = (u29) w29Var.P.get(i4);
                float f16 = u29Var3.m.f(false, 1.0f);
                float V1 = nm.V1(f9, 1.0f, f16);
                float f17 = f11;
                float h = rh4.h(1.0f, w29Var.x, (1.0f - w29Var.r) * f16, l3);
                int i5 = u29Var3.h;
                float f18 = C;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            M = ((f10 * 2.0f) / 3.0f) - (nm.M(12.0f) * f15);
                            f = (f18 + max2) - nm.M(16.0f);
                        } else if (i5 == 3) {
                            M = (nm.M(20.0f) * f15) + (1.5f * f10);
                            M2 = nm.M(13.0f);
                        } else if (i5 != 4) {
                            M = (nm.M(12.0f) * f15) + ((f10 * 4.0f) / 3.0f);
                            f = (f18 + max2) - nm.M(16.0f);
                        } else {
                            M = (nm.M(12.0f) * f15) + ((f10 * 4.0f) / 3.0f);
                            f = f18 - nm.M(4.0f);
                        }
                        f2 = 0.9f;
                        float min3 = (!w29Var.w || f16 >= 1.0f) ? w29Var.s : Math.min(f16, w29Var.s);
                        float f19 = f2 * 0.2f;
                        l = min3 >= 1.0f - f19 ? 1.0f : Utilities.l(((min3 - 0.32000002f) + f19) / 0.67999995f);
                        if (l < 1.0f) {
                            M = nm.V1(f12, M, w29Var.S.getInterpolation(l));
                            f = nm.V1(f13, f, w29Var.T.getInterpolation(l));
                            f3 = 2.0f;
                            V1 = nm.V1(V1 / 2.0f, V1, l);
                        } else {
                            f3 = 2.0f;
                        }
                        if (h <= 0.0f) {
                            f4 = f13;
                            f5 = f10;
                            f9 = 0.5f;
                        } else {
                            float M3 = nm.M(45.0f);
                            float f20 = V1;
                            float f21 = M3 / f3;
                            f4 = f13;
                            f5 = f10;
                            u29Var3.n.set(M - f21, f - f21, M + f21, f + f21);
                            canvas.save();
                            canvas.translate(M, f);
                            canvas.rotate(0.0f);
                            float a = u29Var3.o.a(0.1f) * f20;
                            canvas.scale(a, a);
                            u29Var3.g.d();
                            u29Var3.g.b(canvas, u29Var3.d, h);
                            Paint paint = u29Var3.j;
                            if (paint != null) {
                                paint.setAlpha((int) (h * 255.0f * 1.0f));
                                float f22 = (-M3) / 2.0f;
                                u29Var = u29Var3;
                                f9 = 0.5f;
                                canvas.drawRect(f22, f22, f21, f21, u29Var3.j);
                            } else {
                                u29Var = u29Var3;
                                f9 = 0.5f;
                            }
                            if (u29Var.l != null) {
                                int M4 = nm.M(24.0f);
                                int i6 = (-M4) / 2;
                                int i7 = M4 / 2;
                                u29Var.l.setBounds(i6, i6, i7, i7);
                                u29Var.l.setAlpha((int) (h * 255.0f));
                                u29Var.l.draw(canvas);
                            }
                            canvas.restore();
                        }
                        i4++;
                        w29Var = this;
                        f11 = f17;
                        C = f18;
                        f13 = f4;
                        f10 = f5;
                    } else {
                        M = ((f10 * 2.0f) / 3.0f) - (nm.M(6.0f) * f15);
                        f = f18 - nm.M(4.0f);
                    }
                    f2 = 0.0f;
                    if (w29Var.w) {
                    }
                    float f192 = f2 * 0.2f;
                    if (min3 >= 1.0f - f192) {
                    }
                    if (l < 1.0f) {
                    }
                    if (h <= 0.0f) {
                    }
                    i4++;
                    w29Var = this;
                    f11 = f17;
                    C = f18;
                    f13 = f4;
                    f10 = f5;
                } else {
                    M = (f10 / 2.0f) - (nm.M(20.0f) * f15);
                    M2 = nm.M(13.0f);
                }
                f = f17 - M2;
                f2 = 1.6f;
                if (w29Var.w) {
                }
                float f1922 = f2 * 0.2f;
                if (min3 >= 1.0f - f1922) {
                }
                if (l < 1.0f) {
                }
                if (h <= 0.0f) {
                }
                i4++;
                w29Var = this;
                f11 = f17;
                C = f18;
                f13 = f4;
                f10 = f5;
            }
            canvas.restore();
            return;
        }
        w29Var.U.clear();
        boolean z2 = !w29Var.P.isEmpty() && w29Var.r < 1.0f && w29Var.s > 0.0f;
        w29Var.V = z2;
        if (z2) {
            float x2 = w29Var.e.getX();
            float y2 = w29Var.e.getY();
            float scaleX2 = w29Var.e.getScaleX() * w29Var.e.getWidth();
            float scaleY2 = w29Var.e.getScaleY() * w29Var.e.getHeight();
            float O2 = nm.O(96.0f);
            float min4 = Math.min(x2, (w29Var.getWidth() - O2) / 2.0f);
            float C2 = du2.C(w29Var.K, O2, 2.0f, y2);
            float max3 = min4 + (Math.max(scaleX2, O2) / 2.0f);
            float max4 = (Math.max(scaleY2, O2) / 2.0f) + C2;
            float f23 = scaleX2 / 2.0f;
            float f24 = x2 + f23;
            float f25 = (scaleY2 / 2.0f) + y2;
            float f26 = nm.p;
            boolean e = crh.e(131072);
            u19 u19Var = w29Var.W;
            float f27 = 1.0f;
            u19Var.a = max3 / f26;
            u19Var.b = max4 / f26;
            u19Var.c = r17 / f26;
            u19Var.d = Math.min(1.0d, (((w29Var.getWidth() / 2.0f) / f26) - 4.0f) / 206.8d);
            u19 u19Var2 = w29Var.W;
            u19Var2.getClass();
            u19Var2.e = nm.m / f26;
            u19Var2.f = w29Var.getWidth() / f26;
            u19 u19Var3 = w29Var.W;
            u19Var3.g = w29Var.J / f26;
            double d10 = 1.0d;
            double d11 = w29Var.b ? 0.0d : 0.3499999940395355d;
            boolean z3 = true;
            if (u19Var3.h == d11) {
                f6 = 2.0f;
            } else {
                u19Var3.h = d11;
                ArrayList arrayList = u19Var3.m;
                int size = arrayList.size();
                f6 = 2.0f;
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((t19) obj).f = u19Var3.i * d11;
                }
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = w29Var.b0;
            if (j != uptimeMillis) {
                if (j == 0) {
                    min = 0.0d;
                    d = 6.283185307179586d;
                } else {
                    d = 6.283185307179586d;
                    min = Math.min(uptimeMillis - j, 100L) / 1000.0d;
                }
                w29Var.b0 = uptimeMillis;
                l39 l39Var = w29Var.e0;
                int i9 = w29Var.c;
                d2 = 0.001d;
                long j2 = w29Var.d;
                if (l39Var.b > 0) {
                    MediaController x3 = MediaController.x();
                    f7 = f26;
                    bj7 bj7Var = x3.U0;
                    f8 = f23;
                    xa7 xa7Var = x3.y0;
                    if (bj7Var != null && bj7Var.a == i9 && bj7Var.b == j2 && xa7Var != null && !x3.G()) {
                        if (l39Var.a.tryLock()) {
                            try {
                                if (l39Var.f == null || Double.isNaN(l39Var.i)) {
                                    z = false;
                                } else {
                                    z = l39Var.f.d(((MediaController.x().y0 == null ? -1L : r3.z(r5)) / 1000.0d) - l39Var.i, l39Var.v);
                                }
                            } finally {
                                l39Var.a.unlock();
                            }
                        } else {
                            z = l39Var.w;
                        }
                        l39Var.w = z;
                        double d12 = !z ? 1.0d : 0.0d;
                        double d13 = l39Var.t;
                        exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d13)) + d13;
                        l39Var.t = exp;
                        if (exp >= 0.001d) {
                            d7 = 0.0d;
                            l39Var.t = 0.0d;
                        } else if (z) {
                            j39 j39Var = l39Var.u;
                            j39 j39Var2 = l39Var.v;
                            j39Var.a = j39Var2.a;
                            j39Var.b = j39Var2.b;
                            j39Var.c = j39Var2.c;
                            j39Var.f = j39Var2.f;
                            int i10 = 0;
                            while (true) {
                                j39 j39Var3 = l39Var.v;
                                if (i10 >= j39Var3.f) {
                                    break;
                                }
                                j39 j39Var4 = l39Var.u;
                                j39Var4.d[i10] = j39Var3.d[i10];
                                j39Var4.e[i10] = j39Var3.e[i10];
                                i10++;
                            }
                            d7 = 0.0d;
                            double d14 = w29Var.e0.w ? 1.0d : d7;
                            double d15 = d / (d14 > d7 ? 0.9d : 0.6d);
                            if (min > d7) {
                                double d16 = w29Var.i0;
                                d8 = min;
                                double d17 = w29Var.h0;
                                double d18 = ((((d14 - d17) * (d15 * d15)) - ((d15 * 2.0d) * d16)) * d8) + d16;
                                w29Var.i0 = d18;
                                double d19 = (d18 * d8) + d17;
                                w29Var.h0 = d19;
                                if (Math.abs(d19 - d14) < 0.001d && Math.abs(w29Var.i0) < 0.001d) {
                                    w29Var.h0 = d14;
                                    w29Var.i0 = 0.0d;
                                }
                            } else {
                                d8 = min;
                            }
                            d9 = d8;
                            w29Var.W.h(d9, uptimeMillis / 1000.0d, w29Var.b, w29Var.e0);
                            if (e && min > d7) {
                                w29Var.c0 = (float) ((w29Var.c0 + d9) % 3600.0d);
                                w29Var.d0 = (float) (((0.8999999761581421d * d9) + w29Var.d0) % 3600.0d);
                            }
                            d3 = d9;
                        } else {
                            d7 = 0.0d;
                        }
                        j39 j39Var5 = l39Var.u;
                        j39Var5.c = d7;
                        j39Var5.b = d7;
                        j39Var5.a = d7;
                        j39Var5.f = 0;
                        if (w29Var.e0.w) {
                        }
                        double d152 = d / (d14 > d7 ? 0.9d : 0.6d);
                        if (min > d7) {
                        }
                        d9 = d8;
                        w29Var.W.h(d9, uptimeMillis / 1000.0d, w29Var.b, w29Var.e0);
                        if (e) {
                            w29Var.c0 = (float) ((w29Var.c0 + d9) % 3600.0d);
                            w29Var.d0 = (float) (((0.8999999761581421d * d9) + w29Var.d0) % 3600.0d);
                        }
                        d3 = d9;
                    }
                } else {
                    f7 = f26;
                    f8 = f23;
                }
                z = false;
                l39Var.w = z;
                if (!z) {
                }
                double d132 = l39Var.t;
                exp = ((1.0d - Math.exp((-Math.min(Math.max(min, 0.0d), 0.1d)) / 0.35d)) * (d12 - d132)) + d132;
                l39Var.t = exp;
                if (exp >= 0.001d) {
                }
                j39 j39Var52 = l39Var.u;
                j39Var52.c = d7;
                j39Var52.b = d7;
                j39Var52.a = d7;
                j39Var52.f = 0;
                if (w29Var.e0.w) {
                }
                double d1522 = d / (d14 > d7 ? 0.9d : 0.6d);
                if (min > d7) {
                }
                d9 = d8;
                w29Var.W.h(d9, uptimeMillis / 1000.0d, w29Var.b, w29Var.e0);
                if (e) {
                }
                d3 = d9;
            } else {
                f7 = f26;
                f8 = f23;
                d = 6.283185307179586d;
                d2 = 0.001d;
                d3 = 0.0d;
            }
            u19 u19Var4 = w29Var.W;
            float[] fArr = w29Var.a0;
            double[] dArr = u19Var4.t;
            n66[] n66VarArr = u19.y;
            int length = n66VarArr.length;
            double d20 = 0.0d;
            int i11 = 0;
            double d21 = 0.0d;
            while (i11 < length) {
                n66[] n66VarArr2 = n66VarArr;
                n66 n66Var = n66VarArr2[i11];
                int i12 = length;
                int i13 = i11;
                double d22 = u19Var4.d * n66Var.e * 1.4d;
                int i14 = 0;
                while (i14 < 36) {
                    u19Var4.f(n66Var, (i14 * d) / 36.0d, dArr);
                    d21 = Math.max(d21, Math.abs(dArr[0] - u19Var4.a) + d22);
                    d20 = Math.max(d20, Math.abs(dArr[1] - u19Var4.b) + d22);
                    i14++;
                    f24 = f24;
                }
                n66VarArr = n66VarArr2;
                length = i12;
                i11 = i13 + 1;
            }
            float f28 = f24;
            fArr[0] = (float) d21;
            fArr[1] = (float) d20;
            w29Var.w0 = max3;
            w29Var.x0 = max4;
            float[] fArr2 = w29Var.a0;
            w29Var.y0 = fArr2[0] * f7;
            w29Var.z0 = fArr2[1] * f7;
            float l4 = Utilities.l((w29Var.J - (a.getCurrentActionBarHeight() + nm.m)) / nm.M(50.0f));
            int i15 = 0;
            while (i15 < w29Var.P.size()) {
                u29 u29Var4 = (u29) w29Var.P.get(i15);
                t19 c = w29Var.W.c(u29Var4.a);
                u29Var4.v = c;
                if (c == null) {
                    i = i15;
                    d4 = d3;
                } else {
                    if (d3 <= 0.0d || (v19Var = u29Var4.w) == null) {
                        i = i15;
                        u29Var2 = u29Var4;
                    } else {
                        double d23 = c.A;
                        double d24 = c.B;
                        double d25 = c.D;
                        double d26 = c.m;
                        i = i15;
                        boolean[] zArr = v19Var.l;
                        double[] dArr2 = v19Var.d;
                        double[] dArr3 = v19Var.c;
                        double[] dArr4 = v19Var.f;
                        double[] dArr5 = v19Var.n;
                        double[] dArr6 = v19Var.m;
                        double[] dArr7 = v19Var.b;
                        double[] dArr8 = v19Var.a;
                        double min5 = Math.min(Math.max(d3, 0.0d), 0.03333333333333333d);
                        boolean z4 = v19Var.o;
                        double d27 = v19Var.p;
                        double d28 = v19Var.q;
                        v19Var.o = z3;
                        v19Var.p = d23;
                        u29Var2 = u29Var4;
                        v19Var.q = d24;
                        if (min5 > 0.0d && z4 && d25 > d10) {
                            double d29 = v19Var.r;
                            double d30 = v19Var.s;
                            double d31 = -min5;
                            double exp2 = d10 - Math.exp(d31 / 0.03d);
                            double d32 = v19Var.r;
                            v19Var.r = ((((d23 - d27) / min5) - d32) * exp2) + d32;
                            double d33 = v19Var.s;
                            v19Var.s = ((((d24 - d28) / min5) - d33) * exp2) + d33;
                            double exp3 = d10 - Math.exp(d31 / 0.05d);
                            double d34 = v19Var.t;
                            double d35 = ((((v19Var.r - d29) / min5) - d34) * exp3) + d34;
                            v19Var.t = d35;
                            double d36 = v19Var.u;
                            double d37 = ((((v19Var.s - d30) / min5) - d36) * exp3) + d36;
                            v19Var.u = d37;
                            double d38 = 0.9d / d25;
                            d4 = d3;
                            double d39 = (-d35) * d38;
                            double d40 = (-d37) * d38;
                            double d41 = 0.08d;
                            double hypot = ((Math.hypot(d35, d37) / d25) * min5 * 0.08d) + v19Var.v;
                            double d42 = d10;
                            double min6 = Math.min(hypot, d42);
                            v19Var.v = min6;
                            v19Var.v = min6 * Math.exp(d31 / 1.6d);
                            double min7 = Math.min(Math.max(d26, 0.0d), d42);
                            double d43 = (0.18d * min7) + 0.34d;
                            double d44 = 0.0d;
                            int i16 = 0;
                            int i17 = 16;
                            while (i16 < 16) {
                                dArr5[i16] = d44;
                                dArr6[i16] = d44;
                                i16++;
                                d44 = 0.0d;
                            }
                            int i18 = 0;
                            while (i18 < i17) {
                                if (zArr[i18] || min7 < 0.5d) {
                                    int i19 = i18 + 1;
                                    d5 = d41;
                                    while (i19 < 16) {
                                        if (zArr[i19] || min7 < 0.5d) {
                                            double d45 = dArr8[i18] - dArr8[i19];
                                            i2 = i18;
                                            i3 = i19;
                                            double d46 = dArr7[i18] - dArr7[i19];
                                            d6 = d43;
                                            double max5 = Math.max(Math.hypot(d45, d46), d2);
                                            if (max5 < d6) {
                                                double d47 = ((d6 - max5) / d6) * 2.4d;
                                                double d48 = (d45 / max5) * d47;
                                                dArr6[i2] = dArr6[i2] + d48;
                                                double d49 = (d46 / max5) * d47;
                                                dArr5[i2] = dArr5[i2] + d49;
                                                dArr6[i3] = dArr6[i3] - d48;
                                                dArr5[i3] = dArr5[i3] - d49;
                                            }
                                        } else {
                                            i2 = i18;
                                            i3 = i19;
                                            d6 = d43;
                                        }
                                        i19 = i3 + 1;
                                        i18 = i2;
                                        d43 = d6;
                                        d2 = 0.001d;
                                    }
                                } else {
                                    d5 = d41;
                                }
                                i18++;
                                d41 = d5;
                                d43 = d43;
                                i17 = 16;
                                d2 = 0.001d;
                            }
                            double d50 = d41;
                            int i20 = 0;
                            while (i20 < i17) {
                                double d51 = dArr8[i20];
                                double d52 = dArr7[i20];
                                double hypot2 = Math.hypot(d51, d52);
                                int i21 = i20;
                                double d53 = v19Var.v;
                                double d54 = (d53 * 0.9d) + d50;
                                double d55 = d53;
                                double d56 = (-d52) * d54;
                                double d57 = d54 * d51;
                                if (d55 > 0.02d) {
                                    double cos = (Math.cos((d52 * 4.0d) - dArr4[i21]) * Math.sin((dArr4[i21] * 3.0d) + (d51 * 5.0d)) * 1.2d * v19Var.v) + d56;
                                    double cos2 = Math.cos((4.0d * d51) + dArr4[i21]) * 1.2d;
                                    double d58 = v19Var.v;
                                    d57 = (cos2 * d58) + d57;
                                    d55 = d58;
                                    d56 = cos;
                                }
                                double d59 = 3.0d - (1.8d * d55);
                                double d60 = v19Var.j[i21];
                                double d61 = dArr3[i21];
                                double d62 = ((1.0d - d55) * d60 * 0.03d) + ((d57 - dArr2[i21]) * d59) + (d40 * d60);
                                double d63 = ((d56 - d61) * d59) + (d39 * d60) + dArr6[i21];
                                double d64 = d62 + dArr5[i21];
                                double d65 = (0.06d * min7) + 0.36d;
                                if (hypot2 < d65 && hypot2 > 0.001d) {
                                    double d66 = d65 - hypot2;
                                    d63 = ((d51 / hypot2) * d66 * 6.0d) + d63;
                                    d64 = ((d52 / hypot2) * d66 * 6.0d) + d64;
                                }
                                if (hypot2 > 0.78d) {
                                    double d67 = hypot2 - 0.78d;
                                    d63 -= ((d51 / hypot2) * d67) * 90.0d;
                                    d64 -= ((d52 / hypot2) * d67) * 90.0d;
                                }
                                dArr3[i21] = (d63 * min5) + d61;
                                double d68 = (d64 * min5) + dArr2[i21];
                                dArr2[i21] = d68;
                                double hypot3 = Math.hypot(dArr3[i21], d68);
                                if (hypot3 > 5.0d) {
                                    double d69 = 5.0d / hypot3;
                                    dArr3[i21] = dArr3[i21] * d69;
                                    dArr2[i21] = dArr2[i21] * d69;
                                }
                                dArr8[i21] = (dArr3[i21] * min5) + dArr8[i21];
                                double d70 = (dArr2[i21] * min5) + dArr7[i21];
                                dArr7[i21] = d70;
                                double hypot4 = Math.hypot(dArr8[i21], d70);
                                if (hypot4 > 0.88d) {
                                    double d71 = 0.88d / hypot4;
                                    dArr8[i21] = dArr8[i21] * d71;
                                    dArr7[i21] = dArr7[i21] * d71;
                                }
                                i20 = i21 + 1;
                                i17 = 16;
                            }
                            d10 = 1.0d;
                            d2 = 0.001d;
                            float f29 = ((float) c.A) * f7;
                            float f30 = ((float) c.B) * f7;
                            float f31 = (float) c.D;
                            float l5 = Utilities.l((float) c.L);
                            float min8 = (!w29Var.w || l5 >= f27) ? w29Var.s : Math.min(l5, w29Var.s);
                            float f32 = c.d * 0.16f;
                            l2 = min8 < f27 - f32 ? f27 : Utilities.l(((min8 - 0.32f) + f32) / 0.68f);
                            if (l2 < f27) {
                                f29 = nm.V1(f28, f29, w29Var.S.getInterpolation(l2));
                                f30 = nm.V1(f25, f30, w29Var.T.getInterpolation(l2));
                                f31 = nm.V1(f31 / f6, f31, l2);
                            }
                            u29 u29Var5 = u29Var2;
                            u29Var5.p = f29;
                            u29Var5.q = f30;
                            u29Var5.r = f31;
                            double d72 = c.C;
                            float f33 = (float) d72;
                            u29Var5.s = f33;
                            u29Var5.t = (float) (d72 + (!c.F ? 500 : 0));
                            float f34 = f27;
                            u29Var5.u = nm.V1(0.75f, f34, (Utilities.i(f33 / 100.0f, f34, -1.0f) + f34) / f6) * rh4.h(f34, w29Var.x, f34 - w29Var.r, l4);
                            w29Var.U.add(u29Var5);
                        }
                    }
                    d4 = d3;
                    float f292 = ((float) c.A) * f7;
                    float f302 = ((float) c.B) * f7;
                    float f312 = (float) c.D;
                    float l52 = Utilities.l((float) c.L);
                    if (w29Var.w) {
                    }
                    float f322 = c.d * 0.16f;
                    if (min8 < f27 - f322) {
                    }
                    if (l2 < f27) {
                    }
                    u29 u29Var52 = u29Var2;
                    u29Var52.p = f292;
                    u29Var52.q = f302;
                    u29Var52.r = f312;
                    double d722 = c.C;
                    float f332 = (float) d722;
                    u29Var52.s = f332;
                    u29Var52.t = (float) (d722 + (!c.F ? 500 : 0));
                    float f342 = f27;
                    u29Var52.u = nm.V1(0.75f, f342, (Utilities.i(f332 / 100.0f, f342, -1.0f) + f342) / f6) * rh4.h(f342, w29Var.x, f342 - w29Var.r, l4);
                    w29Var.U.add(u29Var52);
                }
                i15 = i + 1;
                d3 = d4;
                z3 = true;
                f27 = 1.0f;
            }
            Collections.sort(w29Var.U, new yk7((byte) 16));
            w29Var.m0 = f28 / f7;
            w29Var.n0 = f25 / f7;
            w29Var.o0 = f8 / f7;
            float max6 = (1.0f - w29Var.x) * ((float) Math.max(w29Var.h0, 0.0d));
            float l6 = Utilities.l((w29Var.r - 0.05f) / 0.55f);
            float l7 = Utilities.l((w29Var.s - 0.0f) / 0.5f);
            w29Var.j0 = (3.0f - (l7 * f6)) * l7 * l7 * (1.0f - ((3.0f - (l6 * f6)) * (l6 * l6))) * max6;
            IntSupplier intSupplier = w29Var.g0;
            w29Var.k0 = (intSupplier == null || intSupplier.getAsInt() == 0) ? 0.0f : w29Var.j0;
            w29Var.setAvatarBeat((!e || w29Var.j0 <= 0.001f) ? 1.0f : (((float) (w29Var.e0.b(0.0d) * 0.05d)) * w29Var.j0) + 1.0f);
            w29Var.s0 = 0;
            for (int i22 = 0; i22 < w29Var.U.size() && w29Var.s0 < 16; i22++) {
                u29 u29Var6 = (u29) w29Var.U.get(i22);
                t19 t19Var = u29Var6.v;
                if (u29Var6.k != null && t19Var != null) {
                    int i23 = w29Var.s0;
                    int i24 = i23 * 7;
                    int i25 = u29Var6.d;
                    float f35 = ((i25 >> 16) & yv7.d4) / 255.0f;
                    float f36 = ((i25 >> 8) & yv7.d4) / 255.0f;
                    float f37 = (i25 & yv7.d4) / 255.0f;
                    float[] fArr3 = w29Var.q0;
                    float[] fArr4 = w29Var.r0;
                    float f38 = u29Var6.p / f7;
                    fArr4[i24] = f38;
                    fArr3[i24] = f38;
                    int i26 = i24 + 1;
                    float f39 = u29Var6.q / f7;
                    fArr4[i26] = f39;
                    fArr3[i26] = f39;
                    int i27 = i24 + 2;
                    float f40 = u29Var6.r;
                    float f41 = u29Var6.u;
                    fArr3[i27] = f40 * f41;
                    fArr4[i27] = f40;
                    int i28 = i24 + 3;
                    fArr4[i28] = f35;
                    fArr3[i28] = f35;
                    int i29 = i24 + 4;
                    fArr4[i29] = f36;
                    fArr3[i29] = f36;
                    int i30 = i24 + 5;
                    fArr4[i30] = f37;
                    fArr3[i30] = f37;
                    int i31 = i24 + 6;
                    fArr3[i31] = (float) t19Var.I;
                    fArr4[i31] = (u29Var6.s > 0.0f ? 1.0f : 0.55f) * f41;
                    w29Var.s0 = i23 + 1;
                }
            }
        } else {
            w29Var.b0 = 0L;
            w29Var.setAvatarBeat(1.0f);
        }
        w29Var.a(canvas, false);
        cu8 cu8Var = w29Var.n;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    public View getFrontLayer() {
        if (!this.a) {
            return null;
        }
        cu8 cu8Var = this.n;
        if (cu8Var != null) {
            return cu8Var;
        }
        cu8 cu8Var2 = new cu8((byte) 2, getContext(), this);
        this.n = cu8Var2;
        return cu8Var2;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        cu8 cu8Var = this.n;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        this.b = nm.x0() == 0.0f;
        yv7.f(this.c).b(this, yv7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u29 u29Var = (u29) obj;
            u29Var.l.b(this);
            w19 w19Var = u29Var.x;
            if (w19Var != null) {
                w19Var.a.b(this);
            }
        }
        c();
        d();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        yv7.f(this.c).n(this, yv7.M3);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u29 u29Var = (u29) obj;
            u29Var.l.o(this);
            w19 w19Var = u29Var.x;
            if (w19Var != null) {
                w19Var.a.o(this);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u29 u29Var;
        u29 u29Var2;
        if (this.h && !this.a) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P;
                if (i >= arrayList.size()) {
                    u29Var = null;
                    break;
                }
                if (((u29) arrayList.get(i)).n.contains(x, y)) {
                    u29Var = (u29) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.G0 = u29Var;
                if (u29Var != null) {
                    u29Var.o.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                u29 u29Var3 = this.G0;
                if (u29Var3 != u29Var && u29Var3 != null) {
                    u29Var3.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 1) {
                u29 u29Var4 = this.G0;
                if (u29Var4 != null) {
                    e21.u(getContext(), "https://t.me/nft/" + u29Var4.e);
                    this.G0.o.c(false);
                    this.G0 = null;
                }
            } else if (motionEvent.getAction() == 3 && (u29Var2 = this.G0) != null) {
                u29Var2.o.c(false);
                this.G0 = null;
            }
            if (this.G0 != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.x = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        cu8 cu8Var = this.n;
        if (cu8Var != null) {
            cu8Var.invalidate();
        }
    }

    public void setBubbles(boolean z) {
        this.a = Build.VERSION.SDK_INT >= 33 && fna.o() >= 2 && z;
        d();
    }

    public void setClubColor(IntSupplier intSupplier) {
        this.g0 = intSupplier;
    }

    public void setExpandCoords(float f) {
        this.J = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.r != f) {
            this.r = f;
            invalidate();
        }
    }

    public void setLensBackground(v29 v29Var) {
        this.t0 = v29Var;
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }
}
