// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class zx6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof rx6) {
            return ((rx6) map).a();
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

    public static Map c(gd8... gd8VarArr) {
        if (gd8VarArr.length <= 0) {
            return s94.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(gd8VarArr.length));
        d(linkedHashMap, gd8VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, gd8[] gd8VarArr) {
        for (gd8 gd8Var : gd8VarArr) {
            linkedHashMap.put(gd8Var.a, gd8Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return s94.a;
        }
        int i = 0;
        if (size == 1) {
            gd8 gd8Var = (gd8) arrayList.get(0);
            gd8Var.getClass();
            Map singletonMap = Collections.singletonMap(gd8Var.a, gd8Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            gd8 gd8Var2 = (gd8) obj;
            linkedHashMap.put(gd8Var2.a, gd8Var2.b);
        }
        return linkedHashMap;
    }
}
