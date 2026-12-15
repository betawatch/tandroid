// default package

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xk2 {
    public static final xk2 c = new xk2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, wk2 wk2Var, q96 q96Var, Class cls) {
        q96 q96Var2 = (q96) hashMap.get(wk2Var);
        if (q96Var2 == null) {
            hashMap.put(wk2Var, q96Var);
            return;
        }
        if (q96Var == q96Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + wk2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + q96Var2 + ", new value " + q96Var);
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
                b(hashMap, (wk2) entry.getKey(), (q96) entry.getValue(), cls);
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
            p08 p08Var = (p08) method.getAnnotation(p08.class);
            if (p08Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!aa6.class.isAssignableFrom(parameterTypes[0])) {
                        ji6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                q96 value = p08Var.value();
                if (parameterTypes.length > 1) {
                    if (!q96.class.isAssignableFrom(parameterTypes[1])) {
                        ji6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != q96.ON_ANY) {
                        ji6.j("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ji6.j("cannot have more than 2 params");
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
