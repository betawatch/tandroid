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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z8a {
    public static Paint N;
    public static Paint O;
    public long A;
    public sn B;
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
    public y8a M;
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
    public pd2 k;
    public byte[] l;
    public dc7 m;
    public pd2 n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public boolean u;
    public sn v;
    public float w;
    private Path x;
    private Path y;
    public boolean z;

    public final void a(float f, float f2, Path path) {
        float O2 = nm.O(2.0f);
        int E = nu8.E(14.0f, this.h, 2);
        float f3 = f2 * this.w;
        RectF rectF = nm.P;
        float f4 = O2 / 2.0f;
        rectF.set((nm.O(1.0f) + f) - f4, ((-f3) - f4) + nm.M(7.0f) + E, nm.O(1.0f) + f + f4, f3 + f4 + nm.M(7.0f) + E);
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

    /* JADX WARN: Removed duplicated region for block: B:107:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0374 A[LOOP:3: B:118:0x036e->B:120:0x0374, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, pd2 pd2Var) {
        int i;
        float f;
        float f2;
        byte b;
        float f3;
        float f4;
        RectF rectF;
        y8a y8aVar;
        ArrayList arrayList;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        dc7 dc7Var;
        if (this.l == null || (i = this.g) == 0 || this.s <= 0.0f) {
            return;
        }
        float O2 = i / nm.O(3.0f);
        if (O2 > 0.1f) {
            float f5 = this.t;
            if (f5 != 1.0f) {
                float f6 = f5 + 0.10666667f;
                this.t = f6;
                if (f6 > 1.0f) {
                    this.t = 1.0f;
                } else {
                    pd2Var.invalidate();
                }
            }
            float f7 = this.v.f(false, 1.0f);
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
            pd2 pd2Var2 = this.k;
            boolean z = (pd2Var2 == null || (dc7Var = pd2Var2.W5) == null || !dc7Var.g5()) ? false : true;
            float[] fArr3 = this.H;
            if (fArr3 == null || (fArr2 = this.I) == null) {
                f = O2;
                f2 = 3.0f;
                b = 1;
                if (this.G != null) {
                    int i4 = 0;
                    while (true) {
                        float f8 = i4;
                        if (f8 >= f || i4 >= this.G.length) {
                            break;
                        }
                        float O3 = nm.O(3.0f) * f8;
                        float a = mvh.a((f7 * f) - f8, 0.0f, 1.0f);
                        a(O3, y69.d(1.0f, a, nm.O(1.0f), nm.O(this.G[z ? (r3.length - 1) - i4 : i4]) * a), this.x);
                        i4++;
                    }
                }
                f3 = 0.0f;
            } else {
                int i5 = this.g;
                int i6 = this.i;
                float f9 = (i5 - i6) / (this.j - i6);
                int max = Math.max(fArr3.length, fArr2.length);
                int min = Math.min(this.H.length, this.I.length);
                float[] fArr4 = this.H;
                int length = fArr4.length;
                float[] fArr5 = this.I;
                f2 = 3.0f;
                float[] fArr6 = length < fArr5.length ? fArr4 : fArr5;
                b = 1;
                float[] fArr7 = fArr4.length < fArr5.length ? fArr5 : fArr4;
                if (fArr4.length >= fArr5.length) {
                    f9 = 1.0f - f9;
                }
                int i7 = -1;
                f3 = 0.0f;
                int i8 = 0;
                while (i8 < max) {
                    float f10 = i8;
                    float f11 = O2;
                    int b2 = mvh.b((int) Math.floor((f10 / max) * min), 0, min - 1);
                    float f12 = b2;
                    if (i7 < b2) {
                        a(nm.O(3.0f) * nm.V1(f12, f10, f9), nm.O(nm.V1(fArr6[z ? (fArr6.length - 1) - b2 : b2], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.x);
                        i7 = b2;
                    } else {
                        float O4 = nm.O(3.0f) * nm.V1(f12, f10, f9);
                        if (z) {
                            b2 = (fArr6.length - 1) - b2;
                        }
                        a(O4, nm.O(nm.V1(fArr6[b2], fArr7[z ? (fArr7.length - 1) - i8 : i8], f9)), this.y);
                        f3 = f9;
                    }
                    i8++;
                    O2 = f11;
                }
                f = O2;
            }
            if (this.J || this.L > 0.0f) {
                canvas.save();
                f4 = 0.0f;
                canvas.clipRect(0.0f, 0.0f, mob.B(this.K, this.L, 1.0f, nm.O(f2) * f), this.h);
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
                    this.M = new y8a(new l8a(this, b));
                }
                float f13 = this.K;
                if (f13 < 0.99f && (fArr = this.G) != null) {
                    int i9 = (int) ((1.0f - f13) * f);
                    if (z) {
                        i9 = (int) ((f - 1.0f) - i9);
                    }
                    if (i9 >= 0 && i9 < fArr.length) {
                        float O5 = nm.O(this.G[i9]) * mvh.a((f7 * f) - i9, 0.0f, 1.0f);
                        rectF = nm.P;
                        float O6 = nm.O(f2) * (1.0f - this.K) * f;
                        float O7 = nm.O(2.0f);
                        int E = nu8.E(14.0f, this.h, 2);
                        float f14 = O5 * this.w;
                        float f15 = O7 / 2.0f;
                        rectF.set((nm.O(1.0f) + O6) - f15, ((-f14) - f15) + nm.M(7.0f) + E, nm.O(1.0f) + O6 + f15, f14 + f15 + nm.M(7.0f) + E);
                        y8aVar = this.M;
                        y8aVar.d.setColor(this.q);
                        y8aVar.e = rectF;
                        float f16 = this.L;
                        Paint paint = y8aVar.d;
                        ArrayList arrayList2 = y8aVar.c;
                        arrayList = y8aVar.b;
                        long currentTimeMillis = System.currentTimeMillis();
                        long min2 = Math.min(20L, currentTimeMillis - y8aVar.f);
                        y8aVar.f = currentTimeMillis;
                        i2 = 0;
                        while (i2 < arrayList.size()) {
                            x8a x8aVar = (x8a) arrayList.get(i2);
                            float f17 = min2;
                            float f18 = x8aVar.f - (f17 / x8aVar.g);
                            x8aVar.f = f18;
                            if (f18 < 0.0f) {
                                arrayList2.add(x8aVar);
                                arrayList.remove(i2);
                                i2--;
                            } else {
                                float f19 = x8aVar.a;
                                float f20 = x8aVar.d;
                                float f21 = x8aVar.c;
                                x8aVar.a = (((f20 * f21) * f17) / 500.0f) + f19;
                                float f22 = x8aVar.b;
                                float f23 = x8aVar.e;
                                x8aVar.b = (((f21 * f23) * f17) / 500.0f) + f22;
                                x8aVar.e = f23 - ((nm.M(0.33f) * min2) / 500.0f);
                            }
                            i2++;
                        }
                        if (y8aVar.e != null) {
                            int min3 = Math.min(4, 250 - arrayList.size());
                            for (int i10 = 0; i10 < min3; i10++) {
                                x8a x8aVar2 = arrayList2.isEmpty() ? new x8a() : (x8a) arrayList2.remove(0);
                                RectF rectF2 = y8aVar.e;
                                float f24 = rectF2.left;
                                float width = rectF2.width();
                                SecureRandom secureRandom = Utilities.b;
                                x8aVar2.a = (secureRandom.nextFloat() * width) + f24;
                                RectF rectF3 = y8aVar.e;
                                x8aVar2.b = (secureRandom.nextFloat() * rectF3.height()) + rectF3.top;
                                double nextInt = (secureRandom.nextInt(ex7.d3) - 125) * 0.017453292519943295d;
                                x8aVar2.d = ((float) (Math.cos(nextInt) - Math.sin(nextInt))) * 0.8f;
                                x8aVar2.e = ((float) (Math.cos(nextInt) + Math.sin(nextInt))) - 0.2f;
                                x8aVar2.f = 1.0f;
                                x8aVar2.c = nm.M((secureRandom.nextFloat() * 7.0f) + 10.0f);
                                x8aVar2.g = nm.Y1(secureRandom.nextFloat(), 420, 550);
                                arrayList.add(x8aVar2);
                            }
                        }
                        for (i3 = 0; i3 < arrayList.size(); i3++) {
                            x8a x8aVar3 = (x8a) arrayList.get(i3);
                            paint.setAlpha((int) (255.0f * f16 * x8aVar3.f));
                            canvas.drawPoint(x8aVar3.a, x8aVar3.b, paint);
                        }
                        y8aVar.a.run();
                    }
                }
                rectF = null;
                y8aVar = this.M;
                y8aVar.d.setColor(this.q);
                y8aVar.e = rectF;
                float f162 = this.L;
                Paint paint2 = y8aVar.d;
                ArrayList arrayList22 = y8aVar.c;
                arrayList = y8aVar.b;
                long currentTimeMillis2 = System.currentTimeMillis();
                long min22 = Math.min(20L, currentTimeMillis2 - y8aVar.f);
                y8aVar.f = currentTimeMillis2;
                i2 = 0;
                while (i2 < arrayList.size()) {
                }
                if (y8aVar.e != null) {
                }
                while (i3 < arrayList.size()) {
                }
                y8aVar.a.run();
            }
        }
    }

    public final void d(Canvas canvas, float f) {
        sn snVar = this.B;
        float O2 = nm.O(2.0f);
        dc7 dc7Var = this.m;
        boolean z = dc7Var != null && dc7Var.k.media_unread && !dc7Var.b4() && this.c <= 0.0f;
        this.u = z;
        N.setColor(z ? this.q : this.o ? this.r : this.p);
        O.setColor(this.q);
        snVar.a = this.n;
        float f2 = snVar.f(false, (!this.z || MediaController.x().H(this.m)) ? 0.0f : 1.0f);
        Paint paint = N;
        paint.setColor(so2.f(f2, paint.getColor(), this.p));
        float f3 = 1.0f - f2;
        O.setAlpha((int) (r3.getAlpha() * f3 * f));
        N.setAlpha((int) (r3.getAlpha() * f));
        canvas.drawRect(0.0f, 0.0f, this.g + O2, this.h, N);
        if (f2 < 1.0f) {
            canvas.drawRect(0.0f, 0.0f, (this.g + O2) * this.c * f3, this.h, O);
        }
        if (f2 > 0.0f) {
            if (this.C == null || Math.abs(this.D - this.g) > nm.M(8.0f) || this.E != this.p || this.F != this.q) {
                Paint paint2 = this.C;
                if (paint2 == null) {
                    paint2 = new Paint(1);
                    this.C = paint2;
                }
                this.E = this.p;
                this.F = this.q;
                float f4 = this.g;
                this.D = f4;
                int i = this.E;
                paint2.setShader(new LinearGradient(0.0f, 0.0f, f4, 0.0f, new int[]{i, this.F, i}, new float[]{0.0f, 0.2f, 0.4f}, Shader.TileMode.CLAMP));
            }
            this.C.setAlpha((int) (f2 * 255.0f * f));
            canvas.save();
            float pow = ((((float) Math.pow((SystemClock.elapsedRealtime() - this.A) / 270.0f, 0.75d)) % 1.6f) - 0.6f) * this.D;
            canvas.translate(pow, 0.0f);
            canvas.drawRect(-pow, 0.0f, (this.g + 5) - pow, this.h, this.C);
            canvas.restore();
            pd2 pd2Var = this.n;
            if (pd2Var != null) {
                pd2Var.invalidate();
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        this.p = i;
        this.q = i2;
        this.r = i3;
    }

    public final void f() {
        g(false, 0.0f);
    }

    public final void g(boolean z, float f) {
        if (!this.k.a3()) {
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

    public final void h(int i, int i2, int i3, int i4) {
        this.g = i;
        this.h = i2;
        float[] fArr = this.G;
        if (fArr == null || fArr.length != ((int) (i / nm.O(3.0f)))) {
            this.G = b((int) (this.g / nm.O(3.0f)));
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
            this.H = b((int) (i3 / nm.O(3.0f)));
            this.I = b((int) (this.j / nm.O(3.0f)));
        }
    }
}
