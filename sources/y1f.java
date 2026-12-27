// default package

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y1f implements lf4 {
    public nf4 a;
    public m4e b;
    public byte c;
    public long d;
    public w1f e;
    public int f;
    public long g;

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0241  */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte[] bArr;
        int i;
        int i2;
        int H;
        int i3;
        this.b.getClass();
        String str = ufe.a;
        byte b = this.c;
        if (b == 0) {
            v2h.q(((og3) mf4Var).d == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ((og3) mf4Var).j(i4, false);
                this.c = (byte) 4;
                return 0;
            }
            og3 og3Var = (og3) mf4Var;
            if (!eof.a(og3Var)) {
                throw wd8.a("Unsupported or unrecognized wav file type.", null);
            }
            og3Var.j((int) (og3Var.h() - og3Var.d), false);
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            td8 td8Var = new td8(8);
            z1f a = z1f.a((og3) mf4Var, td8Var);
            if (a.a != 1685272116) {
                ((og3) mf4Var).f = 0;
            } else {
                og3 og3Var2 = (og3) mf4Var;
                og3Var2.a(8, false);
                td8Var.N(0);
                og3Var2.e(td8Var.a, 0, 8, false);
                j = td8Var.p();
                og3Var2.j(((int) a.b) + 8, false);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    ujd.a();
                    return 0;
                }
                v2h.q(this.g != -1);
                long j2 = this.g - ((og3) mf4Var).d;
                w1f w1fVar = this.e;
                w1fVar.getClass();
                return w1fVar.a((og3) mf4Var, j2) ? -1 : 0;
            }
            ((og3) mf4Var).f = 0;
            og3 og3Var3 = (og3) mf4Var;
            z1f b2 = eof.b(1684108385, og3Var3, new td8(8));
            og3Var3.j(8, false);
            Pair create = Pair.create(Long.valueOf(og3Var3.d), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j3 = this.d;
            if (j3 != -1 && longValue == 4294967295L) {
                longValue = j3;
            }
            long j4 = this.f + longValue;
            this.g = j4;
            long j5 = og3Var3.c;
            if (j5 != -1 && j4 > j5) {
                flf.g("WavExtractor", "Data exceeds input length: " + this.g + ", " + j5);
                this.g = j5;
            }
            w1f w1fVar2 = this.e;
            w1fVar2.getClass();
            w1fVar2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        td8 td8Var2 = new td8(16);
        long j6 = eof.b(1718449184, (og3) mf4Var, td8Var2).b;
        v2h.q(j6 >= 16);
        og3 og3Var4 = (og3) mf4Var;
        og3Var4.e(td8Var2.a, 0, 16, false);
        td8Var2.N(0);
        int t = td8Var2.t();
        int t2 = td8Var2.t();
        int s = td8Var2.s();
        td8Var2.s();
        int t3 = td8Var2.t();
        int t4 = td8Var2.t();
        int i5 = ((int) j6) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            og3Var4.e(bArr, 0, i5, false);
            if (t == 65534 && i5 == 24) {
                td8 td8Var3 = new td8(bArr);
                td8Var3.t();
                int t5 = td8Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw wd8.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                i = td8Var3.s();
                if ((i >> 18) != 0 || (i != 0 && Integer.bitCount(i) != t2)) {
                    throw wd8.d("Channel mask " + i + " is invalid or does not match channel count " + t2);
                }
                int t6 = td8Var3.t();
                byte[] bArr2 = new byte[14];
                td8Var3.k(0, 14, bArr2);
                if (!Arrays.equals(bArr2, eof.a) && !Arrays.equals(bArr2, eof.b)) {
                    throw wd8.d("invalid wav format extension guid");
                }
                t = t6;
                i2 = t;
                og3Var4.j((int) (og3Var4.h() - og3Var4.d), false);
                jq2 jq2Var = new jq2();
                jq2Var.a = t2;
                jq2Var.b = s;
                jq2Var.c = t3;
                jq2Var.d = t4;
                jq2Var.e = bArr;
                jq2Var.f = i;
                if (i2 != 17) {
                    this.e = new v1f(this.a, this.b, jq2Var);
                } else if (i2 == 6) {
                    this.e = new x1f(this.a, this.b, jq2Var, "audio/g711-alaw", -1);
                } else if (i2 == 7) {
                    this.e = new x1f(this.a, this.b, jq2Var, "audio/g711-mlaw", -1);
                } else {
                    if (i2 != 1) {
                        if (i2 == 3) {
                            H = ufe.E(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = H;
                            if (i3 == 0) {
                            }
                        } else if (i2 != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw wd8.d("Unsupported WAV format type: " + i2);
                            }
                            this.e = new x1f(this.a, this.b, jq2Var, "audio/raw", i3);
                        }
                    }
                    H = ufe.H(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = H;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = ufe.b;
        }
        i = 0;
        i2 = t;
        og3Var4.j((int) (og3Var4.h() - og3Var4.d), false);
        jq2 jq2Var2 = new jq2();
        jq2Var2.a = t2;
        jq2Var2.b = s;
        jq2Var2.c = t3;
        jq2Var2.d = t4;
        jq2Var2.e = bArr;
        jq2Var2.f = i;
        if (i2 != 17) {
        }
        this.c = (byte) 3;
        return 0;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        return eof.a((og3) mf4Var);
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        w1f w1fVar = this.e;
        if (w1fVar != null) {
            w1fVar.b(j2);
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.a = nf4Var;
        this.b = nf4Var.D0(0, 1);
        nf4Var.S();
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
