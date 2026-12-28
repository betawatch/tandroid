// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wk implements wb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final es3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public yb4 l;
    public axe m;
    public axe n;
    public f7a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = t7f.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public wk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        es3 es3Var = new es3();
        this.c = es3Var;
        this.n = es3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        long j;
        int g;
        f7a f7aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = t7f.a;
        if (((sd3) xb4Var).d == 0 && !h((sd3) xb4Var)) {
            throw c78.a("Could not find AMR header.", null);
        }
        if (!this.r) {
            this.r = true;
            if (this.d) {
                i3 = t[8];
                str2 = "audio/amr-wb";
                i4 = 16000;
                str = "audio/amr-wb";
            } else {
                i3 = s[7];
                i4 = 8000;
                str = "audio/amr";
                str2 = "audio/3gpp";
            }
            axe axeVar = this.m;
            ct4 ct4Var = new ct4();
            ct4Var.r = sm7.n(str);
            ct4Var.s = sm7.n(str2);
            ct4Var.t = i3;
            ct4Var.M = 1;
            ct4Var.O = i4;
            emb.u(ct4Var, axeVar);
        }
        if (this.g == 0) {
            try {
                g = g((sd3) xb4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((sd3) xb4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                f7aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (f7aVar instanceof bw5) {
                bw5 bw5Var = (bw5) f7aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((sd3) xb4Var).d + g;
                ne neVar = bw5Var.b;
                int i6 = neVar.b;
                if (i6 == 0 || j2 - neVar.H(i6 - 1) >= 100000) {
                    bw5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(xb4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((sd3) xb4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new bw5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new pe0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            hv2 hv2Var = new hv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = hv2Var;
                            this.m.d(hv2Var.f);
                        }
                        f7a f7aVar2 = this.o;
                        if (f7aVar2 != null) {
                            this.l.Z0(f7aVar2);
                        }
                    }
                    if (i == -1) {
                        f7a f7aVar3 = this.o;
                        if (f7aVar3 instanceof bw5) {
                            long j5 = this.k + this.e;
                            ((bw5) f7aVar3).c = j5;
                            this.l.Z0(f7aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((sd3) xb4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(xb4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((sd3) xb4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        return h((sd3) xb4Var);
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        f7a f7aVar = this.o;
        if (!(f7aVar instanceof bw5)) {
            if (j == 0 || !(f7aVar instanceof hv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((hv2) f7aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        bw5 bw5Var = (bw5) f7aVar;
        ne neVar = bw5Var.b;
        long H = neVar.b == 0 ? -9223372036854775807L : neVar.H(t7f.c(bw5Var.a, j));
        this.k = H;
        if (Math.abs(this.q - H) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.l = yb4Var;
        axe X0 = yb4Var.X0(0, 1);
        this.m = X0;
        this.n = X0;
        yb4Var.n0();
    }

    public final int g(sd3 sd3Var) {
        boolean z;
        sd3Var.f = 0;
        byte[] bArr = this.a;
        sd3Var.i(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw c78.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw c78.a(sb.toString(), null);
    }

    public final boolean h(sd3 sd3Var) {
        sd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        sd3Var.i(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            sd3Var.h(bArr.length, false);
            return true;
        }
        sd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        sd3Var.i(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        sd3Var.h(bArr3.length, false);
        return true;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
