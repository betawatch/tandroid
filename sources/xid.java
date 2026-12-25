// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xid implements rf4 {
    public tf4 a;
    public llc b;
    public byte c;
    public long d;
    public vid e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = swc.a;
        byte b = this.c;
        if (b == 0) {
            tjf.q(((vg3) sf4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((vg3) sf4Var).i(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            vg3 vg3Var = (vg3) sf4Var;
            if (!b5e.a(vg3Var)) {
                throw be8.a("Unsupported or unrecognized wav file type.", null);
            }
            vg3Var.i((int) (vg3Var.m() - vg3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            yd8 yd8Var = new yd8(8);
            yid a = yid.a((vg3) sf4Var, yd8Var);
            if (a.a != 1685272116) {
                ((vg3) sf4Var).f = 0;
            } else {
                vg3 vg3Var2 = (vg3) sf4Var;
                vg3Var2.a(8, false);
                yd8Var.N(0);
                vg3Var2.h(yd8Var.a, 0, 8, false);
                j = yd8Var.p();
                vg3Var2.i(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    qac.e();
                    return 0;
                }
                tjf.q(this.g != -1);
                long j2 = this.g - ((vg3) sf4Var).d;
                vid vidVar = this.e;
                vidVar.getClass();
                return vidVar.a((vg3) sf4Var, j2) ? -1 : 0;
            }
            ((vg3) sf4Var).f = 0;
            vg3 vg3Var3 = (vg3) sf4Var;
            yid b2 = b5e.b(1684108385, vg3Var3, new yd8(8));
            vg3Var3.i(8, false);
            Pair create = Pair.create(Long.valueOf(vg3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = vg3Var3.c;
            if (j5 != -1 && j4 > j5) {
                b2e.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            vid vidVar2 = this.e;
            vidVar2.getClass();
            vidVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        yd8 yd8Var2 = new yd8(16);
        long j6 = b5e.b(1718449184, (vg3) sf4Var, yd8Var2).b;
        tjf.q(j6 >= 16);
        vg3 vg3Var4 = (vg3) sf4Var;
        vg3Var4.h(yd8Var2.a, 0, 16, false);
        yd8Var2.N(0);
        int t = yd8Var2.t();
        int t2 = yd8Var2.t();
        int s = yd8Var2.s();
        yd8Var2.s();
        int t3 = yd8Var2.t();
        int t4 = yd8Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            vg3Var4.h(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                yd8 yd8Var3 = new yd8(bArr);
                yd8Var3.t();
                int t5 = yd8Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw be8.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = yd8Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw be8.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = yd8Var3.t();
                byte[] bArr2 = new byte[14];
                yd8Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, b5e.a) && !Arrays.equals(bArr2, b5e.b)) {
                    throw be8.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                vg3Var4.i((int) (vg3Var4.m() - vg3Var4.d), false);
                qq2 qq2Var = new qq2();
                qq2Var.a = t2;
                qq2Var.b = s;
                qq2Var.c = t3;
                qq2Var.d = t4;
                qq2Var.e = bArr;
                qq2Var.f = i;
                if (i2 != 17) {
                    this.e = new uid(this.a, this.b, qq2Var);
                } else if (i2 == 6) {
                    this.e = new wid(this.a, this.b, qq2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new wid(this.a, this.b, qq2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = swc.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw be8.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new wid(this.a, this.b, qq2Var, "audio/raw", i3);
                        }
                    }
                    H = swc.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = swc.b;
        }
        i = 0;
        i2 = t;
        vg3Var4.i((int) (vg3Var4.m() - vg3Var4.d), false);
        qq2 qq2Var2 = new qq2();
        qq2Var2.a = t2;
        qq2Var2.b = s;
        qq2Var2.c = t3;
        qq2Var2.d = t4;
        qq2Var2.e = bArr;
        qq2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        return b5e.a((vg3) sf4Var);
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        vid vidVar = this.e;
        if (vidVar != null) {
            vidVar.b(j2);
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.a = tf4Var;
        this.b = tf4Var.m1(0, 1);
        tf4Var.Z();
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
