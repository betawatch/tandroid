// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ybe {
    public static final void b(ybe ybeVar, byte[] bArr, int i) {
        try {
            gh9 gh9Var = new gh9(i, bArr);
            ybeVar.a(gh9Var);
            ByteBuffer byteBuffer = (ByteBuffer) gh9Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            wtb.j("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(gh9 gh9Var);

    public final int c() {
        int[] iArr;
        hke hkeVar = (hke) this;
        String str = hkeVar.x;
        String str2 = hkeVar.r;
        String str3 = hkeVar.n;
        String str4 = hkeVar.h;
        byte[] bArr = hkeVar.e;
        long j = hkeVar.a;
        int i = 0;
        int p0 = j != 0 ? gh9.p0(j) + gh9.q0(1) : 0;
        mke[] mkeVarArr = hkeVar.d;
        if (mkeVarArr != null && mkeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                mke[] mkeVarArr2 = hkeVar.d;
                if (i2 >= mkeVarArr2.length) {
                    break;
                }
                mke mkeVar = mkeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = kmd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            p0 += gh9.r0(bArr.length) + bArr.length + gh9.q0(4);
        }
        if (!Arrays.equals(hkeVar.f, bArr2)) {
            byte[] bArr3 = hkeVar.f;
            p0 += gh9.r0(bArr3.length) + bArr3.length + gh9.q0(6);
        }
        if (str4 != null && !str4.equals("")) {
            p0 += gh9.l0(8, str4);
        }
        int i3 = hkeVar.c;
        if (i3 != 0) {
            p0 += (i3 >= 0 ? gh9.r0(i3) : 10) + gh9.q0(11);
        }
        if (str3 != null && !str3.equals("")) {
            p0 += gh9.l0(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            p0 += gh9.l0(14, str2);
        }
        long j2 = hkeVar.s;
        if (j2 != 180000) {
            p0 += gh9.p0((j2 << 1) ^ (j2 >> 63)) + gh9.q0(15);
        }
        long j3 = hkeVar.b;
        if (j3 != 0) {
            p0 += gh9.p0(j3) + gh9.q0(17);
        }
        if (!Arrays.equals(hkeVar.w, bArr2)) {
            byte[] bArr4 = hkeVar.w;
            p0 += gh9.r0(bArr4.length) + bArr4.length + gh9.q0(18);
        }
        int[] iArr2 = hkeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = hkeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? gh9.r0(i5) : 10;
                i++;
            }
            p0 = p0 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            p0 += gh9.l0(24, str);
        }
        return hkeVar.E ? gh9.q0(25) + 1 + p0 : p0;
    }

    public final ybe d() {
        ybe ybeVar = (ybe) super.clone();
        Object obj = wce.a;
        return ybeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            q9f.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            valueOf = String.valueOf(e.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        } catch (InvocationTargetException e2) {
            valueOf = String.valueOf(e2.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        }
    }
}
