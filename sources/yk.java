// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yk implements w94 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final pq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public y94 l;
    public m8f m;
    public m8f n;
    public a3a o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = pjf.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public yk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        pq3 pq3Var = new pq3();
        this.c = pq3Var;
        this.n = pq3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        long j;
        int g;
        a3a a3aVar;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = pjf.a;
        if (((ec3) x94Var).d == 0 && !h((ec3) x94Var)) {
            throw k48.a("Could not find AMR header.", null);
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
            m8f m8fVar = this.m;
            pq4 pq4Var = new pq4();
            pq4Var.r = rj7.n(str);
            pq4Var.s = rj7.n(str2);
            pq4Var.t = i3;
            pq4Var.M = 1;
            pq4Var.O = i4;
            loa.t(pq4Var, m8fVar);
        }
        if (this.g == 0) {
            try {
                g = g((ec3) x94Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((ec3) x94Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                a3aVar = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (a3aVar instanceof ts5) {
                ts5 ts5Var = (ts5) a3aVar;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((ec3) x94Var).d + g;
                pe peVar = ts5Var.b;
                int i6 = peVar.b;
                if (i6 == 0 || j2 - peVar.G(i6 - 1) >= 100000) {
                    ts5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(x94Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((ec3) x94Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new ts5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new ke0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            tt2 tt2Var = new tt2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = tt2Var;
                            this.m.d(tt2Var.f);
                        }
                        a3a a3aVar2 = this.o;
                        if (a3aVar2 != null) {
                            this.l.S1(a3aVar2);
                        }
                    }
                    if (i == -1) {
                        a3a a3aVar3 = this.o;
                        if (a3aVar3 instanceof ts5) {
                            long j5 = this.k + this.e;
                            ((ts5) a3aVar3).c = j5;
                            this.l.S1(a3aVar3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((ec3) x94Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(x94Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((ec3) x94Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        return h((ec3) x94Var);
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        a3a a3aVar = this.o;
        if (!(a3aVar instanceof ts5)) {
            if (j == 0 || !(a3aVar instanceof tt2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((tt2) a3aVar).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        ts5 ts5Var = (ts5) a3aVar;
        pe peVar = ts5Var.b;
        long G = peVar.b == 0 ? -9223372036854775807L : peVar.G(pjf.c(ts5Var.a, j));
        this.k = G;
        if (Math.abs(this.q - G) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.l = y94Var;
        m8f D1 = y94Var.D1(0, 1);
        this.m = D1;
        this.n = D1;
        y94Var.O0();
    }

    public final int g(ec3 ec3Var) {
        boolean z;
        ec3Var.f = 0;
        byte[] bArr = this.a;
        ec3Var.f(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw k48.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw k48.a(sb.toString(), null);
    }

    public final boolean h(ec3 ec3Var) {
        ec3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ec3Var.f(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ec3Var.j(bArr.length, false);
            return true;
        }
        ec3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ec3Var.f(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ec3Var.j(bArr3.length, false);
        return true;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
