// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class xme {
    public static final jhd a;

    static {
        rle rleVar = rle.c;
        a = new jhd();
    }

    public static void a(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    l7eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += l7e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                l7eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                int i5 = qdeVar.i(i2);
                l7eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < qdeVar.c; i7++) {
            int i8 = qdeVar.i(i7);
            i6 += l7e.b((i8 << 1) ^ (i8 >> 31));
        }
        l7eVar.o(i6);
        while (i2 < qdeVar.c) {
            int i9 = qdeVar.i(i2);
            l7eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof vhe) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                l7eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += l7e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            l7eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    l7eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l7e.b(((Integer) list.get(i4)).intValue());
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                l7eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                l7eVar.n(i, qdeVar.i(i2));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qdeVar.c; i6++) {
            i5 += l7e.b(qdeVar.i(i6));
        }
        l7eVar.o(i5);
        while (i2 < qdeVar.c) {
            l7eVar.o(qdeVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof vhe) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += l7e.c(((Long) list.get(i4)).longValue());
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof qde)) {
            int i2 = 0;
            while (i < size) {
                i2 += l7e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qde qdeVar = (qde) list;
        int i3 = 0;
        while (i < size) {
            i3 += l7e.c(qdeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l7e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l7e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qde)) {
            int i2 = 0;
            while (i < size) {
                i2 += l7e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qde qdeVar = (qde) list;
        int i3 = 0;
        while (i < size) {
            i3 += l7e.c(qdeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qde)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += l7e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        qde qdeVar = (qde) list;
        int i3 = 0;
        while (i < size) {
            int i4 = qdeVar.i(i);
            i3 += l7e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += l7e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qde)) {
            int i2 = 0;
            while (i < size) {
                i2 += l7e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qde qdeVar = (qde) list;
        int i3 = 0;
        while (i < size) {
            i3 += l7e.b(qdeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        lde ldeVar = (lde) obj;
        qpe qpeVar = ldeVar.zzc;
        qpe qpeVar2 = ((lde) obj2).zzc;
        qpe qpeVar3 = qpe.f;
        if (!qpeVar3.equals(qpeVar2)) {
            if (qpeVar3.equals(qpeVar)) {
                int i = qpeVar.a + qpeVar2.a;
                int[] copyOf = Arrays.copyOf(qpeVar.b, i);
                System.arraycopy(qpeVar2.b, 0, copyOf, qpeVar.a, qpeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qpeVar.c, i);
                System.arraycopy(qpeVar2.c, 0, copyOf2, qpeVar.a, qpeVar2.a);
                qpeVar = new qpe(i, copyOf, copyOf2, true);
            } else {
                qpeVar.getClass();
                if (!qpeVar2.equals(qpeVar3)) {
                    if (!qpeVar.e) {
                        h7d.b();
                        return;
                    }
                    int i2 = qpeVar.a + qpeVar2.a;
                    qpeVar.e(i2);
                    System.arraycopy(qpeVar2.b, 0, qpeVar.b, qpeVar.a, qpeVar2.a);
                    System.arraycopy(qpeVar2.c, 0, qpeVar.c, qpeVar.a, qpeVar2.a);
                    qpeVar.a = i2;
                }
            }
        }
        ldeVar.zzc = qpeVar;
    }

    public static void p(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = l7eVar.c;
        byte[] bArr = l7eVar.b;
        if (list instanceof c4e) {
            rkc.c();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                l7eVar.o(i << 3);
                int i4 = l7eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    l7eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new nm2(i5, i2, 1, e);
                }
            }
            return;
        }
        l7eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        l7eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = l7eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                l7eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new nm2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof i8e) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    l7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l7e.c(((Integer) list.get(i4)).intValue());
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                l7eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                l7eVar.j(i, qdeVar.i(i2));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qdeVar.c; i6++) {
            i5 += l7e.c(qdeVar.i(i6));
        }
        l7eVar.o(i5);
        while (i2 < qdeVar.c) {
            l7eVar.k(qdeVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    l7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                l7eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                l7eVar.f(i, qdeVar.i(i2));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qdeVar.c; i6++) {
            qdeVar.i(i6);
            i5 += 4;
        }
        l7eVar.o(i5);
        while (i2 < qdeVar.c) {
            l7eVar.g(qdeVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof vhe) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof tae) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    l7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l7e.c(((Integer) list.get(i4)).intValue());
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                l7eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                l7eVar.j(i, qdeVar.i(i2));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qdeVar.c; i6++) {
            i5 += l7e.c(qdeVar.i(i6));
        }
        l7eVar.o(i5);
        while (i2 < qdeVar.c) {
            l7eVar.k(qdeVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof vhe) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += l7e.c(((Long) list.get(i4)).longValue());
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        int i2 = 0;
        if (!(list instanceof qde)) {
            if (!z) {
                while (i2 < list.size()) {
                    l7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l7eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            l7eVar.o(i3);
            while (i2 < list.size()) {
                l7eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qde qdeVar = (qde) list;
        if (!z) {
            while (i2 < qdeVar.c) {
                l7eVar.f(i, qdeVar.i(i2));
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qdeVar.c; i6++) {
            qdeVar.i(i6);
            i5 += 4;
        }
        l7eVar.o(i5);
        while (i2 < qdeVar.c) {
            l7eVar.g(qdeVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, hxd hxdVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l7e l7eVar = (l7e) hxdVar.a;
        if (list instanceof vhe) {
            rkc.c();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l7eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l7eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        l7eVar.o(i3);
        while (i2 < list.size()) {
            l7eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
