// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class vke {
    public static final gfd a;

    static {
        pje pjeVar = pje.c;
        a = new gfd();
    }

    public static void a(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i5eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += i5e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                i5eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                int i5 = obeVar.i(i2);
                i5eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < obeVar.c; i7++) {
            int i8 = obeVar.i(i7);
            i6 += i5e.b((i8 << 1) ^ (i8 >> 31));
        }
        i5eVar.o(i6);
        while (i2 < obeVar.c) {
            int i9 = obeVar.i(i2);
            i5eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof sfe) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                i5eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += i5e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            i5eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    i5eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += i5e.b(((Integer) list.get(i4)).intValue());
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                i5eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                i5eVar.n(i, obeVar.i(i2));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < obeVar.c; i6++) {
            i5 += i5e.b(obeVar.i(i6));
        }
        i5eVar.o(i5);
        while (i2 < obeVar.c) {
            i5eVar.o(obeVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof sfe) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += i5e.c(((Long) list.get(i4)).longValue());
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof obe)) {
            int i2 = 0;
            while (i < size) {
                i2 += i5e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        obe obeVar = (obe) list;
        int i3 = 0;
        while (i < size) {
            i3 += i5e.c(obeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i5e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (i5e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof obe)) {
            int i2 = 0;
            while (i < size) {
                i2 += i5e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        obe obeVar = (obe) list;
        int i3 = 0;
        while (i < size) {
            i3 += i5e.c(obeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i5e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof obe)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += i5e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        obe obeVar = (obe) list;
        int i3 = 0;
        while (i < size) {
            int i4 = obeVar.i(i);
            i3 += i5e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += i5e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof obe)) {
            int i2 = 0;
            while (i < size) {
                i2 += i5e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        obe obeVar = (obe) list;
        int i3 = 0;
        while (i < size) {
            i3 += i5e.b(obeVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sfe) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += i5e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jbe jbeVar = (jbe) obj;
        one oneVar = jbeVar.zzc;
        one oneVar2 = ((jbe) obj2).zzc;
        one oneVar3 = one.f;
        if (!oneVar3.equals(oneVar2)) {
            if (oneVar3.equals(oneVar)) {
                int i = oneVar.a + oneVar2.a;
                int[] copyOf = Arrays.copyOf(oneVar.b, i);
                System.arraycopy(oneVar2.b, 0, copyOf, oneVar.a, oneVar2.a);
                Object[] copyOf2 = Arrays.copyOf(oneVar.c, i);
                System.arraycopy(oneVar2.c, 0, copyOf2, oneVar.a, oneVar2.a);
                oneVar = new one(i, copyOf, copyOf2, true);
            } else {
                oneVar.getClass();
                if (!oneVar2.equals(oneVar3)) {
                    if (!oneVar.e) {
                        p4d.b();
                        return;
                    }
                    int i2 = oneVar.a + oneVar2.a;
                    oneVar.e(i2);
                    System.arraycopy(oneVar2.b, 0, oneVar.b, oneVar.a, oneVar2.a);
                    System.arraycopy(oneVar2.c, 0, oneVar.c, oneVar.a, oneVar2.a);
                    oneVar.a = i2;
                }
            }
        }
        jbeVar.zzc = oneVar;
    }

    public static void p(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = i5eVar.c;
        byte[] bArr = i5eVar.b;
        if (list instanceof z1e) {
            fhc.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                i5eVar.o(i << 3);
                int i4 = i5eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    i5eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new gl2(i5, i2, 1, e);
                }
            }
            return;
        }
        i5eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        i5eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = i5eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                i5eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new gl2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof f6e) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    i5eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += i5e.c(((Integer) list.get(i4)).intValue());
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                i5eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                i5eVar.j(i, obeVar.i(i2));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < obeVar.c; i6++) {
            i5 += i5e.c(obeVar.i(i6));
        }
        i5eVar.o(i5);
        while (i2 < obeVar.c) {
            i5eVar.k(obeVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    i5eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                i5eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                i5eVar.f(i, obeVar.i(i2));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < obeVar.c; i6++) {
            obeVar.i(i6);
            i5 += 4;
        }
        i5eVar.o(i5);
        while (i2 < obeVar.c) {
            i5eVar.g(obeVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof sfe) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof r8e) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    i5eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += i5e.c(((Integer) list.get(i4)).intValue());
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                i5eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                i5eVar.j(i, obeVar.i(i2));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < obeVar.c; i6++) {
            i5 += i5e.c(obeVar.i(i6));
        }
        i5eVar.o(i5);
        while (i2 < obeVar.c) {
            i5eVar.k(obeVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof sfe) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += i5e.c(((Long) list.get(i4)).longValue());
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        int i2 = 0;
        if (!(list instanceof obe)) {
            if (!z) {
                while (i2 < list.size()) {
                    i5eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            i5eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            i5eVar.o(i3);
            while (i2 < list.size()) {
                i5eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        obe obeVar = (obe) list;
        if (!z) {
            while (i2 < obeVar.c) {
                i5eVar.f(i, obeVar.i(i2));
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < obeVar.c; i6++) {
            obeVar.i(i6);
            i5 += 4;
        }
        i5eVar.o(i5);
        while (i2 < obeVar.c) {
            i5eVar.g(obeVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, eb9 eb9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        i5e i5eVar = (i5e) eb9Var.b;
        if (list instanceof sfe) {
            fhc.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                i5eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        i5eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        i5eVar.o(i3);
        while (i2 < list.size()) {
            i5eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
