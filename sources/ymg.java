// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ymg extends seg implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public dng[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // seg
    public final void a(nh6 nh6Var) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            nh6Var.g(1, 0);
            nh6Var.i(j);
        }
        dng[] dngVarArr = this.d;
        if (dngVarArr != null && dngVarArr.length > 0) {
            int i = 0;
            while (true) {
                dng[] dngVarArr2 = this.d;
                if (i >= dngVarArr2.length) {
                    break;
                }
                dng dngVar = dngVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = vuf.b;
        if (!Arrays.equals(bArr, bArr2)) {
            nh6Var.c(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            nh6Var.c(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            nh6Var.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            nh6Var.g(11, 0);
            if (i2 >= 0) {
                nh6Var.e(i2);
            } else {
                nh6Var.i(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            nh6Var.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            nh6Var.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            nh6Var.g(15, 0);
            nh6Var.i((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            nh6Var.g(17, 0);
            nh6Var.i(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            nh6Var.c(18, this.w);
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
                nh6Var.g(20, 0);
                if (i4 >= 0) {
                    nh6Var.e(i4);
                } else {
                    nh6Var.i(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            nh6Var.b(24, str);
        }
        boolean z = this.H;
        if (z) {
            nh6Var.g(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = nh6Var.a;
            if (!byteBuffer.hasRemaining()) {
                throw new ep2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            ymg ymgVar = (ymg) d();
            dng[] dngVarArr = this.d;
            if (dngVarArr != null && dngVarArr.length > 0) {
                ymgVar.d = new dng[dngVarArr.length];
                int i = 0;
                while (true) {
                    dng[] dngVarArr2 = this.d;
                    if (i >= dngVarArr2.length) {
                        break;
                    }
                    dng dngVar = dngVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                ymgVar.y = (int[]) iArr.clone();
            }
            return ymgVar;
        } catch (CloneNotSupportedException e) {
            ns7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ymg)) {
            return false;
        }
        ymg ymgVar = (ymg) obj;
        if (this.a != ymgVar.a || this.b != ymgVar.b || this.c != ymgVar.c) {
            return false;
        }
        dng[] dngVarArr = this.d;
        dng[] dngVarArr2 = ymgVar.d;
        Object obj2 = qfg.a;
        int length = dngVarArr == null ? 0 : dngVarArr.length;
        int length2 = dngVarArr2 == null ? 0 : dngVarArr2.length;
        int i = 0;
        while (i < length) {
            dng dngVar = dngVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            dng dngVar2 = dngVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            dng dngVar3 = dngVarArr[i];
            dng dngVar4 = dngVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, ymgVar.e) || !Arrays.equals(this.f, ymgVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = ymgVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = ymgVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = ymgVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != ymgVar.s || !Arrays.equals(this.w, ymgVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = ymgVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = ymgVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == ymgVar.H;
    }

    public final int hashCode() {
        int hashCode = (ymg.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        dng[] dngVarArr = this.d;
        Object obj = qfg.a;
        int i3 = 0;
        int length = dngVarArr == null ? 0 : dngVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            dng dngVar = dngVarArr[i4];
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
