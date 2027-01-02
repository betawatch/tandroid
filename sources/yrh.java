// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yrh {
    public static void a(ArrayList arrayList) {
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qp2 qp2Var = (qp2) obj;
            y43 y43Var = new y43(qp2Var);
            for (y19 y19Var : qp2Var.b) {
                boolean z = qp2Var.e;
                z43 z43Var = new z43(y19Var, z);
                if (!hashMap.containsKey(z43Var)) {
                    hashMap.put(z43Var, new HashSet());
                }
                Set set = (Set) hashMap.get(z43Var);
                if (!set.isEmpty() && !z) {
                    throw new IllegalArgumentException("Multiple components provide " + y19Var + ".");
                }
                set.add(y43Var);
            }
        }
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            for (y43 y43Var2 : (Set) it.next()) {
                for (hf3 hf3Var : y43Var2.a.c) {
                    if (hf3Var.c == 0) {
                        Set<y43> set2 = (Set) hashMap.get(new z43(hf3Var.a, hf3Var.b == 2));
                        if (set2 != null) {
                            for (y43 y43Var3 : set2) {
                                y43Var2.b.add(y43Var3);
                                y43Var3.c.add(y43Var2);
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
            y43 y43Var4 = (y43) it3.next();
            if (y43Var4.c.isEmpty()) {
                hashSet2.add(y43Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            y43 y43Var5 = (y43) hashSet2.iterator().next();
            hashSet2.remove(y43Var5);
            i++;
            Iterator it4 = y43Var5.b.iterator();
            while (it4.hasNext()) {
                y43 y43Var6 = (y43) it4.next();
                y43Var6.c.remove(y43Var5);
                if (y43Var6.c.isEmpty()) {
                    hashSet2.add(y43Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            y43 y43Var7 = (y43) it5.next();
            if (!y43Var7.c.isEmpty() && !y43Var7.b.isEmpty()) {
                arrayList2.add(y43Var7.a);
            }
        }
        throw new if3("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
