// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class y3f extends sve implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public d4f[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // sve
    public final void a(kkd kkdVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            kkdVar.o(1, 0);
            kkdVar.r(j);
        }
        d4f[] d4fVarArr = this.d;
        if (d4fVarArr != null && d4fVarArr.length > 0) {
            int i = 0;
            while (true) {
                d4f[] d4fVarArr2 = this.d;
                if (i >= d4fVarArr2.length) {
                    break;
                }
                d4f d4fVar = d4fVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = obe.b;
        if (!Arrays.equals(bArr, bArr2)) {
            kkdVar.i(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            kkdVar.i(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            kkdVar.g(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            kkdVar.o(11, 0);
            if (i2 >= 0) {
                kkdVar.m(i2);
            } else {
                kkdVar.r(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            kkdVar.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            kkdVar.g(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            kkdVar.o(15, 0);
            kkdVar.r((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            kkdVar.o(17, 0);
            kkdVar.r(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            kkdVar.i(18, this.w);
        }
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.y;
                if (i3 >= iArr2.length) {
                    break;
                }
                int i4 = iArr2[i3];
                kkdVar.o(20, 0);
                if (i4 >= 0) {
                    kkdVar.m(i4);
                } else {
                    kkdVar.r(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            kkdVar.g(24, str);
        }
        boolean z = this.H;
        if (z) {
            kkdVar.o(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) kkdVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new lp2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            y3f y3fVar = (y3f) d();
            d4f[] d4fVarArr = this.d;
            if (d4fVarArr != null && d4fVarArr.length > 0) {
                y3fVar.d = new d4f[d4fVarArr.length];
                int i = 0;
                while (true) {
                    d4f[] d4fVarArr2 = this.d;
                    if (i >= d4fVarArr2.length) {
                        break;
                    }
                    d4f d4fVar = d4fVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                y3fVar.y = (int[]) iArr.clone();
            }
            return y3fVar;
        } catch (CloneNotSupportedException e) {
            rs7.h(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y3f)) {
            return false;
        }
        y3f y3fVar = (y3f) obj;
        if (this.a != y3fVar.a || this.b != y3fVar.b || this.c != y3fVar.c) {
            return false;
        }
        d4f[] d4fVarArr = this.d;
        d4f[] d4fVarArr2 = y3fVar.d;
        Object obj2 = qwe.a;
        int length = d4fVarArr == null ? 0 : d4fVarArr.length;
        int length2 = d4fVarArr2 == null ? 0 : d4fVarArr2.length;
        int i = 0;
        while (i < length) {
            d4f d4fVar = d4fVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            d4f d4fVar2 = d4fVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            d4f d4fVar3 = d4fVarArr[i];
            d4f d4fVar4 = d4fVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, y3fVar.e) || !Arrays.equals(this.f, y3fVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = y3fVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = y3fVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = y3fVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != y3fVar.s || !Arrays.equals(this.w, y3fVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = y3fVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = y3fVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == y3fVar.H;
    }

    public final int hashCode() {
        int hashCode = (y3f.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        d4f[] d4fVarArr = this.d;
        Object obj = qwe.a;
        int i3 = 0;
        int length = d4fVarArr == null ? 0 : d4fVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            d4f d4fVar = d4fVarArr[i4];
        }
        int hashCode2 = (Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + (i2 * 961)) * 961)) * 31;
        String str = this.h;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.r;
        int hashCode5 = str3 == null ? 0 : str3.hashCode();
        long j3 = this.s;
        int hashCode6 = (Arrays.hashCode(this.w) + ((((hashCode4 + hashCode5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 961)) * 31;
        String str4 = this.x;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 961;
        int[] iArr = this.y;
        if (iArr != null && iArr.length != 0) {
            i3 = Arrays.hashCode(iArr);
        }
        return (((hashCode7 + i3) * 29791) + (this.H ? 1231 : 1237)) * 31;
    }
}
