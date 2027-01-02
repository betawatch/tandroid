// default package

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x55 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public x55 f;
    public List g;
    public tbd h;
    public cwc i;
    public boolean j;
    public dcd k;
    public long l;
    public volatile boolean m;

    public x55(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static x55 a(lrd lrdVar) {
        byte[] bArr;
        int[] iArr;
        krd krdVar = lrdVar.init_state;
        qr0 qr0Var = null;
        if (krdVar != null) {
            byte[] bArr2 = krdVar.code;
            byte[] bArr3 = krdVar.data;
            qr0 b = (bArr2 == null || bArr2.length <= 0) ? null : iei.b(bArr2);
            if (bArr3 != null && bArr3.length > 0) {
                qr0Var = iei.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            y3f y3fVar = new y3f();
            arrayList.add(y3fVar);
            ArrayList arrayList2 = new ArrayList();
            if (b != null) {
                arrayList2.add(Integer.valueOf(iei.a(arrayList, b)));
            }
            if (qr0Var != null) {
                arrayList2.add(Integer.valueOf(iei.a(arrayList, qr0Var)));
            }
            y3fVar.c = new byte[]{(byte) ((((b != null ? 4 : 0) | (qr0Var != null ? 2 : 0)) << 3) | 4)};
            y3fVar.d = new int[arrayList2.size()];
            int i = 0;
            while (true) {
                iArr = y3fVar.d;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
            y3fVar.a = iArr.length;
            y3fVar.b = 1;
            int size = arrayList.size();
            int i2 = 1;
            while (i2 < 4 && (size >>> (i2 << 3)) != 0) {
                i2++;
            }
            int size2 = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                y3f y3fVar2 = (y3f) obj;
                i3 += (y3fVar2.d.length * i2) + y3fVar2.c.length + 2;
            }
            int i5 = 1;
            while (i5 < 4 && (i3 >>> (i5 << 3)) != 0) {
                i5++;
            }
            int max = Math.max(1, i5);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            iei.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i2 | 64);
            byteArrayOutputStream.write(max);
            iei.d(byteArrayOutputStream, arrayList.size(), i2);
            iei.d(byteArrayOutputStream, 1, i2);
            iei.d(byteArrayOutputStream, 0, i2);
            iei.d(byteArrayOutputStream, i3, max);
            iei.d(byteArrayOutputStream, 0, i2);
            int size3 = arrayList.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList.get(i6);
                i6++;
                y3f y3fVar3 = (y3f) obj2;
                byteArrayOutputStream.write(y3fVar3.a);
                byteArrayOutputStream.write(y3fVar3.b);
                byte[] bArr4 = y3fVar3.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i7 : y3fVar3.d) {
                    iei.d(byteArrayOutputStream, i7, i2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (iei.a == null) {
                int[] iArr2 = new int[256];
                for (int i8 = 0; i8 < 256; i8++) {
                    int i9 = i8;
                    for (int i10 = 0; i10 < 8; i10++) {
                        int i11 = i9 & 1;
                        i9 >>>= 1;
                        if (i11 != 0) {
                            i9 ^= -2097792136;
                        }
                    }
                    iArr2[i8] = i9;
                }
                iei.a = iArr2;
            }
            int i12 = -1;
            for (byte b2 : byteArray) {
                i12 = (i12 >>> 8) ^ iei.a[(b2 ^ i12) & jq7.d4];
            }
            int i13 = ~i12;
            byte[] bArr5 = new byte[byteArray.length + 4];
            System.arraycopy(byteArray, 0, bArr5, 0, byteArray.length);
            bArr5[byteArray.length] = (byte) i13;
            bArr5[byteArray.length + 1] = (byte) (i13 >>> 8);
            bArr5[byteArray.length + 2] = (byte) (i13 >>> 16);
            bArr5[byteArray.length + 3] = (byte) (i13 >>> 24);
            bArr = bArr5;
        } else {
            bArr = null;
        }
        return new x55(lrdVar.destination, lrdVar.value, lrdVar.body, bArr, lrdVar.mode);
    }

    public static x55 b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() > 255) {
            ld6.l("Invalid prepared message count");
            return null;
        }
        if (arrayList.size() == 1) {
            return a((lrd) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x55 a = a((lrd) obj);
            arrayList2.add(a);
            j += a.b;
        }
        x55 x55Var = (x55) arrayList2.get(0);
        x55 x55Var2 = new x55(x55Var.a, j, x55Var.c, x55Var.d, x55Var.e);
        x55Var2.g = DesugarCollections.unmodifiableList(arrayList2);
        return x55Var2;
    }
}
