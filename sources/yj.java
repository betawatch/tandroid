// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yj implements fa4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final rq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ha4 l;
    public v7c m;
    public v7c n;
    public k4a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = hic.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public yj(int i) {
        this.b = i;
        rq3 rq3Var = new rq3();
        this.c = rq3Var;
        this.n = rq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
        long j;
        int g;
        k4a k4aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = hic.a;
        if (((cd3) ga4Var).d == 0 && !h((cd3) ga4Var)) {
            throw g38.a("Could not find AMR header.", null);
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
            v7c v7cVar = this.m;
            dr4 dr4Var = new dr4();
            dr4Var.r = jk7.n(str);
            dr4Var.s = jk7.n(str2);
            dr4Var.t = i3;
            dr4Var.M = 1;
            dr4Var.O = i4;
            zzb.v(dr4Var, v7cVar);
        }
        if (this.g == 0) {
            try {
                g = g((cd3) ga4Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((cd3) ga4Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                k4aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (k4aVar instanceof gt5) {
                gt5 gt5Var = (gt5) k4aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((cd3) ga4Var).d + g;
                md mdVar = gt5Var.b;
                int i6 = mdVar.b;
                if (i6 == 0 || j2 - mdVar.i0(i6 - 1) >= 100000) {
                    gt5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(ga4Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((cd3) ga4Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new gt5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new od0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            gv2 gv2Var = new gv2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = gv2Var;
                            this.m.d(gv2Var.f);
                        }
                        k4a k4aVar2 = this.o;
                        if (k4aVar2 != null) {
                            this.l.m0(k4aVar2);
                        }
                    }
                    if (i == -1) {
                        k4a k4aVar3 = this.o;
                        if (k4aVar3 instanceof gt5) {
                            long j5 = this.k + this.e;
                            ((gt5) k4aVar3).c = j5;
                            this.l.m0(k4aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((cd3) ga4Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(ga4Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((cd3) ga4Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        return h((cd3) ga4Var);
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        k4a k4aVar = this.o;
        if (!(k4aVar instanceof gt5)) {
            if (j == 0 || !(k4aVar instanceof gv2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((gv2) k4aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        gt5 gt5Var = (gt5) k4aVar;
        md mdVar = gt5Var.b;
        long i0 = mdVar.b == 0 ? -9223372036854775807L : mdVar.i0(hic.c(gt5Var.a, j));
        this.k = i0;
        if (Math.abs(this.q - i0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.l = ha4Var;
        v7c e0 = ha4Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        ha4Var.B();
    }

    public final int g(cd3 cd3Var) {
        boolean z;
        cd3Var.f = 0;
        byte[] bArr = this.a;
        cd3Var.d(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw g38.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw g38.a(sb.toString(), null);
    }

    public final boolean h(cd3 cd3Var) {
        cd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        cd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            cd3Var.l(bArr.length, false);
            return true;
        }
        cd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        cd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        cd3Var.l(bArr3.length, false);
        return true;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
