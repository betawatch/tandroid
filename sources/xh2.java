// default package

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xh2 implements vh2, oy5, my5 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = el2.b(ls4.class, ns4.class, bt4.class, dt4.class, et4.class, ft4.class, gt4.class, ht4.class, it4.class, jt4.class, ms4.class, os4.class, ps4.class, qs4.class, rs4.class, ss4.class, ts4.class, us4.class, vs4.class, ws4.class, ys4.class, zs4.class, at4.class);
        ArrayList arrayList = new ArrayList(fl2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new e18((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = vm6.e(arrayList);
    }

    public xh2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // vh2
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
                String b3 = qmh.b(cls.getName());
                return b3 == null ? cls.getSimpleName() : b3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = qmh.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return qab.j(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int g = qab.g(simpleName, '$', 0, 6);
            return g == -1 ? simpleName : simpleName.substring(g + 1, simpleName.length());
        }
        return qab.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xh2) && u1i.a(this).equals(u1i.a((xh2) obj));
    }

    public final int hashCode() {
        return u1i.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
