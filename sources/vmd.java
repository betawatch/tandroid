// default package

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class vmd {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(eg3[] eg3VarArr, byte[] bArr) {
        int i = 0;
        for (eg3 eg3Var : eg3VarArr) {
            i += ((((eg3Var.g << 1) + 7) & (-8)) / 8) + b(bArr, eg3Var.a, eg3Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + (eg3Var.e << 1) + eg3Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, xmd.c)) {
            for (eg3 eg3Var2 : eg3VarArr) {
                j(byteArrayOutputStream, eg3Var2, b(bArr, eg3Var2.a, eg3Var2.b));
                l(byteArrayOutputStream, eg3Var2);
                int[] iArr = eg3Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    cqe.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, eg3Var2);
            }
        } else {
            for (eg3 eg3Var3 : eg3VarArr) {
                j(byteArrayOutputStream, eg3Var3, b(bArr, eg3Var3.a, eg3Var3.b));
            }
            for (eg3 eg3Var4 : eg3VarArr) {
                l(byteArrayOutputStream, eg3Var4);
                int[] iArr2 = eg3Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    cqe.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, eg3Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(byte[] bArr, String str, String str2) {
        byte[] bArr2 = xmd.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = xmd.d;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return m00.k(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) cqe.d(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static eg3[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, eg3[] eg3VarArr) {
        byte[] bArr3 = xmd.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, xmd.g)) {
                rmb.g("Unsupported meta version");
                return null;
            }
            int d = (int) cqe.d(2, fileInputStream);
            byte[] c = cqe.c(fileInputStream, (int) cqe.d(4, fileInputStream), (int) cqe.d(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                rmb.g("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                eg3[] f = f(byteArrayInputStream, bArr2, d, eg3VarArr);
                byteArrayInputStream.close();
                return f;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(xmd.a, bArr2)) {
            rmb.g("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            rmb.g("Unsupported meta version");
            return null;
        }
        int d2 = (int) cqe.d(1, fileInputStream);
        byte[] c2 = cqe.c(fileInputStream, (int) cqe.d(4, fileInputStream), (int) cqe.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            rmb.g("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            eg3[] e = e(byteArrayInputStream2, d2, eg3VarArr);
            byteArrayInputStream2.close();
            return e;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static eg3[] e(ByteArrayInputStream byteArrayInputStream, int i, eg3[] eg3VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        if (i != eg3VarArr.length) {
            rmb.g("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) cqe.d(2, byteArrayInputStream);
            iArr[i2] = (int) cqe.d(2, byteArrayInputStream);
            strArr[i2] = new String(cqe.b(d, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            eg3 eg3Var = eg3VarArr[i3];
            if (!eg3Var.b.equals(strArr[i3])) {
                rmb.g("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            eg3Var.e = i4;
            eg3Var.h = c(byteArrayInputStream, i4);
        }
        return eg3VarArr;
    }

    public static eg3[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, eg3[] eg3VarArr) {
        eg3 eg3Var;
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        if (i != eg3VarArr.length) {
            rmb.g("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            cqe.d(2, byteArrayInputStream);
            String str = new String(cqe.b((int) cqe.d(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long d = cqe.d(4, byteArrayInputStream);
            int d2 = (int) cqe.d(2, byteArrayInputStream);
            if (eg3VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < eg3VarArr.length; i3++) {
                    if (eg3VarArr[i3].b.equals(substring)) {
                        eg3Var = eg3VarArr[i3];
                        break;
                    }
                }
            }
            eg3Var = null;
            if (eg3Var == null) {
                rmb.g("Missing profile key: ".concat(str));
                return null;
            }
            eg3Var.d = d;
            int[] c = c(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, xmd.e)) {
                eg3Var.e = d2;
                eg3Var.h = c;
            }
        }
        return eg3VarArr;
    }

    public static eg3[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, xmd.b)) {
            rmb.g("Unsupported version");
            return null;
        }
        int d = (int) cqe.d(1, fileInputStream);
        byte[] c = cqe.c(fileInputStream, (int) cqe.d(4, fileInputStream), (int) cqe.d(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            rmb.g("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            eg3[] h = h(byteArrayInputStream, str, d);
            byteArrayInputStream.close();
            return h;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static eg3[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new eg3[0];
        }
        eg3[] eg3VarArr = new eg3[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) cqe.d(2, byteArrayInputStream);
            int d2 = (int) cqe.d(2, byteArrayInputStream);
            eg3VarArr[i3] = new eg3(str, new String(cqe.b(d, byteArrayInputStream), StandardCharsets.UTF_8), cqe.d(4, byteArrayInputStream), d2, (int) cqe.d(4, byteArrayInputStream), (int) cqe.d(4, byteArrayInputStream), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            eg3 eg3Var = eg3VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = eg3Var.f;
            int i6 = eg3Var.g;
            TreeMap treeMap = eg3Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) cqe.d(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) cqe.d(2, byteArrayInputStream);
                while (d3 > 0) {
                    cqe.d(2, byteArrayInputStream);
                    int d4 = (int) cqe.d(1, byteArrayInputStream);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            cqe.d(1, byteArrayInputStream);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) cqe.d(1, byteArrayInputStream); d5 > 0; d5--) {
                                cqe.d(2, byteArrayInputStream);
                            }
                            d4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    d3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                rmb.g("Read too much data during profile line parse");
                return null;
            }
            eg3Var.h = c(byteArrayInputStream, eg3Var.e);
            BitSet valueOf = BitSet.valueOf(cqe.b((((i6 << 1) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(num.intValue() | i14));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return eg3VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, eg3[] eg3VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = xmd.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = xmd.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] a2 = a(eg3VarArr, bArr3);
                cqe.e(byteArrayOutputStream, eg3VarArr.length, 1);
                cqe.e(byteArrayOutputStream, a2.length, 4);
                byte[] a3 = cqe.a(a2);
                cqe.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr4 = xmd.d;
            if (Arrays.equals(bArr, bArr4)) {
                cqe.e(byteArrayOutputStream, eg3VarArr.length, 1);
                for (eg3 eg3Var : eg3VarArr) {
                    int size = eg3Var.i.size() << 2;
                    String b2 = b(bArr4, eg3Var.a, eg3Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    cqe.f(byteArrayOutputStream, b2.getBytes(charset).length);
                    cqe.f(byteArrayOutputStream, eg3Var.h.length);
                    cqe.e(byteArrayOutputStream, size, 4);
                    cqe.e(byteArrayOutputStream, eg3Var.c, 4);
                    byteArrayOutputStream.write(b2.getBytes(charset));
                    Iterator it = eg3Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        cqe.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        cqe.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : eg3Var.h) {
                        cqe.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = xmd.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] a4 = a(eg3VarArr, bArr5);
                cqe.e(byteArrayOutputStream, eg3VarArr.length, 1);
                cqe.e(byteArrayOutputStream, a4.length, 4);
                byte[] a5 = cqe.a(a4);
                cqe.e(byteArrayOutputStream, a5.length, 4);
                byteArrayOutputStream.write(a5);
                return true;
            }
            byte[] bArr6 = xmd.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            cqe.f(byteArrayOutputStream, eg3VarArr.length);
            for (eg3 eg3Var2 : eg3VarArr) {
                String str = eg3Var2.a;
                TreeMap treeMap = eg3Var2.i;
                String b3 = b(bArr6, str, eg3Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                cqe.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                cqe.f(byteArrayOutputStream, treeMap.size());
                cqe.f(byteArrayOutputStream, eg3Var2.h.length);
                cqe.e(byteArrayOutputStream, eg3Var2.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    cqe.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : eg3Var2.h) {
                    cqe.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            cqe.f(byteArrayOutputStream2, eg3VarArr.length);
            int i5 = 2;
            for (eg3 eg3Var3 : eg3VarArr) {
                cqe.e(byteArrayOutputStream2, eg3Var3.c, 4);
                cqe.e(byteArrayOutputStream2, eg3Var3.d, 4);
                cqe.e(byteArrayOutputStream2, eg3Var3.g, 4);
                String b4 = b(bArr2, eg3Var3.a, eg3Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b4.getBytes(charset3).length;
                cqe.f(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(b4.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            d9d d9dVar = new d9d(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(d9dVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < eg3VarArr.length) {
                try {
                    eg3 eg3Var4 = eg3VarArr[i6];
                    cqe.f(byteArrayOutputStream3, i6);
                    cqe.f(byteArrayOutputStream3, eg3Var4.e);
                    i7 = i7 + 4 + (eg3Var4.e << 1);
                    int[] iArr = eg3Var4.h;
                    int length3 = iArr.length;
                    int i8 = i2;
                    while (i2 < length3) {
                        int i9 = iArr[i2];
                        cqe.f(byteArrayOutputStream3, i9 - i8);
                        i2++;
                        i8 = i9;
                    }
                    i6++;
                    i2 = 0;
                } finally {
                }
            }
            int i10 = 2;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            d9d d9dVar2 = new d9d(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(d9dVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < eg3VarArr.length) {
                try {
                    eg3 eg3Var5 = eg3VarArr[i11];
                    Iterator it3 = eg3Var5.i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream4, eg3Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream4, eg3Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            cqe.f(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            cqe.e(byteArrayOutputStream3, length4, 4);
                            cqe.f(byteArrayOutputStream3, i13);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i14 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            d9d d9dVar3 = new d9d(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(d9dVar3);
            long size2 = 12 + (arrayList2.size() << 4);
            cqe.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                d9d d9dVar4 = (d9d) arrayList2.get(i15);
                int i16 = d9dVar4.a;
                byte[] bArr7 = d9dVar4.b;
                if (i16 == 1) {
                    i = 0;
                } else if (i16 == i10) {
                    i = 1;
                } else if (i16 == 3) {
                    i = 2;
                } else if (i16 == 4) {
                    i = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    i = 4;
                }
                cqe.e(byteArrayOutputStream, i, 4);
                cqe.e(byteArrayOutputStream, size2, 4);
                if (d9dVar4.c) {
                    long length5 = bArr7.length;
                    byte[] a6 = cqe.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    cqe.e(byteArrayOutputStream, a6.length, 4);
                    cqe.e(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    cqe.e(byteArrayOutputStream, bArr7.length, 4);
                    cqe.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i15++;
                arrayList5 = arrayList;
                i10 = 2;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } finally {
            try {
                byteArrayOutputStream2.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        cqe.f(byteArrayOutputStream, str.getBytes(charset).length);
        cqe.f(byteArrayOutputStream, eg3Var.e);
        cqe.e(byteArrayOutputStream, eg3Var.f, 4);
        cqe.e(byteArrayOutputStream, eg3Var.c, 4);
        cqe.e(byteArrayOutputStream, eg3Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var) {
        byte[] bArr = new byte[(((eg3Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : eg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + eg3Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, eg3 eg3Var) {
        int i = 0;
        for (Map.Entry entry : eg3Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                cqe.f(byteArrayOutputStream, intValue - i);
                cqe.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
