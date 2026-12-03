// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zj2 implements xj2, z06, x06 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = kn2.b(ju4.class, lu4.class, zu4.class, bv4.class, cv4.class, dv4.class, ev4.class, fv4.class, gv4.class, hv4.class, ku4.class, mu4.class, nu4.class, ou4.class, pu4.class, qu4.class, ru4.class, su4.class, tu4.class, uu4.class, wu4.class, xu4.class, yu4.class);
        ArrayList arrayList = new ArrayList(ln2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new p28((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = to6.e(arrayList);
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
                String b3 = s2e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = s2e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return zib.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = zib.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return zib.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zj2) && jxe.a(this).equals(jxe.a((zj2) obj));
    }

    public final int hashCode() {
        return jxe.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
