// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class yle {
    public static final kgd a;

    static {
        ske skeVar = ske.c;
        a = new kgd();
    }

    public static void a(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    m6eVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += m6e.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                m6eVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                int i5 = rceVar.i(i2);
                m6eVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < rceVar.c; i7++) {
            int i8 = rceVar.i(i7);
            i6 += m6e.b((i8 << 1) ^ (i8 >> 31));
        }
        m6eVar.o(i6);
        while (i2 < rceVar.c) {
            int i9 = rceVar.i(i2);
            m6eVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof wge) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                m6eVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += m6e.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            m6eVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    m6eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += m6e.b(((Integer) list.get(i4)).intValue());
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                m6eVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                m6eVar.n(i, rceVar.i(i2));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < rceVar.c; i6++) {
            i5 += m6e.b(rceVar.i(i6));
        }
        m6eVar.o(i5);
        while (i2 < rceVar.c) {
            m6eVar.o(rceVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof wge) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m6e.c(((Long) list.get(i4)).longValue());
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof rce)) {
            int i2 = 0;
            while (i < size) {
                i2 += m6e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        rce rceVar = (rce) list;
        int i3 = 0;
        while (i < size) {
            i3 += m6e.c(rceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m6e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m6e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rce)) {
            int i2 = 0;
            while (i < size) {
                i2 += m6e.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        rce rceVar = (rce) list;
        int i3 = 0;
        while (i < size) {
            i3 += m6e.c(rceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += m6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rce)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += m6e.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        rce rceVar = (rce) list;
        int i3 = 0;
        while (i < size) {
            int i4 = rceVar.i(i);
            i3 += m6e.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += m6e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rce)) {
            int i2 = 0;
            while (i < size) {
                i2 += m6e.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        rce rceVar = (rce) list;
        int i3 = 0;
        while (i < size) {
            i3 += m6e.b(rceVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof wge) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += m6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        mce mceVar = (mce) obj;
        roe roeVar = mceVar.zzc;
        roe roeVar2 = ((mce) obj2).zzc;
        roe roeVar3 = roe.f;
        if (!roeVar3.equals(roeVar2)) {
            if (roeVar3.equals(roeVar)) {
                int i = roeVar.a + roeVar2.a;
                int[] copyOf = Arrays.copyOf(roeVar.b, i);
                System.arraycopy(roeVar2.b, 0, copyOf, roeVar.a, roeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(roeVar.c, i);
                System.arraycopy(roeVar2.c, 0, copyOf2, roeVar.a, roeVar2.a);
                roeVar = new roe(i, copyOf, copyOf2, true);
            } else {
                roeVar.getClass();
                if (!roeVar2.equals(roeVar3)) {
                    if (!roeVar.e) {
                        u5d.b();
                        return;
                    }
                    int i2 = roeVar.a + roeVar2.a;
                    roeVar.e(i2);
                    System.arraycopy(roeVar2.b, 0, roeVar.b, roeVar.a, roeVar2.a);
                    System.arraycopy(roeVar2.c, 0, roeVar.c, roeVar.a, roeVar2.a);
                    roeVar.a = i2;
                }
            }
        }
        mceVar.zzc = roeVar;
    }

    public static void p(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = m6eVar.c;
        byte[] bArr = m6eVar.b;
        if (list instanceof c3e) {
            nic.d();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                m6eVar.o(i << 3);
                int i4 = m6eVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    m6eVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new zl2(i5, i2, 1, e);
                }
            }
            return;
        }
        m6eVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        m6eVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = m6eVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                m6eVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new zl2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof j7e) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    m6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += m6e.c(((Integer) list.get(i4)).intValue());
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                m6eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                m6eVar.j(i, rceVar.i(i2));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < rceVar.c; i6++) {
            i5 += m6e.c(rceVar.i(i6));
        }
        m6eVar.o(i5);
        while (i2 < rceVar.c) {
            m6eVar.k(rceVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    m6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                m6eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                m6eVar.f(i, rceVar.i(i2));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < rceVar.c; i6++) {
            rceVar.i(i6);
            i5 += 4;
        }
        m6eVar.o(i5);
        while (i2 < rceVar.c) {
            m6eVar.g(rceVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof wge) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof u9e) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    m6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += m6e.c(((Integer) list.get(i4)).intValue());
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                m6eVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                m6eVar.j(i, rceVar.i(i2));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < rceVar.c; i6++) {
            i5 += m6e.c(rceVar.i(i6));
        }
        m6eVar.o(i5);
        while (i2 < rceVar.c) {
            m6eVar.k(rceVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof wge) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m6e.c(((Long) list.get(i4)).longValue());
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        int i2 = 0;
        if (!(list instanceof rce)) {
            if (!z) {
                while (i2 < list.size()) {
                    m6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            m6eVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            m6eVar.o(i3);
            while (i2 < list.size()) {
                m6eVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        rce rceVar = (rce) list;
        if (!z) {
            while (i2 < rceVar.c) {
                m6eVar.f(i, rceVar.i(i2));
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < rceVar.c; i6++) {
            rceVar.i(i6);
            i5 += 4;
        }
        m6eVar.o(i5);
        while (i2 < rceVar.c) {
            m6eVar.g(rceVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, bc9 bc9Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m6e m6eVar = (m6e) bc9Var.b;
        if (list instanceof wge) {
            nic.d();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m6eVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        m6eVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        m6eVar.o(i3);
        while (i2 < list.size()) {
            m6eVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
