// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yv4 implements mf4 {
    public final te8 a = new te8(4);
    public final te8 b = new te8(9);
    public final te8 c = new te8(11);
    public final te8 d = new te8();
    public final jca e;
    public of4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public r60 o;
    public sme p;

    public yv4() {
        jca jcaVar = new jca(new fv3());
        jcaVar.b = -9223372036854775807L;
        jcaVar.c = new long[0];
        jcaVar.d = new long[0];
        this.e = jcaVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        long j;
        long j2;
        short s;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            if (b2 == 1) {
                te8 te8Var = this.b;
                if (!((pg3) nf4Var).d(te8Var.a, 0, 9, true)) {
                    return -1;
                }
                te8Var.N(0);
                te8Var.O(4);
                int A = te8Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new r60(this.f.E0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new sme(this.f.E0(9, 2));
                } else {
                    b = 2;
                }
                this.f.S();
                this.j = te8Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((pg3) nf4Var).j(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                te8 te8Var2 = this.c;
                if (!((pg3) nf4Var).d(te8Var2.a, 0, 11, true)) {
                    return -1;
                }
                te8Var2.N(0);
                this.k = te8Var2.A();
                this.l = te8Var2.D();
                this.m = te8Var2.D();
                this.m = ((te8Var2.A() << 24) | this.m) * 1000;
                te8Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    dld.a();
                    return 0;
                }
                boolean z6 = this.h;
                jca jcaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (jcaVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((pg3) nf4Var).j(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                te8 g = g((pg3) nf4Var);
                                if (g.A() == 2 && "onMetaData".equals(jca.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = jca.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            jcaVar.b = (long) (doubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = i2.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            jcaVar.c = new long[size];
                                            jcaVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    jcaVar.c = new long[0];
                                                    jcaVar.d = new long[0];
                                                    break;
                                                }
                                                jcaVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                jcaVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = jcaVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.F0(new r16(j4, jcaVar.d, jcaVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.F0(new if0(-9223372036854775807L));
                                this.n = true;
                            }
                            sme smeVar = this.p;
                            te8 g2 = g((pg3) nf4Var);
                            smeVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new hnd(ayb.i(i5, "Video format not supported: "));
                            }
                            smeVar.g = i4;
                            if (i4 != 5) {
                                te8 te8Var3 = smeVar.b;
                                z5e z5eVar = (z5e) smeVar.a;
                                te8 te8Var4 = smeVar.c;
                                int A3 = g2.A();
                                g2.f(3);
                                byte[] bArr = g2.a;
                                j3 = -9223372036854775807L;
                                int i6 = g2.b;
                                int i7 = i6 + 1;
                                g2.b = i7;
                                int i8 = ((bArr[i6] & 255) << 24) >> 8;
                                g2.b = i6 + 2;
                                int i9 = i8 | ((bArr[i7] & 255) << 8);
                                g2.b = i6 + 3;
                                long j5 = ((i9 | (bArr[r5] & 255)) * 1000) + j2;
                                if (A3 == 0 && !smeVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    te8 te8Var5 = new te8(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ef0 a = ef0.a(te8Var5);
                                    smeVar.d = a.b;
                                    bx4 bx4Var = new bx4();
                                    bx4Var.r = vt7.n("video/x-flv");
                                    bx4Var.s = vt7.n("video/avc");
                                    bx4Var.k = a.l;
                                    bx4Var.z = a.c;
                                    bx4Var.A = a.d;
                                    bx4Var.H = a.k;
                                    bx4Var.v = a.a;
                                    ayb.t(bx4Var, z5eVar);
                                    smeVar.e = true;
                                } else if (A3 == 1 && smeVar.e) {
                                    int i10 = smeVar.g == 1 ? 1 : 0;
                                    if (smeVar.f || i10 != 0) {
                                        byte[] bArr3 = te8Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - smeVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, smeVar.d, te8Var4.a);
                                            te8Var4.N(0);
                                            int E = te8Var4.E();
                                            te8Var3.N(0);
                                            z5eVar.e(i, te8Var3);
                                            z5eVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((z5e) smeVar.a).a(j5, i10, i12, 0, null);
                                        smeVar.f = true;
                                        z3 = true;
                                        if (z3) {
                                            z = true;
                                            z2 = true;
                                        }
                                    }
                                }
                                z3 = false;
                                if (z3) {
                                }
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z = false;
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f.F0(new if0(-9223372036854775807L));
                            this.n = true;
                        }
                        r60 r60Var = this.o;
                        te8 g3 = g((pg3) nf4Var);
                        z5e z5eVar2 = (z5e) r60Var.a;
                        if (r60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            r60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = r60.e[(A4 >> 2) & 3];
                                bx4 bx4Var2 = new bx4();
                                bx4Var2.r = vt7.n("video/x-flv");
                                bx4Var2.s = vt7.n("audio/mpeg");
                                bx4Var2.M = 1;
                                bx4Var2.O = i14;
                                ayb.t(bx4Var2, z5eVar2);
                                r60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new hnd("Audio format not supported: " + r60Var.d);
                                }
                                bx4 bx4Var3 = new bx4();
                                bx4Var3.r = vt7.n("video/x-flv");
                                bx4Var3.s = vt7.n(str);
                                bx4Var3.M = 1;
                                bx4Var3.O = 8000;
                                ayb.t(bx4Var3, z5eVar2);
                                r60Var.c = true;
                            }
                            r60Var.b = true;
                        }
                        z5e z5eVar3 = (z5e) r60Var.a;
                        if (r60Var.d == 2) {
                            int a2 = g3.a();
                            z5eVar3.e(a2, g3);
                            ((z5e) r60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !r60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = tr2.j(new xg1(a3, bArr4), false);
                                bx4 bx4Var4 = new bx4();
                                bx4Var4.r = vt7.n("video/x-flv");
                                bx4Var4.s = vt7.n("audio/mp4a-latm");
                                bx4Var4.k = j6.c;
                                bx4Var4.M = j6.b;
                                bx4Var4.O = j6.a;
                                bx4Var4.v = Collections.singletonList(bArr4);
                                ayb.t(bx4Var4, z5eVar3);
                                r60Var.c = true;
                            } else if (r60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                z5eVar3.e(a4, g3);
                                ((z5e) r60Var.a).a(j2, 1, a4, 0, null);
                            }
                            z = false;
                            z2 = true;
                            j3 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = jcaVar.b != j3 ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z2) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                }
                int i15 = 4;
                if (s == 9) {
                }
                j3 = -9223372036854775807L;
                if (s == 18) {
                }
                ((pg3) nf4Var).j(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = jcaVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        te8 te8Var = this.a;
        pg3 pg3Var = (pg3) nf4Var;
        pg3Var.e(te8Var.a, 0, 3, false);
        te8Var.N(0);
        if (te8Var.D() == 4607062) {
            pg3Var.e(te8Var.a, 0, 2, false);
            te8Var.N(0);
            if ((te8Var.H() & e38.Y3) == 0) {
                pg3Var.e(te8Var.a, 0, 4, false);
                te8Var.N(0);
                int m = te8Var.m();
                pg3Var.f = 0;
                pg3Var.a(m, false);
                pg3Var.e(te8Var.a, 0, 4, false);
                te8Var.N(0);
                if (te8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.f = of4Var;
    }

    public final te8 g(pg3 pg3Var) {
        int i = this.l;
        te8 te8Var = this.d;
        byte[] bArr = te8Var.a;
        if (i > bArr.length) {
            te8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            te8Var.N(0);
        }
        te8Var.M(this.l);
        pg3Var.d(te8Var.a, 0, this.l, false);
        return te8Var;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
