// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public vk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            q96 q96Var = (q96) entry.getValue();
            List list = (List) this.a.get(q96Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(q96Var, list);
            }
            list.add((wk2) entry.getKey());
        }
    }

    public static void a(List list, aa6 aa6Var, q96 q96Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wk2 wk2Var = (wk2) list.get(size);
                Method method = wk2Var.b;
                try {
                    byte b = wk2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, aa6Var);
                    } else if (b == 2) {
                        method.invoke(obj, aa6Var, q96Var);
                    }
                } catch (IllegalAccessException e) {
                    vrb.c(e);
                    return;
                } catch (InvocationTargetException e2) {
                    rfc.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
