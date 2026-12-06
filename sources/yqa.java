// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yqa extends pnb implements qv4 {
    public /* synthetic */ bra a;
    public /* synthetic */ ko7 b;

    @Override // qv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        yqa yqaVar = new yqa(3, (bz2) obj3);
        yqaVar.a = (bra) obj;
        yqaVar.b = (ko7) obj2;
        return yqaVar.invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
        bra braVar = this.a;
        ko7 ko7Var = this.b;
        Set keySet = ko7Var.a().keySet();
        ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((vq8) it.next()).a);
        }
        Map<String, ?> all = braVar.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = braVar.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(lp6.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = nn2.m((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        ko7 ko7Var2 = new ko7(new LinkedHashMap(ko7Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                ko7Var2.d(new vq8(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                ko7Var2.d(new vq8(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                ko7Var2.d(new vq8(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                ko7Var2.d(new vq8(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                ko7Var2.d(new vq8(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                ko7Var2.d(new vq8(str), (Set) value2);
            }
        }
        return new ko7(new LinkedHashMap(ko7Var2.a()), true);
    }
}
