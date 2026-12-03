// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vh5 implements dx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final y4a a;
    public final c38 b;
    public final boolean[] c = new boolean[4];
    public final th5 d;
    public final zn7 e;
    public uh5 f;
    public long g;
    public String h;
    public u7c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public vh5(y4a y4aVar) {
        this.a = y4aVar;
        th5 th5Var = new th5();
        th5Var.e = new byte[128];
        this.d = th5Var;
        this.k = -9223372036854775807L;
        this.e = new zn7(ds7.H2);
        this.b = new c38();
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
    public final void b(c38 c38Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = c38Var.b;
        int i6 = c38Var.c;
        byte[] bArr = c38Var.a;
        this.g += c38Var.a();
        this.i.e(c38Var.a(), c38Var);
        while (true) {
            int b = kmd.b(bArr, i5, i6, this.c);
            th5 th5Var = this.d;
            zn7 zn7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    th5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (zn7Var != null) {
                    zn7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = c38Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    th5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = th5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            amd.f("H263Reader", "Unexpected start code value");
                            th5Var.c = false;
                            th5Var.a = 0;
                            th5Var.d = (byte) 0;
                        } else {
                            th5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                jnb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                th5Var.a -= i10;
                                th5Var.c = false;
                                u7c u7cVar = this.i;
                                int i11 = th5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) th5Var.e, th5Var.a);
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
                                        amd.f("H263Reader", "Invalid aspect ratio");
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
                                            amd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ze1Var.m();
                                        int f5 = ze1Var.f(16);
                                        ze1Var.m();
                                        if (ze1Var.e()) {
                                            if (f5 == 0) {
                                                amd.f("H263Reader", "Invalid vop_increment_time_resolution");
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
                                        br4 br4Var = new br4();
                                        br4Var.a = str;
                                        br4Var.r = ik7.n("video/mp2t");
                                        br4Var.s = ik7.n("video/mp4v-es");
                                        br4Var.z = f6;
                                        br4Var.A = f7;
                                        br4Var.H = f;
                                        br4Var.v = Collections.singletonList(copyOf);
                                        ttb.v(br4Var, u7cVar);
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
                                        br4 br4Var2 = new br4();
                                        br4Var2.a = str;
                                        br4Var2.r = ik7.n("video/mp2t");
                                        br4Var2.s = ik7.n("video/mp4v-es");
                                        br4Var2.z = f62;
                                        br4Var2.A = f72;
                                        br4Var2.H = f;
                                        br4Var2.v = Collections.singletonList(copyOf);
                                        ttb.v(br4Var2, u7cVar);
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
                                    br4 br4Var22 = new br4();
                                    br4Var22.a = str;
                                    br4Var22.r = ik7.n("video/mp2t");
                                    br4Var22.s = ik7.n("video/mp4v-es");
                                    br4Var22.z = f622;
                                    br4Var22.A = f722;
                                    br4Var22.H = f;
                                    br4Var22.v = Collections.singletonList(copyOf);
                                    ttb.v(br4Var22, u7cVar);
                                    this.j = true;
                                } else {
                                    amd.f("H263Reader", "Invalid aspect ratio");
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
                                    br4 br4Var222 = new br4();
                                    br4Var222.a = str;
                                    br4Var222.r = ik7.n("video/mp2t");
                                    br4Var222.s = ik7.n("video/mp4v-es");
                                    br4Var222.z = f6222;
                                    br4Var222.A = f7222;
                                    br4Var222.H = f;
                                    br4Var222.v = Collections.singletonList(copyOf);
                                    ttb.v(br4Var222, u7cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            amd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            th5Var.c = false;
                            th5Var.a = 0;
                            th5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            th5Var.b = th5Var.a;
                            th5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            amd.f("H263Reader", "Unexpected start code value");
                            th5Var.c = false;
                            th5Var.a = 0;
                            th5Var.d = (byte) 0;
                        } else {
                            th5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        th5Var.d = (byte) 1;
                        th5Var.c = true;
                    }
                }
                th5Var.b(i4, 3, th5.f);
            }
            this.f.a(i5, b, bArr);
            if (zn7Var != null) {
                if (i9 > 0) {
                    zn7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (zn7Var.b(i3)) {
                    int m = kmd.m(zn7Var.e, zn7Var.d);
                    String str2 = gic.a;
                    byte[] bArr2 = zn7Var.d;
                    c38 c38Var2 = this.b;
                    c38Var2.L(m, bArr2);
                    this.a.a(this.k, c38Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (c38Var.a[b + 2] == 1) {
                        zn7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    uh5 uh5Var = this.f;
                    long j = this.k;
                    uh5Var.e = i8;
                    uh5Var.d = false;
                    uh5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    uh5Var.c = i8 != 182 ? z : false;
                    uh5Var.f = 0;
                    uh5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            uh5 uh5Var2 = this.f;
            long j2 = this.k;
            uh5Var2.e = i8;
            uh5Var2.d = false;
            uh5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            uh5Var2.c = i8 != 182 ? z : false;
            uh5Var2.f = 0;
            uh5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // dx3
    public final void d() {
        kmd.a(this.c);
        th5 th5Var = this.d;
        th5Var.c = false;
        th5Var.a = 0;
        th5Var.d = (byte) 0;
        uh5 uh5Var = this.f;
        if (uh5Var != null) {
            uh5Var.b = false;
            uh5Var.c = false;
            uh5Var.d = false;
            uh5Var.e = -1;
        }
        zn7 zn7Var = this.e;
        if (zn7Var != null) {
            zn7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // dx3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        uh5 uh5Var = this.f;
        uh5Var.b = false;
        uh5Var.c = false;
        uh5Var.d = false;
        uh5Var.e = -1;
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // dx3
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.h = iccVar.e;
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 2);
        this.i = e0;
        this.f = new uh5(e0);
        this.a.b(ga4Var, iccVar);
    }

    @Override // dx3
    public final void e() {
    }
}
