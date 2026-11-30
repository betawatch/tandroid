// default package

import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w16 implements mv3 {
    public final String a;
    public final int b;
    public final i18 c;
    public final ae1 d;
    public v5c e;
    public String f;
    public np4 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public w16(String str, int i) {
        this.a = str;
        this.b = i;
        i18 i18Var = new i18(1024);
        this.c = i18Var;
        byte[] bArr = i18Var.a;
        this.d = new ae1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // mv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i18 i18Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (i18Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    i18 i18Var2 = this.c;
                    ae1 ae1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | i18Var.A();
                        this.j = A;
                        if (A > i18Var2.a.length) {
                            i18Var2.K(A);
                            byte[] bArr = i18Var2.a;
                            ae1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            llb.c();
                            return;
                        }
                        int min = Math.min(i18Var.a(), this.j - this.i);
                        i18Var.k(this.i, min, ae1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            ae1Var.l(0);
                            if (!ae1Var.e()) {
                                this.m = true;
                                int f2 = ae1Var.f(1);
                                int f3 = f2 == 1 ? ae1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw l18.a(null, null);
                                }
                                if (f2 == 1) {
                                    ae1Var.f((ae1Var.f(2) + 1) << 3);
                                }
                                if (!ae1Var.e()) {
                                    throw l18.a(null, null);
                                }
                                this.o = ae1Var.f(6);
                                int f4 = ae1Var.f(4);
                                int f5 = ae1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw l18.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ae1Var.c << 3) + ae1Var.d;
                                    int b2 = ae1Var.b();
                                    h1 j = tn2.j(ae1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ae1Var.b();
                                    ae1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ae1Var.g(b3, bArr2);
                                    mp4 mp4Var = new mp4();
                                    mp4Var.a = this.f;
                                    mp4Var.r = oi7.n("video/mp2t");
                                    mp4Var.s = oi7.n("audio/mp4a-latm");
                                    mp4Var.k = this.v;
                                    mp4Var.M = this.u;
                                    mp4Var.O = this.s;
                                    mp4Var.v = Collections.singletonList(bArr2);
                                    mp4Var.d = this.a;
                                    mp4Var.f = this.b;
                                    np4 np4Var = new np4(mp4Var);
                                    if (!np4Var.equals(this.g)) {
                                        this.g = np4Var;
                                        this.t = 1024000000 / np4Var.P;
                                        this.e.g(np4Var);
                                    }
                                } else {
                                    int b4 = ae1Var.b();
                                    h1 j2 = tn2.j(ae1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    ae1Var.n(ae1Var.f((ae1Var.f(2) + 1) << 3) - (b4 - ae1Var.b()));
                                }
                                int f6 = ae1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    ae1Var.n(8);
                                } else if (f6 == 1) {
                                    ae1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    ae1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        llb.c();
                                        return;
                                    }
                                    ae1Var.n(1);
                                }
                                boolean e2 = ae1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = ae1Var.f((ae1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = ae1Var.e();
                                            this.r = (this.r << 8) + ae1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (ae1Var.e()) {
                                    ae1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw l18.a(null, null);
                            }
                            if (this.o != 0) {
                                throw l18.a(null, null);
                            }
                            if (this.p != 0) {
                                throw l18.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = ae1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ae1Var.c << 3) + ae1Var.d;
                            if ((i4 & 7) == 0) {
                                i18Var2.N(i4 >> 3);
                            } else {
                                ae1Var.g(i3 << 3, i18Var2.a);
                                i18Var2.N(0);
                            }
                            this.e.e(i3, i18Var2);
                            u0f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                ae1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = i18Var.A();
                    if ((A2 & lq7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (i18Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // mv3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.e = r84Var.e0(iacVar.d, 1);
        iacVar.b();
        this.f = iacVar.e;
    }

    @Override // mv3
    public final void e() {
    }

    @Override // mv3
    public final void f() {
    }
}
