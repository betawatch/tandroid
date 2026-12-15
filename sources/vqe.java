// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class vqe {
    public static final ild a;

    static {
        ppe ppeVar = ppe.c;
        a = new ild();
    }

    public static void a(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    jbeVar.n(i, (intValue << 1) ^ (intValue >> 31));
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += jbe.b((intValue2 << 1) ^ (intValue2 >> 31));
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                jbeVar.o((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                int i5 = oheVar.i(i2);
                jbeVar.n(i, (i5 << 1) ^ (i5 >> 31));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < oheVar.c; i7++) {
            int i8 = oheVar.i(i7);
            i6 += jbe.b((i8 << 1) ^ (i8 >> 31));
        }
        jbeVar.o(i6);
        while (i2 < oheVar.c) {
            int i9 = oheVar.i(i2);
            jbeVar.o((i9 << 1) ^ (i9 >> 31));
            i2++;
        }
    }

    public static void b(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof tle) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                jbeVar.p(i, (longValue << 1) ^ (longValue >> 63));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += jbe.c((longValue2 << 1) ^ (longValue2 >> 63));
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            jbeVar.q((longValue3 << 1) ^ (longValue3 >> 63));
            i2++;
        }
    }

    public static void c(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    jbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jbe.b(((Integer) list.get(i4)).intValue());
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                jbeVar.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                jbeVar.n(i, oheVar.i(i2));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oheVar.c; i6++) {
            i5 += jbe.b(oheVar.i(i6));
        }
        jbeVar.o(i5);
        while (i2 < oheVar.c) {
            jbeVar.o(oheVar.i(i2));
            i2++;
        }
    }

    public static void d(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof tle) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jbe.c(((Long) list.get(i4)).longValue());
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.q(((Long) list.get(i2)).longValue());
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
        if (!(list instanceof ohe)) {
            int i2 = 0;
            while (i < size) {
                i2 += jbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ohe oheVar = (ohe) list;
        int i3 = 0;
        while (i < size) {
            i3 += jbe.c(oheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ohe)) {
            int i2 = 0;
            while (i < size) {
                i2 += jbe.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ohe oheVar = (ohe) list;
        int i3 = 0;
        while (i < size) {
            i3 += jbe.c(oheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ohe)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += jbe.b((intValue << 1) ^ (intValue >> 31));
                i++;
            }
            return i2;
        }
        ohe oheVar = (ohe) list;
        int i3 = 0;
        while (i < size) {
            int i4 = oheVar.i(i);
            i3 += jbe.b((i4 << 1) ^ (i4 >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += jbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ohe)) {
            int i2 = 0;
            while (i < size) {
                i2 += jbe.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        ohe oheVar = (ohe) list;
        int i3 = 0;
        while (i < size) {
            i3 += jbe.b(oheVar.i(i));
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jhe jheVar = (jhe) obj;
        ote oteVar = jheVar.zzc;
        ote oteVar2 = ((jhe) obj2).zzc;
        ote oteVar3 = ote.f;
        if (!oteVar3.equals(oteVar2)) {
            if (oteVar3.equals(oteVar)) {
                int i = oteVar.a + oteVar2.a;
                int[] copyOf = Arrays.copyOf(oteVar.b, i);
                System.arraycopy(oteVar2.b, 0, copyOf, oteVar.a, oteVar2.a);
                Object[] copyOf2 = Arrays.copyOf(oteVar.c, i);
                System.arraycopy(oteVar2.c, 0, copyOf2, oteVar.a, oteVar2.a);
                oteVar = new ote(i, copyOf, copyOf2, true);
            } else {
                oteVar.getClass();
                if (!oteVar2.equals(oteVar3)) {
                    if (!oteVar.e) {
                        oad.b();
                        return;
                    }
                    int i2 = oteVar.a + oteVar2.a;
                    oteVar.e(i2);
                    System.arraycopy(oteVar2.b, 0, oteVar.b, oteVar.a, oteVar2.a);
                    System.arraycopy(oteVar2.c, 0, oteVar.c, oteVar.a, oteVar2.a);
                    oteVar.a = i2;
                }
            }
        }
        jheVar.zzc = oteVar;
    }

    public static void p(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = jbeVar.c;
        byte[] bArr = jbeVar.b;
        if (list instanceof a8e) {
            gfc.e();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                jbeVar.o(i << 3);
                int i4 = jbeVar.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = booleanValue;
                    jbeVar.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new in2(i5, i2, 1, e);
                }
            }
            return;
        }
        jbeVar.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        jbeVar.o(i6);
        while (i3 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = jbeVar.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = booleanValue2;
                jbeVar.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new in2(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof gce) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    jbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jbe.c(((Integer) list.get(i4)).intValue());
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                jbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                jbeVar.j(i, oheVar.i(i2));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oheVar.c; i6++) {
            i5 += jbe.c(oheVar.i(i6));
        }
        jbeVar.o(i5);
        while (i2 < oheVar.c) {
            jbeVar.k(oheVar.i(i2));
            i2++;
        }
    }

    public static void s(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    jbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                jbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                jbeVar.f(i, oheVar.i(i2));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oheVar.c; i6++) {
            oheVar.i(i6);
            i5 += 4;
        }
        jbeVar.o(i5);
        while (i2 < oheVar.c) {
            jbeVar.g(oheVar.i(i2));
            i2++;
        }
    }

    public static void t(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof tle) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof ree) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    jbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += jbe.c(((Integer) list.get(i4)).intValue());
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                jbeVar.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                jbeVar.j(i, oheVar.i(i2));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oheVar.c; i6++) {
            i5 += jbe.c(oheVar.i(i6));
        }
        jbeVar.o(i5);
        while (i2 < oheVar.c) {
            jbeVar.k(oheVar.i(i2));
            i2++;
        }
    }

    public static void w(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof tle) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += jbe.c(((Long) list.get(i4)).longValue());
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        int i2 = 0;
        if (!(list instanceof ohe)) {
            if (!z) {
                while (i2 < list.size()) {
                    jbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            jbeVar.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            jbeVar.o(i3);
            while (i2 < list.size()) {
                jbeVar.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ohe oheVar = (ohe) list;
        if (!z) {
            while (i2 < oheVar.c) {
                jbeVar.f(i, oheVar.i(i2));
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < oheVar.c; i6++) {
            oheVar.i(i6);
            i5 += 4;
        }
        jbeVar.o(i5);
        while (i2 < oheVar.c) {
            jbeVar.g(oheVar.i(i2));
            i2++;
        }
    }

    public static void y(int i, List list, o89 o89Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        jbe jbeVar = (jbe) o89Var.b;
        if (list instanceof tle) {
            gfc.e();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jbeVar.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        jbeVar.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        jbeVar.o(i3);
        while (i2 < list.size()) {
            jbeVar.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
