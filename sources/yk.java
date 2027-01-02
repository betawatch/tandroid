// default package

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yk implements e84 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final gp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public g84 l;
    public p8f m;
    public p8f n;
    public qy9 o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ojf.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public yk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        gp3 gp3Var = new gp3();
        this.c = gp3Var;
        this.n = gp3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        long j;
        int g;
        qy9 qy9Var;
        int i;
        int i2;
        int f;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = ojf.a;
        if (((ab3) f84Var).d == 0 && !h((ab3) f84Var)) {
            throw u18.a("Could not find AMR header.", null);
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
            p8f p8fVar = this.m;
            vo4 vo4Var = new vo4();
            vo4Var.r = ch7.n(str);
            vo4Var.s = ch7.n(str2);
            vo4Var.t = i3;
            vo4Var.M = 1;
            vo4Var.O = i4;
            dja.s(vo4Var, p8fVar);
        }
        if (this.g == 0) {
            try {
                g = g((ab3) f84Var);
                this.f = g;
                this.g = g;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ((ab3) f84Var).d;
                    this.i = g;
                    i5 = g;
                }
                if (i5 == g) {
                    this.j++;
                }
                qy9Var = this.o;
            } catch (EOFException unused) {
                j = 0;
            }
            if (qy9Var instanceof vq5) {
                vq5 vq5Var = (vq5) qy9Var;
                long j2 = this.k + this.e + 20000;
                j = 0;
                long j3 = ((ab3) f84Var).d + g;
                pe peVar = vq5Var.b;
                int i6 = peVar.b;
                if (i6 == 0 || j2 - peVar.s0(i6 - 1) >= 100000) {
                    vq5Var.i(j2, j3);
                }
                if (this.p && Math.abs(this.q - j2) < 20000) {
                    this.p = false;
                    this.n = this.m;
                }
                f = this.n.f(f84Var, this.g, true);
                if (f != -1) {
                    int i7 = this.g - f;
                    this.g = i7;
                    if (i7 <= 0) {
                        this.n.a(this.k + this.e, 1, this.f, 0, null);
                        this.e += 20000;
                    }
                    i = 0;
                    long j4 = ((ab3) f84Var).c;
                    if (this.o == null) {
                        int i8 = this.b;
                        if ((i8 & 4) != 0) {
                            this.o = new vq5(-9223372036854775807L, new long[]{this.h}, new long[]{j});
                        } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                            this.o = new je0(-9223372036854775807L);
                        } else if (this.j >= 20 || i == -1) {
                            ws2 ws2Var = new ws2(j4, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                            this.o = ws2Var;
                            this.m.d(ws2Var.f);
                        }
                        qy9 qy9Var2 = this.o;
                        if (qy9Var2 != null) {
                            this.l.I1(qy9Var2);
                        }
                    }
                    if (i == -1) {
                        qy9 qy9Var3 = this.o;
                        if (qy9Var3 instanceof vq5) {
                            long j5 = this.k + this.e;
                            ((vq5) qy9Var3).c = j5;
                            this.l.I1(qy9Var3);
                            this.m.d(j5);
                        }
                    }
                    return i;
                }
                i = -1;
                long j42 = ((ab3) f84Var).c;
                if (this.o == null) {
                }
                if (i == -1) {
                }
                return i;
            }
        }
        j = 0;
        f = this.n.f(f84Var, this.g, true);
        if (f != -1) {
        }
        i = -1;
        long j422 = ((ab3) f84Var).c;
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        return h((ab3) f84Var);
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        qy9 qy9Var = this.o;
        if (!(qy9Var instanceof vq5)) {
            if (j == 0 || !(qy9Var instanceof ws2)) {
                this.k = 0L;
                return;
            } else {
                this.k = ((Math.max(0L, j - ((ws2) qy9Var).b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        vq5 vq5Var = (vq5) qy9Var;
        pe peVar = vq5Var.b;
        long s0 = peVar.b == 0 ? -9223372036854775807L : peVar.s0(ojf.c(vq5Var.a, j));
        this.k = s0;
        if (Math.abs(this.q - s0) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.l = g84Var;
        p8f D1 = g84Var.D1(0, 1);
        this.m = D1;
        this.n = D1;
        g84Var.J0();
    }

    public final int g(ab3 ab3Var) {
        boolean z;
        ab3Var.f = 0;
        byte[] bArr = this.a;
        ab3Var.j(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw u18.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw u18.a(sb.toString(), null);
    }

    public final boolean h(ab3 ab3Var) {
        ab3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ab3Var.j(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ab3Var.h(bArr.length, false);
            return true;
        }
        ab3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ab3Var.j(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ab3Var.h(bArr3.length, false);
        return true;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
