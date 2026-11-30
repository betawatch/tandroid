// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wi2 {
    public static final wi2 c = new wi2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, vi2 vi2Var, d56 d56Var, Class cls) {
        d56 d56Var2 = (d56) hashMap.get(vi2Var);
        if (d56Var2 == null) {
            hashMap.put(vi2Var, d56Var);
            return;
        }
        if (d56Var == d56Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + vi2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + d56Var2 + ", new value " + d56Var);
    }

    public final ui2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            ui2 ui2Var = (ui2) hashMap2.get(superclass);
            if (ui2Var == null) {
                ui2Var = a(superclass, null);
            }
            hashMap.putAll(ui2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ui2 ui2Var2 = (ui2) hashMap2.get(cls2);
            if (ui2Var2 == null) {
                ui2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : ui2Var2.b.entrySet()) {
                b(hashMap, (vi2) entry.getKey(), (d56) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            hv7 hv7Var = (hv7) method.getAnnotation(hv7.class);
            if (hv7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!n56.class.isAssignableFrom(parameterTypes[0])) {
                        wd6.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                d56 value = hv7Var.value();
                if (parameterTypes.length > 1) {
                    if (!d56.class.isAssignableFrom(parameterTypes[1])) {
                        wd6.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != d56.ON_ANY) {
                        wd6.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    wd6.i("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new vi2(i, method), value, cls);
                z = true;
            }
        }
        ui2 ui2Var3 = new ui2(hashMap);
        hashMap2.put(cls, ui2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return ui2Var3;
    }
}
