// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wk implements xb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final fs3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public zb4 l;
    public e0f m;
    public e0f n;
    public b9a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = lbf.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public wk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        fs3 fs3Var = new fs3();
        this.c = fs3Var;
        this.n = fs3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        long j;
        int g;
        b9a b9aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = lbf.a;
        if (((td3) yb4Var).d == 0 && !h((td3) yb4Var)) {
            throw u88.a("Could not find AMR header.", null);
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
            e0f e0fVar = this.m;
            dt4 dt4Var = new dt4();
            dt4Var.r = xn7.n(str);
            dt4Var.s = xn7.n(str2);
            dt4Var.t = i3;
            dt4Var.M = 1;
            dt4Var.O = i4;
            mob.u(dt4Var, e0fVar);
        }
        if (this.g == 0) {
            try {
                g = g((td3) yb4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((td3) yb4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                b9aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (b9aVar instanceof dw5) {
                dw5 dw5Var = (dw5) b9aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((td3) yb4Var).d + g;
                ne neVar = dw5Var.b;
                int i6 = neVar.b;
                if (i6 == 0 || j2 - neVar.H(i6 - 1) >= 100000) {
                    dw5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(yb4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((td3) yb4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new dw5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new pe0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            iv2 iv2Var = new iv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = iv2Var;
                            this.m.d(iv2Var.f);
                        }
                        b9a b9aVar2 = this.o;
                        if (b9aVar2 != null) {
                            this.l.h1(b9aVar2);
                        }
                    }
                    if (i == -1) {
                        b9a b9aVar3 = this.o;
                        if (b9aVar3 instanceof dw5) {
                            long j5 = this.k + this.e;
                            ((dw5) b9aVar3).c = j5;
                            this.l.h1(b9aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((td3) yb4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(yb4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((td3) yb4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        return h((td3) yb4Var);
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        b9a b9aVar = this.o;
        if (!(b9aVar instanceof dw5)) {
            if (j == 0 || !(b9aVar instanceof iv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((iv2) b9aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        dw5 dw5Var = (dw5) b9aVar;
        ne neVar = dw5Var.b;
        long H = neVar.b == 0 ? -9223372036854775807L : neVar.H(lbf.c(dw5Var.a, j));
        this.k = H;
        if (Math.abs(this.q - H) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.l = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 1);
        this.m = Z0;
        this.n = Z0;
        zb4Var.z0();
    }

    public final int g(td3 td3Var) {
        boolean z;
        td3Var.f = 0;
        byte[] bArr = this.a;
        td3Var.i(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw u88.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw u88.a(sb.toString(), null);
    }

    public final boolean h(td3 td3Var) {
        td3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        td3Var.i(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            td3Var.h(bArr.length, false);
            return true;
        }
        td3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        td3Var.i(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        td3Var.h(bArr3.length, false);
        return true;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
