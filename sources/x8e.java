// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class x8e extends mzd {
    private static Map<Object, x8e> zzjr = new ConcurrentHashMap();
    protected eoe zzjp;
    private int zzjq;

    public x8e() {
        this.zzex = 0;
        this.zzjp = eoe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, x8e x8eVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(x8eVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            nhc.k(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            if (e instanceof Error) {
                throw ((Error) e);
            }
            str = "Unexpected exception thrown by generated accessor method.";
            nhc.k(str, e);
            return null;
        }
    }

    public static void c(Class cls, x8e x8eVar) {
        zzjr.put(cls, x8eVar);
    }

    public static x8e d(Class cls) {
        x8e x8eVar = zzjr.get(cls);
        if (x8eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                x8eVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (x8eVar != null) {
            return x8eVar;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((x8e) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        uje ujeVar = uje.c;
        ujeVar.getClass();
        return ujeVar.a(getClass()).f(this, (x8e) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        uje ujeVar = uje.c;
        ujeVar.getClass();
        int e = ujeVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        s4e.b(this, sb, 0);
        return sb.toString();
    }
}
