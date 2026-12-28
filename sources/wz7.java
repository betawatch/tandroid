// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wz7 implements wb4 {
    public yb4 a;
    public zkb b;
    public boolean c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            sd3 sd3Var = (sd3) xb4Var;
            if (!g(sd3Var)) {
                throw c78.a("Failed to determine bitstream type", null);
            }
            sd3Var.f = 0;
        }
        if (!this.c) {
            axe X0 = this.a.X0(0, 1);
            this.a.n0();
            zkb zkbVar = this.b;
            zkbVar.c = this.a;
            zkbVar.b = X0;
            zkbVar.d(true);
            this.c = true;
        }
        zkb zkbVar2 = this.b;
        yz7 yz7Var = zkbVar2.a;
        z68 z68Var = yz7Var.b;
        zkbVar2.b.getClass();
        String str = t7f.a;
        byte b2 = zkbVar2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ((sd3) xb4Var).h((int) zkbVar2.f, false);
                zkbVar2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                vce.a();
                return 0;
            }
            sd3 sd3Var2 = (sd3) xb4Var;
            long i = zkbVar2.d.i(sd3Var2);
            if (i >= 0) {
                o31Var.a = i;
                return 1;
            }
            if (i < -1) {
                zkbVar2.a(-(i + 2));
            }
            if (!zkbVar2.l) {
                f7a U = zkbVar2.d.U();
                U.getClass();
                zkbVar2.c.Z0(U);
                zkbVar2.b.d(U.h());
                zkbVar2.l = true;
            }
            if (zkbVar2.k <= 0 && !yz7Var.b(sd3Var2)) {
                zkbVar2.h = (byte) 3;
                return -1;
            }
            zkbVar2.k = 0L;
            long b3 = zkbVar2.b(z68Var);
            if (b3 >= 0) {
                long j = zkbVar2.g;
                if (j + b3 >= zkbVar2.e) {
                    zkbVar2.b.e(z68Var.c, z68Var);
                    zkbVar2.b.a((j * 1000000) / zkbVar2.i, 1, z68Var.c, 0, null);
                    zkbVar2.e = -1L;
                }
            }
            zkbVar2.g += b3;
            return 0;
        }
        while (true) {
            sd3 sd3Var3 = (sd3) xb4Var;
            if (!yz7Var.b(sd3Var3)) {
                zkbVar2.h = (byte) 3;
                return -1;
            }
            long j2 = sd3Var3.d;
            long j3 = zkbVar2.f;
            zkbVar2.k = j2 - j3;
            if (zkbVar2.c(z68Var, j3, zkbVar2.j)) {
                zkbVar2.f = ((sd3) xb4Var).d;
            } else {
                dt4 dt4Var = (dt4) zkbVar2.j.b;
                zkbVar2.i = dt4Var.P;
                if (!zkbVar2.m) {
                    zkbVar2.b.g(dt4Var);
                    zkbVar2.m = true;
                }
                j01 j01Var = (j01) zkbVar2.j.c;
                if (j01Var != null) {
                    zkbVar2.d = j01Var;
                } else {
                    long j4 = ((sd3) xb4Var).c;
                    if (j4 != -1) {
                        zz7 zz7Var = yz7Var.a;
                        boolean z = (zz7Var.a & 4) != 0;
                        long j5 = zkbVar2.f;
                        long j6 = zz7Var.d + zz7Var.e;
                        long j7 = zz7Var.b;
                        b = 2;
                        zkbVar2.d = new ef3(zkbVar2, j5, j4, j6, j7, z);
                        zkbVar2.h = b;
                        bArr = z68Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        z68Var.L(z68Var.c, Arrays.copyOf(bArr, Math.max(65025, z68Var.c)));
                        return 0;
                    }
                    zkbVar2.d = new chi((byte) 27);
                }
                b = 2;
                zkbVar2.h = b;
                bArr = z68Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        try {
            return g((sd3) xb4Var);
        } catch (c78 unused) {
            return false;
        }
    }

    @Override // wb4
    public final void d(long j, long j2) {
        zkb zkbVar = this.b;
        if (zkbVar != null) {
            yz7 yz7Var = zkbVar.a;
            zz7 zz7Var = yz7Var.a;
            zz7Var.a = (short) 0;
            zz7Var.b = 0L;
            zz7Var.c = (short) 0;
            zz7Var.d = 0;
            zz7Var.e = 0;
            yz7Var.b.K(0);
            yz7Var.c = -1;
            yz7Var.e = false;
            if (j == 0) {
                zkbVar.d(!zkbVar.l);
                return;
            }
            if (zkbVar.h != 0) {
                long j3 = (zkbVar.i * j2) / 1000000;
                zkbVar.e = j3;
                a08 a08Var = zkbVar.d;
                String str = t7f.a;
                a08Var.L0(j3);
                zkbVar.h = (byte) 2;
            }
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.a = yb4Var;
    }

    public final boolean g(sd3 sd3Var) {
        boolean z;
        zz7 zz7Var = new zz7();
        if (zz7Var.a(sd3Var, true) && (zz7Var.a & 2) == 2) {
            int min = Math.min(zz7Var.e, 8);
            z68 z68Var = new z68(min);
            sd3Var.i(z68Var.a, 0, min, false);
            z68Var.N(0);
            if (z68Var.a() >= 5 && z68Var.A() == 127 && z68Var.C() == 1179402563) {
                this.b = new xo4();
                return true;
            }
            z68Var.N(0);
            try {
                z = j2i.c(1, z68Var, true);
            } catch (c78 unused) {
                z = false;
            }
            if (z) {
                this.b = new plf();
            } else {
                z68Var.N(0);
                if (x28.e(z68Var, x28.o)) {
                    this.b = new x28();
                }
            }
            return true;
        }
        return false;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
