// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yoe {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            as2 as2Var = (as2) obj;
            u73 u73Var = new u73(as2Var);
            for (l79 l79Var : as2Var.b) {
                boolean z = as2Var.e;
                v73 v73Var = new v73(l79Var, z);
                if (!hashMap.containsKey(v73Var)) {
                    hashMap.put(v73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(v73Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + l79Var + ".");
                }
                set.add(u73Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (u73 u73Var2 : (Set) it.next()) {
                for (vg3 vg3Var : u73Var2.a.c) {
                    if (vg3Var.c == 0) {
                        Set<u73> set2 = (Set) hashMap.get(new v73(vg3Var.a, vg3Var.b == 2));
                        if (set2 != null) {
                            for (u73 u73Var3 : set2) {
                                u73Var2.b.add(u73Var3);
                                u73Var3.c.add(u73Var2);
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
            u73 u73Var4 = (u73) it3.next();
            if (u73Var4.c.isEmpty()) {
                hashSet2.add(u73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            u73 u73Var5 = (u73) hashSet2.iterator().next();
            hashSet2.remove(u73Var5);
            i++;
            Iterator it4 = u73Var5.b.iterator();
            while (it4.hasNext()) {
                u73 u73Var6 = (u73) it4.next();
                u73Var6.c.remove(u73Var5);
                if (u73Var6.c.isEmpty()) {
                    hashSet2.add(u73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            u73 u73Var7 = (u73) it5.next();
            if (!u73Var7.c.isEmpty() && !u73Var7.b.isEmpty()) {
                arrayList2.add(u73Var7.a);
            }
        }
        throw new wg3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
