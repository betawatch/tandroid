// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zle extends sde implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public eme[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // sde
    public final void a(ucd ucdVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            ucdVar.r(1, 0);
            ucdVar.t(j);
        }
        eme[] emeVarArr = this.d;
        if (emeVarArr != null && emeVarArr.length > 0) {
            int i = 0;
            while (true) {
                eme[] emeVarArr2 = this.d;
                if (i >= emeVarArr2.length) {
                    break;
                }
                eme emeVar = emeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = uqd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            ucdVar.g(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            ucdVar.g(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            ucdVar.f(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            ucdVar.r(11, 0);
            if (i2 >= 0) {
                ucdVar.n(i2);
            } else {
                ucdVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            ucdVar.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            ucdVar.f(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            ucdVar.r(15, 0);
            ucdVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            ucdVar.r(17, 0);
            ucdVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            ucdVar.g(18, this.w);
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
                ucdVar.r(20, 0);
                if (i4 >= 0) {
                    ucdVar.n(i4);
                } else {
                    ucdVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            ucdVar.f(24, str);
        }
        boolean z = this.E;
        if (z) {
            ucdVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) ucdVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new gl2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            zle zleVar = (zle) d();
            eme[] emeVarArr = this.d;
            if (emeVarArr != null && emeVarArr.length > 0) {
                zleVar.d = new eme[emeVarArr.length];
                int i = 0;
                while (true) {
                    eme[] emeVarArr2 = this.d;
                    if (i >= emeVarArr2.length) {
                        break;
                    }
                    eme emeVar = emeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                zleVar.y = (int[]) iArr.clone();
            }
            return zleVar;
        } catch (CloneNotSupportedException e) {
            j17.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zle)) {
            return false;
        }
        zle zleVar = (zle) obj;
        if (this.a != zleVar.a || this.b != zleVar.b || this.c != zleVar.c) {
            return false;
        }
        eme[] emeVarArr = this.d;
        eme[] emeVarArr2 = zleVar.d;
        Object obj2 = qee.a;
        int length = emeVarArr == null ? 0 : emeVarArr.length;
        int length2 = emeVarArr2 == null ? 0 : emeVarArr2.length;
        int i = 0;
        while (i < length) {
            eme emeVar = emeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            eme emeVar2 = emeVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            eme emeVar3 = emeVarArr[i];
            eme emeVar4 = emeVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, zleVar.e) || !Arrays.equals(this.f, zleVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = zleVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = zleVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = zleVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != zleVar.s || !Arrays.equals(this.w, zleVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = zleVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = zleVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == zleVar.E;
    }

    public final int hashCode() {
        int hashCode = (zle.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        eme[] emeVarArr = this.d;
        Object obj = qee.a;
        int i3 = 0;
        int length = emeVarArr == null ? 0 : emeVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            eme emeVar = emeVarArr[i4];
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
        return (((hashCode7 + i3) * 29791) + (this.E ? 1231 : 1237)) * 31;
    }
}
