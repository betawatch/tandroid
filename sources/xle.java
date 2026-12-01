// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class xle {
    public static final jgd a;

    static {
        rke rkeVar = rke.c;
        a = new jgd();
    }

    public static void a(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    l6eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += l6e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                l6eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                int i5 = qceVar.i(i2);
                l6eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < qceVar.c; i7++) {
            int i8 = qceVar.i(i7);
            i6 += l6e.b((i8 << 1) ^ (i8 >> 31));
        }
        l6eVar.o(i6);
        while (i2 < qceVar.c) {
            int i9 = qceVar.i(i2);
            l6eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof vge) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                l6eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += l6e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            l6eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    l6eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l6e.b(((Integer) list.get(i4)).intValue());
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                l6eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                l6eVar.n(i, qceVar.i(i2));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qceVar.c; i6++) {
            i5 += l6e.b(qceVar.i(i6));
        }
        l6eVar.o(i5);
        while (i2 < qceVar.c) {
            l6eVar.o(qceVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof vge) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += l6e.c(((Long) list.get(i4)).longValue());
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof qce)) {
            int i2 = 0;
            while (i < size) {
                i2 += l6e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qce qceVar = (qce) list;
        int i3 = 0;
        while (i < size) {
            i3 += l6e.c(qceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l6e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l6e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qce)) {
            int i2 = 0;
            while (i < size) {
                i2 += l6e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qce qceVar = (qce) list;
        int i3 = 0;
        while (i < size) {
            i3 += l6e.c(qceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qce)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += l6e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        qce qceVar = (qce) list;
        int i3 = 0;
        while (i < size) {
            int i4 = qceVar.i(i);
            i3 += l6e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += l6e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof qce)) {
            int i2 = 0;
            while (i < size) {
                i2 += l6e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        qce qceVar = (qce) list;
        int i3 = 0;
        while (i < size) {
            i3 += l6e.b(qceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        lce lceVar = (lce) obj;
        qoe qoeVar = lceVar.zzc;
        qoe qoeVar2 = ((lce) obj2).zzc;
        qoe qoeVar3 = qoe.f;
        if (!qoeVar3.equals(qoeVar2)) {
            if (qoeVar3.equals(qoeVar)) {
                int i = qoeVar.a + qoeVar2.a;
                int[] copyOf = Arrays.copyOf(qoeVar.b, i);
                System.arraycopy(qoeVar2.b, 0, copyOf, qoeVar.a, qoeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qoeVar.c, i);
                System.arraycopy(qoeVar2.c, 0, copyOf2, qoeVar.a, qoeVar2.a);
                qoeVar = new qoe(i, copyOf, copyOf2, true);
            } else {
                qoeVar.getClass();
                if (!qoeVar2.equals(qoeVar3)) {
                    if (!qoeVar.e) {
                        s5d.b();
                        return;
                    }
                    int i2 = qoeVar.a + qoeVar2.a;
                    qoeVar.e(i2);
                    System.arraycopy(qoeVar2.b, 0, qoeVar.b, qoeVar.a, qoeVar2.a);
                    System.arraycopy(qoeVar2.c, 0, qoeVar.c, qoeVar.a, qoeVar2.a);
                    qoeVar.a = i2;
                }
            }
        }
        lceVar.zzc = qoeVar;
    }

    public static void p(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = l6eVar.c;
        byte[] bArr = l6eVar.b;
        if (list instanceof b3e) {
            kic.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                l6eVar.o(i << 3);
                int i4 = l6eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    l6eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new zl2(i5, i2, 1, e);
                }
            }
            return;
        }
        l6eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        l6eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = l6eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                l6eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new zl2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof i7e) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    l6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l6e.c(((Integer) list.get(i4)).intValue());
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                l6eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                l6eVar.j(i, qceVar.i(i2));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qceVar.c; i6++) {
            i5 += l6e.c(qceVar.i(i6));
        }
        l6eVar.o(i5);
        while (i2 < qceVar.c) {
            l6eVar.k(qceVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    l6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                l6eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                l6eVar.f(i, qceVar.i(i2));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qceVar.c; i6++) {
            qceVar.i(i6);
            i5 += 4;
        }
        l6eVar.o(i5);
        while (i2 < qceVar.c) {
            l6eVar.g(qceVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof vge) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof t9e) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    l6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += l6e.c(((Integer) list.get(i4)).intValue());
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                l6eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                l6eVar.j(i, qceVar.i(i2));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qceVar.c; i6++) {
            i5 += l6e.c(qceVar.i(i6));
        }
        l6eVar.o(i5);
        while (i2 < qceVar.c) {
            l6eVar.k(qceVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof vge) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += l6e.c(((Long) list.get(i4)).longValue());
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        int i2 = 0;
        if (!(list instanceof qce)) {
            if (!z) {
                while (i2 < list.size()) {
                    l6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            l6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            l6eVar.o(i3);
            while (i2 < list.size()) {
                l6eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qce qceVar = (qce) list;
        if (!z) {
            while (i2 < qceVar.c) {
                l6eVar.f(i, qceVar.i(i2));
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < qceVar.c; i6++) {
            qceVar.i(i6);
            i5 += 4;
        }
        l6eVar.o(i5);
        while (i2 < qceVar.c) {
            l6eVar.g(qceVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, ac9 ac9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l6e l6eVar = (l6e) ac9Var.b;
        if (list instanceof vge) {
            kic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                l6eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        l6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        l6eVar.o(i3);
        while (i2 < list.size()) {
            l6eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
