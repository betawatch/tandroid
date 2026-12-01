// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yg5 implements jw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public c7c b;
    public final j4a c;
    public final String d;
    public final n28 e;
    public final kn7 f;
    public final boolean[] g = new boolean[4];
    public final xg5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public yg5(j4a j4aVar, String str) {
        this.c = j4aVar;
        this.d = str;
        xg5 xg5Var = new xg5();
        xg5Var.a = new byte[128];
        this.h = xg5Var;
        if (j4aVar != null) {
            this.f = new kn7(or7.H2);
            this.e = new n28();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01de  */
    @Override // jw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n28 n28Var) {
        xg5 xg5Var;
        kn7 kn7Var;
        int i;
        boolean z;
        long j;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        int i2;
        float f;
        int i3;
        float f2;
        int i4;
        long j4;
        this.b.getClass();
        int i5 = n28Var.b;
        int i6 = n28Var.c;
        byte[] bArr = n28Var.a;
        this.i += n28Var.a();
        this.b.e(n28Var.a(), n28Var);
        while (true) {
            int b = lld.b(bArr, i5, i6, this.g);
            xg5Var = this.h;
            kn7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = n28Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    xg5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (xg5Var.d) {
                    int i11 = xg5Var.b - i10;
                    xg5Var.b = i11;
                    if (xg5Var.c == 0 && i8 == 181) {
                        xg5Var.c = i11;
                        i = i6;
                    } else {
                        xg5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(xg5Var.a, xg5Var.b);
                        int i12 = copyOf[4] & 255;
                        byte b2 = copyOf[5];
                        i = i6;
                        int i13 = (i12 << 4) | ((b2 & 255) >> 4);
                        int i14 = ((b2 & 15) << 8) | (copyOf[6] & 255);
                        int i15 = (copyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 << 2;
                            i3 = i13 * 3;
                        } else if (i15 == 3) {
                            f = i14 << 4;
                            i3 = i13 * 9;
                        } else if (i15 != 4) {
                            f2 = 1.0f;
                            iq4 iq4Var = new iq4();
                            iq4Var.a = str;
                            iq4Var.r = pj7.n(this.d);
                            iq4Var.s = pj7.n("video/mpeg2");
                            iq4Var.z = i13;
                            iq4Var.A = i14;
                            iq4Var.H = f2;
                            iq4Var.v = Collections.singletonList(copyOf);
                            jq4 jq4Var = new jq4(iq4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[xg5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(jq4Var, Long.valueOf(j4));
                            this.b.g((jq4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        iq4 iq4Var2 = new iq4();
                        iq4Var2.a = str;
                        iq4Var2.r = pj7.n(this.d);
                        iq4Var2.s = pj7.n("video/mpeg2");
                        iq4Var2.z = i13;
                        iq4Var2.A = i14;
                        iq4Var2.H = f2;
                        iq4Var2.v = Collections.singletonList(copyOf);
                        jq4 jq4Var2 = new jq4(iq4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(jq4Var2, Long.valueOf(j4));
                        this.b.g((jq4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        xg5Var.d = true;
                    }
                }
                xg5Var.a(0, 3, xg5.e);
            }
            if (kn7Var != null) {
                if (i9 > 0) {
                    kn7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (kn7Var.b(i2)) {
                    int m = lld.m(kn7Var.e, kn7Var.d);
                    String str2 = mhc.a;
                    byte[] bArr2 = kn7Var.d;
                    n28 n28Var2 = this.e;
                    n28Var2.L(m, bArr2);
                    this.c.a(this.o, n28Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (n28Var.a[b + 2] == 1) {
                        kn7Var.d(i8);
                    }
                    if (i8 != 0 || i8 == 179) {
                        int i17 = i - b;
                        if (this.q && this.k) {
                            j3 = this.o;
                            if (j3 != -9223372036854775807L) {
                                j = -9223372036854775807L;
                                this.b.a(j3, this.p ? 1 : 0, ((int) (this.i - this.n)) - i17, i17, null);
                                if (this.j || this.q) {
                                    this.n = this.i - i17;
                                    j2 = this.m;
                                    if (j2 == j) {
                                        long j5 = this.o;
                                        j2 = j5 != j ? j5 + this.l : j;
                                    }
                                    this.o = j2;
                                    z2 = false;
                                    this.p = false;
                                    this.m = j;
                                    z3 = true;
                                    this.j = true;
                                } else {
                                    z3 = true;
                                    z2 = false;
                                }
                                this.q = i8 == 0 ? z3 : z2;
                            }
                        }
                        j = -9223372036854775807L;
                        if (this.j) {
                        }
                        this.n = this.i - i17;
                        j2 = this.m;
                        if (j2 == j) {
                        }
                        this.o = j2;
                        z2 = false;
                        this.p = false;
                        this.m = j;
                        z3 = true;
                        this.j = true;
                        this.q = i8 == 0 ? z3 : z2;
                    } else if (i8 == 184) {
                        this.p = z;
                    }
                    i5 = i7;
                    i6 = i;
                }
            }
            z = true;
            if (i8 != 0) {
            }
            int i172 = i - b;
            if (this.q) {
                j3 = this.o;
                if (j3 != -9223372036854775807L) {
                }
            }
            j = -9223372036854775807L;
            if (this.j) {
            }
            this.n = this.i - i172;
            j2 = this.m;
            if (j2 == j) {
            }
            this.o = j2;
            z2 = false;
            this.p = false;
            this.m = j;
            z3 = true;
            this.j = true;
            this.q = i8 == 0 ? z3 : z2;
            i5 = i7;
            i6 = i;
        }
        if (!this.k) {
            xg5Var.a(i5, i6, bArr);
        }
        if (kn7Var != null) {
            kn7Var.a(i5, i6, bArr);
        }
    }

    @Override // jw3
    public final void d() {
        lld.a(this.g);
        xg5 xg5Var = this.h;
        xg5Var.d = false;
        xg5Var.b = 0;
        xg5Var.c = 0;
        kn7 kn7Var = this.f;
        if (kn7Var != null) {
            kn7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // jw3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // jw3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // jw3
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.a = qbcVar.e;
        qbcVar.b();
        this.b = m94Var.c0(qbcVar.d, 2);
        j4a j4aVar = this.c;
        if (j4aVar != null) {
            j4aVar.b(m94Var, qbcVar);
        }
    }

    @Override // jw3
    public final void e() {
    }
}
