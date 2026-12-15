// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xk2 {
    public static final xk2 c = new xk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, wk2 wk2Var, l96 l96Var, Class cls) {
        l96 l96Var2 = (l96) hashMap.get(wk2Var);
        if (l96Var2 == null) {
            hashMap.put(wk2Var, l96Var);
            return;
        }
        if (l96Var == l96Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + wk2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + l96Var2 + ", new value " + l96Var);
    }

    public final vk2 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            vk2 vk2Var = (vk2) hashMap2.get(superclass);
            if (vk2Var == null) {
                vk2Var = a(superclass, null);
            }
            hashMap.putAll(vk2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            vk2 vk2Var2 = (vk2) hashMap2.get(cls2);
            if (vk2Var2 == null) {
                vk2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : vk2Var2.b.entrySet()) {
                b(hashMap, (wk2) entry.getKey(), (l96) entry.getValue(), cls);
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
            j08 j08Var = (j08) method.getAnnotation(j08.class);
            if (j08Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!v96.class.isAssignableFrom(parameterTypes[0])) {
                        ei6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                l96 value = j08Var.value();
                if (parameterTypes.length > 1) {
                    if (!l96.class.isAssignableFrom(parameterTypes[1])) {
                        ei6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != l96.ON_ANY) {
                        ei6.j("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ei6.j("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new wk2(i, method), value, cls);
                z = true;
            }
        }
        vk2 vk2Var3 = new vk2(hashMap);
        hashMap2.put(cls, vk2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return vk2Var3;
    }
}
