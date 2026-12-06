// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vd0 implements ia4 {
    public final r48 a;
    public final ud0 b;
    public final boolean c;
    public final grf d;
    public byte e;
    public ka4 f;
    public wd0 g;
    public long h;
    public oj2[] i;
    public long j;
    public oj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public vd0(int i, grf grfVar) {
        this.d = grfVar;
        this.c = (i & 1) == 0;
        this.a = new r48(12);
        this.b = new ud0();
        this.f = new rif((byte) 22);
        this.i = new oj2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        boolean z;
        oj2 oj2Var;
        int i;
        long j;
        int i2;
        int i3;
        oj2 oj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((hd3) ja4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                z21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                oj2 oj2Var3 = null;
                ud0 ud0Var = this.b;
                int i6 = 2;
                r48 r48Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(ja4Var)) {
                            throw u48.a("AVI Header List not found", null);
                        }
                        ((hd3) ja4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((hd3) ja4Var).c(r48Var.a, 0, 12, false);
                        r48Var.N(0);
                        ud0Var.a = r48Var.o();
                        ud0Var.b = r48Var.o();
                        ud0Var.c = 0;
                        if (ud0Var.a != 1414744396) {
                            throw u48.a("LIST expected, found: " + ud0Var.a, null);
                        }
                        int o = r48Var.o();
                        ud0Var.c = o;
                        if (o == 1819436136) {
                            this.l = ud0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw u48.a("hdrl expected, found: " + ud0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        r48 r48Var2 = new r48(i7);
                        ((hd3) ja4Var).c(r48Var2.a, 0, i7, false);
                        tb6 b2 = tb6.b(1819436136, r48Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw u48.a("Unexpected header list type " + i8, null);
                        }
                        wd0 wd0Var = (wd0) b2.a(wd0.class);
                        if (wd0Var == null) {
                            throw u48.a("AviHeader not found", null);
                        }
                        this.g = wd0Var;
                        this.h = wd0Var.c * wd0Var.a;
                        ArrayList arrayList = new ArrayList();
                        ws5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            sd0 sd0Var = (sd0) listIterator.next();
                            if (sd0Var.getType() == 1819440243) {
                                tb6 tb6Var = (tb6) sd0Var;
                                int i10 = i9 + 1;
                                xd0 xd0Var = (xd0) tb6Var.a(xd0.class);
                                jkb jkbVar = (jkb) tb6Var.a(jkb.class);
                                if (xd0Var == null) {
                                    vnd.f("AviExtractor", "Missing Stream Header");
                                } else if (jkbVar == null) {
                                    vnd.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = xd0Var.c;
                                    String str = dkc.a;
                                    long b0 = dkc.b0(xd0Var.d, xd0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    or4 or4Var = jkbVar.a;
                                    nr4 a = or4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = xd0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    lkb lkbVar = (lkb) tb6Var.a(lkb.class);
                                    if (lkbVar != null) {
                                        a.b = lkbVar.a;
                                    }
                                    int h = al7.h(or4Var.t);
                                    if (h == 1 || h == i6) {
                                        p9c a0 = this.f.a0(i9, h);
                                        or4 or4Var2 = new or4(a);
                                        a0.g(or4Var2);
                                        a0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        oj2Var = new oj2(i9, xd0Var, a0, al7.a(or4Var2.t, or4Var2.l));
                                        if (oj2Var != null) {
                                            arrayList.add(oj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                oj2Var = null;
                                if (oj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (oj2[]) arrayList.toArray(new oj2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((hd3) ja4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((hd3) ja4Var).d(r48Var.a, 0, 12, false);
                        hd3 hd3Var = (hd3) ja4Var;
                        hd3Var.f = 0;
                        r48Var.N(0);
                        ud0Var.a = r48Var.o();
                        ud0Var.b = r48Var.o();
                        ud0Var.c = 0;
                        int o2 = r48Var.o();
                        int i13 = ud0Var.a;
                        if (i13 == 1179011410) {
                            hd3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = hd3Var.d + ud0Var.b + 8;
                            return 0;
                        }
                        long j6 = hd3Var.d;
                        this.m = j6;
                        this.n = j6 + ud0Var.b + 8;
                        if (!this.p) {
                            wd0 wd0Var2 = this.g;
                            wd0Var2.getClass();
                            if ((wd0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.l0(new td0(this.h));
                            this.p = true;
                        }
                        this.j = hd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((hd3) ja4Var).c(r48Var.a, 0, 8, false);
                        r48Var.N(0);
                        int o3 = r48Var.o();
                        int o4 = r48Var.o();
                        if (o3 != 829973609) {
                            this.j = ((hd3) ja4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        r48 r48Var3 = new r48(this.o);
                        ((hd3) ja4Var).c(r48Var3.a, 0, this.o, false);
                        if (r48Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = r48Var3.b;
                            r48Var3.O(8);
                            long o5 = r48Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            r48Var3.N(i14);
                        }
                        while (r48Var3.a() >= 16) {
                            int o6 = r48Var3.o();
                            int o7 = r48Var3.o();
                            long o8 = r48Var3.o() + j;
                            r48Var3.O(i5);
                            oj2[] oj2VarArr = this.i;
                            int length = oj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    oj2Var2 = oj2VarArr[i3];
                                    i3 = (oj2Var2.c == o6 || oj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    oj2Var2 = null;
                                }
                            }
                            if (oj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (oj2Var2.m == -1) {
                                    oj2Var2.m = o8;
                                }
                                if (z2 || oj2Var2.f) {
                                    int i15 = oj2Var2.l;
                                    int[] iArr = oj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = oj2Var2.n;
                                        oj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = oj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        oj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = oj2Var2.n;
                                    int i16 = oj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = oj2Var2.k;
                                    oj2Var2.l = i16 + 1;
                                }
                                oj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (oj2 oj2Var4 : this.i) {
                            oj2Var4.n = Arrays.copyOf(oj2Var4.n, oj2Var4.l);
                            oj2Var4.o = Arrays.copyOf(oj2Var4.o, oj2Var4.l);
                            if (oj2Var4.f && oj2Var4.a.f != 0 && (i2 = oj2Var4.l) > 0) {
                                oj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        ka4 ka4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            ka4Var.l0(new td0(j8));
                        } else {
                            ka4Var.l0(new td0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((hd3) ja4Var).d >= this.n) {
                            return -1;
                        }
                        oj2 oj2Var5 = this.k;
                        if (oj2Var5 != null) {
                            p9c p9cVar = oj2Var5.b;
                            int i17 = oj2Var5.i;
                            int f = i17 - p9cVar.f(ja4Var, i17, false);
                            oj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (oj2Var5.h > 0) {
                                    int i18 = oj2Var5.j;
                                    p9cVar.a((oj2Var5.e * i18) / oj2Var5.g, (oj2Var5.f || Arrays.binarySearch(oj2Var5.o, i18) >= 0) ? 1 : 0, oj2Var5.h, 0, null);
                                }
                                oj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        hd3 hd3Var2 = (hd3) ja4Var;
                        if ((hd3Var2.d & 1) == 1) {
                            hd3Var2.l(1, false);
                        }
                        hd3Var2.d(r48Var.a, 0, 12, false);
                        r48Var.N(0);
                        int o9 = r48Var.o();
                        if (o9 == 1414744396) {
                            r48Var.N(8);
                            hd3Var2.l(r48Var.o() == 1769369453 ? 12 : 8, false);
                            hd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = r48Var.o();
                        if (o9 == 1263424842) {
                            this.j = hd3Var2.d + o10 + 8;
                            return 0;
                        }
                        hd3Var2.l(8, false);
                        hd3Var2.f = 0;
                        for (oj2 oj2Var6 : this.i) {
                            if (oj2Var6.c == o9 || oj2Var6.d == o9) {
                                oj2Var3 = oj2Var6;
                                if (oj2Var3 != null) {
                                    this.j = hd3Var2.d + o10;
                                    return 0;
                                }
                                oj2Var3.h = o10;
                                oj2Var3.i = o10;
                                this.k = oj2Var3;
                                return 0;
                            }
                        }
                        if (oj2Var3 != null) {
                        }
                        break;
                    default:
                        ka5.h();
                        return 0;
                }
            } else {
                ((hd3) ja4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        r48 r48Var = this.a;
        ((hd3) ja4Var).d(r48Var.a, 0, 12, false);
        r48Var.N(0);
        if (r48Var.o() == 1179011410) {
            r48Var.O(4);
            if (r48Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (oj2 oj2Var : this.i) {
            if (oj2Var.l == 0) {
                oj2Var.j = 0;
            } else {
                oj2Var.j = oj2Var.o[dkc.f(oj2Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ka4Var = new dl4(ka4Var, this.d);
        }
        this.f = ka4Var;
        this.j = -1L;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
