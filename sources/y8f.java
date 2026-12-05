// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class y8f {
    public static int[] a;

    public static int a(ArrayList arrayList, md mdVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) mdVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            h4c h4cVar = (h4c) obj;
            h4c h4cVar2 = new h4c();
            h4cVar2.a = h4cVar.a;
            h4cVar2.b = h4cVar.b;
            h4cVar2.c = h4cVar.c;
            h4cVar2.d = new int[h4cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = h4cVar.d;
                if (i2 < iArr.length) {
                    h4cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(h4cVar2);
        }
        return mdVar.b + size;
    }

    public static md b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            zf6.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & rt7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            zf6.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        md mdVar = new md((byte) 18, false);
        mdVar.c = new ArrayList();
        mdVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            h4c h4cVar = new h4c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            h4cVar.a = i9 & rt7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & rt7.d4;
            h4cVar.b = i11;
            if ((i9 & 16) != 0) {
                zf6.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            h4cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            h4cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                h4cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) mdVar.c).add(h4cVar);
        }
        return mdVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & rt7.d4);
        }
    }
}
