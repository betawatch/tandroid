// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zm2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public zm2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            ag6 ag6Var = (ag6) entry.getValue();
            List list = (List) this.a.get(ag6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(ag6Var, list);
            }
            list.add((an2) entry.getKey());
        }
    }

    public static void a(List list, kg6 kg6Var, ag6 ag6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                an2 an2Var = (an2) list.get(size);
                Method method = an2Var.b;
                try {
                    byte b = an2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, kg6Var);
                    } else if (b == 2) {
                        method.invoke(obj, kg6Var, ag6Var);
                    }
                } catch (IllegalAccessException e) {
                    qac.k(e);
                    return;
                } catch (InvocationTargetException e2) {
                    qac.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
