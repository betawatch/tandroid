// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ws6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof os6) {
            return ((os6) map).a();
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

    public static Map c(e88... e88VarArr) {
        if (e88VarArr.length <= 0) {
            return e64.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(e88VarArr.length));
        d(linkedHashMap, e88VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, e88[] e88VarArr) {
        for (e88 e88Var : e88VarArr) {
            linkedHashMap.put(e88Var.a, e88Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return e64.a;
        }
        int i = 0;
        if (size == 1) {
            e88 e88Var = (e88) arrayList.get(0);
            e88Var.getClass();
            Map singletonMap = Collections.singletonMap(e88Var.a, e88Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            e88 e88Var2 = (e88) obj;
            linkedHashMap.put(e88Var2.a, e88Var2.b);
        }
        return linkedHashMap;
    }
}
