// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wh5 implements dx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final z4a a;
    public final d38 b;
    public final boolean[] c = new boolean[4];
    public final uh5 d;
    public final ao7 e;
    public vh5 f;
    public long g;
    public String h;
    public v7c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public wh5(z4a z4aVar) {
        this.a = z4aVar;
        uh5 uh5Var = new uh5();
        uh5Var.e = new byte[128];
        this.d = uh5Var;
        this.k = -9223372036854775807L;
        this.e = new ao7(es7.H2);
        this.b = new d38();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // dx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(d38 d38Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = d38Var.b;
        int i6 = d38Var.c;
        byte[] bArr = d38Var.a;
        this.g += d38Var.a();
        this.i.e(d38Var.a(), d38Var);
        while (true) {
            int b = lmd.b(bArr, i5, i6, this.c);
            uh5 uh5Var = this.d;
            ao7 ao7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    uh5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (ao7Var != null) {
                    ao7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = d38Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    uh5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = uh5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            bmd.f("H263Reader", "Unexpected start code value");
                            uh5Var.c = false;
                            uh5Var.a = 0;
                            uh5Var.d = (byte) 0;
                        } else {
                            uh5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                knb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                uh5Var.a -= i10;
                                uh5Var.c = false;
                                v7c v7cVar = this.i;
                                int i11 = uh5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) uh5Var.e, uh5Var.a);
                                ze1 ze1Var = new ze1(copyOf.length, copyOf);
                                ze1Var.o(i11);
                                ze1Var.o(4);
                                ze1Var.m();
                                ze1Var.n(8);
                                if (ze1Var.e()) {
                                    ze1Var.n(4);
                                    ze1Var.n(3);
                                }
                                int f2 = ze1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = ze1Var.f(8);
                                    int f4 = ze1Var.f(8);
                                    if (f4 == 0) {
                                        bmd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (ze1Var.e()) {
                                            ze1Var.n(2);
                                            ze1Var.n(1);
                                            if (ze1Var.e()) {
                                                ze1Var.n(15);
                                                ze1Var.m();
                                                ze1Var.n(15);
                                                ze1Var.m();
                                                ze1Var.n(15);
                                                ze1Var.m();
                                                ze1Var.n(3);
                                                ze1Var.n(11);
                                                ze1Var.m();
                                                ze1Var.n(15);
                                                ze1Var.m();
                                            }
                                        }
                                        if (ze1Var.f(2) != 0) {
                                            bmd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ze1Var.m();
                                        int f5 = ze1Var.f(16);
                                        ze1Var.m();
                                        if (ze1Var.e()) {
                                            if (f5 == 0) {
                                                bmd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                ze1Var.n(i12);
                                            }
                                        }
                                        ze1Var.m();
                                        int f6 = ze1Var.f(13);
                                        ze1Var.m();
                                        int f7 = ze1Var.f(13);
                                        ze1Var.m();
                                        ze1Var.m();
                                        cr4 cr4Var = new cr4();
                                        cr4Var.a = str;
                                        cr4Var.r = jk7.n("video/mp2t");
                                        cr4Var.s = jk7.n("video/mp4v-es");
                                        cr4Var.z = f6;
                                        cr4Var.A = f7;
                                        cr4Var.H = f;
                                        cr4Var.v = Collections.singletonList(copyOf);
                                        utb.v(cr4Var, v7cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (ze1Var.e()) {
                                        }
                                        if (ze1Var.f(2) != 0) {
                                        }
                                        ze1Var.m();
                                        int f52 = ze1Var.f(16);
                                        ze1Var.m();
                                        if (ze1Var.e()) {
                                        }
                                        ze1Var.m();
                                        int f62 = ze1Var.f(13);
                                        ze1Var.m();
                                        int f72 = ze1Var.f(13);
                                        ze1Var.m();
                                        ze1Var.m();
                                        cr4 cr4Var2 = new cr4();
                                        cr4Var2.a = str;
                                        cr4Var2.r = jk7.n("video/mp2t");
                                        cr4Var2.s = jk7.n("video/mp4v-es");
                                        cr4Var2.z = f62;
                                        cr4Var2.A = f72;
                                        cr4Var2.H = f;
                                        cr4Var2.v = Collections.singletonList(copyOf);
                                        utb.v(cr4Var2, v7cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (ze1Var.e()) {
                                    }
                                    if (ze1Var.f(2) != 0) {
                                    }
                                    ze1Var.m();
                                    int f522 = ze1Var.f(16);
                                    ze1Var.m();
                                    if (ze1Var.e()) {
                                    }
                                    ze1Var.m();
                                    int f622 = ze1Var.f(13);
                                    ze1Var.m();
                                    int f722 = ze1Var.f(13);
                                    ze1Var.m();
                                    ze1Var.m();
                                    cr4 cr4Var22 = new cr4();
                                    cr4Var22.a = str;
                                    cr4Var22.r = jk7.n("video/mp2t");
                                    cr4Var22.s = jk7.n("video/mp4v-es");
                                    cr4Var22.z = f622;
                                    cr4Var22.A = f722;
                                    cr4Var22.H = f;
                                    cr4Var22.v = Collections.singletonList(copyOf);
                                    utb.v(cr4Var22, v7cVar);
                                    this.j = true;
                                } else {
                                    bmd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (ze1Var.e()) {
                                    }
                                    if (ze1Var.f(2) != 0) {
                                    }
                                    ze1Var.m();
                                    int f5222 = ze1Var.f(16);
                                    ze1Var.m();
                                    if (ze1Var.e()) {
                                    }
                                    ze1Var.m();
                                    int f6222 = ze1Var.f(13);
                                    ze1Var.m();
                                    int f7222 = ze1Var.f(13);
                                    ze1Var.m();
                                    ze1Var.m();
                                    cr4 cr4Var222 = new cr4();
                                    cr4Var222.a = str;
                                    cr4Var222.r = jk7.n("video/mp2t");
                                    cr4Var222.s = jk7.n("video/mp4v-es");
                                    cr4Var222.z = f6222;
                                    cr4Var222.A = f7222;
                                    cr4Var222.H = f;
                                    cr4Var222.v = Collections.singletonList(copyOf);
                                    utb.v(cr4Var222, v7cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            bmd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            uh5Var.c = false;
                            uh5Var.a = 0;
                            uh5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            uh5Var.b = uh5Var.a;
                            uh5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            bmd.f("H263Reader", "Unexpected start code value");
                            uh5Var.c = false;
                            uh5Var.a = 0;
                            uh5Var.d = (byte) 0;
                        } else {
                            uh5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        uh5Var.d = (byte) 1;
                        uh5Var.c = true;
                    }
                }
                uh5Var.b(i4, 3, uh5.f);
            }
            this.f.a(i5, b, bArr);
            if (ao7Var != null) {
                if (i9 > 0) {
                    ao7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (ao7Var.b(i3)) {
                    int m = lmd.m(ao7Var.e, ao7Var.d);
                    String str2 = hic.a;
                    byte[] bArr2 = ao7Var.d;
                    d38 d38Var2 = this.b;
                    d38Var2.L(m, bArr2);
                    this.a.a(this.k, d38Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (d38Var.a[b + 2] == 1) {
                        ao7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    vh5 vh5Var = this.f;
                    long j = this.k;
                    vh5Var.e = i8;
                    vh5Var.d = false;
                    vh5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    vh5Var.c = i8 != 182 ? z : false;
                    vh5Var.f = 0;
                    vh5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            vh5 vh5Var2 = this.f;
            long j2 = this.k;
            vh5Var2.e = i8;
            vh5Var2.d = false;
            vh5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            vh5Var2.c = i8 != 182 ? z : false;
            vh5Var2.f = 0;
            vh5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // dx3
    public final void d() {
        lmd.a(this.c);
        uh5 uh5Var = this.d;
        uh5Var.c = false;
        uh5Var.a = 0;
        uh5Var.d = (byte) 0;
        vh5 vh5Var = this.f;
        if (vh5Var != null) {
            vh5Var.b = false;
            vh5Var.c = false;
            vh5Var.d = false;
            vh5Var.e = -1;
        }
        ao7 ao7Var = this.e;
        if (ao7Var != null) {
            ao7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // dx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        vh5 vh5Var = this.f;
        vh5Var.b = false;
        vh5Var.c = false;
        vh5Var.d = false;
        vh5Var.e = -1;
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // dx3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.h = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.i = e0;
        this.f = new vh5(e0);
        this.a.b(ha4Var, jccVar);
    }

    @Override // dx3
    public final void e() {
    }
}
