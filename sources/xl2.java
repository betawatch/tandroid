// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xl2 implements vl2, x86, v86 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = ip2.b(vz4.class, xz4.class, l05.class, n05.class, o05.class, p05.class, q05.class, r05.class, s05.class, t05.class, wz4.class, yz4.class, zz4.class, a05.class, b05.class, c05.class, d05.class, e05.class, f05.class, g05.class, i05.class, j05.class, k05.class);
        ArrayList arrayList = new ArrayList(jp2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new wc8((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = kx6.e(arrayList);
    }

    public xl2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // vl2
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String b2;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String b3 = eie.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = eie.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return cvb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = cvb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return cvb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xl2) && ldf.a(this).equals(ldf.a((xl2) obj));
    }

    public final int hashCode() {
        return ldf.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
