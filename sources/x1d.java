// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class x1d implements k94 {
    public m94 a;
    public c7c b;
    public byte c;
    public long d;
    public v1d e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0240  */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = mhc.a;
        byte b = this.c;
        if (b == 0) {
            y1f.p(((ic3) l94Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((ic3) l94Var).l(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            ic3 ic3Var = (ic3) l94Var;
            if (!bod.a(ic3Var)) {
                throw q28.a("Unsupported or unrecognized wav file type.", null);
            }
            ic3Var.l((int) (ic3Var.e() - ic3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            n28 n28Var = new n28(8);
            y1d a = y1d.a((ic3) l94Var, n28Var);
            if (a.a != 1685272116) {
                ((ic3) l94Var).f = 0;
            } else {
                ic3 ic3Var2 = (ic3) l94Var;
                ic3Var2.a(8, false);
                n28Var.N(0);
                ic3Var2.d(n28Var.a, 0, 8, false);
                j = n28Var.p();
                ic3Var2.l(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    rmb.c();
                    return 0;
                }
                y1f.p(this.g != -1);
                long j2 = this.g - ((ic3) l94Var).d;
                v1d v1dVar = this.e;
                v1dVar.getClass();
                return v1dVar.a((ic3) l94Var, j2) ? -1 : 0;
            }
            ((ic3) l94Var).f = 0;
            ic3 ic3Var3 = (ic3) l94Var;
            y1d b2 = bod.b(1684108385, ic3Var3, new n28(8));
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
                bld.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            v1d v1dVar2 = this.e;
            v1dVar2.getClass();
            v1dVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        n28 n28Var2 = new n28(16);
        long j6 = bod.b(1718449184, (ic3) l94Var, n28Var2).b;
        y1f.p(j6 >= 16);
        ic3 ic3Var4 = (ic3) l94Var;
        ic3Var4.d(n28Var2.a, 0, 16, false);
        n28Var2.N(0);
        int t = n28Var2.t();
        int t2 = n28Var2.t();
        int s = n28Var2.s();
        n28Var2.s();
        int t3 = n28Var2.t();
        int t4 = n28Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ic3Var4.d(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                n28 n28Var3 = new n28(bArr);
                n28Var3.t();
                int t5 = n28Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw q28.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = n28Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw q28.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = n28Var3.t();
                byte[] bArr3 = new byte[14];
                n28Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, bod.a) && !Arrays.equals(bArr3, bod.b)) {
                    throw q28.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                ic3Var4.l((int) (ic3Var4.e() - ic3Var4.d), false);
                ct9 ct9Var = new ct9(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new u1d(this.a, this.b, ct9Var);
                } else if (i == 6) {
                    this.e = new w1d(this.a, this.b, ct9Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new w1d(this.a, this.b, ct9Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = mhc.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw q28.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new w1d(this.a, this.b, ct9Var, "audio/raw", i3);
                        }
                    }
                    F = mhc.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = mhc.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        ic3Var4.l((int) (ic3Var4.e() - ic3Var4.d), false);
        ct9 ct9Var2 = new ct9(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        return bod.a((ic3) l94Var);
    }

    @Override // k94
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        v1d v1dVar = this.e;
        if (v1dVar != null) {
            v1dVar.b(j2);
        }
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.a = m94Var;
        this.b = m94Var.c0(0, 1);
        m94Var.B();
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
