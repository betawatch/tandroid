// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zj2 implements xj2, a16, y06 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = kn2.b(ku4.class, mu4.class, av4.class, cv4.class, dv4.class, ev4.class, fv4.class, gv4.class, hv4.class, iv4.class, lu4.class, nu4.class, ou4.class, pu4.class, qu4.class, ru4.class, su4.class, tu4.class, uu4.class, vu4.class, xu4.class, yu4.class, zu4.class);
        ArrayList arrayList = new ArrayList(ln2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new q28((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = uo6.e(arrayList);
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
                String b3 = t2e.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = t2e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return ajb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = ajb.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return ajb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zj2) && kxe.a(this).equals(kxe.a((zj2) obj));
    }

    public final int hashCode() {
        return kxe.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
