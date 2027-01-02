// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vm6 {
    public static Object a(Map map, Object obj) {
        map.getClass();
        if (map instanceof pm6) {
            return ((pm6) map).a();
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

    public static Map c(e18... e18VarArr) {
        if (e18VarArr.length <= 0) {
            return n24.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(e18VarArr.length));
        d(linkedHashMap, e18VarArr);
        return linkedHashMap;
    }

    public static final void d(LinkedHashMap linkedHashMap, e18[] e18VarArr) {
        for (e18 e18Var : e18VarArr) {
            linkedHashMap.put(e18Var.a, e18Var.b);
        }
    }

    public static Map e(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return n24.a;
        }
        int i = 0;
        if (size == 1) {
            e18 e18Var = (e18) arrayList.get(0);
            e18Var.getClass();
            Map singletonMap = Collections.singletonMap(e18Var.a, e18Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            e18 e18Var2 = (e18) obj;
            linkedHashMap.put(e18Var2.a, e18Var2.b);
        }
        return linkedHashMap;
    }
}
