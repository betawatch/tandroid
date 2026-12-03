// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xj implements ea4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final qq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ga4 l;
    public u7c m;
    public u7c n;
    public j4a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = gic.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public xj(int i) {
        this.b = i;
        qq3 qq3Var = new qq3();
        this.c = qq3Var;
        this.n = qq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        long j;
        int g;
        j4a j4aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = gic.a;
        if (((bd3) fa4Var).d == 0 && !h((bd3) fa4Var)) {
            throw f38.a("Could not find AMR header.", null);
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
            u7c u7cVar = this.m;
            br4 br4Var = new br4();
            br4Var.r = ik7.n(str);
            br4Var.s = ik7.n(str2);
            br4Var.t = i3;
            br4Var.M = 1;
            br4Var.O = i4;
            ttb.v(br4Var, u7cVar);
        }
        if (this.g == 0) {
            try {
                g = g((bd3) fa4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((bd3) fa4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                j4aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (j4aVar instanceof et5) {
                et5 et5Var = (et5) j4aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((bd3) fa4Var).d + g;
                ld ldVar = et5Var.b;
                int i6 = ldVar.b;
                if (i6 == 0 || j2 - ldVar.i0(i6 - 1) >= 100000) {
                    et5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(fa4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((bd3) fa4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new et5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new nd0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            fv2 fv2Var = new fv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = fv2Var;
                            this.m.d(fv2Var.f);
                        }
                        j4a j4aVar2 = this.o;
                        if (j4aVar2 != null) {
                            this.l.m0(j4aVar2);
                        }
                    }
                    if (i == -1) {
                        j4a j4aVar3 = this.o;
                        if (j4aVar3 instanceof et5) {
                            long j5 = this.k + this.e;
                            ((et5) j4aVar3).c = j5;
                            this.l.m0(j4aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((bd3) fa4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(fa4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((bd3) fa4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return h((bd3) fa4Var);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        j4a j4aVar = this.o;
        if (!(j4aVar instanceof et5)) {
            if (j == 0 || !(j4aVar instanceof fv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((fv2) j4aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        et5 et5Var = (et5) j4aVar;
        ld ldVar = et5Var.b;
        long i0 = ldVar.b == 0 ? -9223372036854775807L : ldVar.i0(gic.c(et5Var.a, j));
        this.k = i0;
        if (Math.abs(this.q - i0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.l = ga4Var;
        u7c e0 = ga4Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        ga4Var.B();
    }

    public final int g(bd3 bd3Var) {
        boolean z;
        bd3Var.f = 0;
        byte[] bArr = this.a;
        bd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw f38.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw f38.a(sb.toString(), null);
    }

    public final boolean h(bd3 bd3Var) {
        bd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        bd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            bd3Var.l(bArr.length, false);
            return true;
        }
        bd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        bd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        bd3Var.l(bArr3.length, false);
        return true;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
