// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wie {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static wie a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        wie wieVar = new wie();
        int i4 = 0;
        km0 km0Var = new km0(bArr, 0, bArr.length);
        while (km0Var.b < km0Var.c) {
            int g = (int) km0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) km0Var.g();
                    int i7 = km0Var.b;
                    km0 km0Var2 = new km0(bArr, i7, i7 + g2);
                    vie vieVar = new vie();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = km0Var2.b < km0Var2.c ? 1 : i4;
                        byte[] bArr2 = km0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) km0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                vieVar.a = km0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) km0Var2.g();
                                int i11 = km0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                km0Var2.b += g4;
                            } else if (i10 == i5) {
                                vieVar.c.add(km0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) km0Var2.g();
                                    int i12 = km0Var2.b;
                                    km0 km0Var3 = new km0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (km0Var3.b < km0Var3.c) {
                                        int g6 = (int) km0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = km0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(km0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((km0Var3.b() & 4294967295L) | ((km0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(km0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = km0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(km0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                km0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    vieVar.d.add(obj);
                                    km0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        vieVar.b = (int) km0Var2.g();
                                    } else {
                                        km0Var2.e(g3 & 7);
                                    }
                                }
                                i4 = i2;
                                i5 = 3;
                                i6 = 2;
                            }
                            i2 = i4;
                            i4 = i2;
                            i5 = 3;
                            i6 = 2;
                        } else {
                            i = i4;
                            int size = arrayList.size();
                            ArrayList arrayList2 = vieVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                km0 km0Var4 = new km0(bArr2, iArr[i], iArr[i8]);
                                uie uieVar = new uie();
                                while (km0Var4.b < km0Var4.c) {
                                    int g8 = (int) km0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        uieVar.b = km0Var4.g();
                                    } else if (i14 == 2) {
                                        uieVar.d = km0Var4.c();
                                    } else if (i14 == 3) {
                                        uieVar.c = (int) km0Var4.g();
                                    } else if (i14 == 4) {
                                        uieVar.e = km0Var4.c();
                                    } else {
                                        km0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                uieVar.a = vieVar;
                                arrayList2.add(uieVar);
                                i8 = 1;
                            }
                            km0Var.b += g2;
                            String str = vieVar.a;
                            if (str != null) {
                                wieVar.a.put(str, vieVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            km0Var.e(g & 7);
            i4 = i;
        }
        return wieVar;
    }
}
