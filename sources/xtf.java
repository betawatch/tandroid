// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xtf implements wb4 {
    public yb4 a;
    public axe b;
    public byte c;
    public long d;
    public vtf e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = t7f.a;
        byte b = this.c;
        if (b == 0) {
            evh.q(((sd3) xb4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((sd3) xb4Var).h(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            sd3 sd3Var = (sd3) xb4Var;
            if (!agg.a(sd3Var)) {
                throw c78.a("Unsupported or unrecognized wav file type.", null);
            }
            sd3Var.h((int) (sd3Var.l() - sd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            z68 z68Var = new z68(8);
            ytf a = ytf.a((sd3) xb4Var, z68Var);
            if (a.a != 1685272116) {
                ((sd3) xb4Var).f = 0;
            } else {
                sd3 sd3Var2 = (sd3) xb4Var;
                sd3Var2.a(8, false);
                z68Var.N(0);
                sd3Var2.i(z68Var.a, 0, 8, false);
                j = z68Var.p();
                sd3Var2.h(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    vce.a();
                    return 0;
                }
                evh.q(this.g != -1);
                long j2 = this.g - ((sd3) xb4Var).d;
                vtf vtfVar = this.e;
                vtfVar.getClass();
                return vtfVar.a((sd3) xb4Var, j2) ? -1 : 0;
            }
            ((sd3) xb4Var).f = 0;
            sd3 sd3Var3 = (sd3) xb4Var;
            ytf b2 = agg.b(1684108385, sd3Var3, new z68(8));
            sd3Var3.h(8, false);
            Pair create = Pair.create(Long.valueOf(sd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = sd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                cdg.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            vtf vtfVar2 = this.e;
            vtfVar2.getClass();
            vtfVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        z68 z68Var2 = new z68(16);
        long j6 = agg.b(1718449184, (sd3) xb4Var, z68Var2).b;
        evh.q(j6 >= 16);
        sd3 sd3Var4 = (sd3) xb4Var;
        sd3Var4.i(z68Var2.a, 0, 16, false);
        z68Var2.N(0);
        int t = z68Var2.t();
        int t2 = z68Var2.t();
        int s = z68Var2.s();
        z68Var2.s();
        int t3 = z68Var2.t();
        int t4 = z68Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            sd3Var4.i(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                z68 z68Var3 = new z68(bArr);
                z68Var3.t();
                int t5 = z68Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw c78.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = z68Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw c78.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = z68Var3.t();
                byte[] bArr2 = new byte[14];
                z68Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, agg.a) && !Arrays.equals(bArr2, agg.b)) {
                    throw c78.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                sd3Var4.h((int) (sd3Var4.l() - sd3Var4.d), false);
                vn2 vn2Var = new vn2();
                vn2Var.a = t2;
                vn2Var.b = s;
                vn2Var.c = t3;
                vn2Var.d = t4;
                vn2Var.e = bArr;
                vn2Var.f = i;
                if (i2 != 17) {
                    this.e = new utf(this.a, this.b, vn2Var);
                } else if (i2 == 6) {
                    this.e = new wtf(this.a, this.b, vn2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new wtf(this.a, this.b, vn2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = t7f.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw c78.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new wtf(this.a, this.b, vn2Var, "audio/raw", i3);
                        }
                    }
                    H = t7f.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = t7f.b;
        }
        i = 0;
        i2 = t;
        sd3Var4.h((int) (sd3Var4.l() - sd3Var4.d), false);
        vn2 vn2Var2 = new vn2();
        vn2Var2.a = t2;
        vn2Var2.b = s;
        vn2Var2.c = t3;
        vn2Var2.d = t4;
        vn2Var2.e = bArr;
        vn2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        return agg.a((sd3) xb4Var);
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        vtf vtfVar = this.e;
        if (vtfVar != null) {
            vtfVar.b(j2);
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
        this.b = yb4Var.X0(0, 1);
        yb4Var.n0();
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
