// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class vof {
    public static int[] a;

    public static int a(ArrayList arrayList, re reVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) reVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            jgc jgcVar = (jgc) obj;
            jgc jgcVar2 = new jgc();
            jgcVar2.a = jgcVar.a;
            jgcVar2.b = jgcVar.b;
            jgcVar2.c = jgcVar.c;
            jgcVar2.d = new int[jgcVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = jgcVar.d;
                if (i2 < iArr.length) {
                    jgcVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(jgcVar2);
        }
        return reVar.b + size;
    }

    public static re b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            to6.k("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & v28.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            to6.k("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        re reVar = new re((byte) 17, false);
        reVar.c = new ArrayList();
        reVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            jgc jgcVar = new jgc();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            jgcVar.a = i9 & v28.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & v28.d4;
            jgcVar.b = i11;
            if ((i9 & 16) != 0) {
                to6.k("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            jgcVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            jgcVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                jgcVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) reVar.c).add(jgcVar);
        }
        return reVar;
    }

    public static int c(int i, int i2, byte[] bArr) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 << 8) | (bArr[i + i4] & 255);
        }
        return i3;
    }

    public static void d(ByteArrayOutputStream byteArrayOutputStream, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            byteArrayOutputStream.write((i >>> (i3 << 3)) & v28.d4);
        }
    }
}
