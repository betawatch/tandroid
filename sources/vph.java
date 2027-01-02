// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class vph extends qhh implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public aqh[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // qhh
    public final void a(z56 z56Var) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            z56Var.g(1, 0);
            z56Var.i(j);
        }
        aqh[] aqhVarArr = this.d;
        if (aqhVarArr != null && aqhVarArr.length > 0) {
            int i = 0;
            while (true) {
                aqh[] aqhVarArr2 = this.d;
                if (i >= aqhVarArr2.length) {
                    break;
                }
                aqh aqhVar = aqhVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = sxg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            z56Var.c(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            z56Var.c(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            z56Var.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            z56Var.g(11, 0);
            if (i2 >= 0) {
                z56Var.e(i2);
            } else {
                z56Var.i(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            z56Var.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            z56Var.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            z56Var.g(15, 0);
            z56Var.i((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            z56Var.g(17, 0);
            z56Var.i(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            z56Var.c(18, this.w);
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
                z56Var.g(20, 0);
                if (i4 >= 0) {
                    z56Var.e(i4);
                } else {
                    z56Var.i(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            z56Var.b(24, str);
        }
        boolean z = this.H;
        if (z) {
            z56Var.g(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = z56Var.a;
            if (!byteBuffer.hasRemaining()) {
                throw new ik2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            vph vphVar = (vph) d();
            aqh[] aqhVarArr = this.d;
            if (aqhVarArr != null && aqhVarArr.length > 0) {
                vphVar.d = new aqh[aqhVarArr.length];
                int i = 0;
                while (true) {
                    aqh[] aqhVarArr2 = this.d;
                    if (i >= aqhVarArr2.length) {
                        break;
                    }
                    aqh aqhVar = aqhVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                vphVar.y = (int[]) iArr.clone();
            }
            return vphVar;
        } catch (CloneNotSupportedException e) {
            ig7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vph)) {
            return false;
        }
        vph vphVar = (vph) obj;
        if (this.a != vphVar.a || this.b != vphVar.b || this.c != vphVar.c) {
            return false;
        }
        aqh[] aqhVarArr = this.d;
        aqh[] aqhVarArr2 = vphVar.d;
        Object obj2 = oih.a;
        int length = aqhVarArr == null ? 0 : aqhVarArr.length;
        int length2 = aqhVarArr2 == null ? 0 : aqhVarArr2.length;
        int i = 0;
        while (i < length) {
            aqh aqhVar = aqhVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            aqh aqhVar2 = aqhVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            aqh aqhVar3 = aqhVarArr[i];
            aqh aqhVar4 = aqhVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, vphVar.e) || !Arrays.equals(this.f, vphVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = vphVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = vphVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = vphVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != vphVar.s || !Arrays.equals(this.w, vphVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = vphVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = vphVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == vphVar.H;
    }

    public final int hashCode() {
        int hashCode = (vph.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        aqh[] aqhVarArr = this.d;
        Object obj = oih.a;
        int i3 = 0;
        int length = aqhVarArr == null ? 0 : aqhVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            aqh aqhVar = aqhVarArr[i4];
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
