// default package

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zp5 implements y14 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public m4e b;
    public final rga c;
    public final String d;
    public final td8 e;
    public final kx7 f;
    public final boolean[] g = new boolean[4];
    public final yp5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public zp5(rga rgaVar, String str) {
        this.c = rgaVar;
        this.d = str;
        yp5 yp5Var = new yp5();
        yp5Var.a = new byte[128];
        this.h = yp5Var;
        if (rgaVar != null) {
            this.f = new kx7(q28.H2);
            this.e = new td8();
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
    @Override // y14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(td8 td8Var) {
        yp5 yp5Var;
        kx7 kx7Var;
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
        int i5 = td8Var.b;
        int i6 = td8Var.c;
        byte[] bArr = td8Var.a;
        this.i += td8Var.a();
        this.b.e(td8Var.a(), td8Var);
        while (true) {
            int b = dmf.b(bArr, i5, i6, this.g);
            yp5Var = this.h;
            kx7Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = td8Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    yp5Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (yp5Var.d) {
                    int i11 = yp5Var.b - i10;
                    yp5Var.b = i11;
                    if (yp5Var.c == 0 && i8 == 181) {
                        yp5Var.c = i11;
                        i = i6;
                    } else {
                        yp5Var.d = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(yp5Var.a, yp5Var.b);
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
                            ax4 ax4Var = new ax4();
                            ax4Var.a = str;
                            ax4Var.r = ht7.n(this.d);
                            ax4Var.s = ht7.n("video/mpeg2");
                            ax4Var.z = i13;
                            ax4Var.A = i14;
                            ax4Var.H = f2;
                            ax4Var.v = Collections.singletonList(copyOf);
                            bx4 bx4Var = new bx4(ax4Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[yp5Var.c + 9];
                                int i16 = (b3 & 96) >> 5;
                                if (i16 != (b3 & 31)) {
                                    d = ((i16 + 1.0d) / (r6 + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(bx4Var, Long.valueOf(j4));
                            this.b.g((bx4) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * q28.F1;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        ax4 ax4Var2 = new ax4();
                        ax4Var2.a = str;
                        ax4Var2.r = ht7.n(this.d);
                        ax4Var2.s = ht7.n("video/mpeg2");
                        ax4Var2.z = i13;
                        ax4Var2.A = i14;
                        ax4Var2.H = f2;
                        ax4Var2.v = Collections.singletonList(copyOf);
                        bx4 bx4Var2 = new bx4(ax4Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(bx4Var2, Long.valueOf(j4));
                        this.b.g((bx4) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        yp5Var.d = true;
                    }
                }
                yp5Var.a(0, 3, yp5.e);
            }
            if (kx7Var != null) {
                if (i9 > 0) {
                    kx7Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (kx7Var.b(i2)) {
                    int m = dmf.m(kx7Var.e, kx7Var.d);
                    String str2 = ufe.a;
                    byte[] bArr2 = kx7Var.d;
                    td8 td8Var2 = this.e;
                    td8Var2.L(m, bArr2);
                    this.c.a(this.o, td8Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (td8Var.a[b + 2] == 1) {
                        kx7Var.d(i8);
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
            yp5Var.a(i5, i6, bArr);
        }
        if (kx7Var != null) {
            kx7Var.a(i5, i6, bArr);
        }
    }

    @Override // y14
    public final void c() {
        dmf.a(this.g);
        yp5 yp5Var = this.h;
        yp5Var.d = false;
        yp5Var.b = 0;
        yp5Var.c = 0;
        kx7 kx7Var = this.f;
        if (kx7Var != null) {
            kx7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // y14
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // y14
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.a = j9eVar.e;
        j9eVar.b();
        this.b = nf4Var.D0(j9eVar.d, 2);
        rga rgaVar = this.c;
        if (rgaVar != null) {
            rgaVar.b(nf4Var, j9eVar);
        }
    }

    @Override // y14
    public final void d() {
    }
}
