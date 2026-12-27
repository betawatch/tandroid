// default package

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class z5h {
    public static HashMap a(xf1 xf1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", a6h.e((String) xf1Var.a));
        hashMap2.put("cvc", a6h.e((String) xf1Var.b));
        hashMap2.put("exp_month", (Integer) xf1Var.m);
        hashMap2.put("exp_year", (Integer) xf1Var.n);
        hashMap2.put("name", a6h.e((String) xf1Var.c));
        hashMap2.put("currency", a6h.e((String) xf1Var.l));
        hashMap2.put("address_line1", a6h.e((String) xf1Var.d));
        hashMap2.put("address_line2", a6h.e((String) xf1Var.e));
        hashMap2.put("address_city", a6h.e((String) xf1Var.f));
        hashMap2.put("address_zip", a6h.e((String) xf1Var.h));
        hashMap2.put("address_state", a6h.e((String) xf1Var.g));
        hashMap2.put("address_country", a6h.e((String) xf1Var.i));
        Iterator it = new HashSet(hashMap2.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap2.get(str) == null) {
                hashMap2.remove(str);
            }
        }
        hashMap.put("card", hashMap2);
        return hashMap;
    }
}
