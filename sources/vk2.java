// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public vk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            o96 o96Var = (o96) entry.getValue();
            List list = (List) this.a.get(o96Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(o96Var, list);
            }
            list.add((wk2) entry.getKey());
        }
    }

    public static void a(List list, y96 y96Var, o96 o96Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wk2 wk2Var = (wk2) list.get(size);
                Method method = wk2Var.b;
                try {
                    byte b = wk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, y96Var);
                    } else if (b == 2) {
                        method.invoke(obj, y96Var, o96Var);
                    }
                } catch (IllegalAccessException e) {
                    trb.c(e);
                    return;
                } catch (InvocationTargetException e2) {
                    pfc.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
