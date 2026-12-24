// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zk5 implements dy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final kaa a;
    public final m88 b;
    public final boolean[] c = new boolean[4];
    public final xk5 d;
    public final pr7 e;
    public yk5 f;
    public long g;
    public String h;
    public wec i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public zk5(kaa kaaVar) {
        this.a = kaaVar;
        xk5 xk5Var = new xk5();
        xk5Var.e = new byte[128];
        this.d = xk5Var;
        this.k = -9223372036854775807L;
        this.e = new pr7(xw7.H2);
        this.b = new m88();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // dy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(m88 m88Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = m88Var.b;
        int i6 = m88Var.c;
        byte[] bArr = m88Var.a;
        this.g += m88Var.a();
        this.i.e(m88Var.a(), m88Var);
        while (true) {
            int b = eud.b(bArr, i5, i6, this.c);
            xk5 xk5Var = this.d;
            pr7 pr7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    xk5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (pr7Var != null) {
                    pr7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = m88Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    xk5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = xk5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            rtd.f("H263Reader", "Unexpected start code value");
                            xk5Var.c = false;
                            xk5Var.a = 0;
                            xk5Var.d = (byte) 0;
                        } else {
                            xk5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                cub.a();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                xk5Var.a -= i10;
                                xk5Var.c = false;
                                wec wecVar = this.i;
                                int i11 = xk5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) xk5Var.e, xk5Var.a);
                                jf1 jf1Var = new jf1(copyOf.length, copyOf);
                                jf1Var.o(i11);
                                jf1Var.o(4);
                                jf1Var.m();
                                jf1Var.n(8);
                                if (jf1Var.e()) {
                                    jf1Var.n(4);
                                    jf1Var.n(3);
                                }
                                int f2 = jf1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = jf1Var.f(8);
                                    int f4 = jf1Var.f(8);
                                    if (f4 == 0) {
                                        rtd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (jf1Var.e()) {
                                            jf1Var.n(2);
                                            jf1Var.n(1);
                                            if (jf1Var.e()) {
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                                jf1Var.n(3);
                                                jf1Var.n(11);
                                                jf1Var.m();
                                                jf1Var.n(15);
                                                jf1Var.m();
                                            }
                                        }
                                        if (jf1Var.f(2) != 0) {
                                            rtd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        jf1Var.m();
                                        int f5 = jf1Var.f(16);
                                        jf1Var.m();
                                        if (jf1Var.e()) {
                                            if (f5 == 0) {
                                                rtd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                jf1Var.n(i12);
                                            }
                                        }
                                        jf1Var.m();
                                        int f6 = jf1Var.f(13);
                                        jf1Var.m();
                                        int f7 = jf1Var.f(13);
                                        jf1Var.m();
                                        jf1Var.m();
                                        hs4 hs4Var = new hs4();
                                        hs4Var.a = str;
                                        hs4Var.r = yn7.n("video/mp2t");
                                        hs4Var.s = yn7.n("video/mp4v-es");
                                        hs4Var.z = f6;
                                        hs4Var.A = f7;
                                        hs4Var.H = f;
                                        hs4Var.v = Collections.singletonList(copyOf);
                                        m0c.v(hs4Var, wecVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (jf1Var.e()) {
                                        }
                                        if (jf1Var.f(2) != 0) {
                                        }
                                        jf1Var.m();
                                        int f52 = jf1Var.f(16);
                                        jf1Var.m();
                                        if (jf1Var.e()) {
                                        }
                                        jf1Var.m();
                                        int f62 = jf1Var.f(13);
                                        jf1Var.m();
                                        int f72 = jf1Var.f(13);
                                        jf1Var.m();
                                        jf1Var.m();
                                        hs4 hs4Var2 = new hs4();
                                        hs4Var2.a = str;
                                        hs4Var2.r = yn7.n("video/mp2t");
                                        hs4Var2.s = yn7.n("video/mp4v-es");
                                        hs4Var2.z = f62;
                                        hs4Var2.A = f72;
                                        hs4Var2.H = f;
                                        hs4Var2.v = Collections.singletonList(copyOf);
                                        m0c.v(hs4Var2, wecVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (jf1Var.e()) {
                                    }
                                    if (jf1Var.f(2) != 0) {
                                    }
                                    jf1Var.m();
                                    int f522 = jf1Var.f(16);
                                    jf1Var.m();
                                    if (jf1Var.e()) {
                                    }
                                    jf1Var.m();
                                    int f622 = jf1Var.f(13);
                                    jf1Var.m();
                                    int f722 = jf1Var.f(13);
                                    jf1Var.m();
                                    jf1Var.m();
                                    hs4 hs4Var22 = new hs4();
                                    hs4Var22.a = str;
                                    hs4Var22.r = yn7.n("video/mp2t");
                                    hs4Var22.s = yn7.n("video/mp4v-es");
                                    hs4Var22.z = f622;
                                    hs4Var22.A = f722;
                                    hs4Var22.H = f;
                                    hs4Var22.v = Collections.singletonList(copyOf);
                                    m0c.v(hs4Var22, wecVar);
                                    this.j = true;
                                } else {
                                    rtd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (jf1Var.e()) {
                                    }
                                    if (jf1Var.f(2) != 0) {
                                    }
                                    jf1Var.m();
                                    int f5222 = jf1Var.f(16);
                                    jf1Var.m();
                                    if (jf1Var.e()) {
                                    }
                                    jf1Var.m();
                                    int f6222 = jf1Var.f(13);
                                    jf1Var.m();
                                    int f7222 = jf1Var.f(13);
                                    jf1Var.m();
                                    jf1Var.m();
                                    hs4 hs4Var222 = new hs4();
                                    hs4Var222.a = str;
                                    hs4Var222.r = yn7.n("video/mp2t");
                                    hs4Var222.s = yn7.n("video/mp4v-es");
                                    hs4Var222.z = f6222;
                                    hs4Var222.A = f7222;
                                    hs4Var222.H = f;
                                    hs4Var222.v = Collections.singletonList(copyOf);
                                    m0c.v(hs4Var222, wecVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            rtd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            xk5Var.c = false;
                            xk5Var.a = 0;
                            xk5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            xk5Var.b = xk5Var.a;
                            xk5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            rtd.f("H263Reader", "Unexpected start code value");
                            xk5Var.c = false;
                            xk5Var.a = 0;
                            xk5Var.d = (byte) 0;
                        } else {
                            xk5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        xk5Var.d = (byte) 1;
                        xk5Var.c = true;
                    }
                }
                xk5Var.b(i4, 3, xk5.f);
            }
            this.f.a(i5, b, bArr);
            if (pr7Var != null) {
                if (i9 > 0) {
                    pr7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (pr7Var.b(i3)) {
                    int m = eud.m(pr7Var.e, pr7Var.d);
                    String str2 = spc.a;
                    byte[] bArr2 = pr7Var.d;
                    m88 m88Var2 = this.b;
                    m88Var2.L(m, bArr2);
                    this.a.a(this.k, m88Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (m88Var.a[b + 2] == 1) {
                        pr7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    yk5 yk5Var = this.f;
                    long j = this.k;
                    yk5Var.e = i8;
                    yk5Var.d = false;
                    yk5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    yk5Var.c = i8 != 182 ? z : false;
                    yk5Var.f = 0;
                    yk5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            yk5 yk5Var2 = this.f;
            long j2 = this.k;
            yk5Var2.e = i8;
            yk5Var2.d = false;
            yk5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            yk5Var2.c = i8 != 182 ? z : false;
            yk5Var2.f = 0;
            yk5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // dy3
    public final void d() {
        eud.a(this.c);
        xk5 xk5Var = this.d;
        xk5Var.c = false;
        xk5Var.a = 0;
        xk5Var.d = (byte) 0;
        yk5 yk5Var = this.f;
        if (yk5Var != null) {
            yk5Var.b = false;
            yk5Var.c = false;
            yk5Var.d = false;
            yk5Var.e = -1;
        }
        pr7 pr7Var = this.e;
        if (pr7Var != null) {
            pr7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // dy3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        yk5 yk5Var = this.f;
        yk5Var.b = false;
        yk5Var.c = false;
        yk5Var.d = false;
        yk5Var.e = -1;
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.h = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 2);
        this.i = r0;
        this.f = new yk5(r0);
        this.a.b(bb4Var, ljcVar);
    }

    @Override // dy3
    public final void e() {
    }
}
