// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wsa extends spb implements gw4 {
    public /* synthetic */ zsa a;
    public /* synthetic */ aq7 b;

    @Override // gw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        wsa wsaVar = new wsa(3, (qz2) obj3);
        wsaVar.a = (zsa) obj;
        wsaVar.b = (aq7) obj2;
        return wsaVar.invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        q8f.b(obj);
        zsa zsaVar = this.a;
        aq7 aq7Var = this.b;
        Set keySet = aq7Var.a().keySet();
        ArrayList arrayList = new ArrayList(go2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((qs8) it.next()).a);
        }
        Map<String, ?> all = zsaVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = zsaVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(lr6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = eo2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        aq7 aq7Var2 = new aq7(new LinkedHashMap(aq7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                aq7Var2.d(new qs8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                aq7Var2.d(new qs8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                aq7Var2.d(new qs8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                aq7Var2.d(new qs8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                aq7Var2.d(new qs8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                aq7Var2.d(new qs8(str), (Set) value2);
            }
        }
        return new aq7(new LinkedHashMap(aq7Var2.a()), true);
    }
}
