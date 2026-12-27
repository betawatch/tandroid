// default package

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xv4 implements lf4 {
    public final td8 a = new td8(4);
    public final td8 b = new td8(9);
    public final td8 c = new td8(11);
    public final td8 d = new td8();
    public final kba e;
    public nf4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public r60 o;
    public dle p;

    public xv4() {
        kba kbaVar = new kba(new ev3());
        kbaVar.b = -9223372036854775807L;
        kbaVar.c = new long[0];
        kbaVar.d = new long[0];
        this.e = kbaVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int, short] */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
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
                td8 td8Var = this.b;
                if (!((og3) mf4Var).d(td8Var.a, 0, 9, true)) {
                    return -1;
                }
                td8Var.N(0);
                td8Var.O(4);
                int A = td8Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new r60(this.f.D0(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new dle(this.f.D0(9, 2));
                } else {
                    b = 2;
                }
                this.f.S();
                this.j = td8Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ((og3) mf4Var).j(this.j, false);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                td8 td8Var2 = this.c;
                if (!((og3) mf4Var).d(td8Var2.a, 0, 11, true)) {
                    return -1;
                }
                td8Var2.N(0);
                this.k = td8Var2.A();
                this.l = td8Var2.D();
                this.m = td8Var2.D();
                this.m = ((td8Var2.A() << 24) | this.m) * 1000;
                td8Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    ujd.a();
                    return 0;
                }
                boolean z6 = this.h;
                kba kbaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (kbaVar.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (s == 18 || this.n) {
                                ((og3) mf4Var).j(this.l, false);
                                z = false;
                                z2 = false;
                            } else {
                                td8 g = g((og3) mf4Var);
                                if (g.A() == 2 && "onMetaData".equals(kba.j(g)) && g.a() != 0 && g.A() == 8) {
                                    HashMap i2 = kba.i(g);
                                    Object obj = i2.get("duration");
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            kbaVar.b = (long) (doubleValue * 1000000.0d);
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
                                            kbaVar.c = new long[size];
                                            kbaVar.d = new long[size];
                                            for (int i3 = 0; i3 < size; i3++) {
                                                Object obj5 = list.get(i3);
                                                Object obj6 = list2.get(i3);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    kbaVar.c = new long[0];
                                                    kbaVar.d = new long[0];
                                                    break;
                                                }
                                                kbaVar.c[i3] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                kbaVar.d[i3] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j4 = kbaVar.b;
                                if (j4 != -9223372036854775807L) {
                                    this.f.E0(new p16(j4, kbaVar.d, kbaVar.c));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.E0(new if0(-9223372036854775807L));
                                this.n = true;
                            }
                            dle dleVar = this.p;
                            td8 g2 = g((og3) mf4Var);
                            dleVar.getClass();
                            int A2 = g2.A();
                            int i4 = (A2 >> 4) & 15;
                            int i5 = A2 & 15;
                            if (i5 != 7) {
                                throw new yld(uwb.i(i5, "Video format not supported: "));
                            }
                            dleVar.g = i4;
                            if (i4 != 5) {
                                td8 td8Var3 = dleVar.b;
                                m4e m4eVar = (m4e) dleVar.a;
                                td8 td8Var4 = dleVar.c;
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
                                if (A3 == 0 && !dleVar.e) {
                                    byte[] bArr2 = new byte[g2.a()];
                                    td8 td8Var5 = new td8(bArr2);
                                    g2.k(0, g2.a(), bArr2);
                                    ef0 a = ef0.a(td8Var5);
                                    dleVar.d = a.b;
                                    ax4 ax4Var = new ax4();
                                    ax4Var.r = ht7.n("video/x-flv");
                                    ax4Var.s = ht7.n("video/avc");
                                    ax4Var.k = a.l;
                                    ax4Var.z = a.c;
                                    ax4Var.A = a.d;
                                    ax4Var.H = a.k;
                                    ax4Var.v = a.a;
                                    uwb.t(ax4Var, m4eVar);
                                    dleVar.e = true;
                                } else if (A3 == 1 && dleVar.e) {
                                    int i10 = dleVar.g == 1 ? 1 : 0;
                                    if (dleVar.f || i10 != 0) {
                                        byte[] bArr3 = td8Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i11 = 4 - dleVar.d;
                                        int i12 = 0;
                                        while (g2.a() > 0) {
                                            g2.k(i11, dleVar.d, td8Var4.a);
                                            td8Var4.N(0);
                                            int E = td8Var4.E();
                                            td8Var3.N(0);
                                            m4eVar.e(i, td8Var3);
                                            m4eVar.e(E, g2);
                                            i12 = i12 + 4 + E;
                                            i = 4;
                                        }
                                        ((m4e) dleVar.a).a(j5, i10, i12, 0, null);
                                        dleVar.f = true;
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
                            this.f.E0(new if0(-9223372036854775807L));
                            this.n = true;
                        }
                        r60 r60Var = this.o;
                        td8 g3 = g((og3) mf4Var);
                        m4e m4eVar2 = (m4e) r60Var.a;
                        if (r60Var.b) {
                            g3.O(1);
                        } else {
                            int A4 = g3.A();
                            int i13 = (A4 >> 4) & 15;
                            r60Var.d = i13;
                            if (i13 == 2) {
                                int i14 = r60.e[(A4 >> 2) & 3];
                                ax4 ax4Var2 = new ax4();
                                ax4Var2.r = ht7.n("video/x-flv");
                                ax4Var2.s = ht7.n("audio/mpeg");
                                ax4Var2.M = 1;
                                ax4Var2.O = i14;
                                uwb.t(ax4Var2, m4eVar2);
                                r60Var.c = true;
                            } else {
                                if (i13 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i13 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i13 != 10) {
                                    throw new yld("Audio format not supported: " + r60Var.d);
                                }
                                ax4 ax4Var3 = new ax4();
                                ax4Var3.r = ht7.n("video/x-flv");
                                ax4Var3.s = ht7.n(str);
                                ax4Var3.M = 1;
                                ax4Var3.O = 8000;
                                uwb.t(ax4Var3, m4eVar2);
                                r60Var.c = true;
                            }
                            r60Var.b = true;
                        }
                        m4e m4eVar3 = (m4e) r60Var.a;
                        if (r60Var.d == 2) {
                            int a2 = g3.a();
                            m4eVar3.e(a2, g3);
                            ((m4e) r60Var.a).a(j2, 1, a2, 0, null);
                        } else {
                            int A5 = g3.A();
                            if (A5 == 0 && !r60Var.c) {
                                int a3 = g3.a();
                                byte[] bArr4 = new byte[a3];
                                g3.k(0, a3, bArr4);
                                g1 j6 = sr2.j(new wg1(a3, bArr4), false);
                                ax4 ax4Var4 = new ax4();
                                ax4Var4.r = ht7.n("video/x-flv");
                                ax4Var4.s = ht7.n("audio/mp4a-latm");
                                ax4Var4.k = j6.c;
                                ax4Var4.M = j6.b;
                                ax4Var4.O = j6.a;
                                ax4Var4.v = Collections.singletonList(bArr4);
                                uwb.t(ax4Var4, m4eVar3);
                                r60Var.c = true;
                            } else if (r60Var.d != 10 || A5 == 1) {
                                int a4 = g3.a();
                                m4eVar3.e(a4, g3);
                                ((m4e) r60Var.a).a(j2, 1, a4, 0, null);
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
                        this.i = kbaVar.b != j3 ? -this.m : 0L;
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
                ((og3) mf4Var).j(this.l, false);
                z = false;
                z2 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = kbaVar.b != j3 ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z2) {
                }
            }
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        td8 td8Var = this.a;
        og3 og3Var = (og3) mf4Var;
        og3Var.e(td8Var.a, 0, 3, false);
        td8Var.N(0);
        if (td8Var.D() == 4607062) {
            og3Var.e(td8Var.a, 0, 2, false);
            td8Var.N(0);
            if ((td8Var.H() & q28.Y3) == 0) {
                og3Var.e(td8Var.a, 0, 4, false);
                td8Var.N(0);
                int m = td8Var.m();
                og3Var.f = 0;
                og3Var.a(m, false);
                og3Var.e(td8Var.a, 0, 4, false);
                td8Var.N(0);
                if (td8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.f = nf4Var;
    }

    public final td8 g(og3 og3Var) {
        int i = this.l;
        td8 td8Var = this.d;
        byte[] bArr = td8Var.a;
        if (i > bArr.length) {
            td8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            td8Var.N(0);
        }
        td8Var.M(this.l);
        og3Var.d(td8Var.a, 0, this.l, false);
        return td8Var;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
