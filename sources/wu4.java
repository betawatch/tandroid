// default package

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wu4 {
    public static final qva b = new qva(0);
    public final /* synthetic */ cv4 a;

    public wu4(cv4 cv4Var) {
        this.a = cv4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        qva qvaVar = b;
        qva qvaVar2 = (qva) qvaVar.get(classLoader);
        if (qvaVar2 == null) {
            qvaVar2 = new qva(0);
            qvaVar.put(classLoader, qvaVar2);
        }
        Class cls = (Class) qvaVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        qvaVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final au4 a(String str) {
        try {
            return (au4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new wr2(zt6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
