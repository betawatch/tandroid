// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vx7 implements ia4 {
    public ka4 a;
    public mkb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            hd3 hd3Var = (hd3) ja4Var;
            if (!g(hd3Var)) {
                throw u48.a("Failed to determine bitstream type", null);
            }
            hd3Var.f = 0;
        }
        if (!this.c) {
            p9c a0 = this.a.a0(0, 1);
            this.a.B();
            mkb mkbVar = this.b;
            mkbVar.c = this.a;
            mkbVar.b = a0;
            mkbVar.d(true);
            this.c = true;
        }
        mkb mkbVar2 = this.b;
        xx7 xx7Var = mkbVar2.a;
        r48 r48Var = xx7Var.b;
        mkbVar2.b.getClass();
        String str = dkc.a;
        byte b2 = mkbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((hd3) ja4Var).l((int) mkbVar2.f, false);
                mkbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                fpb.b();
                return 0;
            }
            hd3 hd3Var2 = (hd3) ja4Var;
            long o = mkbVar2.d.o(hd3Var2);
            if (o >= 0) {
                z21Var.a = o;
                return 1;
            }
            if (o < -1) {
                mkbVar2.a(-(o + 2));
            }
            if (!mkbVar2.l) {
                c6a C = mkbVar2.d.C();
                C.getClass();
                mkbVar2.c.l0(C);
                mkbVar2.b.d(C.h());
                mkbVar2.l = true;
            }
            if (mkbVar2.k <= 0 && !xx7Var.b(hd3Var2)) {
                mkbVar2.h = (byte) 3;
                return -1;
            }
            mkbVar2.k = 0L;
            long b3 = mkbVar2.b(r48Var);
            if (b3 >= 0) {
                long j = mkbVar2.g;
                if (j + b3 >= mkbVar2.e) {
                    mkbVar2.b.e(r48Var.c, r48Var);
                    mkbVar2.b.a((j * 1000000) / mkbVar2.i, 1, r48Var.c, 0, null);
                    mkbVar2.e = -1L;
                }
            }
            mkbVar2.g += b3;
            return 0;
        }
        while (true) {
            hd3 hd3Var3 = (hd3) ja4Var;
            if (!xx7Var.b(hd3Var3)) {
                mkbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = hd3Var3.d;
            long j3 = mkbVar2.f;
            mkbVar2.k = j2 - j3;
            if (mkbVar2.c(r48Var, j3, mkbVar2.j)) {
                mkbVar2.f = ((hd3) ja4Var).d;
            } else {
                or4 or4Var = (or4) mkbVar2.j.b;
                mkbVar2.i = or4Var.P;
                if (!mkbVar2.m) {
                    mkbVar2.b.g(or4Var);
                    mkbVar2.m = true;
                }
                xz0 xz0Var = (xz0) mkbVar2.j.c;
                if (xz0Var != null) {
                    mkbVar2.d = xz0Var;
                } else {
                    long j4 = ((hd3) ja4Var).c;
                    if (j4 != -1) {
                        yx7 yx7Var = xx7Var.a;
                        boolean z = (yx7Var.a & 4) != 0;
                        long j5 = mkbVar2.f;
                        long j6 = yx7Var.d + yx7Var.e;
                        long j7 = yx7Var.b;
                        b = 2;
                        mkbVar2.d = new qe3(mkbVar2, j5, j4, j6, j7, z);
                        mkbVar2.h = b;
                        bArr = r48Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        r48Var.L(r48Var.c, Arrays.copyOf(bArr, Math.max(65025, r48Var.c)));
                        return 0;
                    }
                    mkbVar2.d = new rif((byte) 26);
                }
                b = 2;
                mkbVar2.h = b;
                bArr = r48Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        try {
            return g((hd3) ja4Var);
        } catch (u48 unused) {
            return false;
        }
    }

    @Override // ia4
    public final void d(long j, long j2) {
        mkb mkbVar = this.b;
        if (mkbVar != null) {
            xx7 xx7Var = mkbVar.a;
            yx7 yx7Var = xx7Var.a;
            yx7Var.a = (short) 0;
            yx7Var.b = 0L;
            yx7Var.c = (short) 0;
            yx7Var.d = 0;
            yx7Var.e = 0;
            xx7Var.b.K(0);
            xx7Var.c = -1;
            xx7Var.e = false;
            if (j == 0) {
                mkbVar.d(!mkbVar.l);
                return;
            }
            if (mkbVar.h != 0) {
                long j3 = (mkbVar.i * j2) / 1000000;
                mkbVar.e = j3;
                zx7 zx7Var = mkbVar.d;
                String str = dkc.a;
                zx7Var.o0(j3);
                mkbVar.h = (byte) 2;
            }
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.a = ka4Var;
    }

    public final boolean g(hd3 hd3Var) {
        boolean z;
        yx7 yx7Var = new yx7();
        if (yx7Var.a(hd3Var, true) && (yx7Var.a & 2) == 2) {
            int min = Math.min(yx7Var.e, 8);
            r48 r48Var = new r48(min);
            hd3Var.d(r48Var.a, 0, min, false);
            r48Var.N(0);
            if (r48Var.a() >= 5 && r48Var.A() == 127 && r48Var.C() == 1179402563) {
                this.b = new jn4();
                return true;
            }
            r48Var.N(0);
            try {
                z = nbf.c(1, r48Var, true);
            } catch (u48 unused) {
                z = false;
            }
            if (z) {
                this.b = new kwc();
            } else {
                r48Var.N(0);
                if (p08.e(r48Var, p08.o)) {
                    this.b = new p08();
                }
            }
            return true;
        }
        return false;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
