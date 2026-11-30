// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class zl6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof rl6) {
            return ((rl6) map).a();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int b(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static Map c(oz7... oz7VarArr) {
        if (oz7VarArr.length <= 0) {
            return h34.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(oz7VarArr.length));
        d(linkedHashMap, oz7VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, oz7[] oz7VarArr) {
        for (oz7 oz7Var : oz7VarArr) {
            linkedHashMap.put(oz7Var.a, oz7Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return h34.a;
        }
        int i = 0;
        if (size == 1) {
            oz7 oz7Var = (oz7) arrayList.get(0);
            oz7Var.getClass();
            Map singletonMap = Collections.singletonMap(oz7Var.a, oz7Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            oz7 oz7Var2 = (oz7) obj;
            linkedHashMap.put(oz7Var2.a, oz7Var2.b);
        }
        return linkedHashMap;
    }
}
