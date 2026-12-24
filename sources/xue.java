// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class xue {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            os2 os2Var = (os2) obj;
            h83 h83Var = new h83(os2Var);
            for (kb9 kb9Var : os2Var.b) {
                boolean z = os2Var.e;
                i83 i83Var = new i83(kb9Var, z);
                if (!hashMap.containsKey(i83Var)) {
                    hashMap.put(i83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(i83Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + kb9Var + ".");
                }
                set.add(h83Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (h83 h83Var2 : (Set) it.next()) {
                for (ih3 ih3Var : h83Var2.a.c) {
                    if (ih3Var.c == 0) {
                        Set<h83> set2 = (Set) hashMap.get(new i83(ih3Var.a, ih3Var.b == 2));
                        if (set2 != null) {
                            for (h83 h83Var3 : set2) {
                                h83Var2.b.add(h83Var3);
                                h83Var3.c.add(h83Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            h83 h83Var4 = (h83) it3.next();
            if (h83Var4.c.isEmpty()) {
                hashSet2.add(h83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            h83 h83Var5 = (h83) hashSet2.iterator().next();
            hashSet2.remove(h83Var5);
            i++;
            Iterator it4 = h83Var5.b.iterator();
            while (it4.hasNext()) {
                h83 h83Var6 = (h83) it4.next();
                h83Var6.c.remove(h83Var5);
                if (h83Var6.c.isEmpty()) {
                    hashSet2.add(h83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            h83 h83Var7 = (h83) it5.next();
            if (!h83Var7.c.isEmpty() && !h83Var7.b.isEmpty()) {
                arrayList2.add(h83Var7.a);
            }
        }
        throw new jh3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
