// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xe5 implements jv3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public o4c b;
    public final z1a c;
    public final String d;
    public final b08 e;
    public final il7 f;
    public final boolean[] g = new boolean[4];
    public final we5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public xe5(z1a z1aVar, String str) {
        this.c = z1aVar;
        this.d = str;
        we5 we5Var = new we5();
        we5Var.a = new byte[128];
        this.h = we5Var;
        if (z1aVar != null) {
            this.f = new il7(ep7.H2);
            this.e = new b08();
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
    @Override // jv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(b08 b08Var) {
        we5 we5Var;
        il7 il7Var;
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
        int i5 = b08Var.b;
        int i6 = b08Var.c;
        byte[] bArr = b08Var.a;
        this.i += b08Var.a();
        this.b.e(b08Var.a(), b08Var);
        while (true) {
            int b = oid.b(bArr, i5, i6, this.g);
            we5Var = this.h;
            il7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = b08Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    we5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (we5Var.d) {
                    int i11 = we5Var.b - i10;
                    we5Var.b = i11;
                    if (we5Var.c == 0 && i8 == 181) {
                        we5Var.c = i11;
                        i = i6;
                    } else {
                        we5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(we5Var.a, we5Var.b);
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
                            hp4 hp4Var = new hp4();
                            hp4Var.a = str;
                            hp4Var.r = lh7.n(this.d);
                            hp4Var.s = lh7.n("video/mpeg2");
                            hp4Var.z = i13;
                            hp4Var.A = i14;
                            hp4Var.H = f2;
                            hp4Var.v = Collections.singletonList(copyOf);
                            ip4 ip4Var = new ip4(hp4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[we5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(ip4Var, Long.valueOf(j4));
                            this.b.g((ip4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        hp4 hp4Var2 = new hp4();
                        hp4Var2.a = str;
                        hp4Var2.r = lh7.n(this.d);
                        hp4Var2.s = lh7.n("video/mpeg2");
                        hp4Var2.z = i13;
                        hp4Var2.A = i14;
                        hp4Var2.H = f2;
                        hp4Var2.v = Collections.singletonList(copyOf);
                        ip4 ip4Var2 = new ip4(hp4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(ip4Var2, Long.valueOf(j4));
                        this.b.g((ip4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        we5Var.d = true;
                    }
                }
                we5Var.a(0, 3, we5.e);
            }
            if (il7Var != null) {
                if (i9 > 0) {
                    il7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (il7Var.b(i2)) {
                    int m = oid.m(il7Var.e, il7Var.d);
                    String str2 = xec.a;
                    byte[] bArr2 = il7Var.d;
                    b08 b08Var2 = this.e;
                    b08Var2.L(m, bArr2);
                    this.c.a(this.o, b08Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (b08Var.a[b + 2] == 1) {
                        il7Var.d(i8);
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
            we5Var.a(i5, i6, bArr);
        }
        if (il7Var != null) {
            il7Var.a(i5, i6, bArr);
        }
    }

    @Override // jv3
    public final void d() {
        oid.a(this.g);
        we5 we5Var = this.h;
        we5Var.d = false;
        we5Var.b = 0;
        we5Var.c = 0;
        il7 il7Var = this.f;
        if (il7Var != null) {
            il7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // jv3
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // jv3
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.a = b9cVar.e;
        b9cVar.b();
        this.b = p84Var.e0(b9cVar.d, 2);
        z1a z1aVar = this.c;
        if (z1aVar != null) {
            z1aVar.b(p84Var, b9cVar);
        }
    }

    @Override // jv3
    public final void e() {
    }
}
