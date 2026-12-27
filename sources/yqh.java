// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class yqh {
    public static final Class a;
    public static final hrh b;
    public static final hrh c;

    static {
        Class<?> cls;
        Class<?> cls2;
        hrh hrhVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                hrhVar = (hrh) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = hrhVar;
        c = new hrh();
    }

    public static void a(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                kohVar.j(i << 3);
                kohVar.j((intValue << 1) ^ (intValue >> 31));
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += koh.o((intValue2 << 1) ^ (intValue2 >> 31));
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            kohVar.j((intValue3 << 1) ^ (intValue3 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                kohVar.k(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += koh.p((longValue2 << 1) ^ (longValue2 >> 63));
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            kohVar.l((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                kohVar.j(i << 3);
                kohVar.j(intValue);
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += koh.o(((Integer) list.get(i4)).intValue());
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += koh.p(((Long) list.get(i4)).longValue());
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aph)) {
            int i2 = 0;
            while (i < size) {
                i2 += koh.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aph aphVar = (aph) list;
        int i3 = 0;
        while (i < size) {
            aphVar.g(i);
            i3 += koh.m(aphVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (koh.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (koh.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aph)) {
            int i2 = 0;
            while (i < size) {
                i2 += koh.m(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aph aphVar = (aph) list;
        int i3 = 0;
        while (i < size) {
            aphVar.g(i);
            i3 += koh.m(aphVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dqh)) {
            int i2 = 0;
            while (i < size) {
                i2 += koh.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        dqh dqhVar = (dqh) list;
        int i3 = 0;
        while (i < size) {
            dqhVar.g(i);
            i3 += koh.p(dqhVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aph)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += koh.o((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        aph aphVar = (aph) list;
        int i3 = 0;
        while (i < size) {
            aphVar.g(i);
            int i4 = aphVar.b[i];
            i3 += koh.o((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dqh)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += koh.p((longValue << 1) ^ (longValue >> 63));
                i++;
            }
            return i2;
        }
        dqh dqhVar = (dqh) list;
        int i3 = 0;
        while (i < size) {
            dqhVar.g(i);
            long j = dqhVar.b[i];
            i3 += koh.p((j << 1) ^ (j >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aph)) {
            int i2 = 0;
            while (i < size) {
                i2 += koh.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        aph aphVar = (aph) list;
        int i3 = 0;
        while (i < size) {
            aphVar.g(i);
            i3 += koh.o(aphVar.b[i]);
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof dqh)) {
            int i2 = 0;
            while (i < size) {
                i2 += koh.p(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        dqh dqhVar = (dqh) list;
        int i3 = 0;
        while (i < size) {
            dqhVar.g(i);
            i3 += koh.p(dqhVar.b[i]);
            i++;
        }
        return i3;
    }

    public static void o(hrh hrhVar, Object obj, Object obj2) {
        hrhVar.getClass();
        zoh zohVar = (zoh) obj;
        grh grhVar = zohVar.zzc;
        grh grhVar2 = ((zoh) obj2).zzc;
        grh grhVar3 = grh.e;
        if (!grhVar3.equals(grhVar2)) {
            if (grhVar3.equals(grhVar)) {
                grhVar.getClass();
                grhVar2.getClass();
                int[] copyOf = Arrays.copyOf(grhVar.a, 0);
                System.arraycopy(grhVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(grhVar.b, 0);
                System.arraycopy(grhVar2.b, 0, copyOf2, 0, 0);
                grhVar = new grh(copyOf, copyOf2, true);
            } else {
                grhVar.getClass();
                if (!grhVar2.equals(grhVar3)) {
                    if (!grhVar.d) {
                        j9f.a();
                        return;
                    } else {
                        System.arraycopy(grhVar2.a, 0, grhVar.a, 0, 0);
                        System.arraycopy(grhVar2.b, 0, grhVar.b, 0, 0);
                    }
                }
            }
        }
        zohVar.zzc = grhVar;
    }

    public static void p(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                kohVar.j(i << 3);
                kohVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                kohVar.j(i << 3);
                if (intValue >= 0) {
                    kohVar.j(intValue);
                } else {
                    kohVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += koh.m(((Integer) list.get(i4)).intValue());
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                kohVar.j(intValue2);
            } else {
                kohVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                kohVar.j(i << 3);
                if (intValue >= 0) {
                    kohVar.j(intValue);
                } else {
                    kohVar.l(intValue);
                }
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += koh.m(((Integer) list.get(i4)).intValue());
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            if (intValue2 >= 0) {
                kohVar.j(intValue2);
            } else {
                kohVar.l(intValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += koh.p(((Long) list.get(i4)).longValue());
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, qoh qohVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        koh kohVar = (koh) qohVar.a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                kohVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        kohVar.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        kohVar.j(i3);
        while (i2 < list.size()) {
            kohVar.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
