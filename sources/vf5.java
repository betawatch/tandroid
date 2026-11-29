// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vf5 implements fw3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final h2a a;
    public final n08 b;
    public final boolean[] c = new boolean[4];
    public final tf5 d;
    public final dm7 e;
    public uf5 f;
    public long g;
    public String h;
    public y4c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public vf5(h2a h2aVar) {
        this.a = h2aVar;
        tf5 tf5Var = new tf5();
        tf5Var.e = new byte[128];
        this.d = tf5Var;
        this.k = -9223372036854775807L;
        this.e = new dm7(op7.H2);
        this.b = new n08();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // fw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n08 n08Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = n08Var.b;
        int i6 = n08Var.c;
        byte[] bArr = n08Var.a;
        this.g += n08Var.a();
        this.i.e(n08Var.a(), n08Var);
        while (true) {
            int b = bjd.b(bArr, i5, i6, this.c);
            tf5 tf5Var = this.d;
            dm7 dm7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    tf5Var.b(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (dm7Var != null) {
                    dm7Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = n08Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    tf5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = tf5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            rid.f("H263Reader", "Unexpected start code value");
                            tf5Var.c = false;
                            tf5Var.a = 0;
                            tf5Var.d = (byte) 0;
                        } else {
                            tf5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                okb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                tf5Var.a -= i10;
                                tf5Var.c = false;
                                y4c y4cVar = this.i;
                                int i11 = tf5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) tf5Var.e, tf5Var.a);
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
                                        rid.f("H263Reader", "Invalid aspect ratio");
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
                                            rid.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        ze1Var.m();
                                        int f5 = ze1Var.f(16);
                                        ze1Var.m();
                                        if (ze1Var.e()) {
                                            if (f5 == 0) {
                                                rid.f("H263Reader", "Invalid vop_increment_time_resolution");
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
                                        mp4 mp4Var = new mp4();
                                        mp4Var.a = str;
                                        mp4Var.r = hi7.n("video/mp2t");
                                        mp4Var.s = hi7.n("video/mp4v-es");
                                        mp4Var.z = f6;
                                        mp4Var.A = f7;
                                        mp4Var.H = f;
                                        mp4Var.v = Collections.singletonList(copyOf);
                                        yqb.v(mp4Var, y4cVar);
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
                                        mp4 mp4Var2 = new mp4();
                                        mp4Var2.a = str;
                                        mp4Var2.r = hi7.n("video/mp2t");
                                        mp4Var2.s = hi7.n("video/mp4v-es");
                                        mp4Var2.z = f62;
                                        mp4Var2.A = f72;
                                        mp4Var2.H = f;
                                        mp4Var2.v = Collections.singletonList(copyOf);
                                        yqb.v(mp4Var2, y4cVar);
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
                                    mp4 mp4Var22 = new mp4();
                                    mp4Var22.a = str;
                                    mp4Var22.r = hi7.n("video/mp2t");
                                    mp4Var22.s = hi7.n("video/mp4v-es");
                                    mp4Var22.z = f622;
                                    mp4Var22.A = f722;
                                    mp4Var22.H = f;
                                    mp4Var22.v = Collections.singletonList(copyOf);
                                    yqb.v(mp4Var22, y4cVar);
                                    this.j = true;
                                } else {
                                    rid.f("H263Reader", "Invalid aspect ratio");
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
                                    mp4 mp4Var222 = new mp4();
                                    mp4Var222.a = str;
                                    mp4Var222.r = hi7.n("video/mp2t");
                                    mp4Var222.s = hi7.n("video/mp4v-es");
                                    mp4Var222.z = f6222;
                                    mp4Var222.A = f7222;
                                    mp4Var222.H = f;
                                    mp4Var222.v = Collections.singletonList(copyOf);
                                    yqb.v(mp4Var222, y4cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            rid.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            tf5Var.c = false;
                            tf5Var.a = 0;
                            tf5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            tf5Var.b = tf5Var.a;
                            tf5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            rid.f("H263Reader", "Unexpected start code value");
                            tf5Var.c = false;
                            tf5Var.a = 0;
                            tf5Var.d = (byte) 0;
                        } else {
                            tf5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        tf5Var.d = (byte) 1;
                        tf5Var.c = true;
                    }
                }
                tf5Var.b(i4, 3, tf5.f);
            }
            this.f.a(i5, b, bArr);
            if (dm7Var != null) {
                if (i9 > 0) {
                    dm7Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (dm7Var.b(i3)) {
                    int m = bjd.m(dm7Var.e, dm7Var.d);
                    String str2 = ifc.a;
                    byte[] bArr2 = dm7Var.d;
                    n08 n08Var2 = this.b;
                    n08Var2.L(m, bArr2);
                    this.a.a(this.k, n08Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (n08Var.a[b + 2] == 1) {
                        dm7Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    uf5 uf5Var = this.f;
                    long j = this.k;
                    uf5Var.e = i8;
                    uf5Var.d = false;
                    uf5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    uf5Var.c = i8 != 182 ? z : false;
                    uf5Var.f = 0;
                    uf5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            uf5 uf5Var2 = this.f;
            long j2 = this.k;
            uf5Var2.e = i8;
            uf5Var2.d = false;
            uf5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            uf5Var2.c = i8 != 182 ? z : false;
            uf5Var2.f = 0;
            uf5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // fw3
    public final void d() {
        bjd.a(this.c);
        tf5 tf5Var = this.d;
        tf5Var.c = false;
        tf5Var.a = 0;
        tf5Var.d = (byte) 0;
        uf5 uf5Var = this.f;
        if (uf5Var != null) {
            uf5Var.b = false;
            uf5Var.c = false;
            uf5Var.d = false;
            uf5Var.e = -1;
        }
        dm7 dm7Var = this.e;
        if (dm7Var != null) {
            dm7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // fw3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        uf5 uf5Var = this.f;
        uf5Var.b = false;
        uf5Var.c = false;
        uf5Var.d = false;
        uf5Var.e = -1;
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.h = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 2);
        this.i = e0;
        this.f = new uf5(e0);
        this.a.b(j94Var, m9cVar);
    }

    @Override // fw3
    public final void e() {
    }
}
