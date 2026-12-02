// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w2d implements fa4 {
    public ha4 a;
    public v7c b;
    public byte c;
    public long d;
    public u2d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = hic.a;
        byte b = this.c;
        if (b == 0) {
            w2f.p(((bd3) ga4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((bd3) ga4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            bd3 bd3Var = (bd3) ga4Var;
            if (!bpd.a(bd3Var)) {
                throw g38.a("Unsupported or unrecognized wav file type.", null);
            }
            bd3Var.l((int) (bd3Var.e() - bd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            d38 d38Var = new d38(8);
            x2d a = x2d.a((bd3) ga4Var, d38Var);
            if (a.a != 1685272116) {
                ((bd3) ga4Var).f = 0;
            } else {
                bd3 bd3Var2 = (bd3) ga4Var;
                bd3Var2.a(8, false);
                d38Var.N(0);
                bd3Var2.d(d38Var.a, 0, 8, false);
                j = d38Var.p();
                bd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    knb.c();
                    return 0;
                }
                w2f.p(this.g != -1);
                long j2 = this.g - ((bd3) ga4Var).d;
                u2d u2dVar = this.e;
                u2dVar.getClass();
                return u2dVar.a((bd3) ga4Var, j2) ? -1 : 0;
            }
            ((bd3) ga4Var).f = 0;
            bd3 bd3Var3 = (bd3) ga4Var;
            x2d b2 = bpd.b(1684108385, bd3Var3, new d38(8));
            bd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(bd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = bd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                bmd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            u2d u2dVar2 = this.e;
            u2dVar2.getClass();
            u2dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        d38 d38Var2 = new d38(16);
        long j6 = bpd.b(1718449184, (bd3) ga4Var, d38Var2).b;
        w2f.p(j6 >= 16);
        bd3 bd3Var4 = (bd3) ga4Var;
        bd3Var4.d(d38Var2.a, 0, 16, false);
        d38Var2.N(0);
        int t = d38Var2.t();
        int t2 = d38Var2.t();
        int s = d38Var2.s();
        d38Var2.s();
        int t3 = d38Var2.t();
        int t4 = d38Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            bd3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                d38 d38Var3 = new d38(bArr);
                d38Var3.t();
                int t5 = d38Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw g38.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = d38Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw g38.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = d38Var3.t();
                byte[] bArr3 = new byte[14];
                d38Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, bpd.a) && !Arrays.equals(bArr3, bpd.b)) {
                    throw g38.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
                st9 st9Var = new st9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new t2d(this.a, this.b, st9Var);
                } else if (i == 6) {
                    this.e = new v2d(this.a, this.b, st9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new v2d(this.a, this.b, st9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = hic.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw g38.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new v2d(this.a, this.b, st9Var, "audio/raw", i3);
                        }
                    }
                    F = hic.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = hic.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        bd3Var4.l((int) (bd3Var4.e() - bd3Var4.d), false);
        st9 st9Var2 = new st9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        return bpd.a((bd3) ga4Var);
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        u2d u2dVar = this.e;
        if (u2dVar != null) {
            u2dVar.b(j2);
        }
    }

    @Override // fa4
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.a = ha4Var;
        this.b = ha4Var.e0(0, 1);
        ha4Var.B();
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
