// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wk5 implements dy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public wec b;
    public final kaa c;
    public final String d;
    public final m88 e;
    public final pr7 f;
    public final boolean[] g = new boolean[4];
    public final vk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public wk5(kaa kaaVar, String str) {
        this.c = kaaVar;
        this.d = str;
        vk5 vk5Var = new vk5();
        vk5Var.a = new byte[128];
        this.h = vk5Var;
        if (kaaVar != null) {
            this.f = new pr7(xw7.H2);
            this.e = new m88();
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
    @Override // dy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(m88 m88Var) {
        vk5 vk5Var;
        pr7 pr7Var;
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
        int i5 = m88Var.b;
        int i6 = m88Var.c;
        byte[] bArr = m88Var.a;
        this.i += m88Var.a();
        this.b.e(m88Var.a(), m88Var);
        while (true) {
            int b = eud.b(bArr, i5, i6, this.g);
            vk5Var = this.h;
            pr7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = m88Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    vk5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (vk5Var.d) {
                    int i11 = vk5Var.b - i10;
                    vk5Var.b = i11;
                    if (vk5Var.c == 0 && i8 == 181) {
                        vk5Var.c = i11;
                        i = i6;
                    } else {
                        vk5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(vk5Var.a, vk5Var.b);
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
                            hs4 hs4Var = new hs4();
                            hs4Var.a = str;
                            hs4Var.r = yn7.n(this.d);
                            hs4Var.s = yn7.n("video/mpeg2");
                            hs4Var.z = i13;
                            hs4Var.A = i14;
                            hs4Var.H = f2;
                            hs4Var.v = Collections.singletonList(copyOf);
                            is4 is4Var = new is4(hs4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[vk5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(is4Var, Long.valueOf(j4));
                            this.b.g((is4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * xw7.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.a = str;
                        hs4Var2.r = yn7.n(this.d);
                        hs4Var2.s = yn7.n("video/mpeg2");
                        hs4Var2.z = i13;
                        hs4Var2.A = i14;
                        hs4Var2.H = f2;
                        hs4Var2.v = Collections.singletonList(copyOf);
                        is4 is4Var2 = new is4(hs4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(is4Var2, Long.valueOf(j4));
                        this.b.g((is4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        vk5Var.d = true;
                    }
                }
                vk5Var.a(0, 3, vk5.e);
            }
            if (pr7Var != null) {
                if (i9 > 0) {
                    pr7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (pr7Var.b(i2)) {
                    int m = eud.m(pr7Var.e, pr7Var.d);
                    String str2 = spc.a;
                    byte[] bArr2 = pr7Var.d;
                    m88 m88Var2 = this.e;
                    m88Var2.L(m, bArr2);
                    this.c.a(this.o, m88Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (m88Var.a[b + 2] == 1) {
                        pr7Var.d(i8);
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
            vk5Var.a(i5, i6, bArr);
        }
        if (pr7Var != null) {
            pr7Var.a(i5, i6, bArr);
        }
    }

    @Override // dy3
    public final void d() {
        eud.a(this.g);
        vk5 vk5Var = this.h;
        vk5Var.d = false;
        vk5Var.b = 0;
        vk5Var.c = 0;
        pr7 pr7Var = this.f;
        if (pr7Var != null) {
            pr7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // dy3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.a = ljcVar.e;
        ljcVar.b();
        this.b = bb4Var.r0(ljcVar.d, 2);
        kaa kaaVar = this.c;
        if (kaaVar != null) {
            kaaVar.b(bb4Var, ljcVar);
        }
    }

    @Override // dy3
    public final void e() {
    }
}
