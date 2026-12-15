// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v7a {
    public static Paint N;
    public static Paint O;
    public long A;
    public gn B;
    public Paint C;
    public float D;
    public int E;
    public int F;
    public float[] G;
    public float[] H;
    public float[] I;
    public boolean J;
    public float K;
    public float L;
    public u7a M;
    public int a;
    public int b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public yd2 k;
    public byte[] l;
    public ab7 m;
    public yd2 n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public boolean u;
    public gn v;
    public float w;
    private Path x;
    private Path y;
    public boolean z;

    public final void a(float f, float f2, Path path) {
        float O2 = bm.O(2.0f);
        int E = ct8.E(14.0f, this.h, 2);
        float f3 = f2 * this.w;
        RectF rectF = bm.P;
        float f4 = O2 / 2.0f;
        rectF.set((bm.O(1.0f) + f) - f4, ((-f3) - f4) + bm.M(7.0f) + E, bm.O(1.0f) + f + f4, f3 + f4 + bm.M(7.0f) + E);
        path.addRoundRect(rectF, O2, O2, Path.Direction.CW);
    }

    public final float[] b(int i) {
        byte[] bArr = this.l;
        if (bArr == null || i <= 0) {
            return null;
        }
        float[] fArr = new float[i];
        int i2 = 5;
        int length = (bArr.length << 3) / 5;
        float f = length / i;
        float f2 = 0.0f;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i3 < length) {
            if (i3 == i4) {
                int i6 = i4;
                int i7 = 0;
                while (i4 == i6) {
                    f2 += f;
                    i6 = (int) f2;
                    i7++;
                }
                int i8 = i3 * 5;
                int i9 = i8 / 8;
                int i10 = i8 - (i9 << 3);
                int i11 = 5 - (8 - i10);
                byte min = (byte) ((this.l[i9] >> i10) & ((2 << (Math.min(i2, r15) - 1)) - 1));
                if (i11 > 0) {
                    int i12 = i9 + 1;
                    byte[] bArr2 = this.l;
                    if (i12 < bArr2.length) {
                        min = (byte) (((byte) (min << i11)) | (bArr2[i12] & ((2 << (4 - r15)) - 1)));
                    }
                }
                int i13 = 0;
                while (i13 < i7) {
                    if (i5 >= i) {
                        break loop0;
                    }
                    fArr[i5] = Math.max(0.0f, (min * 7) / 31.0f);
                    i13++;
                    i5++;
                }
                i4 = i6;
            }
            i3++;
            i2 = 5;
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0373 A[LOOP:3: B:119:0x036d->B:121:0x0373, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, yd2 yd2Var) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        RectF rectF;
        u7a u7aVar;
        ArrayList arrayList;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        ab7 ab7Var;
        if (this.l == null || (i = this.g) == 0 || this.s <= 0.0f) {
            return;
        }
        float O2 = i / bm.O(3.0f);
        if (O2 > 0.1f) {
            float f5 = this.t;
            if (f5 != 1.0f) {
                float f6 = f5 + 0.10666667f;
                this.t = f6;
                if (f6 > 1.0f) {
                    this.t = 1.0f;
                } else {
                    yd2Var.invalidate();
                }
            }
            float e = this.v.e(false, 1.0f);
            Path path = this.x;
            if (path == null) {
                this.x = new Path();
            } else {
                path.reset();
            }
            Path path2 = this.y;
            if (path2 == null) {
                this.y = new Path();
            } else {
                path2.reset();
            }
            yd2 yd2Var2 = this.k;
            boolean z = (yd2Var2 == null || (ab7Var = yd2Var2.T5) == null || !ab7Var.U4()) ? false : true;
            float[] fArr3 = this.H;
            if (fArr3 == null || (fArr2 = this.I) == null) {
                f = O2;
                f2 = 3.0f;
                if (this.G != null) {
                    int i4 = 0;
                    while (true) {
                        float f7 = i4;
                        if (f7 >= f || i4 >= this.G.length) {
                            break;
                        }
                        float O3 = bm.O(3.0f) * f7;
                        float a = m4f.a((e * f) - f7, 0.0f, 1.0f);
                        a(O3, d37.z(1.0f, a, bm.O(1.0f), bm.O(this.G[z ? (r3.length - 1) - i4 : i4]) * a), this.x);
                        i4++;
                    }
                }
                f3 = 0.0f;
            } else {
                int i5 = this.g;
                int i6 = this.i;
                float f8 = (i5 - i6) / (this.j - i6);
                int max = Math.max(fArr3.length, fArr2.length);
                int min = Math.min(this.H.length, this.I.length);
                float[] fArr4 = this.H;
                int length = fArr4.length;
                float[] fArr5 = this.I;
                f2 = 3.0f;
                float[] fArr6 = length < fArr5.length ? fArr4 : fArr5;
                float[] fArr7 = fArr4.length < fArr5.length ? fArr5 : fArr4;
                if (fArr4.length >= fArr5.length) {
                    f8 = 1.0f - f8;
                }
                int i7 = -1;
                f3 = 0.0f;
                int i8 = 0;
                while (i8 < max) {
                    float f9 = i8;
                    float f10 = O2;
                    int b = m4f.b((int) Math.floor((f9 / max) * min), 0, min - 1);
                    float f11 = b;
                    if (i7 < b) {
                        a(bm.O(3.0f) * bm.U1(f11, f9, f8), bm.O(bm.U1(fArr6[z ? (fArr6.length - 1) - b : b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f8)), this.x);
                        i7 = b;
                    } else {
                        float O4 = bm.O(3.0f) * bm.U1(f11, f9, f8);
                        if (z) {
                            b = (fArr6.length - 1) - b;
                        }
                        a(O4, bm.O(bm.U1(fArr6[b], fArr7[z ? (fArr7.length - 1) - i8 : i8], f8)), this.y);
                        f3 = f8;
                    }
                    i8++;
                    O2 = f10;
                }
                f = O2;
            }
            if (this.J || this.L > 0.0f) {
                canvas.save();
                f4 = 0.0f;
                canvas.clipRect(0.0f, 0.0f, j4c.z(this.K, this.L, 1.0f, bm.O(f2) * f), this.h);
            } else {
                f4 = 0.0f;
            }
            if (f3 > f4) {
                canvas.save();
                canvas.clipPath(this.y);
                d(canvas, f3 * this.s);
                canvas.restore();
            }
            canvas.save();
            canvas.clipPath(this.x);
            d(canvas, this.s);
            canvas.restore();
            if (this.J || this.L > 0.0f) {
                canvas.restore();
                if (this.M == null) {
                    this.M = new u7a(new iv9(this, (byte) 20));
                }
                float f12 = this.K;
                if (f12 < 0.99f && (fArr = this.G) != null) {
                    int i9 = (int) ((1.0f - f12) * f);
                    if (z) {
                        i9 = (int) ((f - 1.0f) - i9);
                    }
                    if (i9 >= 0 && i9 < fArr.length) {
                        float O5 = bm.O(this.G[i9]) * m4f.a((e * f) - i9, 0.0f, 1.0f);
                        rectF = bm.P;
                        float O6 = bm.O(f2) * (1.0f - this.K) * f;
                        float O7 = bm.O(2.0f);
                        int E = ct8.E(14.0f, this.h, 2);
                        float f13 = O5 * this.w;
                        float f14 = O7 / 2.0f;
                        rectF.set((bm.O(1.0f) + O6) - f14, ((-f13) - f14) + bm.M(7.0f) + E, bm.O(1.0f) + O6 + f14, f13 + f14 + bm.M(7.0f) + E);
                        u7aVar = this.M;
                        u7aVar.d.setColor(this.q);
                        u7aVar.e = rectF;
                        float f15 = this.L;
                        Paint paint = u7aVar.d;
                        ArrayList arrayList2 = u7aVar.c;
                        arrayList = u7aVar.b;
                        long currentTimeMillis = System.currentTimeMillis();
                        long min2 = Math.min(20L, currentTimeMillis - u7aVar.f);
                        u7aVar.f = currentTimeMillis;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            t7a t7aVar = (t7a) arrayList.get(i2);
                            float f16 = min2;
                            float f17 = t7aVar.f - (f16 / t7aVar.g);
                            t7aVar.f = f17;
                            if (f17 < 0.0f) {
                                arrayList2.add(t7aVar);
                                arrayList.remove(i2);
                                i2--;
                            } else {
                                float f18 = t7aVar.a;
                                float f19 = t7aVar.d;
                                float f20 = t7aVar.c;
                                t7aVar.a = (((f19 * f20) * f16) / 500.0f) + f18;
                                float f21 = t7aVar.b;
                                float f22 = t7aVar.e;
                                t7aVar.b = (((f20 * f22) * f16) / 500.0f) + f21;
                                t7aVar.e = f22 - ((bm.M(0.33f) * min2) / 500.0f);
                            }
                            i2++;
                        }
                        if (u7aVar.e != null) {
                            int min3 = Math.min(4, 250 - arrayList.size());
                            for (int i10 = 0; i10 < min3; i10++) {
                                t7a t7aVar2 = arrayList2.isEmpty() ? new t7a() : (t7a) arrayList2.remove(0);
                                RectF rectF2 = u7aVar.e;
                                float f23 = rectF2.left;
                                float width = rectF2.width();
                                SecureRandom secureRandom = Utilities.b;
                                t7aVar2.a = (secureRandom.nextFloat() * width) + f23;
                                RectF rectF3 = u7aVar.e;
                                t7aVar2.b = (secureRandom.nextFloat() * rectF3.height()) + rectF3.top;
                                double nextInt = (secureRandom.nextInt(rv7.d3) - 125) * 0.017453292519943295d;
                                t7aVar2.d = ((float) (Math.cos(nextInt) - Math.sin(nextInt))) * 0.8f;
                                t7aVar2.e = ((float) (Math.cos(nextInt) + Math.sin(nextInt))) - 0.2f;
                                t7aVar2.f = 1.0f;
                                t7aVar2.c = bm.M((secureRandom.nextFloat() * 7.0f) + 10.0f);
                                t7aVar2.g = bm.X1(secureRandom.nextFloat(), 420, 550);
                                arrayList.add(t7aVar2);
                            }
                        }
                        for (i3 = 0; i3 < arrayList.size(); i3++) {
                            t7a t7aVar3 = (t7a) arrayList.get(i3);
                            paint.setAlpha((int) (255.0f * f15 * t7aVar3.f));
                            canvas.drawPoint(t7aVar3.a, t7aVar3.b, paint);
                        }
                        u7aVar.a.run();
                    }
                }
                rectF = null;
                u7aVar = this.M;
                u7aVar.d.setColor(this.q);
                u7aVar.e = rectF;
                float f152 = this.L;
                Paint paint2 = u7aVar.d;
                ArrayList arrayList22 = u7aVar.c;
                arrayList = u7aVar.b;
                long currentTimeMillis2 = System.currentTimeMillis();
                long min22 = Math.min(20L, currentTimeMillis2 - u7aVar.f);
                u7aVar.f = currentTimeMillis2;
                i2 = 0;
                while (i2 < arrayList.size()) {
                }
                if (u7aVar.e != null) {
                }
                while (i3 < arrayList.size()) {
                }
                u7aVar.a.run();
            }
        }
    }

    public final void d(Canvas canvas, float f) {
        gn gnVar = this.B;
        float O2 = bm.O(2.0f);
        ab7 ab7Var = this.m;
        boolean z = ab7Var != null && ab7Var.k.media_unread && !ab7Var.P3() && this.c <= 0.0f;
        this.u = z;
        N.setColor(z ? this.q : this.o ? this.r : this.p);
        O.setColor(this.q);
        gnVar.a = this.n;
        float e = gnVar.e(false, (!this.z || MediaController.y().H(this.m)) ? 0.0f : 1.0f);
        Paint paint = N;
        paint.setColor(hp2.f(e, paint.getColor(), this.p));
        float f2 = 1.0f - e;
        O.setAlpha((int) (r3.getAlpha() * f2 * f));
        N.setAlpha((int) (r3.getAlpha() * f));
        canvas.drawRect(0.0f, 0.0f, this.g + O2, this.h, N);
        if (e < 1.0f) {
            canvas.drawRect(0.0f, 0.0f, (this.g + O2) * this.c * f2, this.h, O);
        }
        if (e > 0.0f) {
            if (this.C == null || Math.abs(this.D - this.g) > bm.M(8.0f) || this.E != this.p || this.F != this.q) {
                Paint paint2 = this.C;
                if (paint2 == null) {
                    paint2 = new Paint(1);
                    this.C = paint2;
                }
                this.E = this.p;
                this.F = this.q;
                float f3 = this.g;
                this.D = f3;
                int i = this.E;
                paint2.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{i, this.F, i}, new float[]{0.0f, 0.2f, 0.4f}, Shader.TileMode.CLAMP));
            }
            this.C.setAlpha((int) (e * 255.0f * f));
            canvas.save();
            float pow = ((((float) Math.pow((SystemClock.elapsedRealtime() - this.A) / 270.0f, 0.75d)) % 1.6f) - 0.6f) * this.D;
            canvas.translate(pow, 0.0f);
            canvas.drawRect(-pow, 0.0f, (this.g + 5) - pow, this.h, this.C);
            canvas.restore();
            yd2 yd2Var = this.n;
            if (yd2Var != null) {
                yd2Var.invalidate();
            }
        }
    }

    public final void e() {
        f(false, 0.0f);
    }

    public final void f(boolean z, float f) {
        if (!this.k.O2()) {
            this.c = 1.0f;
            return;
        }
        boolean z2 = this.u;
        this.c = z2 ? 1.0f : f;
        int i = z2 ? this.g : this.a;
        if (z && i != 0 && f == 0.0f) {
            this.t = 0.0f;
        } else if (!z) {
            this.t = 1.0f;
        }
        int ceil = (int) Math.ceil(this.g * f);
        this.a = ceil;
        if (ceil < 0) {
            this.a = 0;
            return;
        }
        int i2 = this.g;
        if (ceil > i2) {
            this.a = i2;
        }
    }

    public final void g(int i, int i2, int i3, int i4) {
        this.g = i;
        this.h = i2;
        float[] fArr = this.G;
        if (fArr == null || fArr.length != ((int) (i / bm.O(3.0f)))) {
            this.G = b((int) (this.g / bm.O(3.0f)));
        }
        if (i3 == i4) {
            this.I = null;
            this.H = null;
        } else {
            if (this.i == i3 && this.j == i4) {
                return;
            }
            this.i = i3;
            this.j = i4;
            this.H = b((int) (i3 / bm.O(3.0f)));
            this.I = b((int) (this.j / bm.O(3.0f)));
        }
    }
}
