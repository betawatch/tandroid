// default package

import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y36 implements fx3 {
    public final String a;
    public final int b;
    public final l48 c;
    public final af1 d;
    public j9c e;
    public String f;
    public mr4 g;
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

    public y36(String str, int i) {
        this.a = str;
        this.b = i;
        l48 l48Var = new l48(1024);
        this.c = l48Var;
        byte[] bArr = l48Var.a;
        this.d = new af1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // fx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(l48 l48Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (l48Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    l48 l48Var2 = this.c;
                    af1 af1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | l48Var.A();
                        this.j = A;
                        if (A > l48Var2.a.length) {
                            l48Var2.K(A);
                            byte[] bArr = l48Var2.a;
                            af1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            xob.b();
                            return;
                        }
                        int min = Math.min(l48Var.a(), this.j - this.i);
                        l48Var.k(this.i, min, af1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            af1Var.l(0);
                            if (!af1Var.e()) {
                                this.m = true;
                                int f2 = af1Var.f(1);
                                int f3 = f2 == 1 ? af1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw o48.a(null, null);
                                }
                                if (f2 == 1) {
                                    af1Var.f((af1Var.f(2) + 1) << 3);
                                }
                                if (!af1Var.e()) {
                                    throw o48.a(null, null);
                                }
                                this.o = af1Var.f(6);
                                int f4 = af1Var.f(4);
                                int f5 = af1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw o48.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (af1Var.c << 3) + af1Var.d;
                                    int b2 = af1Var.b();
                                    h1 j = zo2.j(af1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - af1Var.b();
                                    af1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    af1Var.g(b3, bArr2);
                                    lr4 lr4Var = new lr4();
                                    lr4Var.a = this.f;
                                    lr4Var.r = uk7.n("video/mp2t");
                                    lr4Var.s = uk7.n("audio/mp4a-latm");
                                    lr4Var.k = this.v;
                                    lr4Var.M = this.u;
                                    lr4Var.O = this.s;
                                    lr4Var.v = Collections.singletonList(bArr2);
                                    lr4Var.d = this.a;
                                    lr4Var.f = this.b;
                                    mr4 mr4Var = new mr4(lr4Var);
                                    if (!mr4Var.equals(this.g)) {
                                        this.g = mr4Var;
                                        this.t = 1024000000 / mr4Var.P;
                                        this.e.g(mr4Var);
                                    }
                                } else {
                                    int b4 = af1Var.b();
                                    h1 j2 = zo2.j(af1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    af1Var.n(af1Var.f((af1Var.f(2) + 1) << 3) - (b4 - af1Var.b()));
                                }
                                int f6 = af1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    af1Var.n(8);
                                } else if (f6 == 1) {
                                    af1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    af1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        xob.b();
                                        return;
                                    }
                                    af1Var.n(1);
                                }
                                boolean e2 = af1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = af1Var.f((af1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = af1Var.e();
                                            this.r = (this.r << 8) + af1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (af1Var.e()) {
                                    af1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw o48.a(null, null);
                            }
                            if (this.o != 0) {
                                throw o48.a(null, null);
                            }
                            if (this.p != 0) {
                                throw o48.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = af1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (af1Var.c << 3) + af1Var.d;
                            if ((i4 & 7) == 0) {
                                l48Var2.N(i4 >> 3);
                            } else {
                                af1Var.g(i3 << 3, l48Var2.a);
                                l48Var2.N(0);
                            }
                            this.e.e(i3, l48Var2);
                            q4f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                af1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = l48Var.A();
                    if ((A2 & rt7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (l48Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // fx3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.e = ga4Var.e0(ydcVar.d, 1);
        ydcVar.b();
        this.f = ydcVar.e;
    }

    @Override // fx3
    public final void e() {
    }

    @Override // fx3
    public final void f() {
    }
}
