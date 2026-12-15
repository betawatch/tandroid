// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w6d implements za4 {
    public bb4 a;
    public wbc b;
    public byte c;
    public long d;
    public u6d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = gmc.a;
        byte b = this.c;
        if (b == 0) {
            a7f.p(((yd3) ab4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((yd3) ab4Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            yd3 yd3Var = (yd3) ab4Var;
            if (!ysd.a(yd3Var)) {
                throw s68.a("Unsupported or unrecognized wav file type.", null);
            }
            yd3Var.l((int) (yd3Var.g() - yd3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            p68 p68Var = new p68(8);
            x6d a = x6d.a((yd3) ab4Var, p68Var);
            if (a.a != 1685272116) {
                ((yd3) ab4Var).f = 0;
            } else {
                yd3 yd3Var2 = (yd3) ab4Var;
                yd3Var2.a(8, false);
                p68Var.N(0);
                yd3Var2.f(p68Var.a, 0, 8, false);
                j = p68Var.p();
                yd3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    irb.a();
                    return 0;
                }
                a7f.p(this.g != -1);
                long j2 = this.g - ((yd3) ab4Var).d;
                u6d u6dVar = this.e;
                u6dVar.getClass();
                return u6dVar.a((yd3) ab4Var, j2) ? -1 : 0;
            }
            ((yd3) ab4Var).f = 0;
            yd3 yd3Var3 = (yd3) ab4Var;
            x6d b2 = ysd.b(1684108385, yd3Var3, new p68(8));
            yd3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(yd3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = yd3Var3.c;
            if (j5 != -1 && j4 > j5) {
                zpd.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            u6d u6dVar2 = this.e;
            u6dVar2.getClass();
            u6dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        p68 p68Var2 = new p68(16);
        long j6 = ysd.b(1718449184, (yd3) ab4Var, p68Var2).b;
        a7f.p(j6 >= 16);
        yd3 yd3Var4 = (yd3) ab4Var;
        yd3Var4.f(p68Var2.a, 0, 16, false);
        p68Var2.N(0);
        int t = p68Var2.t();
        int t2 = p68Var2.t();
        int s = p68Var2.s();
        p68Var2.s();
        int t3 = p68Var2.t();
        int t4 = p68Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            yd3Var4.f(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                p68 p68Var3 = new p68(bArr);
                p68Var3.t();
                int t5 = p68Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw s68.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = p68Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw s68.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = p68Var3.t();
                byte[] bArr3 = new byte[14];
                p68Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, ysd.a) && !Arrays.equals(bArr3, ysd.b)) {
                    throw s68.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
                bx9 bx9Var = new bx9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new t6d(this.a, this.b, bx9Var);
                } else if (i == 6) {
                    this.e = new v6d(this.a, this.b, bx9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new v6d(this.a, this.b, bx9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = gmc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw s68.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new v6d(this.a, this.b, bx9Var, "audio/raw", i3);
                        }
                    }
                    F = gmc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = gmc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        yd3Var4.l((int) (yd3Var4.g() - yd3Var4.d), false);
        bx9 bx9Var2 = new bx9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return ysd.a((yd3) ab4Var);
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        u6d u6dVar = this.e;
        if (u6dVar != null) {
            u6dVar.b(j2);
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
        this.b = bb4Var.m0(0, 1);
        bb4Var.C();
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
