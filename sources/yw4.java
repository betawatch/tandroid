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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yw4 {
    public static final yw4 l = b(new zv4[0], new zv4[0], Collections.EMPTY_MAP, null, new xw4("", "", "", "", null), null);
    public final zv4[] a;
    public final zv4[] b;
    public final Map c;
    public final xw4 d;
    public final wv4 e;
    public final wv4 f;
    public final wv4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final zv4[] k;

    public yw4(zv4[] zv4VarArr, zv4[] zv4VarArr2, Map map, xw4 xw4Var, wv4 wv4Var, wv4 wv4Var2, wv4 wv4Var3, List list, List list2) {
        this.a = zv4VarArr;
        this.b = zv4VarArr2;
        this.c = map;
        this.d = xw4Var;
        this.e = wv4Var;
        this.f = wv4Var2;
        this.g = wv4Var3;
        this.h = list;
        this.i = list2;
        int length = zv4VarArr.length + zv4VarArr2.length;
        long[] jArr = new long[length];
        int i = 0;
        while (i < length) {
            jArr[i] = ((i < zv4VarArr.length ? zv4VarArr[i] : zv4VarArr2[i - zv4VarArr.length]).b() << 30) | i;
            i++;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        zv4[] zv4VarArr3 = new zv4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            zv4VarArr3[i2] = i3 < zv4VarArr.length ? zv4VarArr[i3] : zv4VarArr2[i3 - zv4VarArr.length];
        }
        this.j = jArr2;
        this.k = zv4VarArr3;
    }

    public static String a(String str, zv4 zv4Var, xw4 xw4Var) {
        String str2 = zv4Var.e;
        int lastIndexOf = str2 != null ? str2.lastIndexOf(47) : -1;
        int i = 0;
        String str3 = null;
        String substring = lastIndexOf > 0 ? str2.substring(0, lastIndexOf) : null;
        if (substring != null) {
            hh2 hh2Var = xw4Var.e;
            if (hh2Var != null) {
                synchronized (hh2Var) {
                    if (!"/sdcard".equals(substring)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) hh2Var.c) == null || elapsedRealtime - hh2Var.b > 10000) {
                            hh2Var.c = pm.g1();
                            hh2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i >= ((ArrayList) hh2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) hh2Var.c).get(i);
                            if (!substring.equals(file.getAbsolutePath())) {
                                i++;
                            } else if (i == 0) {
                                str3 = rf6.M0(2131748830, null);
                            } else {
                                String f = Build.VERSION.SDK_INT >= 24 ? ej0.f(file) : null;
                                if (f == null || f.isEmpty()) {
                                    f = rf6.M0(2131745369, null);
                                }
                                str3 = f;
                            }
                        }
                    } else {
                        str3 = rf6.M0(2131748830, null);
                    }
                }
            } else if (substring.matches("/storage/emulated/\\d+") || substring.equals("/sdcard")) {
                str3 = xw4Var.d;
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
        return xw4Var.d;
    }

    public static yw4 b(zv4[] zv4VarArr, zv4[] zv4VarArr2, Map map, String str, xw4 xw4Var, yw4 yw4Var) {
        int i;
        ww4 ww4Var;
        zv4 zv4Var;
        String str2;
        int i2;
        int i3;
        ww4 ww4Var2;
        zv4 zv4Var2;
        zv4[] zv4VarArr3 = zv4VarArr;
        String str3 = xw4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = zv4VarArr3.length;
        wv4 wv4Var = null;
        ww4 ww4Var3 = null;
        ww4 ww4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            zv4 zv4Var3 = zv4VarArr3[i4];
            if (ww4Var3 == null) {
                ww4Var3 = new ww4(1, 0, xw4Var.b, zv4Var3, zv4VarArr3.length);
                arrayList2.add(0, ww4Var3);
            }
            if (ww4Var4 == null) {
                ww4Var2 = ww4Var3;
                i2 = length;
                i3 = i4;
                zv4Var2 = zv4Var3;
                ww4 ww4Var5 = new ww4(0, 0, str3, zv4Var2, zv4VarArr3.length + zv4VarArr2.length);
                arrayList.add(0, ww4Var5);
                ww4Var4 = ww4Var5;
            } else {
                i2 = length;
                i3 = i4;
                ww4Var2 = ww4Var3;
                zv4Var2 = zv4Var3;
            }
            ww4Var2.a(zv4Var2);
            String str4 = zv4Var2.e;
            int i5 = zv4Var2.b;
            ww4Var4.a(zv4Var2);
            ww4 ww4Var6 = (ww4) hashMap.get(Integer.valueOf(i5));
            if (ww4Var6 == null) {
                int i6 = zv4Var2.b;
                ww4Var6 = new ww4(3, i6, a((String) map.get(Integer.valueOf(i6)), zv4Var2, xw4Var), zv4Var2, 16);
                hashMap.put(Integer.valueOf(i5), ww4Var6);
                if (num != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList.add(ww4Var6);
                } else {
                    arrayList.add(0, ww4Var6);
                    num = Integer.valueOf(i5);
                }
            }
            ww4Var6.a(zv4Var2);
            ww4 ww4Var7 = (ww4) hashMap2.get(Integer.valueOf(i5));
            if (ww4Var7 == null) {
                int i7 = zv4Var2.b;
                ww4Var7 = new ww4(4, i7, a((String) map.get(Integer.valueOf(i7)), zv4Var2, xw4Var), zv4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), ww4Var7);
                if (num2 != null || str == null || str4 == null || !str4.startsWith(str)) {
                    arrayList2.add(ww4Var7);
                } else {
                    arrayList2.add(0, ww4Var7);
                    num2 = Integer.valueOf(i5);
                }
            }
            ww4Var7.a(zv4Var2);
            i4 = i3 + 1;
            zv4VarArr3 = zv4VarArr;
            ww4Var3 = ww4Var2;
            length = i2;
        }
        int length2 = zv4VarArr2.length;
        ww4 ww4Var8 = null;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                break;
            }
            zv4 zv4Var4 = zv4VarArr2[i8];
            if (ww4Var8 == null) {
                ww4Var8 = new ww4(2, 0, xw4Var.c, zv4Var4, zv4VarArr2.length);
                int i9 = ww4Var4 == null ? 0 : 1;
                if (ww4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), ww4Var8);
            }
            ww4 ww4Var9 = ww4Var8;
            if (ww4Var4 == null) {
                i = length2;
                ww4Var = ww4Var3;
                zv4Var = zv4Var4;
                ww4 ww4Var10 = new ww4(0, 0, str3, zv4Var, zv4VarArr2.length);
                arrayList.add(0, ww4Var10);
                ww4Var4 = ww4Var10;
            } else {
                i = length2;
                ww4Var = ww4Var3;
                zv4Var = zv4Var4;
            }
            ww4Var9.a(zv4Var);
            int i10 = zv4Var.b;
            ww4Var4.a(zv4Var);
            ww4 ww4Var11 = (ww4) hashMap.get(Integer.valueOf(i10));
            if (ww4Var11 == null) {
                int i11 = zv4Var.b;
                ww4Var11 = new ww4(3, i11, a((String) map.get(Integer.valueOf(i11)), zv4Var, xw4Var), zv4Var, 16);
                hashMap.put(Integer.valueOf(i10), ww4Var11);
                if (num != null || str == null || (str2 = zv4Var.e) == null || !str2.startsWith(str)) {
                    arrayList.add(ww4Var11);
                } else {
                    arrayList.add(0, ww4Var11);
                    num = Integer.valueOf(i10);
                }
            }
            ww4Var11.a(zv4Var);
            i8++;
            ww4Var3 = ww4Var;
            ww4Var8 = ww4Var9;
            length2 = i;
        }
        ww4 ww4Var12 = ww4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        wv4 wv4Var2 = null;
        wv4 wv4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ww4 ww4Var13 = (ww4) arrayList.get(i12);
            byte b = ww4Var13.a;
            wv4 f = f(yw4Var, ww4Var13.b(b == 0 || b == 3));
            arrayList3.add(f);
            if (ww4Var13 == ww4Var4) {
                wv4Var3 = f;
            } else if (ww4Var13 == ww4Var8) {
                wv4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            ww4 ww4Var14 = (ww4) arrayList2.get(i13);
            wv4 f2 = f(yw4Var, ww4Var14.b(false));
            arrayList4.add(f2);
            if (ww4Var14 == ww4Var12) {
                wv4Var = f2;
            }
        }
        return new yw4(zv4VarArr, zv4VarArr2, map, xw4Var, wv4Var3, wv4Var, wv4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static zv4[] e(zv4[] zv4VarArr, int i, zv4[] zv4VarArr2, int i2, int i3) {
        zv4 zv4Var;
        int i4;
        zv4[] zv4VarArr3 = new zv4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (zv4.a(zv4VarArr[i5], zv4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                zv4Var = zv4VarArr[i5];
            } else {
                int i8 = i5;
                zv4Var = zv4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            zv4VarArr3[i6] = zv4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            zv4VarArr3[i6] = zv4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            zv4VarArr3[i6] = zv4VarArr2[i2];
            i6++;
            i2++;
        }
        return zv4VarArr3;
    }

    public static wv4 f(yw4 yw4Var, wv4 wv4Var) {
        wv4 d = yw4Var != null ? yw4Var.d(wv4Var) : null;
        if (d != null) {
            zv4[] zv4VarArr = d.e;
            zv4 zv4Var = d.d;
            zv4 zv4Var2 = wv4Var.d;
            zv4[] zv4VarArr2 = wv4Var.e;
            if (zv4Var == zv4Var2 && zv4VarArr.length == zv4VarArr2.length) {
                String str = d.c;
                String str2 = wv4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < zv4VarArr.length; i++) {
                        if (zv4VarArr[i] == zv4VarArr2[i]) {
                        }
                    }
                    return d;
                }
            }
        }
        return wv4Var;
    }

    public final zv4 c(int i, boolean z) {
        int binarySearch = Arrays.binarySearch(this.j, (z ? 4294967296L : 0L) | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final wv4 d(wv4 wv4Var) {
        if (wv4Var == null) {
            return null;
        }
        byte b = wv4Var.a;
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
            wv4 wv4Var2 = (wv4) list.get(i);
            if (wv4Var2.a == b && wv4Var2.b == wv4Var.b) {
                return wv4Var2;
            }
        }
        return null;
    }
}
