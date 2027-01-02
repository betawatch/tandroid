// default package

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yh2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public yh2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            h46 h46Var = (h46) entry.getValue();
            List list = (List) this.a.get(h46Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(h46Var, list);
            }
            list.add((zh2) entry.getKey());
        }
    }

    public static void a(List list, r46 r46Var, h46 h46Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                zh2 zh2Var = (zh2) list.get(size);
                Method method = zh2Var.b;
                try {
                    byte b = zh2Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, r46Var);
                    } else if (b == 2) {
                        method.invoke(obj, r46Var, h46Var);
                    }
                } catch (IllegalAccessException e) {
                    o7f.i(e);
                    return;
                } catch (InvocationTargetException e2) {
                    o7f.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
