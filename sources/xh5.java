// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xh5 implements ex3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final z4a a;
    public final d38 b;
    public final boolean[] c = new boolean[4];
    public final vh5 d;
    public final ao7 e;
    public wh5 f;
    public long g;
    public String h;
    public v7c i;
    public boolean j;
    public long k;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public xh5(z4a z4aVar) {
        this.a = z4aVar;
        vh5 vh5Var = new vh5();
        vh5Var.e = new byte[128];
        this.d = vh5Var;
        this.k = -9223372036854775807L;
        this.e = new ao7(es7.H2);
        this.b = new d38();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    @Override // ex3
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
            int b = kmd.b(bArr, i5, i6, this.c);
            vh5 vh5Var = this.d;
            ao7 ao7Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    vh5Var.b(i5, i6, bArr);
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
                    vh5Var.b(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = vh5Var.d;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            amd.f("H263Reader", "Unexpected start code value");
                            vh5Var.c = false;
                            vh5Var.a = 0;
                            vh5Var.d = (byte) 0;
                        } else {
                            vh5Var.d = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                knb.c();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                vh5Var.a -= i10;
                                vh5Var.c = false;
                                v7c v7cVar = this.i;
                                int i11 = vh5Var.b;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf((byte[]) vh5Var.e, vh5Var.a);
                                af1 af1Var = new af1(copyOf.length, copyOf);
                                af1Var.o(i11);
                                af1Var.o(4);
                                af1Var.m();
                                af1Var.n(8);
                                if (af1Var.e()) {
                                    af1Var.n(4);
                                    af1Var.n(3);
                                }
                                int f2 = af1Var.f(4);
                                if (f2 == 15) {
                                    int f3 = af1Var.f(8);
                                    int f4 = af1Var.f(8);
                                    if (f4 == 0) {
                                        amd.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (af1Var.e()) {
                                            af1Var.n(2);
                                            af1Var.n(1);
                                            if (af1Var.e()) {
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                                af1Var.n(3);
                                                af1Var.n(11);
                                                af1Var.m();
                                                af1Var.n(15);
                                                af1Var.m();
                                            }
                                        }
                                        if (af1Var.f(2) != 0) {
                                            amd.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        af1Var.m();
                                        int f5 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                            if (f5 == 0) {
                                                amd.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                af1Var.n(i12);
                                            }
                                        }
                                        af1Var.m();
                                        int f6 = af1Var.f(13);
                                        af1Var.m();
                                        int f7 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        dr4 dr4Var = new dr4();
                                        dr4Var.a = str;
                                        dr4Var.r = jk7.n("video/mp2t");
                                        dr4Var.s = jk7.n("video/mp4v-es");
                                        dr4Var.z = f6;
                                        dr4Var.A = f7;
                                        dr4Var.H = f;
                                        dr4Var.v = Collections.singletonList(copyOf);
                                        zzb.v(dr4Var, v7cVar);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (af1Var.e()) {
                                        }
                                        if (af1Var.f(2) != 0) {
                                        }
                                        af1Var.m();
                                        int f52 = af1Var.f(16);
                                        af1Var.m();
                                        if (af1Var.e()) {
                                        }
                                        af1Var.m();
                                        int f62 = af1Var.f(13);
                                        af1Var.m();
                                        int f72 = af1Var.f(13);
                                        af1Var.m();
                                        af1Var.m();
                                        dr4 dr4Var2 = new dr4();
                                        dr4Var2.a = str;
                                        dr4Var2.r = jk7.n("video/mp2t");
                                        dr4Var2.s = jk7.n("video/mp4v-es");
                                        dr4Var2.z = f62;
                                        dr4Var2.A = f72;
                                        dr4Var2.H = f;
                                        dr4Var2.v = Collections.singletonList(copyOf);
                                        zzb.v(dr4Var2, v7cVar);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f522 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f622 = af1Var.f(13);
                                    af1Var.m();
                                    int f722 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    dr4 dr4Var22 = new dr4();
                                    dr4Var22.a = str;
                                    dr4Var22.r = jk7.n("video/mp2t");
                                    dr4Var22.s = jk7.n("video/mp4v-es");
                                    dr4Var22.z = f622;
                                    dr4Var22.A = f722;
                                    dr4Var22.H = f;
                                    dr4Var22.v = Collections.singletonList(copyOf);
                                    zzb.v(dr4Var22, v7cVar);
                                    this.j = true;
                                } else {
                                    amd.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (af1Var.e()) {
                                    }
                                    if (af1Var.f(2) != 0) {
                                    }
                                    af1Var.m();
                                    int f5222 = af1Var.f(16);
                                    af1Var.m();
                                    if (af1Var.e()) {
                                    }
                                    af1Var.m();
                                    int f6222 = af1Var.f(13);
                                    af1Var.m();
                                    int f7222 = af1Var.f(13);
                                    af1Var.m();
                                    af1Var.m();
                                    dr4 dr4Var222 = new dr4();
                                    dr4Var222.a = str;
                                    dr4Var222.r = jk7.n("video/mp2t");
                                    dr4Var222.s = jk7.n("video/mp4v-es");
                                    dr4Var222.z = f6222;
                                    dr4Var222.A = f7222;
                                    dr4Var222.H = f;
                                    dr4Var222.v = Collections.singletonList(copyOf);
                                    zzb.v(dr4Var222, v7cVar);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            amd.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            vh5Var.c = false;
                            vh5Var.a = 0;
                            vh5Var.d = (byte) 0;
                        } else {
                            i4 = 0;
                            vh5Var.b = vh5Var.a;
                            vh5Var.d = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            amd.f("H263Reader", "Unexpected start code value");
                            vh5Var.c = false;
                            vh5Var.a = 0;
                            vh5Var.d = (byte) 0;
                        } else {
                            vh5Var.d = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        vh5Var.d = (byte) 1;
                        vh5Var.c = true;
                    }
                }
                vh5Var.b(i4, 3, vh5.f);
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
                    int m = kmd.m(ao7Var.e, ao7Var.d);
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
                    wh5 wh5Var = this.f;
                    long j = this.k;
                    wh5Var.e = i8;
                    wh5Var.d = false;
                    wh5Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    wh5Var.c = i8 != 182 ? z : false;
                    wh5Var.f = 0;
                    wh5Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            wh5 wh5Var2 = this.f;
            long j2 = this.k;
            wh5Var2.e = i8;
            wh5Var2.d = false;
            wh5Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            wh5Var2.c = i8 != 182 ? z : false;
            wh5Var2.f = 0;
            wh5Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // ex3
    public final void d() {
        kmd.a(this.c);
        vh5 vh5Var = this.d;
        vh5Var.c = false;
        vh5Var.a = 0;
        vh5Var.d = (byte) 0;
        wh5 wh5Var = this.f;
        if (wh5Var != null) {
            wh5Var.b = false;
            wh5Var.c = false;
            wh5Var.d = false;
            wh5Var.e = -1;
        }
        ao7 ao7Var = this.e;
        if (ao7Var != null) {
            ao7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // ex3
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        wh5 wh5Var = this.f;
        wh5Var.b = false;
        wh5Var.c = false;
        wh5Var.d = false;
        wh5Var.e = -1;
    }

    @Override // ex3
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override // ex3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.h = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.i = e0;
        this.f = new wh5(e0);
        this.a.b(ha4Var, jccVar);
    }

    @Override // ex3
    public final void e() {
    }
}
