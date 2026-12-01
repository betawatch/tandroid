// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w1d implements l94 {
    public n94 a;
    public a7c b;
    public byte c;
    public long d;
    public u1d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = jhc.a;
        byte b = this.c;
        if (b == 0) {
            x1f.p(((ic3) m94Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((ic3) m94Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            ic3 ic3Var = (ic3) m94Var;
            if (!aod.a(ic3Var)) {
                throw p28.a("Unsupported or unrecognized wav file type.", null);
            }
            ic3Var.l((int) (ic3Var.e() - ic3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            m28 m28Var = new m28(8);
            x1d a = x1d.a((ic3) m94Var, m28Var);
            if (a.a != 1685272116) {
                ((ic3) m94Var).f = 0;
            } else {
                ic3 ic3Var2 = (ic3) m94Var;
                ic3Var2.a(8, false);
                m28Var.N(0);
                ic3Var2.d(m28Var.a, 0, 8, false);
                j = m28Var.p();
                ic3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    qmb.c();
                    return 0;
                }
                x1f.p(this.g != -1);
                long j2 = this.g - ((ic3) m94Var).d;
                u1d u1dVar = this.e;
                u1dVar.getClass();
                return u1dVar.a((ic3) m94Var, j2) ? -1 : 0;
            }
            ((ic3) m94Var).f = 0;
            ic3 ic3Var3 = (ic3) m94Var;
            x1d b2 = aod.b(1684108385, ic3Var3, new m28(8));
            ic3Var3.l(8, false);
            Pair create = Pair.create(Long.valueOf(ic3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = ic3Var3.c;
            if (j5 != -1 && j4 > j5) {
                ald.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            u1d u1dVar2 = this.e;
            u1dVar2.getClass();
            u1dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        m28 m28Var2 = new m28(16);
        long j6 = aod.b(1718449184, (ic3) m94Var, m28Var2).b;
        x1f.p(j6 >= 16);
        ic3 ic3Var4 = (ic3) m94Var;
        ic3Var4.d(m28Var2.a, 0, 16, false);
        m28Var2.N(0);
        int t = m28Var2.t();
        int t2 = m28Var2.t();
        int s = m28Var2.s();
        m28Var2.s();
        int t3 = m28Var2.t();
        int t4 = m28Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ic3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                m28 m28Var3 = new m28(bArr);
                m28Var3.t();
                int t5 = m28Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw p28.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = m28Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw p28.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = m28Var3.t();
                byte[] bArr3 = new byte[14];
                m28Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, aod.a) && !Arrays.equals(bArr3, aod.b)) {
                    throw p28.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                ic3Var4.l((int) (ic3Var4.e() - ic3Var4.d), false);
                bt9 bt9Var = new bt9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new t1d(this.a, this.b, bt9Var);
                } else if (i == 6) {
                    this.e = new v1d(this.a, this.b, bt9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new v1d(this.a, this.b, bt9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = jhc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw p28.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new v1d(this.a, this.b, bt9Var, "audio/raw", i3);
                        }
                    }
                    F = jhc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = jhc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        ic3Var4.l((int) (ic3Var4.e() - ic3Var4.d), false);
        bt9 bt9Var2 = new bt9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        return aod.a((ic3) m94Var);
    }

    @Override // l94
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        u1d u1dVar = this.e;
        if (u1dVar != null) {
            u1dVar.b(j2);
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.a = n94Var;
        this.b = n94Var.c0(0, 1);
        n94Var.B();
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
