// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zj2 implements xj2, k16, i16 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = kn2.b(tu4.class, vu4.class, jv4.class, lv4.class, mv4.class, nv4.class, ov4.class, pv4.class, qv4.class, rv4.class, uu4.class, wu4.class, xu4.class, yu4.class, zu4.class, av4.class, bv4.class, cv4.class, dv4.class, ev4.class, gv4.class, hv4.class, iv4.class);
        ArrayList arrayList = new ArrayList(ln2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new y38((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = fp6.e(arrayList);
    }

    public zj2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // xj2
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
                String b3 = i4e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = i4e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return nkb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = nkb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return nkb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zj2) && aze.a(this).equals(aze.a((zj2) obj));
    }

    public final int hashCode() {
        return aze.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
