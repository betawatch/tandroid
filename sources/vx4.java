// default package

import android.os.Build;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vx4 {
    public static final vx4 l = b(new vw4[0], new vw4[0], Collections.EMPTY_MAP, null, new ux4("", "", "", "", null), null);
    public final vw4[] a;
    public final vw4[] b;
    public final Map c;
    public final ux4 d;
    public final sw4 e;
    public final sw4 f;
    public final sw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final vw4[] k;

    public vx4(vw4[] vw4VarArr, vw4[] vw4VarArr2, Map map, ux4 ux4Var, sw4 sw4Var, sw4 sw4Var2, sw4 sw4Var3, List list, List list2) {
        this.a = vw4VarArr;
        this.b = vw4VarArr2;
        this.c = map;
        this.d = ux4Var;
        this.e = sw4Var;
        this.f = sw4Var2;
        this.g = sw4Var3;
        this.h = list;
        this.i = list2;
        int length = vw4VarArr.length + vw4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < vw4VarArr.length ? vw4VarArr[i] : vw4VarArr2[i - vw4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        vw4[] vw4VarArr3 = new vw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            vw4VarArr3[i2] = i3 < vw4VarArr.length ? vw4VarArr[i3] : vw4VarArr2[i3 - vw4VarArr.length];
        }
        this.j = jArr2;
        this.k = vw4VarArr3;
    }

    public static String a(String str, vw4 vw4Var, ux4 ux4Var) {
        String str2 = vw4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            xi2 xi2Var = ux4Var.e;
            if (xi2Var != null) {
                synchronized (xi2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) xi2Var.c) == null || elapsedRealtime - xi2Var.b > 10000) {
                            xi2Var.c = am.f1();
                            xi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) xi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) xi2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = jh6.M0(2131748918, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ui0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = jh6.M0(2131745496, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = jh6.M0(2131748918, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = ux4Var.d;
            }
            if (str3 != null) {
                return str3;
            }
        }
        if (str != null && !str.isEmpty()) {
            return str;
        }
        if (substring != null) {
            String substring2 = substring.substring(substring.lastIndexOf(47) + 1);
            if (!substring2.isEmpty()) {
                return substring2;
            }
        }
        return ux4Var.d;
    }

    public static vx4 b(vw4[] vw4VarArr, vw4[] vw4VarArr2, Map map, String str, ux4 ux4Var, vx4 vx4Var) {
        int i;
        tx4 tx4Var;
        vw4 vw4Var;
        String str2;
        int i2;
        int i3;
        tx4 tx4Var2;
        vw4 vw4Var2;
        vw4[] vw4VarArr3 = vw4VarArr;
        String str3 = ux4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = vw4VarArr3.length;
        sw4 sw4Var = null;
        tx4 tx4Var3 = null;
        tx4 tx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            vw4 vw4Var3 = vw4VarArr3[i4];
            if (tx4Var3 == null) {
                tx4Var3 = new tx4(1, 0, ux4Var.b, vw4Var3, vw4VarArr3.length);
                arrayList2.add(0, tx4Var3);
            }
            if (tx4Var4 == null) {
                tx4Var2 = tx4Var3;
                i2 = length;
                i3 = i4;
                vw4Var2 = vw4Var3;
                tx4 tx4Var5 = new tx4(0, 0, str3, vw4Var2, vw4VarArr3.length + vw4VarArr2.length);
                arrayList.add(0, tx4Var5);
                tx4Var4 = tx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                tx4Var2 = tx4Var3;
                vw4Var2 = vw4Var3;
            }
            tx4Var2.a(vw4Var2);
            String str4 = vw4Var2.e;
            int i5 = vw4Var2.b;
            tx4Var4.a(vw4Var2);
            tx4 tx4Var6 = (tx4) hashMap.get(Integer.valueOf(i5));
            if (tx4Var6 == null) {
                int i6 = vw4Var2.b;
                tx4Var6 = new tx4(3, i6, a((String) map.get(Integer.valueOf(i6)), vw4Var2, ux4Var), vw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), tx4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(tx4Var6);
                } else {
                    arrayList.add(0, tx4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            tx4Var6.a(vw4Var2);
            tx4 tx4Var7 = (tx4) hashMap2.get(Integer.valueOf(i5));
            if (tx4Var7 == null) {
                int i7 = vw4Var2.b;
                tx4Var7 = new tx4(4, i7, a((String) map.get(Integer.valueOf(i7)), vw4Var2, ux4Var), vw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), tx4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(tx4Var7);
                } else {
                    arrayList2.add(0, tx4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            tx4Var7.a(vw4Var2);
            i4 = i3 + 1;
            vw4VarArr3 = vw4VarArr;
            tx4Var3 = tx4Var2;
            length = i2;
        }
        int length2 = vw4VarArr2.length;
        tx4 tx4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            vw4 vw4Var4 = vw4VarArr2[i8];
            if (tx4Var8 == null) {
                tx4Var8 = new tx4(2, 0, ux4Var.c, vw4Var4, vw4VarArr2.length);
                int i9 = tx4Var4 == null ? 0 : 1;
                if (tx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), tx4Var8);
            }
            tx4 tx4Var9 = tx4Var8;
            if (tx4Var4 == null) {
                i = length2;
                tx4Var = tx4Var3;
                vw4Var = vw4Var4;
                tx4 tx4Var10 = new tx4(0, 0, str3, vw4Var, vw4VarArr2.length);
                arrayList.add(0, tx4Var10);
                tx4Var4 = tx4Var10;
            } else {
                i = length2;
                tx4Var = tx4Var3;
                vw4Var = vw4Var4;
            }
            tx4Var9.a(vw4Var);
            int i10 = vw4Var.b;
            tx4Var4.a(vw4Var);
            tx4 tx4Var11 = (tx4) hashMap.get(Integer.valueOf(i10));
            if (tx4Var11 == null) {
                int i11 = vw4Var.b;
                tx4Var11 = new tx4(3, i11, a((String) map.get(Integer.valueOf(i11)), vw4Var, ux4Var), vw4Var, 16);
                hashMap.put(Integer.valueOf(i10), tx4Var11);
                if (num != null || str == null || (str2 = vw4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(tx4Var11);
                } else {
                    arrayList.add(0, tx4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            tx4Var11.a(vw4Var);
            i8++;
            tx4Var3 = tx4Var;
            tx4Var8 = tx4Var9;
            length2 = i;
        }
        tx4 tx4Var12 = tx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        sw4 sw4Var2 = null;
        sw4 sw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            tx4 tx4Var13 = (tx4) arrayList.get(i12);
            byte b = tx4Var13.a;
            sw4 f = f(vx4Var, tx4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (tx4Var13 == tx4Var4) {
                sw4Var3 = f;
            } else if (tx4Var13 == tx4Var8) {
                sw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            tx4 tx4Var14 = (tx4) arrayList2.get(i13);
            sw4 f2 = f(vx4Var, tx4Var14.b(false));
            arrayList4.add(f2);
            if (tx4Var14 == tx4Var12) {
                sw4Var = f2;
            }
        }
        return new vx4(vw4VarArr, vw4VarArr2, map, ux4Var, sw4Var3, sw4Var, sw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static vw4[] e(vw4[] vw4VarArr, int i, vw4[] vw4VarArr2, int i2, int i3) {
        vw4 vw4Var;
        int i4;
        vw4[] vw4VarArr3 = new vw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (vw4.a(vw4VarArr[i5], vw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                vw4Var = vw4VarArr[i5];
            } else {
                int i8 = i5;
                vw4Var = vw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            vw4VarArr3[i6] = vw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            vw4VarArr3[i6] = vw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            vw4VarArr3[i6] = vw4VarArr2[i2];
            i6++;
            i2++;
        }
        return vw4VarArr3;
    }

    public static sw4 f(vx4 vx4Var, sw4 sw4Var) {
        sw4 d = vx4Var != null ? vx4Var.d(sw4Var) : null;
        if (d != null) {
            vw4[] vw4VarArr = d.e;
            vw4 vw4Var = d.d;
            vw4 vw4Var2 = sw4Var.d;
            vw4[] vw4VarArr2 = sw4Var.e;
            if (vw4Var == vw4Var2 && vw4VarArr.length == vw4VarArr2.length) {
                String str = d.c;
                String str2 = sw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < vw4VarArr.length; i++) {
                        if (vw4VarArr[i] == vw4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return sw4Var;
    }

    public final vw4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final sw4 d(sw4 sw4Var) {
        if (sw4Var == null) {
            return null;
        }
        byte b = sw4Var.a;
        if (b == 0) {
            return this.e;
        }
        if (b == 1) {
            return this.f;
        }
        if (b == 2) {
            return this.g;
        }
        List list = b == 4 ? this.i : this.h;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sw4 sw4Var2 = (sw4) list.get(i);
            if (sw4Var2.a == b && sw4Var2.b == sw4Var.b) {
                return sw4Var2;
            }
        }
        return null;
    }
}
